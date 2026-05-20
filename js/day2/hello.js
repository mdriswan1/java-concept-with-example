async function hello(){
    const users=await fetch("https://jsonplaceholder.typicode.com/users");
    const json=await users.json()


    let message=json.map(ele=>`User: ${ele.name} (${ele.email})` )
    
    console.log(message);
    
};
hello()