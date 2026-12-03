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
 * Domain model representing a recurring daily or scheduled routine item for a dog.
 * Compatible with Room local persistence and Firebase Firestore cloud storage.
 */
@Entity(
        tableName = "routine_tasks",
        foreignKeys = @ForeignKey(
                entity = Dog.class,
                parentColumns = "id",
                childColumns = "dog_id",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("dog_id")
)
public class RoutineTask {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @NonNull
    @ColumnInfo(name = "dog_id")
    private String dogId;

    @NonNull
    @ColumnInfo(name = "title")
    private String title;

    @Nullable
    @ColumnInfo(name = "description")
    private String description;

    @NonNull
    @ColumnInfo(name = "type")
    private RoutineTaskType type;

    @NonNull
    @ColumnInfo(name = "target_time_of_day")
    private String targetTimeOfDay; // e.g., "08:30" or "19:00"

    @NonNull
    @ColumnInfo(name = "frequency")
    private String frequency; // e.g., "DAILY", "WEEKDAYS", "WEEKENDS"

    @ColumnInfo(name = "is_active")
    private boolean isActive;

    /**
     * Default no-argument constructor required for Firebase Firestore deserialization.
     */
    public RoutineTask() {
        this.id = "";
        this.dogId = "";
        this.title = "";
        this.description = null;
        this.type = RoutineTaskType.OTHER;
        this.targetTimeOfDay = "08:00";
        this.frequency = "DAILY";
        this.isActive = true;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id              Unique routine task ID.
     * @param dogId           Associated dog ID.
     * @param title           Title of the task.
     * @param description     Detailed description or instructions.
     * @param type            {@link RoutineTaskType} category.
     * @param targetTimeOfDay String time of day (e.g. "08:00").
     * @param frequency       Frequency pattern.
     * @param isActive        Whether this task is currently active.
     */
    public RoutineTask(@NonNull String id, @NonNull String dogId, @NonNull String title,
                       @Nullable String description, @NonNull RoutineTaskType type,
                       @NonNull String targetTimeOfDay, @NonNull String frequency,
                       boolean isActive) {
        this.id = id;
        this.dogId = dogId;
        this.title = title;
        this.description = description;
        this.type = type;
        this.targetTimeOfDay = targetTimeOfDay;
        this.frequency = frequency;
        this.isActive = isActive;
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

    @NonNull
    public String getTitle() {
        return title;
    }

    public void setTitle(@NonNull String title) {
        this.title = title;
    }

    @Nullable
    public String getDescription() {
        return description;
    }

    public void setDescription(@Nullable String description) {
        this.description = description;
    }

    @NonNull
    public RoutineTaskType getType() {
        return type;
    }

    public void setType(@NonNull RoutineTaskType type) {
        this.type = type;
    }

    @NonNull
    public String getTargetTimeOfDay() {
        return targetTimeOfDay;
    }

    public void setTargetTimeOfDay(@NonNull String targetTimeOfDay) {
        this.targetTimeOfDay = targetTimeOfDay;
    }

    @NonNull
    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(@NonNull String frequency) {
        this.frequency = frequency;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RoutineTask that = (RoutineTask) o;
        return isActive == that.isActive &&
                Objects.equals(id, that.id) &&
                Objects.equals(dogId, that.dogId) &&
                Objects.equals(title, that.title) &&
                Objects.equals(description, that.description) &&
                type == that.type &&
                Objects.equals(targetTimeOfDay, that.targetTimeOfDay) &&
                Objects.equals(frequency, that.frequency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dogId, title, description, type, targetTimeOfDay, frequency, isActive);
    }

    @Override
    public String toString() {
        return "RoutineTask{" +
                "id='" + id + '\'' +
                ", dogId='" + dogId + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", type=" + type +
                ", targetTimeOfDay='" + targetTimeOfDay + '\'' +
                ", frequency='" + frequency + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
