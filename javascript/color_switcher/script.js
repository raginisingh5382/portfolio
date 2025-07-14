const buttons = document.querySelectorAll('.button');
const body=document.querySelector("body");
const reset=document.querySelector('.reset');
buttons.forEach(function(button){
    console.log(button);
    button.addEventListener('click',function(e){
        console.log(e)
        console.log(e.target)
        if(e.target.id==='red')
        {
            body.style.backgroundColor=e.target.id;
        }
        else if(e.target.id==='green')
        {
            body.style.backgroundColor=e.target.id;
        }
        else if(e.target.id==='blue')
        {
            body.style.backgroundColor=e.target.id;
        }
        else if(e.target.id==='yellow')
        {
            body.style.backgroundColor=e.target.id;
        }
    })
})
reset.addEventListener('click',function(e){
    body.style.backgroundColor='white';
})