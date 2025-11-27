import React, { useEffect, useState } from 'react'
import { api } from '../services/api'
import BlogCard from '../components/BlogCard'

export default function Blog(){
  const [blogs, setBlogs] = useState([])
  useEffect(()=>{ api.getBlogs().then(setBlogs).catch(e=>console.error(e)); },[])
  return (
    <div>
      <h2>Blog</h2>
      <div className="grid">
        {blogs.map(b => <BlogCard key={b.id} b={b} />)}
      </div>
    </div>
  )
}
