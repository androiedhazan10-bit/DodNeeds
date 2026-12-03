package com.example.dogneeds.model.recommendation;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.dogneeds.model.dog.Dog;

import java.util.Objects;

/**
 * Domain model representing a practical care recommendation generated for a Dog.
 * Compatible with Room local storage and Firebase Firestore sync.
 */
@Entity(
        tableName = "recommendations",
        foreignKeys = @ForeignKey(
                entity = Dog.class,
                parentColumns = "id",
                childColumns = "dog_id",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("dog_id")
)
public class Recommendation {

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
    @ColumnInfo(name = "description")
    private String description;

    @NonNull
    @ColumnInfo(name = "reason")
    private String reason;

    @NonNull
    @ColumnInfo(name = "category")
    private String category; // e.g., "EXERCISE", "FEEDING", "GROOMING", "SENIOR_CARE", "PUPPY_CARE"

    @ColumnInfo(name = "is_dismissed")
    private boolean isDismissed;

    @ColumnInfo(name = "created_at")
    private long createdAt;

    /**
     * Default no-argument constructor required for Firebase Firestore deserialization.
     */
    public Recommendation() {
        this.id = "";
        this.dogId = "";
        this.title = "";
        this.description = "";
        this.reason = "";
        this.category = "GENERAL";
        this.isDismissed = false;
        this.createdAt = System.currentTimeMillis();
    }

    /**
     * Full parameterized constructor.
     *
     * @param id          Unique recommendation ID.
     * @param dogId       Associated dog ID.
     * @param title       Headline of the recommendation.
     * @param description Detailed suggestion.
     * @param reason      Explanation of why this recommendation was generated.
     * @param category    Category tag ("EXERCISE", "FEEDING", "CARE", etc.).
     * @param isDismissed True if user dismissed this recommendation.
     * @param createdAt   Timestamp in ms when generated.
     */
    public Recommendation(@NonNull String id, @NonNull String dogId, @NonNull String title,
                          @NonNull String description, @NonNull String reason,
                          @NonNull String category, boolean isDismissed, long createdAt) {
        this.id = id;
        this.dogId = dogId;
        this.title = title;
        this.description = description;
        this.reason = reason;
        this.category = category;
        this.isDismissed = isDismissed;
        this.createdAt = createdAt;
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
    public String getDescription() {
        return description;
    }

    public void setDescription(@NonNull String description) {
        this.description = description;
    }

    @NonNull
    public String getReason() {
        return reason;
    }

    public void setReason(@NonNull String reason) {
        this.reason = reason;
    }

    @NonNull
    public String getCategory() {
        return category;
    }

    public void setCategory(@NonNull String category) {
        this.category = category;
    }

    public boolean isDismissed() {
        return isDismissed;
    }

    public void setDismissed(boolean dismissed) {
        isDismissed = dismissed;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Recommendation that = (Recommendation) o;
        return isDismissed == that.isDismissed &&
                createdAt == that.createdAt &&
                Objects.equals(id, that.id) &&
                Objects.equals(dogId, that.dogId) &&
                Objects.equals(title, that.title) &&
                Objects.equals(description, that.description) &&
                Objects.equals(reason, that.reason) &&
                Objects.equals(category, that.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dogId, title, description, reason, category, isDismissed, createdAt);
    }

    @Override
    public String toString() {
        return "Recommendation{" +
                "id='" + id + '\'' +
                ", dogId='" + dogId + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", reason='" + reason + '\'' +
                ", category='" + category + '\'' +
                ", isDismissed=" + isDismissed +
                ", createdAt=" + createdAt +
                '}';
    }
}
