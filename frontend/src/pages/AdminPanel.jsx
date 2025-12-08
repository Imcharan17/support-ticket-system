import React, { useEffect, useState } from "react";
import api from "../utils/api";

export default function AdminPanel() {
  const [users, setUsers] = useState([]);
  const [tickets, setTickets] = useState([]);
  const [loadingUsers, setLoadingUsers] = useState(false);
  const [loadingTickets, setLoadingTickets] = useState(false);

  useEffect(() => {
    loadUsers();
    loadTickets();
  }, []);

  async function loadUsers() {
    setLoadingUsers(true);
    try {
      const res = await api.get("/admin/users");
      setUsers(res.data || []);
    } catch (err) {
      console.error("Load users:", err);
      alert(err?.response?.data || "Failed to load users");
    } finally {
      setLoadingUsers(false);
    }
  }

  async function loadTickets() {
    setLoadingTickets(true);
    try {
      const res = await api.get("/admin/tickets");
      // admin endpoint may return pageable content
      setTickets(res.data.content || res.data || []);
    } catch (err) {
      console.error("Load tickets:", err);
      alert(err?.response?.data || "Failed to load tickets");
    } finally {
      setLoadingTickets(false);
    }
  }

  async function setRole(userId, role) {
    try {
      await api.post(`/admin/users/${userId}/role`, { role });
      alert("Role updated");
      loadUsers();
    } catch (err) {
      console.error("Set role failed:", err);
      alert(err?.response?.data || "Failed to set role");
    }
  }

  async function forceStatus(ticketId, status) {
    try {
      await api.post(`/admin/tickets/${ticketId}/force-status`, { status });
      alert("Ticket status updated");
      loadTickets();
    } catch (err) {
      console.error("Force status failed:", err);
      alert(err?.response?.data || "Failed to update status");
    }
  }

  return (
    <div>
      <div className="card mb-4">
        <h3 className="text-xl font-semibold mb-3">Users</h3>
        {loadingUsers ? <div>Loading users...</div> : (
          <div className="space-y-2">
            {users.length === 0 && <div>No users found</div>}
            {users.map((u) => (
              <div key={u.id} className="flex justify-between items-center">
                <div>
                  <div className="font-medium">{u.name || u.email}</div>
                  <div className="small">{u.email} • {Array.from(u.roles || []).join(", ")}</div>
                </div>
                <div className="flex gap-2">
                  <button className="btn" onClick={() => setRole(u.id, "ROLE_SUPPORT")}>Make Support</button>
                  <button className="btn" onClick={() => setRole(u.id, "ROLE_ADMIN")}>Make Admin</button>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>

      <div className="card">
        <h3 className="text-xl font-semibold mb-3">All Tickets</h3>
        {loadingTickets ? <div>Loading tickets...</div> : (
          <div className="space-y-2">
            {tickets.length === 0 && <div>No tickets</div>}
            {tickets.map((t) => (
              <div key={t.id} className="flex justify-between items-center">
                <div>
                  <div className="font-medium">{t.subject}</div>
                  <div className="small">{t.owner?.email || t.owner?.name} • {t.status}</div>
                </div>
                <div className="flex gap-2">
                  <button className="btn" onClick={() => forceStatus(t.id, "RESOLVED")}>Resolve</button>
                  <button className="btn" onClick={() => forceStatus(t.id, "CLOSED")}>Close</button>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
}
