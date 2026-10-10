import React, { useEffect, useState } from "react";
import { getUserBookings, Booking } from "../services/TS.api";

const UserDashboard: React.FC = () => {
  const [bookings, setBookings] = useState<Booking[]>([]);

  useEffect(() => {
    const fetchBookings = async () => {
      try {
        const res = await getUserBookings(4);
        setBookings(res.data);
      } catch {
        alert("Failed to load bookings.");
      }
    };

    fetchBookings();
  }, []);

  const upcomingTrips = bookings.length;

  const cancelledTrips = bookings.filter(
    (b: any) => b.status === "CANCELLED"
  ).length;

  return (
    <div style={{ padding: "30px" }}>
      <h1>User Dashboard</h1>

      <div
        style={{
          display: "grid",
          gridTemplateColumns: "repeat(auto-fit,minmax(220px,1fr))",
          gap: "20px",
          marginBottom: "30px"
        }}
      >
        <div
          style={{
            background: "#4CAF50",
            color: "white",
            padding: "20px",
            borderRadius: "12px"
          }}
        >
          <h3>Total Bookings</h3>
          <h1>{bookings.length}</h1>
        </div>

        <div
          style={{
            background: "#2196F3",
            color: "white",
            padding: "20px",
            borderRadius: "12px"
          }}
        >
          <h3>Upcoming Trips</h3>
          <h1>{upcomingTrips}</h1>
        </div>

        <div
          style={{
            background: "#FF5722",
            color: "white",
            padding: "20px",
            borderRadius: "12px"
          }}
        >
          <h3>Cancelled Trips</h3>
          <h1>{cancelledTrips}</h1>
        </div>
      </div>

      <h2>My Bookings</h2>

      {bookings.length === 0 ? (
        <p>No bookings found.</p>
      ) : (
        bookings.map((b) => (
          <div
            key={b.id}
            style={{
              border: "1px solid #ddd",
              borderRadius: "10px",
              padding: "15px",
              marginBottom: "10px",
              background: "#fff",
              boxShadow: "0px 2px 5px rgba(0,0,0,0.1)"
            }}
          >
            <h3>{b.routeName}</h3>

            <p>
              {b.source} → {b.destination}
            </p>

            <p>Date: {b.date}</p>

            <p>Seat No: {b.seatNumber}</p>
          </div>
        ))
      )}
    </div>
  );
};

export default UserDashboard;
``