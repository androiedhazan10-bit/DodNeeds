package com.example.dogneeds.model.walk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.UUID;

/**
 * Controller responsible for managing live GPS tracking sessions for dog walks.
 * Separates live tracking state machine logic and distance calculations from recorded
 * {@link WalkSession} data models, keeping models decoupled from live location listeners or UI.
 */
public class GpsTrackerController {

    /**
     * Listener interface to receive live location updates during an active walk.
     */
    public interface OnLocationUpdatedListener {
        /**
         * Called whenever a new GPS coordinate is recorded into the active session.
         *
         * @param session       The current active walk session.
         * @param newPoint      The latest recorded location point.
         * @param totalDistance Cumulative walk distance in meters.
         */
        void onLocationUpdated(@NonNull WalkSession session, @NonNull LocationPoint newPoint, double totalDistance);
    }

    private WalkSession currentSession;
    private LocationPoint lastRecordedPoint;
    private OnLocationUpdatedListener listener;

    /**
     * Constructs a new GpsTrackerController instance.
     */
    public GpsTrackerController() {
        this.currentSession = null;
        this.lastRecordedPoint = null;
        this.listener = null;
    }

    /**
     * Sets the listener for live location updates.
     *
     * @param listener Callback listener instance.
     */
    public void setOnLocationUpdatedListener(@Nullable OnLocationUpdatedListener listener) {
        this.listener = listener;
    }

    /**
     * Starts a new walk tracking session for the specified dog.
     *
     * @param dogId Unique identifier of the dog being walked.
     * @return The newly initialized {@link WalkSession}.
     * @throws IllegalStateException If a tracking session is already in progress.
     */
    @NonNull
    public WalkSession startTracking(@NonNull String dogId) {
        return startTracking(UUID.randomUUID().toString(), dogId);
    }

    /**
     * Starts a new walk tracking session with a designated session ID.
     *
     * @param sessionId Unique session ID.
     * @param dogId     Associated dog ID.
     * @return The initialized {@link WalkSession}.
     * @throws IllegalStateException If a tracking session is already running.
     */
    @NonNull
    public WalkSession startTracking(@NonNull String sessionId, @NonNull String dogId) {
        if (isTracking()) {
            throw new IllegalStateException("A walk tracking session is already active.");
        }

        long now = System.currentTimeMillis();
        currentSession = new WalkSession(sessionId, dogId, now, 0L, 0.0);
        lastRecordedPoint = null;
        return currentSession;
    }

    /**
     * Records a new raw location update into the current active walk session.
     * Calculates distance delta using the Haversine formula and updates cumulative distance.
     *
     * @param latitude  GPS latitude coordinate.
     * @param longitude GPS longitude coordinate.
     * @param timestamp Epoch timestamp in ms.
     * @return The recorded {@link LocationPoint}, or null if no session is active.
     */
    @Nullable
    public LocationPoint recordLocation(double latitude, double longitude, long timestamp) {
        if (!isTracking() || currentSession == null) {
            return null;
        }

        String pointId = UUID.randomUUID().toString();
        LocationPoint point = new LocationPoint(pointId, currentSession.getId(), latitude, longitude, timestamp);

        if (lastRecordedPoint != null) {
            double distanceDelta = calculateHaversineDistanceMeters(
                    lastRecordedPoint.getLatitude(), lastRecordedPoint.getLongitude(),
                    latitude, longitude
            );
            currentSession.setDistanceMeters(currentSession.getDistanceMeters() + distanceDelta);
        }

        currentSession.addLocationPoint(point);
        lastRecordedPoint = point;

        if (listener != null) {
            listener.onLocationUpdated(currentSession, point, currentSession.getDistanceMeters());
        }

        return point;
    }

    /**
     * Stops the active walk tracking session and finalizes summary metrics.
     *
     * @return The completed {@link WalkSession}, or null if no session was active.
     */
    @Nullable
    public WalkSession stopTracking() {
        if (!isTracking() || currentSession == null) {
            return null;
        }

        currentSession.setEndedAt(System.currentTimeMillis());
        WalkSession completedSession = currentSession;

        currentSession = null;
        lastRecordedPoint = null;
        return completedSession;
    }

    /**
     * Checks if a walk tracking session is currently active.
     *
     * @return true if tracking is active, false otherwise.
     */
    public boolean isTracking() {
        return currentSession != null && currentSession.getEndedAt() == 0L;
    }

    /**
     * Retrieves the current active walk session, if any.
     *
     * @return Current active {@link WalkSession} or null.
     */
    @Nullable
    public WalkSession getCurrentSession() {
        return currentSession;
    }

    /**
     * Helper method to compute distance in meters between two lat/lng coordinates using Haversine formula.
     *
     * @param lat1 Latitude of point 1.
     * @param lon1 Longitude of point 1.
     * @param lat2 Latitude of point 2.
     * @param lon2 Longitude of point 2.
     * @return Geodesic distance in meters.
     */
    public static double calculateHaversineDistanceMeters(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371000; // Earth's mean radius in meters
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}
