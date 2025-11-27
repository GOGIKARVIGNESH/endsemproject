import React from 'react'
export default function BlogCard({b}){
  return (
    <div className="card">
      <h3>{b.title}</h3>
      <p style={{fontSize:'.9rem', color:'#374151'}}>{b.author} • {new Date(b.publishedAt).toLocaleDateString()}</p>
      <p>{b.content?.slice(0,200)}...</p>
    </div>
  )
}
