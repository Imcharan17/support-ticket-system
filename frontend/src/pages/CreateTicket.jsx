import React, { useState } from "react";
import api from "../utils/api";
import { useNavigate } from "react-router-dom";

export default function CreateTicket() {
  const navigate = useNavigate();

  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [priority, setPriority] = useState("MEDIUM");
  const [category, setCategory] = useState("General");
  const [loading, setLoading] = useState(false);

  const createTicket = async (e) => {
    e.preventDefault();
    setLoading(true);

    try {
      await api.post("/tickets", {
        title,
        description,
        priority,
        category,
      });

      alert("Ticket Created Successfully!");
      navigate("/dashboard");

    } catch (err) {
      console.error("Ticket Error:", err);
      alert("Failed to create ticket");
    }
    setLoading(false);
  };

  return (
    <div className="flex justify-center items-center h-screen bg-gray-100">
      <form
        onSubmit={createTicket}
        className="bg-white p-8 shadow-lg rounded-lg w-96"
      >
        <h2 className="text-2xl font-bold mb-6 text-center">Create Ticket</h2>

        <label className="block mb-2 font-semibold">Title</label>
        <input
          type="text"
          className="w-full mb-4 p-2 border rounded"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          required
        />

        <label className="block mb-2 font-semibold">Description</label>
        <textarea
          className="w-full mb-4 p-2 border rounded"
          rows="3"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          required
        ></textarea>

        <label className="block mb-2 font-semibold">Priority</label>
        <select
          className="w-full mb-4 p-2 border rounded"
          value={priority}
          onChange={(e) => setPriority(e.target.value)}
        >
          <option value="LOW">Low</option>
          <option value="MEDIUM">Medium</option>
          <option value="HIGH">High</option>
        </select>

        <label className="block mb-2 font-semibold">Category</label>
        <select
          className="w-full mb-4 p-2 border rounded"
          value={category}
          onChange={(e) => setCategory(e.target.value)}
        >
          <option>General</option>
          <option>Bug</option>
          <option>Feature</option>
          <option>Account</option>
        </select>

        <button
          type="submit"
          className="w-full bg-blue-600 text-white py-2 rounded mt-3"
          disabled={loading}
        >
          {loading ? "Creating..." : "Create Ticket"}
        </button>
      </form>
    </div>
  );
}
