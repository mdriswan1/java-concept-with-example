import React from 'react'
import './Signup.css'

const Signup = () => {
    
  return (
    <div className="signup-container">
      <form className="signup-form">
        <h2>Create Account</h2>

        <div className="form-group">
          <label htmlFor="name">Name</label>
          <input type="text" id="name" placeholder="Enter your name" />
        </div>

        <div className="form-group">
          <label htmlFor="email">Email</label>
          <input type="email" id="email" placeholder="Enter your email" />
        </div>

        <div className="form-group">
          <label htmlFor="password">Password</label>
          <input type="password" id="password" placeholder="Create a password" />
        </div>

        <div className="form-group">
          <label htmlFor="confirmPassword">Confirm Password</label>
          <input type="password" id="confirmPassword" placeholder="Confirm password" />
        </div>

        <button type="submit" className="signup-btn">Sign Up</button>
      </form>
    </div>
  )
}

export default Signup
