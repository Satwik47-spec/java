let a = prompt("Enter first number")
let b = prompt("Enter second number")
if(isNaN(a) || isNaN(b)){
    throw SyntaxError("sorry this is not allowed")
}
let sum = parseInt(a)+parseInt(b)
try {
    console.log("The sum is :",sum*x)

    
} catch (error) {
    console.log("error aagya bhai")

    
}