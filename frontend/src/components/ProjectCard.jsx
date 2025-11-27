import React from 'react'
export default function ProjectCard({p}){
  return (
    <div className="card">
      <h3>{p.title}</h3>
      <p>{p.description}</p>
      <p><strong>Tech:</strong> {p.techStack}</p>
      {p.projectUrl && <a className="btn" href={p.projectUrl} target="_blank">View</a>}
    </div>
  )
}
