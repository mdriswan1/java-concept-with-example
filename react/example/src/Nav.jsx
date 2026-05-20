import React from 'react'
import './Nav.css'
import { Link } from "react-router-dom"

const Nav = (props) => {
  function updateLogin(){
    props.setlogin(lo=>true)
    props.setSignup(fa=>false)
  }
  function updateSignup(){
   
    props.setlogin(fa=>false)
    props.setSignup(tr=>true)
  }

  
  return (
    <nav>
      <h1>team2</h1>
       <div className='link'>
          <Link to="/" >Home</Link>
          <Link to="/about" >About</Link>
      </div>
      <div className="btn">
        <button onClick={updateLogin} >login</button>
        <button onClick={updateSignup}> signup</button>
      </div>
    </nav>
  )
}

export default Nav
