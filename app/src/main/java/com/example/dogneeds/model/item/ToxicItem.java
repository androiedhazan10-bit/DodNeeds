package com.example.dogneeds.model.item;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Objects;

/**
 * Domain model representing a forbidden or toxic food/item for dogs.
 * Displayed on the "Forbidden Foods/Items" information screen.
 * Compatible with Room and Firestore.
 */
@Entity(tableName = "toxic_items")
public class ToxicItem {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @NonNull
    @ColumnInfo(name = "name")
    private String name;

    @NonNull
    @ColumnInfo(name = "danger_level")
    private String dangerLevel; // e.g., "HIGH", "CRITICAL", "MODERATE"

    @NonNull
    @ColumnInfo(name = "description")
    private String description;

    @Nullable
    @ColumnInfo(name = "emergency_action")
    private String emergencyAction;

    /**
     * Default no-argument constructor for Firebase Firestore deserialization.
     */
    public ToxicItem() {
        this.id = "";
        this.name = "";
        this.dangerLevel = "HIGH";
        this.description = "";
        this.emergencyAction = null;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id              Unique toxic item ID.
     * @param name            Item name (e.g., "Chocolate", "Grapes", "Xylitol").
     * @param dangerLevel     Toxicity danger rating ("CRITICAL", "HIGH", "MODERATE").
     * @param description     Why it is dangerous to dogs.
     * @param emergencyAction Steps to take if ingested.
     */
    public ToxicItem(@NonNull String id, @NonNull String name, @NonNull String dangerLevel,
                     @NonNull String description, @Nullable String emergencyAction) {
        this.id = id;
        this.name = name;
        this.dangerLevel = dangerLevel;
        this.description = description;
        this.emergencyAction = emergencyAction;
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getName() {
        return name;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }

    @NonNull
    public String getDangerLevel() {
        return dangerLevel;
    }

    public void setDangerLevel(@NonNull String dangerLevel) {
        this.dangerLevel = dangerLevel;
    }

    @NonNull
    public String getDescription() {
        return description;
    }

    public void setDescription(@NonNull String description) {
        this.description = description;
    }

    @Nullable
    public String getEmergencyAction() {
        return emergencyAction;
    }

    public void setEmergencyAction(@Nullable String emergencyAction) {
        this.emergencyAction = emergencyAction;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ToxicItem toxicItem = (ToxicItem) o;
        return Objects.equals(id, toxicItem.id) &&
                Objects.equals(name, toxicItem.name) &&
                Objects.equals(dangerLevel, toxicItem.dangerLevel) &&
                Objects.equals(description, toxicItem.description) &&
                Objects.equals(emergencyAction, toxicItem.emergencyAction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, dangerLevel, description, emergencyAction);
    }

    @Override
    public String toString() {
        return "ToxicItem{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", dangerLevel='" + dangerLevel + '\'' +
                ", description='" + description + '\'' +
                ", emergencyAction='" + emergencyAction + '\'' +
                '}';
    }
}
