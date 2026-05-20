
function User(props){
  return(
    <div>
      <h1>{props.firstname}</h1>
      <h2>{props.secondname}</h2>
    </div>
  )
}


function App(){
  let firstname='riswan'
  return(
    <User firstname={firstname} secondname="riswan"/>
  )
}

export default App;