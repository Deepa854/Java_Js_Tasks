
// Program to find the largest of three numbers

// Step 1: Declare three numbers
let num1 = 10;
let num2 = 25;
let num3 = 15;

// Step 2: Use if-else conditions to find the largest
let largest;

if (num1 >= num2 && num1 >= num3) {
  largest = num1;
} else if (num2 >= num1 && num2 >= num3) {
  largest = num2;
} else {
  largest = num3;
}

// Step 3: Display the result
console.log("The largest number is: " + largest);
