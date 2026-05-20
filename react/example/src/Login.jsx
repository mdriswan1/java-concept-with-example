import React from 'react'
import './Login.css'

const Login = () => {
  return (
    <div className="login-container">
      <form className="login-form">
        <h2>Login</h2>

        <div className="form-group">
          <label htmlFor="name">Name</label>
          <input type="text" id="name" placeholder="Enter your name" />
        </div>

        <div className="form-group">
          <label htmlFor="password">Password</label>
          <input type="password" id="password" placeholder="Enter your password" />
        </div>

        <button type="submit" className="login-btn">Login</button>
      </form>
    </div>
  )
}

export default Login
