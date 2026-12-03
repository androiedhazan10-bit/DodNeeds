package com.example.dogneeds.model.family;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.dogneeds.model.user.User;

import java.util.Objects;

/**
 * Domain model linking a {@link User} to a {@link Family} with a designated {@link FamilyRole}.
 * Compatible with Room local caching and Firebase Firestore sync.
 */
@Entity(
        tableName = "family_members",
        foreignKeys = {
                @ForeignKey(
                        entity = User.class,
                        parentColumns = "id",
                        childColumns = "user_id",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Family.class,
                        parentColumns = "id",
                        childColumns = "family_id",
                        onDelete = ForeignKey.CASCADE
                )
        },
        indices = {
                @Index("user_id"),
                @Index("family_id")
        }
)
public class FamilyMember {

    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @NonNull
    @ColumnInfo(name = "user_id")
    private String userId;

    @NonNull
    @ColumnInfo(name = "family_id")
    private String familyId;

    @NonNull
    @ColumnInfo(name = "role")
    private FamilyRole role;


    @ColumnInfo(name = "joined_at")
    private long joinedAt;

    /**
     * Default no-argument constructor for Firebase Firestore deserialization.
     */
    public FamilyMember() {
        this.id = "";
        this.userId = "";
        this.familyId = "";
        this.role = FamilyRole.MEMBER;
        this.joinedAt = System.currentTimeMillis();
    }

    /**
     * Parameterized constructor.
     *
     * @param id       Unique identifier for the family member record.
     * @param userId   ID of the user.
     * @param familyId ID of the family.
     * @param role     Role in the family (ADMIN or MEMBER).
     * @param joinedAt Timestamp in milliseconds when the user joined the family.
     */
    public FamilyMember(@NonNull String id, @NonNull String userId, @NonNull String familyId,
                        @NonNull FamilyRole role, long joinedAt) {
        this.id = id;
        this.userId = userId;
        this.familyId = familyId;
        this.role = role;
        this.joinedAt = joinedAt;
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getUserId() {
        return userId;
    }

    public void setUserId(@NonNull String userId) {
        this.userId = userId;
    }

    @NonNull
    public String getFamilyId() {
        return familyId;
    }

    public void setFamilyId(@NonNull String familyId) {
        this.familyId = familyId;
    }

    @NonNull
    public FamilyRole getRole() {
        return role;
    }

    public void setRole(@NonNull FamilyRole role) {
        this.role = role;
    }

    public long getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(long joinedAt) {
        this.joinedAt = joinedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FamilyMember member = (FamilyMember) o;
        return joinedAt == member.joinedAt &&
                Objects.equals(id, member.id) &&
                Objects.equals(userId, member.userId) &&
                Objects.equals(familyId, member.familyId) &&
                role == member.role;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, familyId, role, joinedAt);
    }

    @Override
    public String toString() {
        return "FamilyMember{" +
                "id='" + id + '\'' +
                ", userId='" + userId + '\'' +
                ", familyId='" + familyId + '\'' +
                ", role=" + role +
                ", joinedAt=" + joinedAt +
                '}';
    }
}
