**1. [Given a string, reverse each word in the sentence]**
**2. [How would you check if a number is a integer]**

# Given a string, reverse each word in the sentence

For example: `Hello welcome to interview prep` should become `olleH emoclew ot weivretni perp`

Solution:
```javascript

function reverseBySeparator (str, seperator){
    return str.split(seperator).reverse().join(seperator)
}

function reverseOnlyWords (str) {
    return reverseBySeparator(reverseBySeparator(str, ""), " ");
}
let str = "Hello welcome to interview prep";
let reverseStr = reverseOnlyWords(str);
console.log(reverseStr);

```

# How would you check if a number is a integer

```javascript
function isInt(num){
    return num % 1 === 0;
}

console.log(isInt(7)); //true
console.log(isInt(5.32)); // false
console.log(isInt("abcd")); // false [abcd % 1 will give NaN]
```