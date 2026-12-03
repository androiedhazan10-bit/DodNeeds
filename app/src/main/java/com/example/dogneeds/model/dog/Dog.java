package com.example.dogneeds.model.dog;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.dogneeds.model.family.Family;
import com.google.firebase.firestore.Exclude;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Domain model representing a Dog in the DogNeeds application.
 * Belongs to a {@link Family} and stores physical/profile characteristics,
 * profile images, allergies, sensitivities, and last known GPS coordinates.
 * Includes domain helper methods for care calculation without scheduling logic.
 */
@Entity(
        tableName = "dogs",
        foreignKeys = @ForeignKey(
                entity = Family.class,
                parentColumns = "id",
                childColumns = "family_id",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("family_id")
)
public class Dog {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @NonNull
    @ColumnInfo(name = "family_id")
    private String familyId;

    @NonNull
    @ColumnInfo(name = "name")
    private String name;

    @NonNull
    @ColumnInfo(name = "breed")
    private String breed;

    @ColumnInfo(name = "birth_date")
    private long birthDate; // Timestamp in milliseconds

    @ColumnInfo(name = "age_months")
    private int ageMonths;

    @ColumnInfo(name = "weight_kg")
    private double weightKg;

    @NonNull
    @ColumnInfo(name = "activity_level")
    private String activityLevel; // e.g., "LOW", "MODERATE", "HIGH"

    @Nullable
    @ColumnInfo(name = "image_url")
    private String imageUrl;

    @Ignore
    private List<String> allergies;

    @Ignore
    private List<String> sensitivities;

    @ColumnInfo(name = "last_latitude")
    private double lastLatitude;

    @ColumnInfo(name = "last_longitude")
    private double lastLongitude;

    /**
     * Default no-arg constructor required for Firebase Firestore deserialization.
     */
    public Dog() {
        this.id = "";
        this.familyId = "";
        this.name = "";
        this.breed = "";
        this.birthDate = 0L;
        this.ageMonths = 0;
        this.weightKg = 0.0;
        this.activityLevel = "MODERATE";
        this.imageUrl = null;
        this.allergies = new ArrayList<>();
        this.sensitivities = new ArrayList<>();
        this.lastLatitude = 0.0;
        this.lastLongitude = 0.0;
    }

    /**
     * Legacy/Basic parameterized constructor.
     */
    public Dog(@NonNull String id, @NonNull String familyId, @NonNull String name, @NonNull String breed,
               long birthDate, int ageMonths, double weightKg, @NonNull String activityLevel) {
        this(id, familyId, name, breed, birthDate, ageMonths, weightKg, activityLevel, null,
                new ArrayList<>(), new ArrayList<>(), 0.0, 0.0);
    }

    /**
     * Full parameterized constructor.
     */
    @Ignore
    public Dog(@NonNull String id, @NonNull String familyId, @NonNull String name, @NonNull String breed,
               long birthDate, int ageMonths, double weightKg, @NonNull String activityLevel,
               @Nullable String imageUrl, @Nullable List<String> allergies,
               @Nullable List<String> sensitivities, double lastLatitude, double lastLongitude) {
        this.id = id;
        this.familyId = familyId;
        this.name = name;
        this.breed = breed;
        this.birthDate = birthDate;
        this.ageMonths = ageMonths;
        this.weightKg = weightKg;
        this.activityLevel = activityLevel;
        this.imageUrl = imageUrl;
        this.allergies = allergies != null ? allergies : new ArrayList<>();
        this.sensitivities = sensitivities != null ? sensitivities : new ArrayList<>();
        this.lastLatitude = lastLatitude;
        this.lastLongitude = lastLongitude;
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getFamilyId() {
        return familyId;
    }

    public void setFamilyId(@NonNull String familyId) {
        this.familyId = familyId;
    }

    @NonNull
    public String getName() {
        return name;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }

    @NonNull
    public String getBreed() {
        return breed;
    }

    public void setBreed(@NonNull String breed) {
        this.breed = breed;
    }

    public long getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(long birthDate) {
        this.birthDate = birthDate;
    }

    public int getAgeMonths() {
        return ageMonths;
    }

    public void setAgeMonths(int ageMonths) {
        this.ageMonths = ageMonths;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    @NonNull
    public String getActivityLevel() {
        return activityLevel;
    }

    public void setActivityLevel(@NonNull String activityLevel) {
        this.activityLevel = activityLevel;
    }

    @Nullable
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(@Nullable String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @NonNull
    public List<String> getAllergies() {
        if (allergies == null) {
            allergies = new ArrayList<>();
        }
        return allergies;
    }

    public void setAllergies(@Nullable List<String> allergies) {
        this.allergies = allergies != null ? allergies : new ArrayList<>();
    }

    @NonNull
    public List<String> getSensitivities() {
        if (sensitivities == null) {
            sensitivities = new ArrayList<>();
        }
        return sensitivities;
    }

    public void setSensitivities(@Nullable List<String> sensitivities) {
        this.sensitivities = sensitivities != null ? sensitivities : new ArrayList<>();
    }

    public double getLastLatitude() {
        return lastLatitude;
    }

    public void setLastLatitude(double lastLatitude) {
        this.lastLatitude = lastLatitude;
    }

    public double getLastLongitude() {
        return lastLongitude;
    }

    public void setLastLongitude(double lastLongitude) {
        this.lastLongitude = lastLongitude;
    }

    // --- Domain Helper Methods (Not Persisted directly, Excluded from Firestore & Room) ---

    @Ignore
    @Exclude
    public boolean isPuppy() {
        return ageMonths > 0 && ageMonths < 12;
    }

    @Ignore
    @Exclude
    public boolean isSenior() {
        return ageMonths >= 84;
    }

    @Ignore
    @Exclude
    public double getRecommendedDailyCalories() {
        if (weightKg <= 0) return 0.0;
        double rer = 70.0 * Math.pow(weightKg, 0.75);
        double factor;
        switch (activityLevel.toUpperCase()) {
            case "LOW":
                factor = 1.2;
                break;
            case "HIGH":
                factor = 2.0;
                break;
            case "MODERATE":
            default:
                factor = 1.6;
                break;
        }
        if (isPuppy()) {
            factor *= 1.5;
        }
        return Math.round(rer * factor);
    }

    @Ignore
    @Exclude
    public int getRecommendedDailyWalkMinutes() {
        if (isPuppy()) {
            return Math.min(60, Math.max(15, ageMonths * 5));
        }
        switch (activityLevel.toUpperCase()) {
            case "LOW":
                return 30;
            case "HIGH":
                return 90;
            case "MODERATE":
            default:
                return 60;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dog dog = (Dog) o;
        return birthDate == dog.birthDate &&
                ageMonths == dog.ageMonths &&
                Double.compare(dog.weightKg, weightKg) == 0 &&
                Double.compare(dog.lastLatitude, lastLatitude) == 0 &&
                Double.compare(dog.lastLongitude, lastLongitude) == 0 &&
                Objects.equals(id, dog.id) &&
                Objects.equals(familyId, dog.familyId) &&
                Objects.equals(name, dog.name) &&
                Objects.equals(breed, dog.breed) &&
                Objects.equals(activityLevel, dog.activityLevel) &&
                Objects.equals(imageUrl, dog.imageUrl) &&
                Objects.equals(allergies, dog.allergies) &&
                Objects.equals(sensitivities, dog.sensitivities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, familyId, name, breed, birthDate, ageMonths, weightKg,
                activityLevel, imageUrl, allergies, sensitivities, lastLatitude, lastLongitude);
    }

    @Override
    public String toString() {
        return "Dog{" +
                "id='" + id + '\'' +
                ", familyId='" + familyId + '\'' +
                ", name='" + name + '\'' +
                ", breed='" + breed + '\'' +
                ", birthDate=" + birthDate +
                ", ageMonths=" + ageMonths +
                ", weightKg=" + weightKg +
                ", activityLevel='" + activityLevel + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", allergies=" + allergies +
                ", sensitivities=" + sensitivities +
                ", lastLatitude=" + lastLatitude +
                ", lastLongitude=" + lastLongitude +
                '}';
    }
}
