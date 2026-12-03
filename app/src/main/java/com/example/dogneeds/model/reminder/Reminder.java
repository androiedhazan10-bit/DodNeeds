package com.example.dogneeds.model.reminder;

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
 * Domain model representing a scheduled notification reminder for a Dog's care.
 * Compatible with Room local storage and Firebase Firestore cloud sync.
 */
@Entity(
        tableName = "reminders",
        foreignKeys = @ForeignKey(
                entity = Dog.class,
                parentColumns = "id",
                childColumns = "dog_id",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("dog_id")
)
public class Reminder {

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
    @ColumnInfo(name = "category")
    private ReminderCategory category;

    @ColumnInfo(name = "trigger_time")
    private long triggerTime; // Milliseconds epoch timestamp

    @NonNull
    @ColumnInfo(name = "repeat_rule")
    private String repeatRule; // e.g., "NONE", "DAILY", "WEEKLY"

    @ColumnInfo(name = "is_enabled")
    private boolean isEnabled;

    @Nullable
    @ColumnInfo(name = "assigned_user_id")
    private String assignedUserId;

    /**
     * Default no-argument constructor required for Firebase Firestore.
     */
    public Reminder() {
        this.id = "";
        this.dogId = "";
        this.title = "";
        this.category = ReminderCategory.OTHER;
        this.triggerTime = 0L;
        this.repeatRule = "NONE";
        this.isEnabled = true;
        this.assignedUserId = null;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id             Unique identifier for the reminder.
     * @param dogId          Associated dog identifier.
     * @param title          Reminder title/description.
     * @param category       {@link ReminderCategory} enum.
     * @param triggerTime    Timestamp in ms when the reminder should trigger.
     * @param repeatRule     Repeat frequency rule string ("NONE", "DAILY", etc.).
     * @param isEnabled      Whether the reminder is active.
     * @param assignedUserId Optional ID of the assigned family member.
     */
    public Reminder(@NonNull String id, @NonNull String dogId, @NonNull String title,
                    @NonNull ReminderCategory category, long triggerTime,
                    @NonNull String repeatRule, boolean isEnabled, @Nullable String assignedUserId) {
        this.id = id;
        this.dogId = dogId;
        this.title = title;
        this.category = category;
        this.triggerTime = triggerTime;
        this.repeatRule = repeatRule;
        this.isEnabled = isEnabled;
        this.assignedUserId = assignedUserId;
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
    public ReminderCategory getCategory() {
        return category;
    }

    public void setCategory(@NonNull ReminderCategory category) {
        this.category = category;
    }

    public long getTriggerTime() {
        return triggerTime;
    }

    public void setTriggerTime(long triggerTime) {
        this.triggerTime = triggerTime;
    }

    @NonNull
    public String getRepeatRule() {
        return repeatRule;
    }

    public void setRepeatRule(@NonNull String repeatRule) {
        this.repeatRule = repeatRule;
    }

    public boolean isEnabled() {
        return isEnabled;
    }

    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
    }

    @Nullable
    public String getAssignedUserId() {
        return assignedUserId;
    }

    public void setAssignedUserId(@Nullable String assignedUserId) {
        this.assignedUserId = assignedUserId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reminder reminder = (Reminder) o;
        return triggerTime == reminder.triggerTime &&
                isEnabled == reminder.isEnabled &&
                Objects.equals(id, reminder.id) &&
                Objects.equals(dogId, reminder.dogId) &&
                Objects.equals(title, reminder.title) &&
                category == reminder.category &&
                Objects.equals(repeatRule, reminder.repeatRule) &&
                Objects.equals(assignedUserId, reminder.assignedUserId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dogId, title, category, triggerTime, repeatRule, isEnabled, assignedUserId);
    }

    @Override
    public String toString() {
        return "Reminder{" +
                "id='" + id + '\'' +
                ", dogId='" + dogId + '\'' +
                ", title='" + title + '\'' +
                ", category=" + category +
                ", triggerTime=" + triggerTime +
                ", repeatRule='" + repeatRule + '\'' +
                ", isEnabled=" + isEnabled +
                ", assignedUserId='" + assignedUserId + '\'' +
                '}';
    }
}
