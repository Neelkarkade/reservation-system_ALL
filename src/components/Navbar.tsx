import React from "react";
import { Link } from "react-router-dom";

const Navbar = () => {
  return (
    <nav
      style={{
        background: "linear-gradient(to right,#2193b0,#6dd5ed)",
        padding: "15px",
        display: "flex",
        gap: "20px",
        flexWrap: "wrap"
      }}
    >
      <Link to="/">Home</Link>
      <Link to="/search">Routes</Link>
      <Link to="/booking">Bookings</Link>
      <Link to="/dashboard">Dashboard</Link>
      <Link to="/profile">Profile</Link>
      <Link to="/history">History</Link>
      <Link to="/support">Support</Link>
      <Link to="/settings">Settings</Link>
      <Link to="/logout">Logout</Link>
    </nav>
  );
};

export default Navbar;
