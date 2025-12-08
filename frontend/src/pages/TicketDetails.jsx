import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import api from "../utils/api";

export default function TicketDetails() {
  const { id } = useParams();
  const [ticket, setTicket] = useState(null);
  const [loading, setLoading] = useState(true);

  const loadTicket = async () => {
    try {
      const res = await api.get(`/tickets/${id}`);
      setTicket(res.data);
    } catch (err) {
      console.error("Error loading ticket:", err);
      alert("Failed to load ticket");
    }
    setLoading(false);
  };

  useEffect(() => {
    loadTicket();
  }, []);

  if (loading) return <p className="text-center mt-10">Loading Ticket...</p>;

  if (!ticket) return <p className="text-center mt-10">Ticket Not Found</p>;

  return (
    <div className="p-6 max-w-3xl mx-auto bg-white rounded-lg shadow-md mt-10">
      <h1 className="text-3xl font-bold mb-4">{ticket.title}</h1>

      <div className="text-gray-600 text-sm mb-4">
        <p><strong>Category:</strong> {ticket.category}</p>
        <p><strong>Priority:</strong> {ticket.priority}</p>
        <p><strong>Status:</strong> {ticket.status}</p>
        <p><strong>Assigned To:</strong> {ticket.assignedTo ?? "Not Assigned"}</p>
        <p><strong>Created:</strong> {new Date(ticket.createdAt).toLocaleString()}</p>
      </div>

      <div className="bg-gray-100 p-4 rounded-md">
        <h2 className="text-lg font-semibold mb-2">Description</h2>
        <p>{ticket.description}</p>
      </div>

      <div className="mt-6 bg-blue-50 p-4 rounded-md">
        <h2 className="text-lg font-semibold">Latest Update</h2>
        <p className="mt-2"><strong>Updated By:</strong> {ticket.lastUpdatedBy}</p>
        <p><strong>At:</strong> {new Date(ticket.lastUpdatedAt).toLocaleString()}</p>
        <p><strong>Message:</strong> {ticket.updateMessage}</p>
      </div>
    </div>
  );
}
