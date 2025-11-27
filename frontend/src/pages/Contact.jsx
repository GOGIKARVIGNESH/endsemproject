import React, { useState } from 'react'
import { api } from '../services/api'

export default function Contact(){
  const [form, setForm] = useState({name:'', email:'', message:''})
  const [status, setStatus] = useState(null)

  const submit = async (e) => {
    e.preventDefault();
    try {
      await api.sendContact(form);
      setStatus('Message sent — thank you!');
      setForm({name:'', email:'', message:''});
    } catch (err) {
      setStatus('Error sending message.');
      console.error(err);
    }
  }

  return (
    <div style={{maxWidth:700}}>
      <h2>Contact</h2>
      <form onSubmit={submit}>
        <div style={{marginBottom:8}}>
          <input value={form.name} onChange={e=>setForm({...form,name:e.target.value})} placeholder="Your name" required style={{width:'100%', padding:8}}/>
        </div>
        <div style={{marginBottom:8}}>
          <input value={form.email} onChange={e=>setForm({...form,email:e.target.value})} placeholder="Email" required style={{width:'100%', padding:8}}/>
        </div>
        <div style={{marginBottom:8}}>
          <textarea value={form.message} onChange={e=>setForm({...form,message:e.target.value})} placeholder="Message" required style={{width:'100%', padding:8, minHeight:120}}/>
        </div>
        <button className="btn" type="submit">Send</button>
      </form>
      {status && <p style={{marginTop:12}}>{status}</p>}
    </div>
  )
}
