// + ---> -
// * ---> +
// - ---> /
// / ---> **

let random=Math.random();
console.log(random)
let a=prompt("enter variable a");
let o=prompt("enter operation");
let b=prompt("enter variable b");
if(random<0.1)
{
if(o=='+'){
    alert(`The result is ${eval(`${a} - ${b}`)}`)
}
else if(o=='*'){
    alert(`The result is ${eval(`${a} + ${b}`)}`)
}
else if(o=='-'){
    alert(`The result is ${eval(a / b)}`)
}
else if(o=='/' ){
    alert(`The result is ${eval(`${a} ** ${b}`)}`)
   }
else
  alert("invalid operation");
}
else{
    if(o=='+'){
        alert(`The result is ${eval(`${a} + ${b}`)}`)
       }
       else if(o=='*'){
        alert(`The result is ${eval(`${a} * ${b}`)}`)
       }
       else if(o=='-'){
        alert(`The result is ${eval(`${a} - ${b}`)}`)
       }
       else if(o=='/'){
        alert(`The result is ${eval(`${a} / ${b}`)}`)
        }  
        else
        alert("invalid operation"); 
}
