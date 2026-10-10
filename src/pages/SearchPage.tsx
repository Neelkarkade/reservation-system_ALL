import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { searchRoutes, Route } from "../services/TS.api";

const SearchPage: React.FC = () => {
  const [source, setSource] = useState("");
  const [destination, setDestination] = useState("");
  const [date, setDate] = useState("");
  const [results, setResults] = useState<Route[]>([]);

  const navigate = useNavigate();

  const handleSearch = async () => {
    try {
      const res = await searchRoutes({
        source,
        destination,
        date
      });

      setResults(res.data);
    } catch {
      alert("Search failed");
    }
  };

  return (
    <div style={{ padding: "30px" }}>
      <h1>Search Routes</h1>

      <div
        style={{
          display: "flex",
          flexWrap: "wrap",
          gap: "10px",
          marginBottom: "20px"
        }}
      >
        <input
          placeholder="Source"
          value={source}
          onChange={(e) => setSource(e.target.value)}
        />

        <input
          placeholder="Destination"
          value={destination}
          onChange={(e) => setDestination(e.target.value)}
        />

        <input
          type="date"
          value={date}
          onChange={(e) => setDate(e.target.value)}
        />

        <button onClick={handleSearch}>
          Search
        </button>
      </div>

      {results.map((r) => (
        <div
          key={r.id}
          style={{
            border: "1px solid #ddd",
            borderRadius: "12px",
            padding: "20px",
            marginBottom: "15px",
            boxShadow: "0px 2px 5px rgba(0,0,0,0.1)"
          }}
        >
          <h2>{r.name}</h2>

          <p>
            {r.source} → {r.destination}
          </p>

          <p>Departure Time: {r.time}</p>

          <p>
            Available Seats:
            <strong> {r.availableSeats}</strong>
          </p>

          <button
            style={{
              background: "#4CAF50",
              color: "white",
              border: "none",
              padding: "10px 20px",
              borderRadius: "6px"
            }}
            onClick={() =>
              navigate("/booking", {
                state: { route: r }
              })
            }
          >
            BOOK NOW
          </button>
        </div>
      ))}
    </div>
  );
};

export default SearchPage;