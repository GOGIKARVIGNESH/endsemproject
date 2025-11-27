import React from 'react'
import { Link } from 'react-router-dom'

export default function Navbar(){
  return (
    <nav>
      <div className="container" style={{display:'flex', alignItems:'center', justifyContent:'space-between'}}>
        <div style={{fontWeight:700}}>MyPortfolio</div>
        <div>
          <Link to="/" style={{margin:'0 0.5rem'}}>Home</Link>
          <Link to="/projects" style={{margin:'0 0.5rem'}}>Projects</Link>
          <Link to="/blog" style={{margin:'0 0.5rem'}}>Blog</Link>
          <Link to="/contact" style={{margin:'0 0.5rem'}}>Contact</Link>
        </div>
      </div>
    </nav>
  )
}
