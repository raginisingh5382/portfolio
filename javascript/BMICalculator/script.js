const form = document.querySelector('form')
 form.addEventListener('submit',function(e){
    e.preventDefault()

   const heightvalue= document.querySelector('#height').value
   const weightvalue= document.querySelector('#weight').value

   const height = parseInt(heightvalue);
   const weight = parseInt(weightvalue);
   const results = document.querySelector('#results');

   if(heightvalue==='' || height<0 || isNaN(height)){
    results.innerHTML=`please give a valid height ${height}`;
   }
    else if(weightvalue==='' || weight<0 || isNaN(weight)){
    results.innerHTML=`please give a valid weight ${weight}`;
   }
    else{
       const bmi= (weight/((height*height)/10000)).toFixed(2);
       results.innerHTML=`<span>${bmi}</span>`
       if (bmi < 18.6) {
        results.innerHTML += `<p>You are underweight</p>`;
       } else if (bmi >= 18.6 && bmi <= 24.9) {
       results.innerHTML += `<p>You have normal weight</p>`;
       } else {
       results.innerHTML += `<p>You are overweight</p>`;
       }
    }
 })