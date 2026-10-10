import React from "react";

const DashboardCards = () => {
  const cardStyle = {
    background: "#ffffff",
    padding: "20px",
    borderRadius: "10px",
    boxShadow: "0px 3px 10px rgba(0,0,0,.2)",
    width: "200px",
    textAlign: "center" as const
  };

  return (
    <div
      style={{
        display: "flex",
        gap: "20px",
        flexWrap: "wrap",
        marginTop: "30px"
      }}
    >
      <div style={cardStyle}>
        <h3>Total Bookings</h3>
        <h1>15</h1>
      </div>

      <div style={cardStyle}>
        <h3>Upcoming Trips</h3>
        <h1>5</h1>
      </div>

      <div style={cardStyle}>
        <h3>Cancelled</h3>
        <h1>2</h1>
      </div>

      <div style={cardStyle}>
        <h3>Payments</h3>
        <h1>₹ 12,500</h1>
      </div>
    </div>
  );
};

export default DashboardCards;
