package com.example.dogneeds.model.routine;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.dogneeds.model.dog.Dog;

import java.util.Objects;

/**
 * Domain model representing dynamic or conditional task items shown in the BottomSheet to-do list.
 * Compatible with Room local persistence and Firebase Firestore cloud sync.
 */
@Entity(
        tableName = "extra_tasks",
        foreignKeys = @ForeignKey(
                entity = Dog.class,
                parentColumns = "id",
                childColumns = "dog_id",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("dog_id")
)
public class ExtraTask {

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

    @NonNull
    @ColumnInfo(name = "type")
    private ExtraTaskType type;

    @ColumnInfo(name = "due_date")
    private long dueDate; // Timestamp in milliseconds

    @ColumnInfo(name = "is_completed")
    private boolean isCompleted;

    /**
     * Default no-argument constructor required for Firebase Firestore deserialization.
     */
    public ExtraTask() {
        this.id = "";
        this.dogId = "";
        this.title = "";
        this.type = ExtraTaskType.OTHER;
        this.dueDate = 0L;
        this.isCompleted = false;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id          Unique extra task ID.
     * @param dogId       Associated dog ID.
     * @param title       Title description.
     * @param type        {@link ExtraTaskType} category.
     * @param dueDate     Timestamp in ms when task is due.
     * @param isCompleted True if completed.
     */
    public ExtraTask(@NonNull String id, @NonNull String dogId, @NonNull String title,
                     @NonNull ExtraTaskType type, long dueDate, boolean isCompleted) {
        this.id = id;
        this.dogId = dogId;
        this.title = title;
        this.type = type;
        this.dueDate = dueDate;
        this.isCompleted = isCompleted;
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

    @NonNull
    public ExtraTaskType getType() {
        return type;
    }

    public void setType(@NonNull ExtraTaskType type) {
        this.type = type;
    }

    public long getDueDate() {
        return dueDate;
    }

    public void setDueDate(long dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ExtraTask extraTask = (ExtraTask) o;
        return dueDate == extraTask.dueDate &&
                isCompleted == extraTask.isCompleted &&
                Objects.equals(id, extraTask.id) &&
                Objects.equals(dogId, extraTask.dogId) &&
                Objects.equals(title, extraTask.title) &&
                type == extraTask.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dogId, title, type, dueDate, isCompleted);
    }

    @Override
    public String toString() {
        return "ExtraTask{" +
                "id='" + id + '\'' +
                ", dogId='" + dogId + '\'' +
                ", title='" + title + '\'' +
                ", type=" + type +
                ", dueDate=" + dueDate +
                ", isCompleted=" + isCompleted +
                '}';
    }
}
