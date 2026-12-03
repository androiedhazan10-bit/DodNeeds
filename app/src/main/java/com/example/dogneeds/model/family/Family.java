package com.example.dogneeds.model.family;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import com.google.firebase.firestore.Exclude;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Domain model representing a family group in DogNeeds.
 * Shared family data holds high-level info and a list of {@link FamilyMember} objects.
 * Compatible with Room (members field is ignored for Room column mapping) and Firestore.
 */
@Entity(tableName = "families")
public class Family {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @NonNull
    @ColumnInfo(name = "name")
    private String name;

    @ColumnInfo(name = "created_at")
    private long createdAt;

    @NonNull
    @ColumnInfo(name = "created_by_user_id")
    private String createdByUserId;

    /**
     * List of members in this family. Marked with @Ignore for Room as family members
     * are persisted in a separate table/relation (family_members).
     */
    @Ignore
    private List<FamilyMember> members;

    /**
     * Default no-argument constructor for Firebase Firestore deserialization.
     */
    public Family() {
        this.id = "";
        this.name = "";
        this.createdAt = System.currentTimeMillis();
        this.createdByUserId = "";
        this.members = new ArrayList<>();
    }

    /**
     * Parameterized constructor without member list.
     *
     * @param id              Unique identifier for the family.
     * @param name            Family display name (e.g., "The Smith Family").
     * @param createdAt       Timestamp in ms when the family was created.
     * @param createdByUserId User ID of the family creator/admin.
     */
    public Family(@NonNull String id, @NonNull String name, long createdAt, @NonNull String createdByUserId) {
        this(id, name, createdAt, createdByUserId, new ArrayList<>());
    }

    /**
     * Full parameterized constructor.
     *
     * @param id              Unique identifier for the family.
     * @param name            Family display name.
     * @param createdAt       Timestamp in ms when created.
     * @param createdByUserId User ID of creator.
     * @param members         Initial list of family members.
     */
    @Ignore
    public Family(@NonNull String id, @NonNull String name, long createdAt,
                  @NonNull String createdByUserId, @Nullable List<FamilyMember> members) {
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
        this.createdByUserId = createdByUserId;
        this.members = members != null ? members : new ArrayList<>();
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

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    @NonNull
    public String getCreatedByUserId() {
        return createdByUserId;
    }

    public void setCreatedByUserId(@NonNull String createdByUserId) {
        this.createdByUserId = createdByUserId;
    }

    /**
     * Excluded from direct Room table columns via @Ignore.
     * Can be excluded or serialized in Firestore depending on database design.
     */
    @NonNull
    public List<FamilyMember> getMembers() {
        if (members == null) {
            members = new ArrayList<>();
        }
        return members;
    }

    public void setMembers(@Nullable List<FamilyMember> members) {
        this.members = members != null ? members : new ArrayList<>();
    }

    /**
     * Helper method to add a member to the family list in memory.
     *
     * @param member The member to add.
     */
    public void addMember(@NonNull FamilyMember member) {
        if (this.members == null) {
            this.members = new ArrayList<>();
        }
        this.members.add(member);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Family family = (Family) o;
        return createdAt == family.createdAt &&
                Objects.equals(id, family.id) &&
                Objects.equals(name, family.name) &&
                Objects.equals(createdByUserId, family.createdByUserId) &&
                Objects.equals(members, family.members);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, createdAt, createdByUserId, members);
    }

    @Override
    public String toString() {
        return "Family{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", createdAt=" + createdAt +
                ", createdByUserId='" + createdByUserId + '\'' +
                ", membersCount=" + (members != null ? members.size() : 0) +
                '}';
    }
}
