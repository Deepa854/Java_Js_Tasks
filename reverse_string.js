
// Program to reverse a string without using reverse() method

// Step 1: Take a string input
let originalString = "Hello World";

// Step 2: Create an empty string to store the reversed result
let reversedString = "";

// Step 3: Loop from the end to the beginning of the string
for (let i = originalString.length - 1; i >= 0; i--) {
  reversedString += originalString[i];
}

// Step 4: Display both original and reversed strings
console.log("Original String: " + originalString);
console.log("Reversed String: " + reversedString);
