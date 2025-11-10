import React, {useState} from 'react';
import api from '../utils/api';
export default function Login(){
  const [email,setEmail]=useState(''); const [password,setPassword]=useState('');
  const [err,setErr]=useState('');
  const submit=async(e)=>{e.preventDefault(); setErr('');
    try{
      const res = await api.post('/api/auth/login',{email,password});
      const data = typeof res.data === 'string' ? JSON.parse(res.data) : res.data;
      localStorage.setItem('token', data.token);
      if(data.role) localStorage.setItem('role', data.role);
      window.location.href = '/';
    }catch(e){ setErr(e.response?.data || e.message); }
  };
  return (<div className="min-h-screen flex items-center justify-center bg-gray-50">
    <form onSubmit={submit} className="w-full max-w-md bg-white p-6 rounded shadow">
      <h2 className="text-2xl mb-4">Login</h2>
      {err && <div className="text-red-600 mb-2">{err}</div>}
      <input className="w-full p-2 border rounded mb-2" placeholder="Email" value={email} onChange={e=>setEmail(e.target.value)} />
      <input className="w-full p-2 border rounded mb-2" placeholder="Password" type="password" value={password} onChange={e=>setPassword(e.target.value)} />
      <button className="w-full py-2 bg-blue-600 text-white rounded">Login</button>
    </form>
  </div>);
}
