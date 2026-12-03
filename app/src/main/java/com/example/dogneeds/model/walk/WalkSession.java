package com.example.dogneeds.model.walk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.dogneeds.model.dog.Dog;
import com.google.firebase.firestore.Exclude;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Domain model representing a completed or ongoing walk session for a dog.
 * Stores summary statistics (start/end time, distance) and a list of GPS points.
 * Compatible with Room local caching (location points list marked @Ignore) and Firestore sync.
 */
@Entity(
        tableName = "walk_sessions",
        foreignKeys = @ForeignKey(
                entity = Dog.class,
                parentColumns = "id",
                childColumns = "dog_id",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("dog_id")
)
public class WalkSession {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @NonNull
    @ColumnInfo(name = "dog_id")
    private String dogId;

    @ColumnInfo(name = "started_at")
    private long startedAt; // Milliseconds timestamp

    @ColumnInfo(name = "ended_at")
    private long endedAt; // Milliseconds timestamp (0 if ongoing)

    @ColumnInfo(name = "distance_meters")
    private double distanceMeters;

    /**
     * List of GPS coordinates recorded during this walk.
     * Ignored by Room column mapping as points are stored in a child table (location_points).
     */
    @Ignore
    private List<LocationPoint> locationPoints;

    /**
     * Default no-argument constructor for Firebase Firestore deserialization.
     */
    public WalkSession() {
        this.id = "";
        this.dogId = "";
        this.startedAt = System.currentTimeMillis();
        this.endedAt = 0L;
        this.distanceMeters = 0.0;
        this.locationPoints = new ArrayList<>();
    }

    /**
     * Parameterized constructor without location points.
     *
     * @param id             Unique walk session ID.
     * @param dogId          Associated dog ID.
     * @param startedAt      Start timestamp in ms.
     * @param endedAt        End timestamp in ms.
     * @param distanceMeters Total distance walked in meters.
     */
    public WalkSession(@NonNull String id, @NonNull String dogId, long startedAt,
                       long endedAt, double distanceMeters) {
        this(id, dogId, startedAt, endedAt, distanceMeters, new ArrayList<>());
    }

    /**
     * Full parameterized constructor.
     *
     * @param id             Unique walk session ID.
     * @param dogId          Associated dog ID.
     * @param startedAt      Start timestamp in ms.
     * @param endedAt        End timestamp in ms.
     * @param distanceMeters Total distance walked in meters.
     * @param locationPoints List of recorded {@link LocationPoint}s.
     */
    @Ignore
    public WalkSession(@NonNull String id, @NonNull String dogId, long startedAt,
                       long endedAt, double distanceMeters,
                       @Nullable List<LocationPoint> locationPoints) {
        this.id = id;
        this.dogId = dogId;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
        this.distanceMeters = distanceMeters;
        this.locationPoints = locationPoints != null ? locationPoints : new ArrayList<>();
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getDogId() {
        return dogId;
    }

    public void setDogId(@NonNull String dogId) {
        this.dogId = dogId;
    }

    public long getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(long startedAt) {
        this.startedAt = startedAt;
    }

    public long getEndedAt() {
        return endedAt;
    }

    public void setEndedAt(long endedAt) {
        this.endedAt = endedAt;
    }

    public double getDistanceMeters() {
        return distanceMeters;
    }

    public void setDistanceMeters(double distanceMeters) {
        this.distanceMeters = distanceMeters;
    }

    @NonNull
    public List<LocationPoint> getLocationPoints() {
        if (locationPoints == null) {
            locationPoints = new ArrayList<>();
        }
        return locationPoints;
    }

    public void setLocationPoints(@Nullable List<LocationPoint> locationPoints) {
        this.locationPoints = locationPoints != null ? locationPoints : new ArrayList<>();
    }

    /**
     * Helper method to append a location point to the session.
     *
     * @param point Location point to add.
     */
    public void addLocationPoint(@NonNull LocationPoint point) {
        if (this.locationPoints == null) {
            this.locationPoints = new ArrayList<>();
        }
        this.locationPoints.add(point);
    }

    /**
     * Computes session duration in seconds.
     *
     * @return Duration in seconds.
     */
    @Ignore
    @Exclude
    public long getDurationSeconds() {
        if (startedAt <= 0) return 0;
        long end = endedAt > 0 ? endedAt : System.currentTimeMillis();
        return Math.max(0, (end - startedAt) / 1000);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WalkSession session = (WalkSession) o;
        return startedAt == session.startedAt &&
                endedAt == session.endedAt &&
                Double.compare(session.distanceMeters, distanceMeters) == 0 &&
                Objects.equals(id, session.id) &&
                Objects.equals(dogId, session.dogId) &&
                Objects.equals(locationPoints, session.locationPoints);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dogId, startedAt, endedAt, distanceMeters, locationPoints);
    }

    @Override
    public String toString() {
        return "WalkSession{" +
                "id='" + id + '\'' +
                ", dogId='" + dogId + '\'' +
                ", startedAt=" + startedAt +
                ", endedAt=" + endedAt +
                ", distanceMeters=" + distanceMeters +
                ", pointsCount=" + (locationPoints != null ? locationPoints.size() : 0) +
                '}';
    }
}
