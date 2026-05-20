import { useState } from "react";
import styled from "styled-components";


function App() {
  


  const [isActive,setIsactive]=useState(false)
  const Button=styled.button `
  background-color:${isActive ? 'green':'red'};
  color:${isActive ? 'white':'black'};`;



  return( <Button onClick={()=>{setIsactive(!isActive)
  }}>
    {isActive?'active':'unactive'}
    </Button>)
}
export default App;
