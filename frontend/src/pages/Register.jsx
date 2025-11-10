import React, {useState} from 'react';
import api from '../utils/api';
export default function Register(){
  const [name,setName]=useState(''); const [email,setEmail]=useState(''); const [password,setPassword]=useState('');
  const submit=async(e)=>{e.preventDefault();
    try{ await api.post('/api/auth/register',{name,email,password}); alert('Registered. Login now.'); window.location.href='/login'; }
    catch(e){ alert(e.response?.data || e.message); }
  };
  return (<div className="min-h-screen flex items-center justify-center bg-gray-50">
    <form onSubmit={submit} className="w-full max-w-md bg-white p-6 rounded shadow">
      <h2 className="text-2xl mb-4">Register</h2>
      <input className="w-full p-2 border rounded mb-2" placeholder="Name" value={name} onChange={e=>setName(e.target.value)} />
      <input className="w-full p-2 border rounded mb-2" placeholder="Email" value={email} onChange={e=>setEmail(e.target.value)} />
      <input className="w-full p-2 border rounded mb-2" placeholder="Password" type="password" value={password} onChange={e=>setPassword(e.target.value)} />
      <button className="w-full py-2 bg-green-600 text-white rounded">Register</button>
    </form>
  </div>);
}
