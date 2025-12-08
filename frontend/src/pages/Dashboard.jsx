import React, { useEffect, useState } from "react";
import api from "../utils/api";
import { Link, useNavigate } from "react-router-dom";

export default function Dashboard() {
  const [tickets, setTickets] = useState([]);
  const [loading, setLoading] = useState(true);
  const nav = useNavigate();

  useEffect(() => {
    load();
  }, []);

  async function load() {
    setLoading(true);
    try {
      const res = await api.get("/tickets/my");
      setTickets(res.data || []);
    } catch (err) {
      console.error("Load tickets error:", err);

      if (err?.response?.status === 403 || err?.response?.status === 401) {
        alert("Session expired. Please login again.");
        nav("/login");
      } else {
        alert("Failed to load tickets. Backend error.");
      }
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="p-6">
      <div className="flex justify-between mb-4">
        <h2 className="text-2xl font-bold">My Tickets</h2>
        <Link to="/create-ticket">
          <button className="bg-blue-600 text-white px-4 py-2 rounded">
            Raise Ticket
          </button>
        </Link>
      </div>

      {loading ? (
        <div className="card p-4">Loading...</div>
      ) : tickets.length === 0 ? (
        <div className="card p-4">No tickets found</div>
      ) : (
        <div className="space-y-4">
          {tickets.map((t) => (
            <div
              key={t.id}
              className="border bg-white p-4 rounded shadow flex justify-between"
            >
              <div>
                <div className="text-lg font-bold">{t.title}</div>

                <div className="text-sm text-gray-600 mt-1">
                  {t.priority} • {t.status}
                </div>

                <div className="text-sm mt-1">
                  Assigned to:{" "}
                  <span className="font-semibold">
                    {t.assignedTo || "Not Assigned"}
                  </span>
                </div>

                {t.updateMessage && (
                  <div className="text-sm text-blue-700 mt-1">
                    Last Update: {t.updateMessage}
                  </div>
                )}

                <div className="text-xs text-gray-500 mt-1">
                  Created at:{" "}
                  {t.createdAt
                    ? new Date(t.createdAt).toLocaleString()
                    : "N/A"}
                </div>
              </div>

              <Link to={`/ticket/${t.id}`}>
                <button className="bg-gray-800 text-white px-4 py-2 rounded">
                  Open
                </button>
              </Link>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
