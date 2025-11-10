import React from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import Login from './pages/Login';
import Register from './pages/Register';
import Dashboard from './pages/Dashboard';
import CreateTicket from './pages/CreateTicket';
import AdminPanel from './pages/AdminPanel';
import PrivateRoute from './components/PrivateRoute';
export default function App(){
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/login" element={<Login/>}/>
        <Route path="/register" element={<Register/>}/>
        <Route path="/" element={<PrivateRoute><Dashboard/></PrivateRoute>} />
        <Route path="/tickets/create" element={<PrivateRoute><CreateTicket/></PrivateRoute>} />
        <Route path="/admin" element={<PrivateRoute adminOnly><AdminPanel/></PrivateRoute>} />
        <Route path="*" element={<Navigate to='/' />} />
      </Routes>
    </BrowserRouter>
  )
}
