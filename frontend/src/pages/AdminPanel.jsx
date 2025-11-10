import React, {useEffect,useState} from 'react';
import api from '../utils/api';
export default function AdminPanel(){
  const [tickets,setTickets]=useState([]);
  useEffect(()=>{ api.get('/api/admin/unresolved').then(r=>setTickets(r.data)).catch(e=>console.error(e)); },[]);
  return (<div className="p-4 max-w-5xl mx-auto"><h2 className="text-xl font-bold mb-4">Unresolved Tickets</h2>
    {tickets.length===0? <div>No unresolved</div> : tickets.map(t=>(
      <div key={t.id} className="p-3 bg-white rounded shadow mb-2"><h3 className="font-semibold">{t.title}</h3><p className="text-sm text-gray-600">{t.description}</p></div>
    ))}</div>);
}
