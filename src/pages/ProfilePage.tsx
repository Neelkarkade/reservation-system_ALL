import React, { useEffect, useState } from "react";
import {
  getUserProfile,
  updateUserProfile,
} from "../services/TS.api";

export interface UserProfile {
  id: number;
  name: string;
  email: string;
  phone?: string;
  role?: string;
}

const ProfilePage: React.FC = () => {
  const [profile, setProfile] = useState<UserProfile | null>(null);

  useEffect(() => {
    const fetchProfile = async () => {
      try {
        const res = await getUserProfile(4);
        setProfile(res.data);
      } catch (error) {
        alert("Failed to load profile");
      }
    };

    fetchProfile();
  }, []);

  const handleUpdate = async () => {
    try {
      if (profile) {
        await updateUserProfile(profile);
        alert("Profile Updated Successfully");
      }
    } catch (error) {
      alert("Profile Update Failed");
    }
  };

  return (
    <div
      style={{
        padding: "30px",
        maxWidth: "700px",
        margin: "auto",
      }}
    >
      <h1>My Profile</h1>

      {profile && (
        <div
          style={{
            background: "#fff",
            padding: "20px",
            borderRadius: "12px",
            boxShadow: "0px 2px 8px rgba(0,0,0,0.1)",
          }}
        >
          <label>Name</label>

          <input
            value={profile.name}
            onChange={(e) =>
              setProfile({
                ...profile,
                name: e.target.value,
              })
            }
            style={{
              width: "100%",
              padding: "10px",
              marginTop: "5px",
              marginBottom: "15px",
            }}
          />

          <label>Email</label>

          <input
            value={profile.email}
            onChange={(e) =>
              setProfile({
                ...profile,
                email: e.target.value,
              })
            }
            style={{
              width: "100%",
              padding: "10px",
              marginTop: "5px",
              marginBottom: "15px",
            }}
          />

          <label>Phone</label>

          <input
            value={profile.phone || "9876543210"}
            readOnly
            style={{
              width: "100%",
              padding: "10px",
              marginTop: "5px",
              marginBottom: "15px",
            }}
          />

          <label>Role</label>

          <input
            value={profile.role || "USER"}
            readOnly
            style={{
              width: "100%",
              padding: "10px",
              marginTop: "5px",
              marginBottom: "20px",
            }}
          />

          <button
            onClick={handleUpdate}
            style={{
              backgroundColor: "#2196F3",
              color: "white",
              border: "none",
              padding: "12px 20px",
              borderRadius: "5px",
              cursor: "pointer",
            }}
          >
            Update Profile
          </button>
        </div>
      )}
    </div>
  );
};

export default ProfilePage;