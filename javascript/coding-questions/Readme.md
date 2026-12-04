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

# Given an array nums of size n, return the majority element. The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array. [Leetcode-169](https://leetcode.com/problems/majority-element)

**Example 1:**

Input: `const nums = [3, 2, 3];`

Output: `3`

**Example 2:**

Input:
`const nums = [2, 2, 1, 1, 1, 2, 2];`

Output: `2`
 

Constraints:
- n == nums.length
- 1 <= n <= 5 * 104
- -109 <= nums[i] <= 109
- The input is generated such that a majority element will exist in the array.

**Solution**

```javascript
const majorityElement = function(nums) {
    let majoritySize = Math.floor(nums.length / 2);
    let obj = {};
    let majorityElem = nums[0];
    nums.forEach((elem) => {
        obj[elem] = (obj[elem] || 0) + 1;
        if(obj[elem] > majoritySize){
            majorityElem = elem;
        }
    });
    return majorityElem;
};
```
