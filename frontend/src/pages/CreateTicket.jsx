import React, {useState} from 'react';
import api from '../utils/api';
export default function CreateTicket(){
  const [title,setTitle]=useState(''); const [desc,setDesc]=useState(''); const [category,setCategory]=useState(''); const [priority,setPriority]=useState('Medium');
  const submit=async(e)=>{ e.preventDefault(); try{ await api.post('/api/tickets/create',{title,description:desc,category,priority}); window.location.href='/'; } catch(e){ alert(e.response?.data || e.message); } };
  return (<div className="max-w-xl mx-auto p-4"><h2 className="text-xl mb-4">Create Ticket</h2>
    <form onSubmit={submit} className="space-y-3 bg-white p-4 rounded shadow">
      <input className="w-full p-2 border rounded" placeholder="Title" value={title} onChange={e=>setTitle(e.target.value)} required/>
      <textarea className="w-full p-2 border rounded" placeholder="Description" value={desc} onChange={e=>setDesc(e.target.value)} required/>
      <input className="w-full p-2 border rounded" placeholder="Category" value={category} onChange={e=>setCategory(e.target.value)} />
      <select className="w-full p-2 border rounded" value={priority} onChange={e=>setPriority(e.target.value)}>
        <option>Low</option><option>Medium</option><option>High</option>
      </select>
      <button className="px-4 py-2 bg-blue-600 text-white rounded">Create</button>
    </form></div>);
}
