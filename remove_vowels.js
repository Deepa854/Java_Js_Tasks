
// Program to remove all vowels from a given string

// Step 1: Create a string
let text = "Beautiful Day";

// Step 2: Define vowels (both upper and lower case)
let vowels = ['a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'];

// Step 3: Create an empty string to store result
let result = "";

// Step 4: Loop through each character
for (let i = 0; i < text.length; i++) {
  if (!vowels.includes(text[i])) {
    result += text[i];
  }
}

// Step 5: Display result
console.log("Original String: " + text);
console.log("String without vowels: " + result);
