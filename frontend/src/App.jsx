import React from 'react'
import { Outlet } from 'react-router-dom'
import Navbar from './components/Navbar'

export default function App(){
  return (
    <div>
      <Navbar />
      <main style={{ padding: '1rem', maxWidth: 1000, margin: '0 auto' }}>
        <Outlet />
      </main>
      <footer style={{ textAlign: 'center', padding: '2rem 0' }}>
        © {new Date().getFullYear()} — My Portfolio
      </footer>
    </div>
  )
}
