package com.example.dogneeds.model.user;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Objects;

/**
 * Domain model representing a user in the DogNeeds application.
 * Compatible with Room local storage and Firebase Firestore cloud sync.
 */
@Entity(tableName = "users")
public class User {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @NonNull
    @ColumnInfo(name = "name")
    private String name;

    @NonNull
    @ColumnInfo(name = "email")
    private String email;

    @Nullable
    @ColumnInfo(name = "avatar_url")
    private String avatarUrl;

    /**
     * Default no-argument constructor required for Firebase Firestore deserialization.
     */
    public User() {
        this.id = "";
        this.name = "";
        this.email = "";
        this.avatarUrl = null;
    }

    /**
     * Parameterized constructor without avatarUrl.
     *
     * @param id    Unique identifier for the user.
     * @param name  Full name of the user.
     * @param email Email address of the user.
     */
    public User(@NonNull String id, @NonNull String name, @NonNull String email) {
        this(id, name, email, null);
    }

    /**
     * Full parameterized constructor.
     *
     * @param id        Unique identifier for the user.
     * @param name      Full name of the user.
     * @param email     Email address of the user.
     * @param avatarUrl Nullable URL string pointing to user avatar image.
     */
    public User(@NonNull String id, @NonNull String name, @NonNull String email, @Nullable String avatarUrl) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.avatarUrl = avatarUrl;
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
    public String getEmail() {
        return email;
    }

    public void setEmail(@NonNull String email) {
        this.email = email;
    }

    @Nullable
    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(@Nullable String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id) &&
                Objects.equals(name, user.name) &&
                Objects.equals(email, user.email) &&
                Objects.equals(avatarUrl, user.avatarUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, avatarUrl);
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", avatarUrl='" + avatarUrl + '\'' +
                '}';
    }
}
