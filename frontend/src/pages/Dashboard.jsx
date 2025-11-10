import React, {useEffect,useState} from 'react';
import api from '../utils/api';
export default function Dashboard(){
  const [tickets,setTickets]=useState([]); const [loading,setLoading]=useState(true);
  useEffect(()=>{ api.get('/api/tickets/my').then(r=>setTickets(r.data)).catch(e=>console.error(e)).finally(()=>setLoading(false)); },[]);
  return (<div className="p-4 max-w-5xl mx-auto">
    <div className="flex justify-between items-center mb-4">
      <h1 className="text-xl font-bold">My Tickets</h1>
      <a href="/tickets/create" className="px-4 py-2 bg-green-600 text-white rounded">New Ticket</a>
    </div>
    {loading? <div>Loading...</div> : tickets.length===0? <div>No tickets</div> : tickets.map(t=>(
      <div key={t.id} className="p-4 bg-white rounded shadow mb-3">
        <h3 className="font-semibold">{t.title}</h3>
        <p className="text-sm text-gray-600">{t.description}</p>
        <div className="text-xs mt-2">Priority: {t.priority} • Status: {t.status}</div>
      </div>
    ))}
  </div>);
}
