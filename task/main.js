//task1
   const e= document.getElementById('myClass1')
   const pre='hello '
   const suf= "is new message"
   e.innerText=pre +suf
  


    //task2
    const a=10;
   const b=5;
   
   console.log(Math.floor(a/b))

//task3
   const jsonValue = {
    name: "Vastpro",
    values: [5,12,18,20]
}
let total = 0;
jsonValue.values.forEach(ele=>{
    total=total+ele
})
const ceilValue = Math.ceil(total / 5);
 
console.log(`Divide by 5 using ceil =  ${ceilValue}`);



