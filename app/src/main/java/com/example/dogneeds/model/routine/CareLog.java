package com.example.dogneeds.model.routine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.dogneeds.model.dog.Dog;

import java.util.Objects;

/**
 * Domain model representing an execution record when a dog care action is completed.
 * Tracks who performed the action, when, and any notes.
 * Compatible with Room local database and Firebase Firestore.
 */
@Entity(
        tableName = "care_logs",
        foreignKeys = @ForeignKey(
                entity = Dog.class,
                parentColumns = "id",
                childColumns = "dog_id",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {
                @Index("dog_id"),
                @Index("routine_task_id")
        }
)
public class CareLog {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @Nullable
    @ColumnInfo(name = "routine_task_id")
    private String routineTaskId;

    @NonNull
    @ColumnInfo(name = "dog_id")
    private String dogId;

    @NonNull
    @ColumnInfo(name = "title")
    private String title;

    @ColumnInfo(name = "completed_at")
    private long completedAt; // Epoch timestamp in ms

    @NonNull
    @ColumnInfo(name = "completed_by_user_id")
    private String completedByUserId;

    @Nullable
    @ColumnInfo(name = "notes")
    private String notes;

    /**
     * Default no-argument constructor for Firebase Firestore deserialization.
     */
    public CareLog() {
        this.id = "";
        this.routineTaskId = null;
        this.dogId = "";
        this.title = "";
        this.completedAt = System.currentTimeMillis();
        this.completedByUserId = "";
        this.notes = null;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id                Unique care log identifier.
     * @param routineTaskId     Associated routine task ID (optional).
     * @param dogId             Associated dog ID.
     * @param title             Title / action summary (e.g., "Morning Feeding").
     * @param completedAt       Timestamp in ms when completed.
     * @param completedByUserId User ID who logged/completed the task.
     * @param notes             Additional notes or observations.
     */
    public CareLog(@NonNull String id, @Nullable String routineTaskId, @NonNull String dogId,
                   @NonNull String title, long completedAt, @NonNull String completedByUserId,
                   @Nullable String notes) {
        this.id = id;
        this.routineTaskId = routineTaskId;
        this.dogId = dogId;
        this.title = title;
        this.completedAt = completedAt;
        this.completedByUserId = completedByUserId;
        this.notes = notes;
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @Nullable
    public String getRoutineTaskId() {
        return routineTaskId;
    }

    public void setRoutineTaskId(@Nullable String routineTaskId) {
        this.routineTaskId = routineTaskId;
    }

    @NonNull
    public String getDogId() {
        return dogId;
    }

    public void setDogId(@NonNull String dogId) {
        this.dogId = dogId;
    }

    @NonNull
    public String getTitle() {
        return title;
    }

    public void setTitle(@NonNull String title) {
        this.title = title;
    }

    public long getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(long completedAt) {
        this.completedAt = completedAt;
    }

    @NonNull
    public String getCompletedByUserId() {
        return completedByUserId;
    }

    public void setCompletedByUserId(@NonNull String completedByUserId) {
        this.completedByUserId = completedByUserId;
    }

    @Nullable
    public String getNotes() {
        return notes;
    }

    public void setNotes(@Nullable String notes) {
        this.notes = notes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CareLog careLog = (CareLog) o;
        return completedAt == careLog.completedAt &&
                Objects.equals(id, careLog.id) &&
                Objects.equals(routineTaskId, careLog.routineTaskId) &&
                Objects.equals(dogId, careLog.dogId) &&
                Objects.equals(title, careLog.title) &&
                Objects.equals(completedByUserId, careLog.completedByUserId) &&
                Objects.equals(notes, careLog.notes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, routineTaskId, dogId, title, completedAt, completedByUserId, notes);
    }

    @Override
    public String toString() {
        return "CareLog{" +
                "id='" + id + '\'' +
                ", routineTaskId='" + routineTaskId + '\'' +
                ", dogId='" + dogId + '\'' +
                ", title='" + title + '\'' +
                ", completedAt=" + completedAt +
                ", completedByUserId='" + completedByUserId + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
