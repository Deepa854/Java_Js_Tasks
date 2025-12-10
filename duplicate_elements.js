
// Program to find all duplicate elements in an array

// Step 1: Create an array
let numbers = [1, 2, 3, 2, 4, 5, 3, 6, 1];

// Step 2: Create an empty array to store duplicates
let duplicates = [];

// Step 3: Loop through each element
for (let i = 0; i < numbers.length; i++) {
  for (let j = i + 1; j < numbers.length; j++) {
    if (numbers[i] === numbers[j] && !duplicates.includes(numbers[i])) {
      duplicates.push(numbers[i]);
    }
  }
}

// Step 4: Display the duplicates
if (duplicates.length > 0) {
  console.log("Duplicate elements are: " + duplicates.join(", "));
} else {
  console.log("No duplicates found.");
}
