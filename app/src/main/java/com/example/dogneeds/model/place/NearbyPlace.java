package com.example.dogneeds.model.place;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Objects;

/**
 * Domain model representing a nearby veterinary clinic or pet supply store.
 * Compatible with Room local caching and Firebase Firestore sync.
 */
@Entity(tableName = "nearby_places")
public class NearbyPlace {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @NonNull
    @ColumnInfo(name = "name")
    private String name;

    @Nullable
    @ColumnInfo(name = "address")
    private String address;

    @Nullable
    @ColumnInfo(name = "phone")
    private String phone;

    @ColumnInfo(name = "latitude")
    private double latitude;

    @ColumnInfo(name = "longitude")
    private double longitude;

    @NonNull
    @ColumnInfo(name = "type")
    private PlaceType type;

    /**
     * Default no-argument constructor for Firebase Firestore deserialization.
     */
    public NearbyPlace() {
        this.id = "";
        this.name = "";
        this.address = null;
        this.phone = null;
        this.latitude = 0.0;
        this.longitude = 0.0;
        this.type = PlaceType.VET;
    }

    /**
     * Full parameterized constructor.
     *
     * @param id        Unique place ID.
     * @param name      Business/clinic name.
     * @param address   Street address.
     * @param phone     Contact telephone number.
     * @param latitude  GPS latitude.
     * @param longitude GPS longitude.
     * @param type      {@link PlaceType} category (VET or PET_STORE).
     */
    public NearbyPlace(@NonNull String id, @NonNull String name, @Nullable String address,
                       @Nullable String phone, double latitude, double longitude,
                       @NonNull PlaceType type) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.latitude = latitude;
        this.longitude = longitude;
        this.type = type;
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

    @Nullable
    public String getAddress() {
        return address;
    }

    public void setAddress(@Nullable String address) {
        this.address = address;
    }

    @Nullable
    public String getPhone() {
        return phone;
    }

    public void setPhone(@Nullable String phone) {
        this.phone = phone;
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

    @NonNull
    public PlaceType getType() {
        return type;
    }

    public void setType(@NonNull PlaceType type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NearbyPlace place = (NearbyPlace) o;
        return Double.compare(place.latitude, latitude) == 0 &&
                Double.compare(place.longitude, longitude) == 0 &&
                Objects.equals(id, place.id) &&
                Objects.equals(name, place.name) &&
                Objects.equals(address, place.address) &&
                Objects.equals(phone, place.phone) &&
                type == place.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, address, phone, latitude, longitude, type);
    }

    @Override
    public String toString() {
        return "NearbyPlace{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phone='" + phone + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", type=" + type +
                '}';
    }
}
