import React from 'react'
export default function Home(){
  return (
    <div style={{textAlign:'center'}}>
      <h1>Hi — I'm Your Name</h1>
      <p>Frontend Developer • React • Spring Boot • Node</p>
      <p style={{maxWidth:700, margin:'1rem auto'}}>Short intro about you, what you build and what you're looking for.</p>
      <a href="/projects" className="btn">View Projects</a>
    </div>
  )
}
