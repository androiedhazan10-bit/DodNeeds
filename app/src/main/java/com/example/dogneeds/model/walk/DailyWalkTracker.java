package com.example.dogneeds.model.walk;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.google.firebase.firestore.Exclude;

import java.util.Objects;

/**
 * Domain model representing daily walk checkbox completion status and last walk elapsed time.
 * Compatible with Room local persistence and Firebase Firestore cloud sync.
 */
@Entity(tableName = "daily_walk_trackers")
public class DailyWalkTracker {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @NonNull
    @ColumnInfo(name = "date")
    private String date; // YYYY-MM-DD format

    @NonNull
    @ColumnInfo(name = "dog_id")
    private String dogId;

    @ColumnInfo(name = "morning_done")
    private boolean morningDone;

    @ColumnInfo(name = "noon_done")
    private boolean noonDone;

    @ColumnInfo(name = "evening_done")
    private boolean eveningDone;

    @ColumnInfo(name = "last_walk_start_timestamp")
    private long lastWalkStartTimestamp; // Milliseconds timestamp

    @ColumnInfo(name = "walk_in_progress")
    private boolean walkInProgress;

    /**
     * Default no-argument constructor for Firebase Firestore deserialization.
     */
    public DailyWalkTracker() {
        this.id = "";
        this.date = "";
        this.dogId = "";
        this.morningDone = false;
        this.noonDone = false;
        this.eveningDone = false;
        this.lastWalkStartTimestamp = 0L;
        this.walkInProgress = false;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id                     Unique tracker ID.
     * @param date                   Date string (e.g. "2025-02-23").
     * @param dogId                  Associated dog ID.
     * @param morningDone            Morning walk checked.
     * @param noonDone               Noon walk checked.
     * @param eveningDone            Evening walk checked.
     * @param lastWalkStartTimestamp Start timestamp in ms of the last walk.
     * @param walkInProgress         Whether a walk is actively in progress.
     */
    public DailyWalkTracker(@NonNull String id, @NonNull String date, @NonNull String dogId,
                            boolean morningDone, boolean noonDone, boolean eveningDone,
                            long lastWalkStartTimestamp, boolean walkInProgress) {
        this.id = id;
        this.date = date;
        this.dogId = dogId;
        this.morningDone = morningDone;
        this.noonDone = noonDone;
        this.eveningDone = eveningDone;
        this.lastWalkStartTimestamp = lastWalkStartTimestamp;
        this.walkInProgress = walkInProgress;
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getDate() {
        return date;
    }

    public void setDate(@NonNull String date) {
        this.date = date;
    }

    @NonNull
    public String getDogId() {
        return dogId;
    }

    public void setDogId(@NonNull String dogId) {
        this.dogId = dogId;
    }

    public boolean isMorningDone() {
        return morningDone;
    }

    public void setMorningDone(boolean morningDone) {
        this.morningDone = morningDone;
    }

    public boolean isNoonDone() {
        return noonDone;
    }

    public void setNoonDone(boolean noonDone) {
        this.noonDone = noonDone;
    }

    public boolean isEveningDone() {
        return eveningDone;
    }

    public void setEveningDone(boolean eveningDone) {
        this.eveningDone = eveningDone;
    }

    public long getLastWalkStartTimestamp() {
        return lastWalkStartTimestamp;
    }

    public void setLastWalkStartTimestamp(long lastWalkStartTimestamp) {
        this.lastWalkStartTimestamp = lastWalkStartTimestamp;
    }

    public boolean isWalkInProgress() {
        return walkInProgress;
    }

    public void setWalkInProgress(boolean walkInProgress) {
        this.walkInProgress = walkInProgress;
    }

    // --- Helper Methods ---

    /**
     * Calculates human-readable elapsed time since last walk.
     *
     * @return Formatted string representation of elapsed time.
     */
    @Ignore
    @Exclude
    public String getFormattedElapsedTime() {
        return getFormattedElapsedTime(System.currentTimeMillis());
    }

    /**
     * Calculates human-readable elapsed time since last walk relative to current timestamp.
     *
     * @param now Current timestamp in milliseconds.
     * @return Formatted string representation (e.g. "2h 15m ago", "Just now", or "No walk recorded").
     */
    @Ignore
    @Exclude
    public String getFormattedElapsedTime(long now) {
        if (walkInProgress) {
            long durationSeconds = Math.max(0, (now - lastWalkStartTimestamp) / 1000);
            long mins = durationSeconds / 60;
            long secs = durationSeconds % 60;
            return String.format(java.util.Locale.US, "Walk in progress (%02d:%02d)", mins, secs);
        }

        if (lastWalkStartTimestamp <= 0) {
            return "No walks recorded today";
        }

        long diffMs = now - lastWalkStartTimestamp;
        if (diffMs < 0) return "Just now";

        long diffMinutes = diffMs / (60 * 1000);
        long hours = diffMinutes / 60;
        long mins = diffMinutes % 60;

        if (hours > 0) {
            return String.format(java.util.Locale.US, "%dh %dm ago", hours, mins);
        } else if (mins > 0) {
            return String.format(java.util.Locale.US, "%d mins ago", mins);
        } else {
            return "Just now";
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DailyWalkTracker that = (DailyWalkTracker) o;
        return morningDone == that.morningDone &&
                noonDone == that.noonDone &&
                eveningDone == that.eveningDone &&
                lastWalkStartTimestamp == that.lastWalkStartTimestamp &&
                walkInProgress == that.walkInProgress &&
                Objects.equals(id, that.id) &&
                Objects.equals(date, that.date) &&
                Objects.equals(dogId, that.dogId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, date, dogId, morningDone, noonDone, eveningDone,
                lastWalkStartTimestamp, walkInProgress);
    }

    @Override
    public String toString() {
        return "DailyWalkTracker{" +
                "id='" + id + '\'' +
                ", date='" + date + '\'' +
                ", dogId='" + dogId + '\'' +
                ", morningDone=" + morningDone +
                ", noonDone=" + noonDone +
                ", eveningDone=" + eveningDone +
                ", lastWalkStartTimestamp=" + lastWalkStartTimestamp +
                ", walkInProgress=" + walkInProgress +
                '}';
    }
}
