package com.example.dogneeds.model.walk;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.util.Objects;

/**
 * Domain model representing a single GPS coordinate point collected during a dog walk session.
 * Compatible with Room local table persistence and Firebase Firestore document/subcollection fields.
 */
@Entity(
        tableName = "location_points",
        foreignKeys = @ForeignKey(
                entity = WalkSession.class,
                parentColumns = "id",
                childColumns = "walk_session_id",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("walk_session_id")
)
public class LocationPoint {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @NonNull
    @ColumnInfo(name = "walk_session_id")
    private String walkSessionId;

    @ColumnInfo(name = "latitude")
    private double latitude;

    @ColumnInfo(name = "longitude")
    private double longitude;

    @ColumnInfo(name = "timestamp")
    private long timestamp; // Milliseconds epoch timestamp

    /**
     * Default no-argument constructor for Firebase Firestore deserialization.
     */
    public LocationPoint() {
        this.id = "";
        this.walkSessionId = "";
        this.latitude = 0.0;
        this.longitude = 0.0;
        this.timestamp = 0L;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id            Unique coordinate point identifier.
     * @param walkSessionId Parent walk session ID.
     * @param latitude      GPS latitude coordinate.
     * @param longitude     GPS longitude coordinate.
     * @param timestamp     Timestamp in ms when point was recorded.
     */
    public LocationPoint(@NonNull String id, @NonNull String walkSessionId,
                         double latitude, double longitude, long timestamp) {
        this.id = id;
        this.walkSessionId = walkSessionId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.timestamp = timestamp;
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getWalkSessionId() {
        return walkSessionId;
    }

    public void setWalkSessionId(@NonNull String walkSessionId) {
        this.walkSessionId = walkSessionId;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LocationPoint that = (LocationPoint) o;
        return Double.compare(that.latitude, latitude) == 0 &&
                Double.compare(that.longitude, longitude) == 0 &&
                timestamp == that.timestamp &&
                Objects.equals(id, that.id) &&
                Objects.equals(walkSessionId, that.walkSessionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, walkSessionId, latitude, longitude, timestamp);
    }

    @Override
    public String toString() {
        return "LocationPoint{" +
                "id='" + id + '\'' +
                ", walkSessionId='" + walkSessionId + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", timestamp=" + timestamp +
                '}';
    }
}
