// 

// import React, { createContext } from 'react'
// import { useContext } from 'react'
// const theme=createContext()
// function Menu(){
//   const theme1=useContext(theme)
//   // return (<theme.Consumer>
//   //   {/* {(theme)=><p>GrandChild Theme :{theme}</p>} */}

//   // </theme.Consumer>)
//   return <p> grand child theme :{theme1}</p>
// }

//   function Header(){
//   return <Menu></Menu>
// }

// const App = () => {
  
//   return (
//     <>
//     <theme.Provider value="riswan">
//       <Header></Header>
//     </theme.Provider>
//     </>
//   )
// }

// import React, { useEffect, useState } from 'react'

// const App = () => {
//   const [timer,setTimer]=useState(false)
  
//   return (
//     <div>
//       <button onClick={()=>(setTimer(timer=>(!timer)))}>Toggle component</button>
//       {timer && <Timer/>}
//     </div>
//   )
// }



// function Timer(){
//   const [time,setTime]=useState(0)
//   const [count,setCount]=useState(0)

//   useEffect(()=>{

//     if(count){
//       console.log("update count ",count)
//     }
//   },[count])

//   useEffect(()=>{
//     console.log("timer start");

//   const timeInterval=  setInterval(()=>{
//       setTime((prev)=>prev+1)
//     },1000)
    
//     return( )=>{
//        clearInterval(timeInterval) 
//        console.log("unmounted")
//     }
//   },[])
  

//   return(
//     <div>
//     <p>timer {time}</p>
//     <p>count :{count}</p>
//     <button onClick={()=>setCount(count=>count+1)}>click</button>
//     </div>
//   )
// }




// export default App
import React from 'react'
import Nav from './Nav.jsx'
import Home from './Home.jsx'
import About from './About.jsx'
import { Routes, Route } from 'react-router-dom'


const App = () => {
  return (
     <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/about" element={<About />} />
    </Routes>
  )
}

export default App



