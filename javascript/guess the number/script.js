let randomNumber = parseInt(Math.random()*100+1);
const submit=document.querySelector('#subt')
const userInput = document.querySelector('#guessfield')
const guessSlot = document.querySelector('.guesses')
const remaining = document.querySelector('.lastresult')
const lowOrHi = document.querySelector('.lowOrHi')
const startOver = document.querySelector('.result')
const p= document.createElement('p')

let prevGuess=[]
let numGuess=1

let playGame=true

if(playGame){
    submit.addEventListener('click',function(e){
        e.preventDefault()
       const guess = parseInt(userInput.value)
       console.log(guess)
       validateGuess(guess)
    })
}

function validateGuess(guess){
   if(isNaN(guess)){
    alert(`please enter a valid number`)
   }
   else if(guess<1){
   alert(`please enter a number more than 1`)
   }
   else if(guess>100){
   alert(`please enter a number less than 100`)
   }
   else{
    prevGuess.push(guess)
    if(numGuess==10){
        displayguess(guess)
        displayMessage(`game overRandom number was ${randomNumber}`)
        endGame()
    }
    else{
        displayguess(guess)
        checkGuess(guess)
    }
   }
}

function checkGuess(guess){
 if(guess==randomNumber){
    displayMessage(`you guessed it right`)
    endGame()
 }
 else if(guess<randomNumber){
    displayMessage(`number was TOO low`)
 }
else if(guess>randomNumber){
    displayMessage(`number was TOO high`)
 }
}

function displayguess(guess){
 userInput.value=''
 guessSlot.innerHTML+=`${guess}  `
 numGuess++
 remaining.innerHTML=`${11-numGuess}`
}

function displayMessage(message){
 lowOrHi.innerHTML=`<h2>${message}</h2>`
}

function newGame(){
 const newGameButton = document.querySelector('#newGame')
 newGameButton.addEventListener('click',function(e){
    randomNumber = parseInt(Math.random()*100+1);
    prevGuess=[]
    numGuess=1
    guessSlot.innerHTML=''
    remaining.innerHTML=`${11-numGuess}`
    userInput.removeAttribute('disabled')
    startOver.removeChild(p)
    lowOrHi.innerHTML=''
    playGame=true
 })
}

function endGame(){
  userInput.value=''
  userInput.setAttribute('disabled','')
  p.classList.add('button')
 p.innerHTML = `<button id="newGame">Start New Game</button>`;
  startOver.appendChild(p)
  playGame=false
  newGame()
}

