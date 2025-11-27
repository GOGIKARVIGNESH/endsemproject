import React, { useEffect, useState } from 'react'
import { api } from '../services/api'
import ProjectCard from '../components/ProjectCard'

export default function Projects(){
  const [projects, setProjects] = useState([])
  useEffect(()=>{ api.getProjects().then(setProjects).catch(e=>console.error(e)); },[])
  return (
    <div>
      <h2>Projects</h2>
      <div className="grid">
        {projects.map(p => <ProjectCard key={p.id} p={p} />)}
      </div>
    </div>
  )
}
