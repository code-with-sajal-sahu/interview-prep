## 1. What is hoisting?

**Hoisting** is JavaScript's behavior of processing declarations during the creation phase of an execution context before executing the code.

It allows certain variables and functions to be accessed before their declarations appear in the source code, depending on how they are declared.

**Important:** JavaScript does not physically move declarations to the top of the code. Hoisting is a conceptual way to understand how JavaScript creates and initializes bindings during execution-context setup.

### 1. How Does Hoisting Work?

Hoisting is commonly explained using two phases:

1. **Creation Phase:** JavaScript creates bindings for variables and functions.
2. **Execution Phase:** JavaScript executes statements and assigns values as it reaches their declarations.

The behavior depends on the type of declaration.

### 2. Hoisting with var

Variables declared using `var` are hoisted and initialized with `undefined` during the creation phase.

Their actual assignments happen during the execution phase.

**Example:**

```javascript
console.log(a);

var a = 10;

console.log(a);
```

**Output:**

```text
undefined
10
```

**Explanation:**

During the creation phase:

```javascript
var a = undefined;
```

During the execution phase:

```javascript
console.log(a); // undefined

a = 10;

console.log(a); // 10
```

This is why accessing a `var` variable before its assignment returns `undefined` instead of throwing an error.

### 3. Hoisting with let and const

Variables declared using `let` and `const` are also hoisted, but they are not initialized with `undefined`.

Their bindings are created during the creation phase but remain uninitialized until execution reaches their declarations.

Accessing them before initialization results in a `ReferenceError`.

This period is known as the **Temporal Dead Zone (TDZ)**.

**Example with let:**

```javascript
console.log(a);

let a = 10;
```

**Output:**

```text
ReferenceError: Cannot access 'a' before initialization
```

**Example with const:**

```javascript
console.log(a);

const a = 10;
```

**Output:**

```text
ReferenceError: Cannot access 'a' before initialization
```

**Important differences:**

| Feature | var | let | const |
|---|---|---|---|
| Hoisted | Yes | Yes | Yes |
| Initialized with `undefined` during creation | Yes | No | No |
| Temporal Dead Zone | No | Yes | Yes |
| Can access before declaration | Yes, returns `undefined` in the same scope | No | No |
| Can be reassigned | Yes | Yes | No |

### 4. Hoisting with Function Declarations

Function declarations are fully hoisted.

This means the function can be called before its declaration appears in the source code.

**Example:**

```javascript
greet();

function greet() {
    console.log("Hello JavaScript");
}
```

**Output:**

```text
Hello JavaScript
```

**Explanation:**

During the creation phase, JavaScript makes the function declaration available with its function definition.

Therefore, we can invoke the function before its declaration in the code.

### 5. Hoisting with Function Expressions

Function expressions behave differently from function declarations.

The behavior depends on whether the variable holding the function is declared using `var`, `let`, or `const`.

**Example with var:**

```javascript
greet();

var greet = function () {
    console.log("Hello JavaScript");
};
```

**Output:**

```text
TypeError: greet is not a function
```

**Why?**

1. `var greet` is hoisted and initialized with `undefined`.
2. `greet()` is executed before the assignment.
3. JavaScript tries to call `undefined` as a function.
4. Therefore, a `TypeError` occurs.

**Example with let:**

```javascript
greet();

let greet = function () {
    console.log("Hello JavaScript");
};
```

**Output:**

```text
ReferenceError: Cannot access 'greet' before initialization
```

Here, `greet` is in the Temporal Dead Zone when the function call is attempted.

### 6. Hoisting with Arrow Functions

Arrow functions are also function expressions. Their behavior depends on the variable declaration used to store them.

**Example:**

```javascript
greet();

const greet = () => {
    console.log("Hello JavaScript");
};
```

**Output:**

```text
ReferenceError: Cannot access 'greet' before initialization
```

The `greet` binding exists but is uninitialized when JavaScript tries to access it.

### 7. Function Declaration vs Function Expression

| Feature | Function Declaration | Function Expression |
|---|---|---|
| Syntax | `function greet() {}` | `const greet = function() {}` |
| Hoisting | Function definition is available | Depends on variable declaration |
| Can call before declaration? | Yes | No |
| Function name | Can be named | Can be anonymous or named |

### 8. Important Interview Examples

**Example 1:**

```javascript
console.log(a);

var a = 10;

function a() {
    console.log("Hello");
}

console.log(a);
```

**Output:**

```text
[Function: a]
10
```

**Explanation:**

- Function declarations are available during the creation phase.
- The `var` declaration does not overwrite the function during creation.
- During execution, the first `console.log(a)` prints the function.
- Then `a = 10` assigns a number to the variable.
- The second `console.log(a)` prints `10`.

**Example 2:**

```javascript
var a = 10;

function test() {
    console.log(a);
    var a = 20;
    console.log(a);
}

test();
```

**Output:**

```text
undefined
20
```

**Explanation:**

The local `var a` is hoisted within the function scope and initialized with `undefined`.

It shadows the global `a`, so the first `console.log(a)` accesses the local variable, not the global variable.

### 9. Common Interview Follow-up Questions

**Q2. Are let and const hoisted?**

Yes. Their bindings are created when the scope is initialized, but they remain uninitialized until execution reaches their declarations. Accessing them before initialization throws a `ReferenceError`.

**Q3. Why does var return undefined when accessed before declaration?**

Because `var` variables are initialized with `undefined` during the creation phase.

**Q4. Why can we call a function declaration before its definition?**

Because function declarations are made available with their complete function definitions during the creation phase.

**Q5. Are function expressions hoisted?**

The variable declaration is hoisted according to whether it uses `var`, `let`, or `const`. The function expression itself is evaluated and assigned when execution reaches that statement.

**Q6. What is the difference between ReferenceError and TypeError in hoisting?**

- `ReferenceError`: Accessing an undeclared variable or accessing a `let`/`const` binding inside its TDZ.
- `TypeError`: Trying to call a value that is not callable, such as `undefined`.

### 10. Quick Revision

- Hoisting is a behavior associated with execution-context creation.
- `var` is hoisted and initialized with `undefined`.
- `let` and `const` are hoisted but remain uninitialized in the TDZ.
- Function declarations are fully available before their source-code declaration.
- Function expressions are not fully hoisted as callable functions.
- Arrow functions follow the same hoisting rules as other function expressions.
- JavaScript does not physically move code to the top.

**One-Line Interview Answer:**

Hoisting is JavaScript's behavior of creating variable and function bindings during the execution-context creation phase before code execution. Function declarations are fully available, `var` variables are initialized with `undefined`, and `let` and `const` remain in the Temporal Dead Zone until initialized.

## 2. Temporal Dead Zone?

The let and const variables are not accessible before they are initialized with some value and the phase between the starting of the execution of block in which the let or const variable is declared till that variable is being initialized is called Temporal dead zone for the variable and during this zone javascript will always through a reference error if we try to access those variable.

**_Example 1:_**

```javascript
console.log(x); // throws reference error
let x = 10;
```

**_Example 2:_**

```javascript
let x;
console.log(x); // prints undefined
x = 10;
```

## 3. What is Closure?

A **Closure** in JavaScript is a function that retains access to variables from its outer (lexical) scope, even after the outer function has finished executing.

Closures are created when a function is defined within another scope and retains access to variables from that surrounding lexical environment.

**One-Line Definition (Interview Ready):**

A closure is a combination of a function and its surrounding lexical environment, allowing the function to access variables from its outer scope even after the outer function has completed execution.

### 1. Basic Example of Closure

```javascript
function outerFunc() {
    let a = 10;

    function innerFunc() {
        console.log(a);
    }

    return innerFunc;
}

let test = outerFunc();

test();
```

**Output:**

```text
10
```

**Explanation:**

1. `outerFunc()` is called.
2. JavaScript creates an execution context for `outerFunc`.
3. The variable `a` is initialized with `10`.
4. The inner function `innerFunc()` is created inside `outerFunc`.
5. `outerFunc()` returns `innerFunc`.
6. The execution of `outerFunc()` completes.
7. Later, `test()` invokes the returned inner function.
8. Even though `outerFunc()` has completed, `innerFunc()` can still access `a`.

**Why does this happen?**

Because `innerFunc` retains access to the lexical environment in which it was created.

The important point is:

**A closure is not just a function. It is a function together with its retained lexical environment.**

### 2. How Does Closure Work Internally?

To understand closures, you should first understand the concept of a **Lexical Environment**.

A lexical environment is an internal mechanism JavaScript uses to keep track of variable bindings and the connection to the outer environment.

When JavaScript creates an inner function, that function retains access to the surrounding lexical environment.

Even after the outer function finishes executing, the required bindings remain available while they are still reachable.

**Conceptual representation:**

```text
Global Execution Context
        |
        |
        |---- test = returned innerFunc
                         |
                         v
                  innerFunc()
                         |
                         v
                  Lexical Environment
                         |
                         v
                      a = 10
```

This is a simplified conceptual diagram. A closure retains access to its lexical environment, not necessarily a separate copy of every outer variable.

### 3. Closure with Multiple Variables

A closure can access multiple variables from its outer scope.

```javascript
function outerFunc() {
    let name = "Rahul";
    let age = 25;

    function innerFunc() {
        console.log(name);
        console.log(age);
    }

    return innerFunc;
}

const test = outerFunc();

test();
```

**Output:**

```text
Rahul
25
```

**Explanation:**

The inner function retains access to both `name` and `age` from the outer function's lexical environment.

### 4. Closure with Data Modification

A closure can not only access outer variables but also modify them.

```javascript
function counter() {
    let count = 0;

    function increment() {
        count++;
        console.log(count);
    }

    return increment;
}

const incrementCounter = counter();

incrementCounter();
incrementCounter();
incrementCounter();
```

**Output:**

```text
1
2
3
```

**Explanation:**

1. `counter()` creates the variable `count` with an initial value of `0`.
2. It returns the `increment` function.
3. `incrementCounter` stores the returned function.
4. Each time `incrementCounter()` is called, it accesses and updates the same retained `count` variable.
5. The value is preserved between function calls.

This is one of the most common real-world uses of closures.

### 5. Multiple Closures and Independent State

Each invocation of an outer function creates its own lexical environment.

Therefore, separate closures can maintain independent state.

```javascript
function createCounter() {
    let count = 0;

    return function () {
        count++;
        return count;
    };
}

const counter1 = createCounter();
const counter2 = createCounter();

console.log(counter1()); // 1
console.log(counter1()); // 2

console.log(counter2()); // 1
console.log(counter2()); // 2
```

**Output:**

```text
1
2
1
2
```

**Explanation:**

- `counter1` and `counter2` are created through separate calls to `createCounter()`.
- Each call creates a separate `count` variable.
- Therefore, both closures maintain independent states.

### 6. Practical Use Cases of Closures

Closures are useful in several real-world scenarios.

#### A. Data Privacy and Encapsulation

Closures allow us to maintain private variables that cannot be directly accessed from outside.

```javascript
function bankAccount(initialBalance) {
    let balance = initialBalance;

    return {
        deposit(amount) {
            balance += amount;
            return balance;
        },

        getBalance() {
            return balance;
        }
    };
}

const account = bankAccount(1000);

console.log(account.getBalance()); // 1000

account.deposit(500);

console.log(account.getBalance()); // 1500

console.log(account.balance); // undefined
```

**Explanation:**

- `balance` is accessible only through the returned methods.
- External code cannot directly access or modify the local `balance` variable.
- The returned methods retain access to `balance` through closures.

#### B. Function Factory

Closures allow us to create functions with customized behavior.

```javascript
function multiplyBy(multiplier) {
    return function (number) {
        return number * multiplier;
    };
}

const double = multiplyBy(2);
const triple = multiplyBy(3);

console.log(double(5)); // 10
console.log(triple(5)); // 15
```

**Explanation:**

- `multiplyBy(2)` creates a function that remembers `multiplier = 2`.
- `multiplyBy(3)` creates another function that remembers `multiplier = 3`.
- Each returned function retains its own lexical environment.

#### C. Event Handlers

Closures are commonly used in event handlers to retain access to variables.

```javascript
function attachHandler() {
    let message = "Button clicked!";

    document.querySelector("#myButton")
        .addEventListener("click", function () {
            console.log(message);
        });
}

attachHandler();
```

Even after `attachHandler()` finishes executing, the event handler can still access `message` when the button is clicked.

#### D. setTimeout and Asynchronous Callbacks

Closures allow callback functions to retain access to variables from their outer scope.

```javascript
function greet() {
    let message = "Hello JavaScript!";

    setTimeout(function () {
        console.log(message);
    }, 1000);
}

greet();
```

**Output after approximately one second:**

```text
Hello JavaScript!
```

The callback retains access to `message` even though `greet()` has already completed.

### 7. Common Interview Problem: Closure with var in a Loop

This is a very popular JavaScript interview question.

**Example:**

```javascript
for (var i = 1; i <= 3; i++) {
    setTimeout(function () {
        console.log(i);
    }, 1000);
}
```

**Output:**

```text
4
4
4
```

**Why?**

1. `var` has function scope, not block scope.
2. All three callbacks close over the same `i` binding.
3. The loop completes before the callbacks execute.
4. At that point, `i` has become `4`.
5. Therefore, all callbacks print `4`.

**Solution 1: Using let**

```javascript
for (let i = 1; i <= 3; i++) {
    setTimeout(function () {
        console.log(i);
    }, 1000);
}
```

**Output:**

```text
1
2
3
```

Why?

`let` creates a separate loop binding for each iteration, so each callback retains access to its corresponding value.

**Solution 2: Using an IIFE**

```javascript
for (var i = 1; i <= 3; i++) {
    (function (j) {
        setTimeout(function () {
            console.log(j);
        }, 1000);
    })(i);
}
```

**Output:**

```text
1
2
3
```

Why?

The IIFE creates a separate function scope for each iteration. Each callback closes over its own `j` parameter.

### 8. Advantages of Closures

1. **Data Privacy:** Helps create private variables.
2. **Encapsulation:** Keeps related data and functions together.
3. **State Persistence:** Maintains values between function calls.
4. **Function Factories:** Helps create reusable functions with customized behavior.
5. **Callbacks:** Allows asynchronous callbacks and event handlers to access surrounding variables.

### 9. Disadvantages of Closures

1. **Memory Usage:** Retained lexical environments can keep objects and variables reachable longer than necessary.
2. **Memory Leaks:** Unnecessary references from long-lived closures can prevent garbage collection.
3. **Debugging Complexity:** Nested closures can make code harder to understand and debug.

**Important:** Closures do not automatically cause memory leaks. JavaScript's garbage collector can collect unreachable closures and their environments.

### 10. Common Interview Follow-up Questions

**Q1. What is a closure in JavaScript?**

A closure is a function combined with its lexical environment. It allows a function to access variables from its outer scope even after the outer function has completed execution.

**Q2. Why do we need closures?**

Closures are useful for data privacy, encapsulation, maintaining state, function factories, event handlers, and asynchronous callbacks.

**Q3. Can closures access and modify outer variables?**

Yes. A closure can both read and modify variables from its outer lexical environment.

**Q4. Does every function create a closure?**

Every function has access to its lexical environment. In interview terminology, we usually emphasize a closure when a function retains and uses access to variables from an outer scope.

**Q5. Can closures cause memory leaks?**

Closures themselves do not cause memory leaks. However, if a long-lived closure retains references to objects that are no longer needed, those objects may remain in memory.

**Q6. What is the difference between closure and scope?**

- Scope determines where variables can be accessed.
- Closure allows a function to retain access to its surrounding lexical environment beyond the lifetime of the outer function's execution.

**Q7. Can we create multiple closures from the same outer function?**

Yes. Each invocation of an outer function creates a new lexical environment. Closures created from different invocations can maintain independent state.

**Q8. Is closure related to the Event Loop?**

They are different concepts. Closures preserve access to lexical variables, while the Event Loop coordinates asynchronous callbacks and tasks. A callback scheduled by a timer or event listener can use a closure to access outer variables.

### 11. Quick Revision

- Closure is a combination of a function and its lexical environment.
- Inner functions can access variables from their outer scope.
- Closures retain access to outer variables even after the outer function completes.
- Closures can read and modify outer variables.
- Each outer function invocation creates its own lexical environment.
- Closures are useful for data privacy, encapsulation, callbacks, and maintaining state.
- Closures do not automatically cause memory leaks.

**One-Line Interview Answer:**

A closure is a function bundled with its lexical environment, allowing it to retain access to variables from its outer scope even after the outer function has finished executing.

## 4. Lexical Scoping

Lexical scoping is a convention used in many programming languages that sets the scope of a variable so that it may only be called from within the block of code in which it is defined.

During runtime, javascript does two things:

I. Parsing

II. Execution

Lexical scoping takes place during the parsing phase of the js engine.
The ability of a function scope to access variables from the parent scope is called Lexical scope. The child function is lexically bonded to the parent but the opposite is not true; the variables defined inside a function could not be accessed outside that fuction.

## 5. Shallow Copy & Deep Copy

Shallow Copy and Deep Copy are two approaches to copying objects and arrays in JavaScript.

The main difference is how they handle nested objects and references.

### 1. What Is a Shallow Copy?

A **Shallow Copy** creates a new object and copies the properties of the original object into it.

However, if the original object contains nested objects or arrays, their references are copied rather than creating independent copies of those nested values.

As a result:
- The original and copied objects are different objects.
- Top-level primitive properties are independent.
- Nested objects and arrays are shared between both objects.

**Example 1: Reference Assignment (Not a Shallow Copy)**

```javascript
let obj1 = {
    name: "Sajal",
    age: 24
};

let obj2 = obj1;

obj2.age = 26;

console.log(obj1);
console.log(obj2);
```

**Output:**

```javascript
{ name: "Sajal", age: 26 }
{ name: "Sajal", age: 26 }
```

**Explanation:**

- `obj1` stores a reference to an object.
- `obj2 = obj1` copies that reference, not the object itself.
- Both variables point to the same object.
- Therefore, changes through either variable affect the same object.

**Important:** This is reference assignment, not shallow copying.

**Example 2: Actual Shallow Copy Using Spread Operator**

```javascript
let obj1 = {
    name: "Sajal",
    age: 24
};

let obj2 = { ...obj1 };

obj2.age = 26;

console.log(obj1);
console.log(obj2);
```

**Output:**

```javascript
{ name: "Sajal", age: 24 }
{ name: "Sajal", age: 26 }
```

Here, `obj2` is a new object. Changing its top-level `age` property does not affect `obj1`.

**But what happens with nested objects?**

```javascript
let obj1 = {
    name: "Sajal",
    address: {
        city: "Indore",
        state: "MP"
    }
};

let obj2 = { ...obj1 };

obj2.name = "Rahul";
obj2.address.city = "Bhopal";

console.log(obj1);
console.log(obj2);
```

**Output:**

```javascript
{
    name: "Sajal",
    address: {
        city: "Bhopal",
        state: "MP"
    }
}

{
    name: "Rahul",
    address: {
        city: "Bhopal",
        state: "MP"
    }
}
```

**Why did this happen?**

- `obj2` is a new outer object.
- The `name` property is a primitive value, so it is copied independently.
- The `address` property contains another object.
- Its reference is copied, so both objects point to the same nested object.
- Changing `obj2.address.city` also affects `obj1.address.city`.

### 2. Ways to Create a Shallow Copy

JavaScript provides multiple ways to create shallow copies.

**A. Using the Spread Operator**

```javascript
const original = {
    name: "Sajal",
    age: 24
};

const copy = { ...original };
```

**B. Using Object.assign()**

```javascript
const original = {
    name: "Sajal",
    age: 24
};

const copy = Object.assign({}, original);
```

**C. Using Array Spread**

```javascript
const original = [10, 20, 30];

const copy = [...original];
```

**D. Using Array Methods**

```javascript
const original = [10, 20, 30];

const copy1 = original.slice();
const copy2 = original.concat();
```

All these approaches create shallow copies.

### 3. What Is a Deep Copy?

A **Deep Copy** creates a new object and recursively copies its nested objects and arrays as well.

The original and copied objects have independent nested structures.

As a result:
- The outer objects are independent.
- Nested objects are also independently copied.
- Changes to one copy do not affect the other.

**Example:**

```javascript
let obj1 = {
    name: "Sajal",
    age: 24,
    address: {
        city: "Indore",
        state: "MP"
    }
};

let obj2 = structuredClone(obj1);

obj2.age = 26;
obj2.address.city = "Bhopal";

console.log(obj1);
console.log(obj2);
```

**Output:**

```javascript
{
    name: "Sajal",
    age: 24,
    address: {
        city: "Indore",
        state: "MP"
    }
}

{
    name: "Sajal",
    age: 26,
    address: {
        city: "Bhopal",
        state: "MP"
    }
}
```

**Explanation:**

1. `structuredClone()` creates an independent copy of the object.
2. Nested objects are copied recursively.
3. Updating the copied object's properties does not affect the original object.

### 4. Ways to Create a Deep Copy

#### A. Using structuredClone()

`structuredClone()` is a built-in JavaScript method that creates a deep copy of supported values.

```javascript
const original = {
    name: "Sajal",
    address: {
        city: "Indore"
    }
};

const copy = structuredClone(original);

copy.address.city = "Bhopal";

console.log(original.address.city); // Indore
console.log(copy.address.city);     // Bhopal
```

**Advantages:**
- Built into modern JavaScript environments.
- Supports nested objects and arrays.
- Supports several built-in types, including `Date`, `Map`, `Set`, and circular references.

**Limitations:**
- Does not clone functions.
- Does not preserve custom class prototypes and methods as a general-purpose class cloning mechanism.
- Some values, such as DOM nodes, cannot be cloned.

#### B. Using JSON.stringify() and JSON.parse()

Another common way to create a deep copy is by converting an object into a JSON string and parsing it back into a new object.

```javascript
const original = {
    name: "Sajal",
    age: 24,
    address: {
        city: "Indore"
    }
};

const copy = JSON.parse(JSON.stringify(original));

copy.address.city = "Bhopal";

console.log(original.address.city); // Indore
console.log(copy.address.city);     // Bhopal
```

**How does it work?**

1. `JSON.stringify()` converts the object into a JSON string.
2. `JSON.parse()` converts that JSON string into a new JavaScript value.
3. The resulting object has independent nested objects for supported JSON data.

**Limitations of JSON-based cloning:**

| Data Type / Value | Behavior |
|---|---|
| String, Number, Boolean | Preserved |
| Nested objects and arrays | Copied |
| `undefined` object properties | Omitted |
| Function properties | Omitted |
| Symbol-keyed properties | Omitted |
| `Date` | Converted to a string |
| `Map` and `Set` | Generally become empty objects |
| `NaN` and `Infinity` | Converted to `null` |
| `BigInt` | Throws a `TypeError` |
| Circular references | Throws a `TypeError` |

**Important:** JSON cloning is suitable only for simple, JSON-compatible data. It is not a universal deep-cloning solution.

#### C. Using Lodash cloneDeep()

Lodash is a JavaScript utility library that provides a `cloneDeep()` method for deep cloning supported JavaScript values.

**Installation:**

```bash
npm install lodash
```

**Example:**

```javascript
const _ = require("lodash");

const original = {
    name: "Sajal",
    address: {
        city: "Indore"
    }
};

const copy = _.cloneDeep(original);

copy.address.city = "Bhopal";

console.log(original.address.city); // Indore
console.log(copy.address.city);     // Bhopal
```

**Advantages:**
- Supports nested objects and arrays.
- Handles circular references.
- Supports many built-in JavaScript types.
- Can clone functions by reference, but does not create independent copies of their internal behavior or closure state.

**Important:** `cloneDeep()` is useful for many complex values, but it does not clone every possible JavaScript value perfectly. For example, custom class instances and special host objects can require specific handling.

### 5. Shallow Copy vs Deep Copy

| Feature | Shallow Copy | Deep Copy |
|---|---|---|
| Creates a new outer object | Yes | Yes |
| Copies top-level properties | Yes | Yes |
| Copies nested objects independently | No | Yes |
| Nested references shared | Yes | No, for supported values |
| Independent nested modifications | No | Yes |
| Performance | Generally faster | Generally slower |
| Common methods | Spread, Object.assign | structuredClone, cloneDeep |

### 6. Practical Difference: React State Management

Shallow copying is especially important when working with React state.

React applications often use immutable updates instead of directly modifying existing state objects.

**Incorrect Approach:**

```javascript
const user = {
    name: "Sajal",
    address: {
        city: "Indore"
    }
};

user.address.city = "Bhopal";
```

This directly modifies the existing object.

**Correct Approach:**

```javascript
const updatedUser = {
    ...user,
    address: {
        ...user.address,
        city: "Bhopal"
    }
};
```

Here:
- A new outer object is created.
- A new nested `address` object is created.
- The original object remains unchanged.

This is an example of a nested immutable update using shallow copies at each required level.

### 7. Common Interview Follow-up Questions

**Q1. What is the difference between shallow copy and deep copy?**

A shallow copy creates a new outer object but shares references to nested objects. A deep copy recursively creates independent copies of nested objects and arrays.

**Q2. Is the spread operator a deep copy or shallow copy?**

The spread operator creates a shallow copy. Nested objects and arrays still share their references.

**Q3. Is Object.assign() a deep copy?**

No. `Object.assign()` creates a shallow copy of the source object's own enumerable properties.

**Q4. Is `obj2 = obj1` a shallow copy?**

No. It is reference assignment. Both variables point to the same object.

**Q5. What is the problem with JSON.parse(JSON.stringify())?**

It loses or changes values that JSON cannot represent, such as functions, `undefined`, `Date` objects, `Map`, `Set`, and `BigInt`.

**Q6. What is structuredClone()?**

It is a built-in JavaScript method that creates a deep copy of supported values, including many built-in types and circular references. `structuredClone()` performs deep cloning for supported values, but it cannot clone functions, DOM nodes, and certain other values. If an object contains a function, it throws a DataCloneError. We can exclude the function during cloning and explicitly add it back if required.

**Q7. Can a shallow copy affect the original object?**

Yes. If a nested object is modified through the shallow copy, the original object is affected because both share the same nested reference.

**Q8. Does deep copy always mean better performance?**

No. Deep copying takes more processing time and memory, especially for large or complex objects. Use it only when independent nested data is required.

### 8. Quick Revision

- Reference assignment copies an object reference, not the object.
- Shallow copy creates a new outer object but shares nested references.
- Deep copy creates independent copies of nested structures.
- Spread operator and `Object.assign()` create shallow copies.
- `structuredClone()` is a built-in deep-cloning option for supported values.
- JSON stringify/parse has limitations with non-JSON values.
- Lodash provides `cloneDeep()` for many complex cloning scenarios.
- In React, use immutable updates and copy every nested level that you modify.

**One-Line Interview Answer:**

A shallow copy creates a new object but shares references to nested objects, whereas a deep copy recursively creates independent copies of nested objects so that modifications to one copy do not affect the other.

## 6. Function Statement and Function Expressions?

**Function Statement:** When a function gets created using the function keyword it is called function statement.

**_Example:_**

```javascript
function hello() {
  console.log("Welcome to javascript interview prep");
}
```

**Function Expressions:** When we assign a function to a variable it is called function expression.

**_Example:_**

```javascript
let hello = function () {
  console.log("Welcome to javascript interview prep");
};
```

## 7. Anonymous function

It is a function that does not have any name associated with it. Normally we use the function keyword before the function name to define a function in JavaScript, however, in anonymous functions in JavaScript, we use only the function keyword without the function name.
An anonymous function is not accessible after its initial creation, it can only be accessed by a variable it is stored in as a function as a value. We can pass anonymous function as an argument in another function or return an anonymous function as value from any function.

## 8. First Class Function

When we assign a function as value to a variable or pass a function as an argument to other functions or return them from another function that function is called Fist class function. So the ability to use a function as values is called first class function. They are also called First class citizens.

## 9. First Order Function

A function that does not take another function as an argument or does not return a function as result is called first order function.

## 10. Higher Order Function

A function that can accept a function as an argument or return a function as result is called Higher order function.

## 11. Pure Functions

A function that always returns the same result if the same arguments are passed. It does not depend on any state or data change during a program execution rather it only depends on its input arguments.

## 12. What Is Event Propagation, and what are three phases of event propagation?

Event Propagation is the process through which an event travels through the DOM tree.

JavaScript event propagation has three phases:

1. Capturing Phase
2. Target Phase
3. Bubbling Phase

**Event Propagation Flow:**

```text
       Document
          |
          v
        HTML
          |
          v
        Body
          |
          v
      Outer Div
          |
          v
      Inner Div
          |
          v
        Button
          |
          v
       Event Target
```

**Capturing Phase:**

The event travels from the root of the DOM tree down toward the target element.

**Target Phase:**

The event reaches the actual element where the event occurred.

**Bubbling Phase:**

The event travels upward from the target element through its ancestors.


### 1. What Is Event Capturing?

Event Capturing is the opposite of event bubbling.

In capturing, the event travels from the root element toward the target element.

To enable event capturing, we pass `true` as the third argument of `addEventListener()` or use the `capture` option.

**Example:**

```javascript
document.getElementById("outer").addEventListener(
    "click",
    () => {
        console.log("Outer Div");
    },
    true
);

document.getElementById("inner").addEventListener(
    "click",
    () => {
        console.log("Inner Div");
    },
    true
);

document.getElementById("child").addEventListener(
    "click",
    () => {
        console.log("Button");
    },
    true
);
```

**Output when the button is clicked:**

```text
Outer Div
Inner Div
Button
```

**Explanation:**

Because event capturing is enabled, the event travels from the outer div toward the button.

### 2. Event Bubbling in JavaScript

**Event Bubbling** is a behavior in JavaScript where an event triggered on a child element propagates upward through its parent elements until it reaches the root of the document.

In simple words, when we click on a nested element, its parent elements can also receive the same event.

It is like a ripple effect, where an event starts from the target element and travels upward through its ancestors.

#### How Does Event Bubbling Work?

Consider a button inside a `div`, which is inside another `div`.

When we click the button, the click event propagates in the following order:

1. Button
2. Inner div
3. Outer div
4. Body
5. HTML
6. Document

**Example:**

```html
<div id="outer">
    Outer Div

    <div id="inner">
        Inner Div

        <button id="child">
            Click Me
        </button>
    </div>
</div>
```

```javascript
document.getElementById("outer").addEventListener("click", () => {
    console.log("Outer Div Clicked");
});

document.getElementById("inner").addEventListener("click", () => {
    console.log("Inner Div Clicked");
});

document.getElementById("child").addEventListener("click", () => {
    console.log("Button Clicked");
});
```

**Output when the button is clicked:**

```text
Button Clicked
Inner Div Clicked
Outer Div Clicked
```

**Explanation:**

1. The click event occurs on the button.
2. The button's event handler executes first.
3. The event bubbles to the inner div.
4. The inner div's event handler executes.
5. The event bubbles to the outer div.
6. The outer div's event handler executes.

### 3. Difference Between Event Bubbling and Event Capturing

| Feature | Event Bubbling | Event Capturing |
|---|---|---|
| Direction | Child to parent | Parent to child |
| Execution order | Target to root | Root to target |
| Default behavior | Used by most DOM event listeners | Must be explicitly enabled |
| Third argument | `false` or omitted | `true` |
| Common usage | Event delegation | Specialized event handling |

### 4. How to Stop Event Bubbling?

JavaScript provides the `stopPropagation()` method to prevent an event from propagating further through the DOM.

**Example:**

```html
<div id="parent">
    Parent Div

    <button id="child">
        Click Me
    </button>
</div>
```

```javascript
document.getElementById("parent").addEventListener("click", () => {
    console.log("Parent Clicked");
});

document.getElementById("child").addEventListener("click", (event) => {
    console.log("Button Clicked");

    event.stopPropagation();
});
```

**Output:**

```text
Button Clicked
```

**Explanation:**

1. The button is clicked.
2. Its event handler executes.
3. `event.stopPropagation()` prevents further propagation.
4. Therefore, the parent's click handler does not execute.

**Important:** `stopPropagation()` stops propagation to other elements, but it does not stop other event listeners attached to the same element from executing.

### 5. What Is stopImmediatePropagation()?

`stopImmediatePropagation()` stops the event from propagating further and also prevents other event listeners on the same element from executing.

**Example:**

```javascript
const button = document.getElementById("child");

button.addEventListener("click", (event) => {
    console.log("First Listener");

    event.stopImmediatePropagation();
});

button.addEventListener("click", () => {
    console.log("Second Listener");
});
```

**Output:**

```text
First Listener
```

The second listener does not execute.

**Difference:**

| Method | Stops propagation to ancestors? | Stops other listeners on the same element? |
|---|---|---|
| `stopPropagation()` | Yes | No |
| `stopImmediatePropagation()` | Yes | Yes |

### 6. Event Bubbling in React

React also supports event propagation through its event system.

**Example:**

```jsx
function App() {
    const handleParentClick = () => {
        console.log("Parent Clicked");
    };

    const handleChildClick = (event) => {
        console.log("Child Clicked");

        event.stopPropagation();
    };

    return (
        <div onClick={handleParentClick}>
            <button onClick={handleChildClick}>
                Click Me
            </button>
        </div>
    );
}

export default App;
```

**Output:**

```text
Child Clicked
```

Because `event.stopPropagation()` is called in the button's handler, the parent's click handler does not execute.

**Important React concepts:**

- React uses a synthetic event system.
- React event handlers generally follow bubbling behavior.
- `onClickCapture` can be used to handle events during the capturing phase.
- `event.stopPropagation()` can stop further propagation.
- React's event system has implementation details that differ from native DOM listeners, so don't assume every native DOM propagation detail is identical.

### 7. What Is Event Delegation?

**Event Delegation** is a technique where we attach a single event listener to a parent element instead of attaching separate listeners to multiple child elements.

It works because of event bubbling.

**Example:**

```html
<ul id="parent">
    <li>Apple</li>
    <li>Banana</li>
    <li>Mango</li>
    <li>Orange</li>
</ul>
```

```javascript
document.getElementById("parent").addEventListener("click", (event) => {
    if (event.target.matches("li")) {
        console.log("Selected:", event.target.textContent);
    }
});
```

**Output when Banana is clicked:**

```text
Selected: Banana
```

**Explanation:**

1. We attach only one click listener to the `ul`.
2. When an `li` is clicked, the click event bubbles up to the `ul`.
3. We use `event.target` to identify the actual clicked element.
4. We check whether the clicked element is an `li`.
5. If it is, we handle the event.

**Reactjs Example:**

```jsx
function ButtonList({ items }) {
  const handleClick = (event) => {
    if (event.target.tagName !== "BUTTON") return;

    const id = event.target.dataset.id;
    const name = event.target.dataset.name;
    alert(`Clicked: ${name} (id: ${id})`);
  };

  return (
    <div onClick={handleClick}>
      {items.map((item) => (
        <button key={item.id} data-id={item.id} data-name={item.name}>
          {item.name}
        </button>
      ))}
    </div>
  );
}
```

**Advantages of Event Delegation:**

- Reduces the number of event listeners.
- Improves memory efficiency in lists with many elements.
- Works with dynamically added child elements.
- Makes event handling easier to maintain.

### 8. Difference Between event.target and event.currentTarget

These two properties are very important when working with event bubbling and delegation.

- **event.target:** The element where the event originally occurred.
- **event.currentTarget:** The element whose event listener is currently executing.

**Example:**

```html
<div id="parent">
    <button id="child">Click Me</button>
</div>
```

```javascript
document.getElementById("parent").addEventListener("click", (event) => {
    console.log("Target:", event.target.id);
    console.log("Current Target:", event.currentTarget.id);
});
```

**Output when the button is clicked:**

```text
Target: child
Current Target: parent
```

**Explanation:**

- The button is the original event target.
- The parent is currently executing the event handler.

### 9. Common Interview Follow-up Questions

**Q1. What is event capturing?**

Event capturing is the process in which an event travels from the root of the DOM tree toward the target element.

**Q2. What is event bubbling?**

Event bubbling is the process in which an event triggered on a child element propagates upward through its parent elements. It can be controlled using `stopPropagation()`, this will stop the event from propagating to any of the ancestor elements.


**Q3. How can we stop event bubbling?**

We can use `event.stopPropagation()` to prevent an event from propagating further.

**Q4. What is the difference between preventDefault() and stopPropagation()?**

- `preventDefault()` prevents the browser's default action associated with an event.
- `stopPropagation()` prevents the event from propagating to other elements.

Example:

```javascript
document.querySelector("a").addEventListener("click", (event) => {
    event.preventDefault();

    console.log("Default navigation prevented");
});
```

**Q5. What is event delegation?**

Event delegation is a technique where we attach one event listener to a parent element and handle events from its child elements using event bubbling.

**Q6. What is the difference between event.target and event.currentTarget?**

- `event.target` identifies the original event target.
- `event.currentTarget` identifies the element whose listener is currently executing.

**Q7. Does every JavaScript event support bubbling?**

No. Not every event bubbles. For example, `focus` and `blur` do not bubble in the native DOM. Their alternatives `focusin` and `focusout` do bubble.

### 11. Quick Revision

- Event bubbling means child-to-parent event propagation.
- Event capturing means parent-to-child event propagation.
- Event propagation has three phases: capturing, target, and bubbling.
- `stopPropagation()` stops further propagation.
- `stopImmediatePropagation()` also stops other listeners on the same element.
- Event delegation uses bubbling to handle child events through a parent listener.
- `event.target` identifies the original event target.
- `event.currentTarget` identifies the element currently executing the handler.
- `preventDefault()` prevents the browser's default action; it does not stop bubbling.

## 13. Debouncing

**Debouncing** is a technique used to control how frequently a function gets executed. It is particularly useful when handling events that may trigger frequently, such as keyboard inputs, scrolling, resizing, and mouse movements.

Debouncing ensures that a function is executed only after a specified period of inactivity since the last event occurrence.

**In simple words:** No matter how many times a user triggers an event, the attached function will execute only once after the user stops triggering that event for the specified amount of time.

### How does Debouncing work?

To implement debouncing, we use a timer to delay the execution of a function.

1. When an event occurs, a timer is started.
2. If the same event occurs again before the timer expires, the previous timer is cancelled.
3. A new timer is started with the same delay.
4. This process continues until the user stops triggering the event.
5. Once the specified delay passes without another event, the function executes.

### Example: Search Input

Imagine a search input where a user types `JavaScript`.

Without debouncing, an API request might be triggered for every keystroke.

With debouncing (e.g., 500ms), the API request is triggered only after the user stops typing for 500 milliseconds.

### JavaScript Implementation

```javascript
function debounce(callback, delay) {
  let timer;

  return function (...args) {
    clearTimeout(timer);

    timer = setTimeout(() => {
      callback.apply(this, args);
    }, delay);
  };
}

// Example usage
function searchUsers(event) {
  console.log("Searching for:", event.target.value);
}

const debouncedSearch = debounce(searchUsers, 500);

document
  .getElementById("search")
  .addEventListener("input", debouncedSearch);
```

### Real-World Use Cases

- **Search functionality:** Trigger API requests only after the user stops typing.
- **Window resizing:** Execute resize calculations after resizing stops.
- **Autocomplete:** Fetch suggestions after the user finishes typing.
- **Form validation:** Validate input after the user pauses typing.

### Advantages of Debouncing

- Reduces unnecessary function executions.
- Minimizes unnecessary API requests.
- Improves application performance.
- Reduces unnecessary server load.

## 14. Throttling

**Throttling** is a technique used to control how frequently a function is executed. No matter how many times a user triggers an event, the attached function will execute at most once within a specified time interval.

In simple words, throttling ensures that a function is not executed more frequently than the specified time limit, even if the event is triggered continuously.

### How does Throttling work?

1. When an event occurs for the first time, the function executes immediately.
2. A timer or timestamp is used to track the execution interval.
3. If another event occurs before the specified interval expires, the function execution is skipped.
4. Once the interval expires, the function can execute again when the next event occurs.

### Example: Window Scroll Event

Imagine a user continuously scrolling a webpage.

Without throttling, a scroll event handler might execute hundreds of times.

With throttling (e.g., 1000ms), the function executes at most once per second, even if the user continues scrolling.

### JavaScript Implementation

```javascript
function throttle(callback, delay) {
  let lastExecution = 0;

  return function (...args) {
    const now = Date.now();

    if (now - lastExecution >= delay) {
      lastExecution = now;
      callback.apply(this, args);
    }
  };
}

// Example usage
function handleScroll() {
  console.log("Scroll event executed!");
}

const throttledScroll = throttle(handleScroll, 1000);

window.addEventListener("scroll", throttledScroll);
```

### Real-World Use Cases

- **Scroll events:** Limit how frequently scroll-related calculations execute.
- **Mouse movements:** Avoid excessive processing during mouse movement.
- **Window resizing:** Limit resize handler execution frequency.
- **API requests:** Prevent repeated requests from being triggered too frequently.
- **Button clicks:** Prevent users from triggering an action repeatedly within a short interval.

### Advantages of Throttling

- Controls function execution frequency.
- Reduces unnecessary processing.
- Improves application performance.
- Helps prevent excessive event handling.

## 15. Memoization

**Memoization** is an optimization technique used to improve a function's performance by storing (caching) the results of previously computed function calls.

The arguments passed to the function are used as cache keys. When the function is called again with the same arguments, instead of executing the calculation again, it returns the previously stored result directly from the cache.

If the result is not available in the cache, the function performs the calculation, stores the result, and returns it.

### How does Memoization work?

1. A cache object or data structure is created to store previously calculated results.
2. When a function is called, its arguments are used to generate a cache key.
3. The function checks whether the result for that key already exists in the cache.
4. If the result exists, it returns the cached result without performing the calculation again.
5. If the result does not exist, it performs the calculation, stores the result in the cache, and returns it.

### JavaScript Implementation

**Example: Memoization with a simple function**

```javascript
function memoize(callback) {
  const cache = new Map();

  return function (...args) {
    const key = JSON.stringify(args);

    if (cache.has(key)) {
      console.log("Fetching from cache");
      return cache.get(key);
    }

    console.log("Calculating result");

    const result = callback.apply(this, args);

    cache.set(key, result);

    return result;
  };
}

function add(a, b) {
  return a + b;
}

const memoizedAdd = memoize(add);

console.log(memoizedAdd(10, 20)); // Calculating result
// 30

console.log(memoizedAdd(10, 20)); // Fetching from cache
// 30

console.log(memoizedAdd(5, 10)); // Calculating result
// 15
```

### Real-World Use Cases

- **Expensive calculations:** Avoid repeating complex mathematical operations.
- **Recursive functions:** Optimize recursive calculations such as Fibonacci.
- **API/data processing:** Cache results of expensive computations when the data and cache validity allow it.
- **React applications:** Use `useMemo` to cache calculated values between renders when dependencies haven't changed.
- **Dynamic programming:** Store previously computed subproblem results to avoid redundant calculations.

### Advantages of Memoization

- Avoids redundant calculations.
- Improves performance for repeated function calls with identical inputs.
- Reduces unnecessary computational work.
- Particularly useful for expensive and recursive computations.

### Limitations of Memoization

- Requires additional memory to store cached results.
- Cache invalidation can become challenging when underlying data changes.
- Not useful for functions that rarely receive the same inputs.
- Functions with side effects or changing external dependencies should not be memoized without careful consideration.

## 16. Ways to create function

- Function Declaration
- Function Expression
- Arrow Function
- Generator Function

## 17. Arrow functions advantages

- Allows us to write shorter function syntax.

```javascript
// Traditional Function
function myFunc1() {
  return "Hello, World!";
}
console.log(myFunc1());

// Arrow Function
const myFunc2 = () => {
  return "Hello, World!";
};

console.log(myFunc2());
```

- If a function has only one statement and the statement returns a value, we can remove the brackets and the return keyword.

```javascript
// Traditional arrow function
const add = (a, b) => {
  return a + b;
};

// Shorter arrow function
const addNumbers = (a, b) => a + b;

console.log(addNumbers(10, 20)); // 30
```

- If we have only one parameter, we can skip the parentheses as well.

```javascript
// With parentheses
const square = (num) => num * num;

// Without parentheses
const squareNumber = (num) => num * num;

console.log(squareNumber(5)); // 25
```

- We can use the arrow function as a callback function.

```javascript
const numbers = [1, 2, 3, 4, 5];

const squares = numbers.map((num) => num * num);

console.log(squares);
// [1, 4, 9, 16, 25]
```

## 18. Function Currying

**Function Currying** is a technique in JavaScript in which a function that accepts multiple arguments is transformed into a sequence (chain) of functions, where each function takes one argument at a time.

In simple words, instead of passing all arguments to a function at once, we pass them one by one through a chain of function calls.

### Example

**1. Normal Function**

```javascript
function sum(a, b) {
  return a + b;
}

console.log(sum(1, 2)); // 3
```

**2. Curried Function**

```javascript
function currySum(a) {
  return function (b) {
    return a + b;
  };
}

console.log(currySum(1)(2)); // 3
```

Here:
- `currySum(1)` receives the first argument and returns another function.
- The returned function receives the second argument.
- Once all required arguments are received, the final function returns the result.

### How does Function Currying work?

1. The parent function receives the first argument.
2. It returns another function that accepts the next argument.
3. This process continues until all required arguments are received.
4. The final function performs the operation and returns the expected result.

### Currying with Multiple Arguments

```javascript
function multiply(a) {
  return function (b) {
    return function (c) {
      return a * b * c;
    };
  };
}

console.log(multiply(2)(3)(4)); // 24
```

### Using Arrow Functions

We can also implement currying using arrow functions:

```javascript
const multiply = (a) => (b) => (c) => a * b * c;

console.log(multiply(2)(3)(4)); // 24
```

### Uses of Function Currying

- **Higher-Order Functions:** Currying creates functions that return other functions, making it useful when working with higher-order functions.
- **Reusability:** Allows us to create reusable functions with some arguments already provided.
- **Partial Application:** Helps create specialized functions by fixing some arguments in advance.
- **Function Composition:** Makes it easier to combine small, reusable functions.
- **Avoiding Repetition:** Allows us to configure a function once and reuse it with different inputs.

### Practical Example: Creating Reusable Functions

```javascript
function calculateDiscount(discount) {
  return function (price) {
    return price - (price * discount) / 100;
  };
}

const tenPercentDiscount = calculateDiscount(10);
const twentyPercentDiscount = calculateDiscount(20);

console.log(tenPercentDiscount(1000));  // 900
console.log(twentyPercentDiscount(1000)); // 800
console.log(tenPercentDiscount(2000));  // 1800
```

Here, we create reusable discount functions by fixing the discount percentage in advance.


## 19. Prototype and Prototype Chaining

### 1. What is a Prototype?

A **Prototype** is an object from which another object can inherit properties and methods.

In JavaScript, objects can inherit properties and methods from other objects through a mechanism called **Prototypal Inheritance**.

A prototype acts like a shared object containing properties and methods that can be accessed by other objects.

Every ordinary JavaScript object has an internal prototype link (`[[Prototype]]`), which points to another object or `null`.

We can access an object's prototype using:

```javascript
Object.getPrototypeOf(obj);
```

We can also use `__proto__` to access the prototype, but `Object.getPrototypeOf()` is preferred.

### 2. What is Prototype Chaining?

**Prototype Chaining** is the mechanism through which JavaScript searches for a property or method in an object and, if it cannot find it, continues searching through its prototype and subsequent prototypes.

When we try to access a property or method:

1. JavaScript first checks whether the property exists on the object itself.
2. If it doesn't exist, JavaScript checks the object's prototype.
3. If it still doesn't find the property, it continues searching through the prototype's prototype.
4. This process continues until the property is found or the end of the chain (`null`) is reached.
5. If the property is not found, JavaScript returns `undefined`.

### 3. Example of Prototype Chaining

```javascript
const parent = {
  name: "Parent",
  greet() {
    return "Hello from Parent";
  }
};

const child = {
  age: 25
};

// Set parent as the prototype of child
Object.setPrototypeOf(child, parent);

console.log(child.age);   // 25 (own property)
console.log(child.name);  // Parent (inherited property)
console.log(child.greet()); // Hello from Parent
```

Here:
- `child` has its own property `age`.
- `parent` has the property `name` and method `greet()`.
- `child` inherits properties and methods from `parent` through its prototype link.

### 4. Understanding the Prototype Chain

```text
child object
    |
    | [[Prototype]]
    v
parent object
    |
    | [[Prototype]]
    v
Object.prototype
    |
    | [[Prototype]]
    v
null
```

For example:

```javascript
console.log(child.toString());
```

JavaScript doesn't find `toString()` directly on `child` or `parent`, so it continues searching and finds it in `Object.prototype`.

### 5. Prototype in Constructor Functions

Before ES6 classes were introduced, constructor functions were commonly used to create objects with shared methods.

```javascript
function Person(name, age) {
  this.name = name;
  this.age = age;
}

// Adding a shared method to the prototype
Person.prototype.greet = function () {
  return `Hello, I am ${this.name}`;
};

const person1 = new Person("John", 25);
const person2 = new Person("Alex", 30);

console.log(person1.greet()); // Hello, I am John
console.log(person2.greet()); // Hello, I am Alex

console.log(person1.greet === person2.greet); // true
```

Here:
- `Person` is a constructor function.
- `Person.prototype` is the prototype object used for instances created with `new Person()`.
- Both `person1` and `person2` inherit the `greet()` method.
- The method is shared instead of being recreated for every instance.

### 6. Uses and Advantages of Prototypes

- **Code Reusability:** Multiple objects can share the same methods.
- **Memory Efficiency:** Shared methods don't need to be recreated for every object.
- **Inheritance:** Objects can inherit properties and methods from other objects.
- **Dynamic Behavior:** Properties and methods can be added to prototype objects and become available to objects linked to them.

## 20. Strict Mode

**Strict Mode** is a feature introduced in ECMAScript 5 (ES5) that enables stricter parsing and error handling in JavaScript.

It helps developers write cleaner, safer, and more reliable JavaScript code by eliminating certain silent errors and preventing the use of some unsafe JavaScript features.

To enable Strict Mode, we use the `"use strict"` directive at the beginning of a JavaScript file or function.

### 1. How to Enable Strict Mode?

**A. Strict Mode for an Entire JavaScript File**

```javascript
"use strict";

x = 10; // ReferenceError: x is not defined
```

Without Strict Mode, assigning a value to an undeclared variable in a classic non-strict script would create a global variable.

**B. Strict Mode for a Specific Function**

```javascript
function calculate() {
  "use strict";

  x = 10; // ReferenceError
}

calculate();
```

Here, Strict Mode applies only inside the `calculate()` function.

### 2. Features of Strict Mode

**1. Prevents Accidental Global Variables**

In Strict Mode, assigning a value to an undeclared variable throws a ReferenceError.

```javascript
"use strict";

name = "John"; // ReferenceError
```

**2. Prevents Duplicate Parameter Names**

Strict Mode doesn't allow duplicate parameter names in ordinary function declarations.

```javascript
"use strict";

function sum(a, a) {
  return a + a;
}

// SyntaxError
```

**3. Prevents Deleting Variables and Functions**

Deleting a variable, function, or non-configurable property using the `delete` operator throws an error.

```javascript
"use strict";

let age = 25;

delete age; // SyntaxError
```

**4. `this` Does Not Refer to the Global Object in Regular Functions**

In a regular function, `this` is `undefined` when called without an explicit receiver.

```javascript
"use strict";

function show() {
  console.log(this);
}

show(); // undefined
```

Without Strict Mode, a regular function call in a classic browser script generally binds `this` to the global object.

**5. Prevents Writing to Read-Only Properties**

```javascript
"use strict";

const user = {};

Object.defineProperty(user, "name", {
  value: "John",
  writable: false
});

user.name = "Alex"; // TypeError
```

**6. Prevents Using Reserved or Restricted Identifiers**

Some identifiers, such as `eval` and `arguments`, cannot be used as variable or function parameter names in Strict Mode.

### 3. Advantages of Strict Mode

- Helps identify coding mistakes.
- Prevents accidental global variables.
- Makes debugging easier by converting certain silent failures into errors.
- Improves code reliability and maintainability.
- Prevents the use of some deprecated or unsafe JavaScript features.

### 4. Is Strict Mode Enabled by Default?

- In traditional JavaScript scripts, Strict Mode is not enabled by default.
- In JavaScript ES modules, Strict Mode is enabled automatically.
- JavaScript class bodies also execute in Strict Mode automatically.

For example:

```javascript
// ES Module
export function test() {
  console.log(this); // undefined when called as test()
}
```

**Key Takeaway:** Strict Mode enables stricter JavaScript behavior by preventing certain unsafe operations, eliminating silent errors, and helping developers write more reliable code.

## 21. Scope in JavaScript

**Scope** refers to the area or region of a program where variables and functions are accessible.

In JavaScript, scope determines the visibility and accessibility of variables, functions, and objects throughout the code.

In simple words, scope defines where we can access a particular variable or function in our program.

### 1. Types of Scope in JavaScript

JavaScript has four commonly discussed types of scope:

1. Global Scope
2. Function Scope
3. Block Scope
4. Module Scope

### A. Global Scope

A variable or function declared outside all functions and blocks belongs to the global scope and can generally be accessed throughout its script.

```javascript
var name = "John";

function greet() {
  console.log(name);
}

greet(); // John
console.log(name); // John
```

Here, `name` is declared globally, so it can be accessed inside and outside the function.

### B. Function Scope

Variables declared using `var`, `let`, and `const` inside a function are accessible only within that function and its nested scopes.

```javascript
function greet() {
  var name = "John";
  let age = 25;
  const city = "Indore";

  console.log(name, age, city);
}

greet();

// console.log(name); // ReferenceError
// console.log(age);  // ReferenceError
// console.log(city); // ReferenceError
```

Here, all three variables are accessible only inside the function.

### C. Block Scope

A block is a section of code enclosed within curly braces `{}`.

Variables declared using `let` and `const` inside a block are accessible only within that block.

```javascript
{
  let name = "John";
  const age = 25;
  var city = "Indore";

  console.log(name); // John
  console.log(age);  // 25
}

console.log(city); // Indore

// console.log(name); // ReferenceError
// console.log(age);  // ReferenceError
```

Here:
- `let` and `const` follow block scope.
- `var` does not follow block scope, so `city` remains accessible outside the block (within its enclosing function or global scope).

### D. Module Scope

Variables and functions declared at the top level of an ES module are scoped to that module.

They are not automatically available globally or in other modules.

```javascript
// user.js

const username = "John";

export function getUser() {
  return username;
}
```

```javascript
// app.js

import { getUser } from "./user.js";

console.log(getUser()); // John

// console.log(username); // ReferenceError
```

Here, `username` belongs to the scope of `user.js`. Other modules can access it only if it is explicitly exported and imported.

### 2. Scope Chain

**Scope Chain** is the mechanism JavaScript uses to find variables in the current scope and its outer lexical scopes.

When JavaScript cannot find a variable in the current scope, it searches in the outer scope. This continues until the variable is found or the global scope is reached.

```javascript
const name = "Global";

function outer() {
  const age = 25;

  function inner() {
    const city = "Indore";

    console.log(city); // Indore
    console.log(age);  // 25
    console.log(name); // Global
  }

  inner();
}

outer();
```

Here, the `inner()` function can access:
- Its own variable `city`.
- Its outer function's variable `age`.
- The global variable `name`.

### 3. Lexical Scope

**Lexical Scope** means that the accessibility of variables is determined by where functions and blocks are written in the source code, not where they are called.

```javascript
const name = "John";

function outer() {
  const age = 25;

  function inner() {
    console.log(name);
    console.log(age);
  }

  inner();
}

outer();
```

The `inner()` function can access variables from its outer lexical environment because it is defined inside `outer()`.

### 4. Advantages of Scope

- **Data Protection:** Prevents variables from being accessed unnecessarily outside their intended region.
- **Avoids Naming Conflicts:** Different functions and blocks can use variables with the same name.
- **Code Organization:** Helps organize code into smaller, manageable sections.
- **Maintainability:** Makes applications easier to understand and maintain.

**Key Takeaway:** Scope determines where variables and functions can be accessed. JavaScript uses lexical scoping, meaning the scope of a variable is determined by its position in the source code.


## 22. Local Storage vs Session Storage

Both Local Storage and Session Storage are browser storage mechanisms provided by the Web Storage API. They allow developers to store data in key-value pairs in the user's browser.

The main difference between them is how long the data persists and how widely it is accessible.

### 1. Local Storage

**Local Storage** allows us to store data in the browser that persists even after the browser is closed or the system is restarted.

The data remains available until it is explicitly removed by the user or application.

**Example:**

```javascript
// Store data
localStorage.setItem("username", "John");

// Retrieve data
const username = localStorage.getItem("username");

console.log(username); // John

// Remove specific item
localStorage.removeItem("username");

// Clear all local storage data for this origin
localStorage.clear();
```

**Real-world use cases:**
- Remembering user preferences such as theme (light/dark mode).
- Saving language preferences.
- Storing non-sensitive application settings.
- Persisting shopping cart data between visits.

### 2. Session Storage

**Session Storage** allows us to store data for the duration of a particular browser tab's page session.

The data generally remains available even after refreshing or navigating within that tab, but is cleared when that tab or window session ends.

Each browser tab has its own separate session storage area.

**Example:**

```javascript
// Store data
sessionStorage.setItem("username", "John");

// Retrieve data
const username = sessionStorage.getItem("username");

console.log(username); // John

// Remove specific item
sessionStorage.removeItem("username");

// Clear all session storage data for this origin
sessionStorage.clear();
```

**Real-world use cases:**
- Temporarily storing form data.
- Maintaining temporary filters and search states.
- Storing multi-step form progress.
- Maintaining temporary tab-specific application state.

### 3. Difference Between Local Storage and Session Storage

| Feature | Local Storage | Session Storage |
|---|---|---|
| Data lifetime | Until explicitly removed | Until the page session ends |
| Browser restart | Data persists | Normally cleared when the session ends |
| Tab sharing | Shared between same-origin tabs | Separate for each tab |
| Storage capacity | Usually around 5–10 MB | Usually around 5–10 MB |
| Data format | Strings | Strings |
| API | `localStorage` | `sessionStorage` |
| Expiration | No built-in expiration | Ends with the tab session |

Storage limits vary by browser.

### Important Points

**A. Both store data as strings.**

If we want to store an object or array, we need to use `JSON.stringify()` and `JSON.parse()`.

```javascript
const user = {
  name: "John",
  age: 25
};

// Store object
localStorage.setItem("user", JSON.stringify(user));

// Retrieve object
const storedUser = JSON.parse(
  localStorage.getItem("user")
);

console.log(storedUser.name); // John
```

**B. Both are synchronous.**

Reading and writing data using Local Storage and Session Storage happens synchronously, so avoid storing large amounts of data or performing frequent operations that could block the main thread.

**C. Both follow the same-origin policy.**

Data stored by one origin cannot normally be accessed by another origin.

**D. Neither is suitable for sensitive information.**

Avoid storing passwords, authentication secrets, or sensitive personal information in browser storage because JavaScript running on the page can access it, including injected scripts in an XSS attack.

## 23. Callback Hell in JavaScript

**Callback Hell** is a situation in JavaScript where multiple callback functions are nested inside one another, making the code difficult to read, understand, debug, and maintain.

It is also known as the **Pyramid of Doom** because deeply nested callbacks create a pyramid-like structure in the code.

Callback hell commonly occurs when multiple asynchronous operations depend on the results of previous operations.

### 1. What Is a Callback?

A callback is a function passed as an argument to another function, which is then invoked by that function.

**Example:**

```javascript
function greet(name, callback) {
    console.log("Hello " + name);

    callback();
}

function sayGoodbye() {
    console.log("Goodbye!");
}

greet("Sajal", sayGoodbye);
```

**Output:**

```text
Hello Sajal
Goodbye!
```

Here, `sayGoodbye` is passed as a callback to the `greet` function.

### 2. How Does Callback Hell Occur?

Imagine an application that performs the following operations:

1. Get user details from an API.
2. Get the user's orders.
3. Get the details of the first order.
4. Process the payment.
5. Send a confirmation email.

Each operation depends on the result of the previous operation.

When callbacks are used to handle these dependencies, they can become deeply nested.

**Example:**

```javascript
getUser(userId, function (user) {

    getOrders(user.id, function (orders) {

        getOrderDetails(orders[0].id, function (orderDetails) {

            processPayment(orderDetails, function (payment) {

                sendEmail(payment, function (response) {

                    console.log("Order completed successfully");

                });

            });

        });

    });

});
```

**Why is this called Callback Hell?**

- Multiple callbacks are nested inside one another.
- The code becomes difficult to read.
- Error handling becomes complicated.
- Debugging becomes harder.
- Maintaining and extending the code becomes difficult.

This deeply nested structure is called the Pyramid of Doom.

### 3. Problems with Callback Hell

1. **Poor Readability:** Deeply nested callbacks make code difficult to understand.
2. **Difficult Debugging:** Finding errors across multiple callback levels becomes complicated.
3. **Complex Error Handling:** Every asynchronous operation may require its own error handling.
4. **Difficult Maintenance:** Modifying one operation can make the nested structure harder to manage.
5. **Inversion of Control:** We pass control of executing our callback to another function or API, which may introduce reliability concerns if that API behaves unexpectedly.

### 4. How to Avoid Callback Hell?

JavaScript provides several approaches to manage asynchronous operations more cleanly.

#### A. Using Named Functions

One simple approach is to move nested callback logic into separate named functions.

**Example:**

```javascript
function handleEmail(response) {
    console.log("Order completed successfully");
}

function handlePayment(orderDetails) {
    processPayment(orderDetails, handleEmail);
}

function handleOrderDetails(orders) {
    getOrderDetails(orders[0].id, handlePayment);
}

function handleUser(user) {
    getOrders(user.id, handleOrderDetails);
}

getUser(userId, handleUser);
```

**Advantages:**

- Reduces nesting.
- Improves readability.
- Makes individual functions easier to test and maintain.

However, callbacks are still being used, so this does not eliminate every callback-related problem.

#### B. Using Promises

A Promise is an object representing the eventual completion or failure of an asynchronous operation.

Promises help avoid deeply nested callbacks by using `.then()` to chain asynchronous operations.

**Example:**

```javascript
getUser(userId)
    .then(user => getOrders(user.id))
    .then(orders => getOrderDetails(orders[0].id))
    .then(orderDetails => processPayment(orderDetails))
    .then(payment => sendEmail(payment))
    .then(() => {
        console.log("Order completed successfully");
    })
    .catch(error => {
        console.log("Error:", error);
    });
```

**Advantages:**

- Reduces callback nesting.
- Provides a cleaner asynchronous flow.
- Centralizes error handling using `.catch()`.
- Supports Promise chaining.

**How does Promise chaining work?**

- `.then()` handles a fulfilled Promise and can return another Promise.
- The next `.then()` waits for that Promise to settle.
- `.catch()` handles rejection from the chain when it is not handled earlier.

#### C. Using Async/Await

Async/Await is a modern JavaScript syntax built on top of Promises.

It allows us to write asynchronous code in a style that looks similar to synchronous code.

**Example:**

```javascript
async function completeOrder(userId) {
    try {
        const user = await getUser(userId);

        const orders = await getOrders(user.id);

        const orderDetails = await getOrderDetails(orders[0].id);

        const payment = await processPayment(orderDetails);

        await sendEmail(payment);

        console.log("Order completed successfully");

    } catch (error) {
        console.log("Error:", error);
    }
}

completeOrder(userId);
```

**Advantages:**

- Improves readability.
- Avoids deeply nested callback structures.
- Makes sequential asynchronous operations easier to understand.
- Allows error handling using `try...catch`.
- Makes debugging easier in many situations.

### 5. Callback vs Promise vs Async/Await

| Feature | Callback | Promise | Async/Await |
|---|---|---|---|
| Basic concept | Function passed to another function | Object representing an eventual result | Syntax built on Promises |
| Readability | Can become difficult with nesting | Better with chaining | Generally easier to read |
| Error handling | Often handled through callback conventions | `.catch()` | `try...catch` |
| Nesting | Can become deeply nested | Uses chaining | Uses sequential-looking code |
| Chaining | Requires manual nesting or composition | Supported | Supported through `await` |
| Execution | Depends on the function invoking it | Uses Promise settlement | Awaits Promise settlement |

### 6. Important: Does Async/Await Make Code Synchronous?

No.

Although async/await makes asynchronous code look synchronous, it does not make the underlying asynchronous operations synchronous.

**Example:**

```javascript
async function getData() {
    console.log("Start");

    await new Promise(resolve => setTimeout(resolve, 2000));

    console.log("Data received");
}

console.log("Before");

getData();

console.log("After");
```

**Output:**

```text
Before
Start
After
Data received
```

**Explanation:**

1. `getData()` starts executing.
2. It prints `Start`.
3. Execution pauses inside `getData()` at `await`.
4. The main execution continues and prints `After`.
5. After approximately two seconds, the Promise resolves.
6. The remaining code inside `getData()` executes and prints `Data received`.

**Important:** `await` pauses the execution of its surrounding async function, not the entire JavaScript thread.

### 7. Sequential vs Parallel Execution Using Async/Await

Another important point: using multiple `await` statements one after another executes independent operations sequentially.

**Sequential Execution:**

```javascript
async function fetchData() {
    const users = await fetchUsers();

    const products = await fetchProducts();

    console.log(users, products);
}
```

Here, `fetchProducts()` starts only after `fetchUsers()` resolves.

**Parallel Execution:**

```javascript
async function fetchData() {
    const [users, products] = await Promise.all([
        fetchUsers(),
        fetchProducts()
    ]);

    console.log(users, products);
}
```

Here, both operations are started without waiting for one another, and `Promise.all()` waits for both to fulfill.

Use parallel execution when operations are independent of each other.

### 8. Common Interview Follow-up Questions

**Q1. How can we avoid callback hell?**

We can use named functions to reduce nesting, Promises for chaining asynchronous operations, and async/await for cleaner asynchronous code.

**Q2. Are callbacks always asynchronous?**

No. Callbacks can be synchronous or asynchronous depending on how and when the function invokes them.

**Example of a synchronous callback:**

```javascript
[1, 2, 3].forEach(function (number) {
    console.log(number);
});
```

**Example of an asynchronous callback:**

```javascript
setTimeout(function () {
    console.log("Executed later");
}, 1000);
```

**Q3. Is async/await an alternative to Promises?**

Async/await is built on top of Promises. It provides a cleaner syntax for working with Promise-based asynchronous operations.

**Q4. Can we use try...catch with Promises?**

Yes, when using `await` inside an async function.

```javascript
async function getData() {
    try {
        const response = await fetch("/api/users");

        const data = await response.json();

        console.log(data);
    } catch (error) {
        console.log(error);
    }
}
```

**Q5. Does using Promises completely eliminate callbacks?**

No. Promises themselves use callback functions internally through methods such as `.then()`, `.catch()`, and `.finally()`. They help organize asynchronous code and avoid deeply nested callback structures.

### 9. Quick Revision

- Callback is a function passed as an argument to another function.
- Callback hell occurs when multiple callbacks are deeply nested.
- Callback hell is also called the Pyramid of Doom.
- It commonly occurs in dependent asynchronous operations.
- Named functions can reduce callback nesting.
- Promises help manage asynchronous operations through chaining.
- Async/await provides cleaner syntax for working with Promises.
- `try...catch` can be used for error handling with async/await.
- Async/await does not make asynchronous operations synchronous.
- `Promise.all()` can run independent Promise-based operations concurrently.

## 24. call(), apply() and bind() Methods in JavaScript (Function Borrowing)

In JavaScript, `call()`, `apply()`, and `bind()` are methods available on functions that allow us to explicitly control the value of `this` when executing a function.

These methods are commonly used for **Function Borrowing**, where one object borrows and uses a method belonging to another object.

### 1. What Is Function Borrowing?

Function Borrowing is a technique in JavaScript where an object uses a method belonging to another object without creating a duplicate method.

We can achieve this using `call()`, `apply()`, and `bind()`.

**Example:**

```javascript
const user1 = {
    name: "Sajal",
    age: 24,

    greet: function () {
        console.log(`Hello, my name is ${this.name}`);
    }
};

const user2 = {
    name: "Rahul",
    age: 26
};

user1.greet();
user1.greet.call(user2);
```

**Output:**

```text
Hello, my name is Sajal
Hello, my name is Rahul
```

**Explanation:**

1. `greet()` is a method belonging to `user1`.
2. We call `greet()` normally, so `this` refers to `user1`.
3. Using `call(user2)`, we borrow the `greet()` method and execute it with `user2` as `this`.
4. Therefore, the same method accesses `user2.name`.

### 2. What Is the call() Method?

The `call()` method invokes a function immediately and allows us to explicitly set the value of `this`.

Additional arguments are passed individually.

**Syntax:**

```javascript
functionName.call(thisArg, arg1, arg2, ...);
```

**Example:**

```javascript
function introduce(city, country) {
    console.log(
        `My name is ${this.name}, I live in ${city}, ${country}`
    );
}

const user = {
    name: "Sajal"
};

introduce.call(user, "Indore", "India");
```

**Output:**

```text
My name is Sajal, I live in Indore, India
```

**Explanation:**

- `user` is passed as the first argument, so `this` refers to `user`.
- `"Indore"` and `"India"` are passed as individual arguments.
- The function executes immediately.

### 3. What Is the apply() Method?

The `apply()` method works similarly to `call()`.

It invokes a function immediately and allows us to explicitly set the value of `this`.

The main difference is that additional arguments are passed as an array or array-like object.

**Syntax:**

```javascript
functionName.apply(thisArg, [arg1, arg2, ...]);
```

**Example:**

```javascript
function introduce(city, country) {
    console.log(
        `My name is ${this.name}, I live in ${city}, ${country}`
    );
}

const user = {
    name: "Sajal"
};

introduce.apply(user, ["Indore", "India"]);
```

**Output:**

```text
My name is Sajal, I live in Indore, India
```

**Explanation:**

- `user` is passed as the first argument, so `this` refers to `user`.
- The remaining arguments are passed together as an array.
- The function executes immediately.

### 4. What Is the bind() Method?

The `bind()` method creates and returns a new function with a permanently bound `this` value.

Unlike `call()` and `apply()`, it does not execute the function immediately.

We need to invoke the returned function separately.

**Syntax:**

```javascript
const newFunction = functionName.bind(thisArg, arg1, arg2, ...);
```

**Example:**

```javascript
const user = {
    name: "Sajal"
};

function introduce(city, country) {
    console.log(
        `My name is ${this.name}, I live in ${city}, ${country}`
    );
}

const newFunction = introduce.bind(user, "Indore");

newFunction("India");
```

**Output:**

```text
My name is Sajal, I live in Indore, India
```

**Explanation:**

1. `bind()` creates a new function.
2. It binds `this` to the `user` object.
3. `"Indore"` is provided as the first argument in advance.
4. The returned function is stored in `newFunction`.
5. When `newFunction("India")` is called, the original function executes.

### 5. Difference Between call(), apply() and bind()

| Feature | call() | apply() | bind() |
|---|---|---|---|
| Purpose | Sets `this` and invokes function | Sets `this` and invokes function | Creates a new function with bound `this` |
| Execution | Immediately | Immediately | Later, when returned function is invoked |
| Arguments | Individually | Array or array-like object | Individually, optionally partially applied |
| Returns | Function's return value | Function's return value | A new bound function |
| Common use | Function borrowing | Function borrowing | Preserving `this` for later execution |

### 6. Real-World Example: Function Borrowing

Suppose we have two objects with similar functionality, but only one object contains the method.

Instead of duplicating the method, we can borrow it.

```javascript
const employee1 = {
    name: "Sajal",
    salary: 50000,

    getDetails: function (department, company) {
        console.log(
            `${this.name} works in ${department} department at ${company}`
        );
    }
};

const employee2 = {
    name: "Rahul",
    salary: 60000
};

employee1.getDetails.call(employee2, "Development", "Google");
```

**Output:**

```text
Rahul works in Development department at Google
```

Here, `employee2` borrows the `getDetails()` method from `employee1`.

### 7. Practical Use Case of bind()

One of the common use cases of `bind()` is preserving the value of `this` when passing a function as a callback.

**Example:**

```javascript
const user = {
    name: "Sajal",

    greet: function () {
        console.log(`Hello ${this.name}`);
    }
};

setTimeout(user.greet, 1000);
```

**Output:**

```text
Hello undefined
```

Why?

When `user.greet` is passed directly to `setTimeout()`, it is invoked as a callback without `user` as its receiver. In a typical Node.js or browser timer callback, `this` will not refer to `user`.

**Solution using bind():**

```javascript
const user = {
    name: "Sajal",

    greet: function () {
        console.log(`Hello ${this.name}`);
    }
};

setTimeout(user.greet.bind(user), 1000);
```

**Output after approximately one second:**

```text
Hello Sajal
```

**Explanation:**

- `bind(user)` creates a new function.
- The new function permanently retains `user` as its `this` value.
- When `setTimeout()` invokes it, `this` still refers to `user`.

### 8. Can We Use call(), apply() and bind() With Arrow Functions?

This is a very important interview question.

**No.** These methods cannot change the `this` value of an arrow function because arrow functions do not have their own `this`.

They inherit `this` lexically from their surrounding scope.

**Example:**

```javascript
const user = {
    name: "Sajal"
};

const greet = () => {
    console.log(this.name);
};

greet.call(user);
greet.apply(user);

const newGreet = greet.bind(user);
newGreet();
```

These methods do not make `this` refer to `user`. The arrow function continues to use its lexical `this`.

**Important:** Arrow functions can still be called using `call()`, `apply()`, and `bind()`, but these methods cannot override their lexical `this` value.

### 9. Important: Partial Function Application Using bind()

The `bind()` method can also be used for partial function application.

Partial application means fixing some arguments in advance and passing the remaining arguments later.

**Example:**

```javascript
function multiply(a, b) {
    return a * b;
}

const double = multiply.bind(null, 2);

console.log(double(5));
console.log(double(10));
```

**Output:**

```text
10
20
```

**Explanation:**

- `bind(null, 2)` creates a new function.
- The first argument `2` is already provided.
- The remaining argument is supplied when calling `double()`.

### 10. Common Interview Follow-up Questions

**Q1. What is the difference between call(), apply(), and bind()?**

All three methods allow us to control `this`.

- `call()` invokes the function immediately and accepts arguments individually.
- `apply()` invokes the function immediately and accepts arguments as an array or array-like object.
- `bind()` returns a new function with a bound `this` value and does not execute it immediately.

**Q2. What is function borrowing?**

Function borrowing is a technique where one object uses a method belonging to another object without duplicating the method.

**Q3. Does bind() execute the function immediately?**

No. It returns a new function that can be executed later.

**Q4. Can we change the this value of an arrow function using call(), apply(), or bind()?**

No. Arrow functions inherit `this` from their surrounding lexical scope, so these methods cannot override it.

**Q5. Can we use bind() multiple times on the same function?**

The first binding of `this` is preserved. Calling `bind()` again on an already bound function cannot change its bound `this` value.

**Q6. What happens if we pass null or undefined as thisArg?**

For a non-strict regular function, `null` or `undefined` is substituted with the global `this` value. For a strict-mode regular function, `this` remains `null` or `undefined`, respectively.

**Q7. What is partial function application?**

It is a technique where some arguments of a function are fixed in advance, and the remaining arguments are provided later. `bind()` supports this behavior.

**Q8. Does bind() create a copy of the original function?**

It creates a new bound function that wraps the original function with a bound `this` value and optionally pre-specified arguments. It does not duplicate the original function's implementation.

### 11. Quick Revision

- `call()`, `apply()`, and `bind()` are methods available on functions.
- All three can explicitly control `this` for regular functions.
- `call()` executes immediately and accepts individual arguments.
- `apply()` executes immediately and accepts arguments as an array or array-like object.
- `bind()` returns a new function and executes it when called later.
- Function borrowing allows one object to use another object's method.
- `bind()` is useful for preserving `this` in callbacks.
- These methods cannot override the lexical `this` of arrow functions.
- `bind()` also supports partial function application.

**One-Line Interview Answer:**

The `call()`, `apply()`, and `bind()` methods are used to explicitly control the `this` value of a function. `call()` and `apply()` invoke the function immediately with different argument-passing styles, whereas `bind()` returns a new function with a bound `this` value for later execution.

## 25. Cookies in JavaScript

A **Cookie** is a small piece of data stored by the browser on behalf of a website. A server can send cookies to the browser using the `Set-Cookie` response header, and the browser can automatically include applicable cookies in subsequent HTTP requests using the `Cookie` request header.

Cookies are commonly used for:

- User authentication
- Session management
- Remembering user preferences
- Tracking and analytics
- Maintaining user-specific information

### 1. How Do Cookies Work?

Let's understand the cookie flow using a login example.

Suppose a user logs into an application.

**Step 1: User Login**

The user enters their email and password and sends a login request to the server.

```javascript
POST /api/login
```

**Step 2: Server Validates Credentials**

The server validates the user's credentials.

If the credentials are correct, the server creates a session or authentication token.

**Step 3: Server Sends a Cookie**

The server sends the cookie using the `Set-Cookie` response header.

```http
Set-Cookie: token=abc123; HttpOnly; Secure; SameSite=Lax
```

**Step 4: Browser Stores the Cookie**

The browser stores the cookie according to its attributes, such as its domain, path, and expiration.

**Step 5: Browser Sends the Cookie Automatically**

When the browser makes another applicable request to the server, it automatically includes the cookie.

```http
Cookie: token=abc123
```

**Step 6: Server Validates the Cookie**

The server reads and validates the session identifier or token to identify and authenticate the user.

### 2. Types of Cookies

Cookies can be classified based on their lifetime and purpose.

#### A. Session Cookies

Session cookies are temporary cookies that generally expire when the browser session ends.

**Example:**

```http
Set-Cookie: sessionId=abc123; HttpOnly
```

**Use cases:**
- Temporary login sessions
- Maintaining user authentication during a browsing session
- Temporary user-specific information

**Note:** Browser session restoration can sometimes restore session cookies, so closing the browser does not guarantee immediate deletion.

#### B. Persistent Cookies

Persistent cookies remain stored until their specified expiration time or until they are deleted.

They use the `Expires` or `Max-Age` attributes.

**Example:**

```http
Set-Cookie: theme=dark; Max-Age=604800
```

Here, the cookie remains valid for 7 days (604800 seconds), subject to browser policies.

**Use cases:**
- Remembering user preferences
- Remember-me functionality
- Language preferences

#### C. Secure Cookies

A cookie with the `Secure` attribute is sent only over secure HTTPS connections, subject to browser security rules.

**Example:**

```http
Set-Cookie: token=abc123; Secure
```

**Purpose:**

Helps prevent cookies from being transmitted over unencrypted HTTP connections.

#### D. HttpOnly Cookies

An HttpOnly cookie cannot be accessed through JavaScript using APIs such as `document.cookie`.

**Example:**

```http
Set-Cookie: token=abc123; HttpOnly
```

**Purpose:**

Helps protect sensitive cookies from being read by JavaScript injected through an XSS vulnerability.

**Important:** HttpOnly does not prevent XSS itself. Malicious scripts may still perform actions using the user's authenticated session.

#### E. SameSite Cookies

The `SameSite` attribute controls when browsers include cookies in cross-site requests.

It helps protect against Cross-Site Request Forgery (CSRF).

There are three commonly used values:

**1. SameSite=Strict**

The browser generally sends the cookie only in same-site contexts.

```http
Set-Cookie: token=abc123; SameSite=Strict
```

**2. SameSite=Lax**

The browser sends the cookie in same-site requests and allows it in certain cross-site top-level navigations, generally using safe methods such as GET.

```http
Set-Cookie: token=abc123; SameSite=Lax
```

**3. SameSite=None**

Allows the cookie to be sent in cross-site contexts, subject to other browser restrictions. It must also have the `Secure` attribute.

```http
Set-Cookie: token=abc123; SameSite=None; Secure
```

**Common use case:** Cross-site frontend and backend authentication setups may require `SameSite=None; Secure`, depending on their domain and deployment configuration.

### 3. Important Cookie Attributes

| Attribute | Purpose |
|---|---|
| `Expires` | Specifies the cookie's expiration date |
| `Max-Age` | Specifies how long the cookie remains valid in seconds |
| `Domain` | Controls which domains can receive the cookie |
| `Path` | Controls which URL paths receive the cookie |
| `Secure` | Sends the cookie only over HTTPS |
| `HttpOnly` | Prevents JavaScript from accessing the cookie |
| `SameSite` | Controls cross-site cookie sending behavior |

**Example:**

```http
Set-Cookie: refreshToken=xyz123; HttpOnly; Secure; SameSite=Lax; Max-Age=604800; Path=/
```

This cookie:
- Is inaccessible through JavaScript.
- Is sent only over HTTPS.
- Uses the Lax SameSite policy.
- Expires after 7 days.
- Applies to all paths on the relevant domain.

### 4. How to Create Cookies in JavaScript?

We can create cookies in the browser using `document.cookie`.

**Example:**

```javascript
document.cookie = "username=Sajal; Max-Age=3600; Path=/";
```

This creates a cookie named `username` with a value of `Sajal`, valid for one hour.

**Reading Cookies:**

```javascript
console.log(document.cookie);
```

**Deleting Cookies:**

```javascript
document.cookie = "username=; Max-Age=0; Path=/";
```

**Important:**

- JavaScript cannot create an HttpOnly cookie.
- `document.cookie` only exposes cookies accessible to JavaScript for the current document.
- Cookie deletion must use matching cookie scope attributes, especially `Path` and `Domain`, where applicable.

### 5. How to Work With Cookies in Node.js and Express.js?

In MERN applications, cookies are commonly created and managed on the backend using Express.js.

We can use the `cookie-parser` middleware to read cookies from incoming requests.

**Installation:**

```bash
npm install cookie-parser
```

**Setup:**

```javascript
const express = require("express");
const cookieParser = require("cookie-parser");

const app = express();

app.use(cookieParser());
```

**Setting a Cookie:**

```javascript
app.get("/login", (req, res) => {
    res.cookie("token", "abc123", {
        httpOnly: true,
        secure: process.env.NODE_ENV === "production",
        sameSite: "lax",
        maxAge: 7 * 24 * 60 * 60 * 1000
    });

    res.send("Cookie created successfully");
});
```

**Reading a Cookie:**

```javascript
app.get("/profile", (req, res) => {
    const token = req.cookies.token;

    console.log(token);

    res.send("Profile API");
});
```

**Deleting a Cookie:**

```javascript
app.get("/logout", (req, res) => {
    res.clearCookie("token", {
        httpOnly: true,
        secure: process.env.NODE_ENV === "production",
        sameSite: "lax",
        path: "/"
    });

    res.send("Logged out successfully");
});
```

**Important:** Cookie deletion must match the original cookie's relevant scope settings. Do not set a new expiration date on `clearCookie()`.

### 6. Cookies vs LocalStorage vs SessionStorage

These are three common browser storage mechanisms.

| Feature | Cookies | LocalStorage | SessionStorage |
|---|---|---|---|
| Storage location | Browser | Browser | Browser tab's storage area |
| Data sent automatically with HTTP requests | Yes, when applicable | No | No |
| Expiration | Configurable | Until manually cleared or removed by browser | Generally when the page session ends |
| Storage capacity | Small, usually around 4 KB per cookie | Usually several MB | Usually several MB |
| JavaScript access | Depends on HttpOnly | Yes | Yes |
| HttpOnly support | Yes | No | No |
| Common use | Sessions and authentication | User preferences and client-side data | Temporary tab-specific data |

**When should we use them?**

- **Cookies:** Authentication sessions, refresh tokens, and server-managed session identifiers.
- **LocalStorage:** Non-sensitive preferences and persistent client-side data.
- **SessionStorage:** Temporary data that should remain within a particular tab session.

**Security Note:** Avoid storing sensitive authentication credentials or tokens in LocalStorage or SessionStorage when a more secure server-managed cookie approach is appropriate. These storage mechanisms are accessible to JavaScript and therefore exposed to token theft through XSS.

### 7. Cookies in JWT Authentication

Cookies are commonly used to store JWTs in authentication systems.

A typical approach is:

- Store a short-lived access token in memory or use a secure cookie, depending on the architecture.
- Store a refresh token in an HttpOnly, Secure cookie.
- Send the refresh token to a refresh endpoint when a new access token is required.
- Validate tokens on the backend.
- Clear the refresh cookie during logout.

**Example: Setting a Refresh Token Cookie**

```javascript
res.cookie("refreshToken", refreshToken, {
    httpOnly: true,
    secure: process.env.NODE_ENV === "production",
    sameSite: "lax",
    maxAge: 7 * 24 * 60 * 60 * 1000,
    path: "/"
});
```

**Why use HttpOnly for refresh tokens?**

Because JavaScript cannot directly read an HttpOnly cookie, which reduces the risk of token theft through injected scripts.

**Important Security Considerations:**

1. Use HTTPS in production.
2. Set `HttpOnly` for sensitive authentication cookies.
3. Use the appropriate `SameSite` policy.
4. Protect cookie-authenticated state-changing endpoints against CSRF.
5. Use short token lifetimes and appropriate refresh-token rotation and revocation strategies.
6. Avoid storing passwords directly in cookies.

**Important:** `HttpOnly` does not prevent CSRF. Cookies are automatically attached to eligible requests, which is why CSRF protection is important.

### 8. What Is CSRF?

CSRF stands for **Cross-Site Request Forgery**.

It is an attack in which an attacker tricks an authenticated user's browser into sending an unwanted request to a website where the user is already logged in.

**Example scenario:**

1. A user logs into a banking website.
2. The browser stores an authentication cookie.
3. The user visits a malicious website.
4. That website attempts to trigger a request to the banking website.
5. If the browser includes the authentication cookie and the server does not properly protect the endpoint, an unwanted action may occur.

**How to prevent CSRF?**

- Use appropriate `SameSite` cookie settings.
- Implement CSRF tokens where needed.
- Validate request origins where appropriate.
- Protect state-changing operations.
- Avoid using GET requests for operations that modify data.

### 9. Common Interview Follow-up Questions

**Q1. What are cookies in JavaScript?**

Cookies are small pieces of data stored by the browser for a website. Servers can create them using the `Set-Cookie` response header, and browsers automatically send applicable cookies with subsequent requests.

**Q2. What is the difference between session cookies and persistent cookies?**

- Session cookies generally expire when the browser session ends.
- Persistent cookies remain stored until their expiration time or deletion.

**Q3. What is an HttpOnly cookie?**

An HttpOnly cookie cannot be accessed through JavaScript. It helps reduce the risk of sensitive cookie theft through XSS.

**Q4. What is a Secure cookie?**

A Secure cookie is sent only over HTTPS connections.

**Q5. What is SameSite?**

SameSite is a cookie attribute that controls whether cookies are included in cross-site requests. Its values are Strict, Lax, and None.

**Q6. Can JavaScript access HttpOnly cookies?**

No. HttpOnly cookies cannot be accessed through `document.cookie` or other normal JavaScript cookie APIs.

**Q7. What is the difference between cookies and LocalStorage?**

Cookies can be automatically sent with applicable HTTP requests, whereas LocalStorage data remains on the client and is not automatically attached to HTTP requests.

**Q8. What is CSRF?**

CSRF is an attack that tricks an authenticated user's browser into sending an unwanted request to a website using the user's existing authentication credentials.

**Q9. Can cookies store JWT tokens?**

Yes. JWTs can be stored in cookies, including HttpOnly cookies. The backend can read and validate them from incoming requests.

**Q10. What happens when a cookie expires?**

The browser treats the cookie as expired and removes it from its active cookie storage. It will no longer be included in applicable requests.

### 10. Quick Revision

- Cookies are small pieces of browser-stored data.
- Servers create cookies using the `Set-Cookie` response header.
- Browsers send applicable cookies using the `Cookie` request header.
- Session cookies generally expire when the browser session ends.
- Persistent cookies have an expiration time.
- `HttpOnly` prevents JavaScript access.
- `Secure` restricts transmission to HTTPS.
- `SameSite` controls cross-site cookie behavior.
- Cookies are commonly used for authentication and session management.
- CSRF protection is important when using cookie-based authentication.

## 26. let, var and const

In JavaScript, `var`, `let`, and `const` are used to declare variables, but they differ in scope, hoisting behavior, and whether they can be redeclared or reassigned.

- **`var`** is function-scoped, can be redeclared and reassigned, and is initialized with `undefined` during hoisting.
- **`let`** is block-scoped, can be reassigned but cannot be redeclared in the same scope. It is hoisted but remains in the Temporal Dead Zone until its declaration is initialized.
- **`const`** is also block-scoped. It cannot be redeclared or reassigned, and it must be initialized when declared.

In modern JavaScript, I prefer `const` by default and use `let` when a variable needs reassignment. I avoid `var` because its function-scoping behavior can lead to unexpected bugs.

| Feature                        | var             | let          | const        |
| ------------------------------ | --------------- | ------------ | ------------ |
| Scope                          | Function-scoped | Block-scoped | Block-scoped |
| Redeclaration in same scope    | Yes             | No           | No           |
| Reassignment                   | Yes             | Yes          | No           |
| Hoisted                        | Yes             | Yes          | Yes          |
| Initialized during hoisting    | undefined       | No           | No           |
| Temporal Dead Zone             | No              | Yes          | Yes          |
| Must initialize at declaration | No              | No           | Yes          |

## 27. Data Types in JavaScript

### What are Data Types?

Data types define the kind of value a variable can store and the operations that can be performed on that value.

JavaScript is a dynamically typed language, which means we don't need to explicitly specify a variable's data type. Its type is determined at runtime based on the assigned value.

JavaScript data types are broadly divided into two categories:

1. Primitive Data Types
2. Non-Primitive (Reference) Data Types

### 1. Primitive Data Types

Primitive data types represent single, immutable values.

JavaScript has **7 primitive data types**:

| Data Type | Description | Example |
|---|---|---|
| Number | Represents integers and floating-point numbers | `let age = 27;` |
| String | Represents textual data | `let name = "Sajal";` |
| Boolean | Represents `true` or `false` | `let isActive = true;` |
| Undefined | A variable declared but not assigned a value | `let user;` |
| Null | Represents the intentional absence of a value | `let data = null;` |
| BigInt | Represents integers larger than the Number safe integer limit | `let num = 12345678901234567890n;` |
| Symbol | Represents a unique identifier | `let id = Symbol("id");` |

**Example:**

```javascript
let age = 27;
let name = "Sajal";
let isDeveloper = true;
let salary;
let user = null;
let bigNumber = 12345678901234567890n;
let id = Symbol("id");

console.log(typeof age);         // number
console.log(typeof name);        // string
console.log(typeof isDeveloper); // boolean
console.log(typeof salary);      // undefined
console.log(typeof user);        // object
console.log(typeof bigNumber);   // bigint
console.log(typeof id);          // symbol
```

**Important points:**

- Primitive values are immutable.
- Primitive values are copied by value when assigned to another variable.
- `typeof null` returns `"object"`. This is a historical JavaScript behavior and is not an indication that null is an object.
- `typeof` returns `"undefined"` for an undefined value.

### 2. Non-Primitive (Reference) Data Types

Non-primitive data types represent objects that can contain collections of properties and values.

In JavaScript, objects are the fundamental non-primitive data type.

Common examples include:

| Type | Description | Example |
|---|---|---|
| Object | Stores data in key-value pairs | `{ name: "Sajal" }` |
| Array | Stores an ordered collection of values | `[10, 20, 30]` |
| Function | Represents reusable executable code | `function greet() {}` |
| Date | Represents dates and times | `new Date()` |
| Map | Stores key-value pairs | `new Map()` |
| Set | Stores unique values | `new Set()` |
| RegExp | Represents regular expressions | `/hello/i` |

**Example:**

```javascript
let user = {
    name: "Sajal",
    age: 27
};

let numbers = [10, 20, 30];

function greet() {
    console.log("Hello!");
}

console.log(typeof user);    // object
console.log(typeof numbers); // object
console.log(typeof greet);   // function
```

**Important:** Arrays, functions, dates, maps, and sets are all objects in JavaScript. Functions are callable objects, which is why `typeof function` returns `"function"`.

### Primitive vs Non-Primitive Data Types

| Feature | Primitive | Non-Primitive |
|---|---|---|
| Data | Single value | Object or collection of values |
| Mutability | Immutable values | Objects can be mutable |
| Assignment | Copies the value | Copies the object reference |
| Comparison | By value | By object identity |
| Examples | Number, String, Boolean | Object, Array, Function |

### Example: Primitive Value Assignment

```javascript
let a = 10;
let b = a;

b = 20;

console.log(a); // 10
console.log(b); // 20
```

**Explanation:**

The value of `a` is copied into `b`. Changing `b` does not affect `a`.

### Example: Non-Primitive Reference Assignment

```javascript
let obj1 = {
    name: "Sajal"
};

let obj2 = obj1;

obj2.name = "Rahul";

console.log(obj1.name); // Rahul
console.log(obj2.name); // Rahul
```

**Explanation:**

The object is not duplicated. Both variables refer to the same object in memory. Therefore, changing a property through one reference is visible through the other.

### Important Interview Questions

**Q1. How many primitive data types are there in JavaScript?**

JavaScript has 7 primitive data types: Number, String, Boolean, Undefined, Null, BigInt, and Symbol.

**Q2. Is JavaScript a statically typed or dynamically typed language?**

JavaScript is dynamically typed because variable types are determined at runtime, and a variable can hold values of different types during its lifetime.

```javascript
let value = 10;
value = "Hello";
value = true;
```

**Q3. What is the difference between null and undefined?**

- `undefined` generally means a variable has been declared but has not been assigned a value.
- `null` represents the intentional absence of a value.

```javascript
let a;
let b = null;

console.log(a); // undefined
console.log(b); // null
```

**Q4. Why does typeof null return "object"?**

This is a historical JavaScript behavior originating from its early implementation. It is retained for backward compatibility.

```javascript
console.log(typeof null); // object
```

**Q5. Are arrays primitive or non-primitive?**

Arrays are non-primitive because they are objects in JavaScript.

```javascript
console.log(typeof []); // object
console.log(Array.isArray([])); // true
```

**Q6. What is the difference between typeof and Array.isArray()?**

`typeof` returns `"object"` for arrays, whereas `Array.isArray()` specifically checks whether a value is an array.

```javascript
console.log(typeof [1, 2, 3]); // object
console.log(Array.isArray([1, 2, 3])); // true
```

### Quick Revision

- JavaScript has 7 primitive data types.
- Primitive types: Number, String, Boolean, Undefined, Null, BigInt, Symbol.
- Objects are the fundamental non-primitive data type.
- Arrays and functions are also objects.
- `typeof null` returns `"object"` due to historical behavior.
- `typeof []` returns `"object"`.
- `typeof function() {}` returns `"function"`.
- Primitive assignment copies the value.
- Object assignment copies the reference.
- JavaScript is dynamically typed.

## 28. What is the Event Loop?

The Event Loop is a mechanism in JavaScript that coordinates the execution of synchronous code and asynchronous callbacks.

JavaScript executes synchronous code using the Call Stack. When asynchronous operations are initiated, they are handled by the JavaScript runtime or delegated to external APIs. Once those operations are ready, their callbacks are scheduled for execution.

The Event Loop continuously checks whether the Call Stack is empty and determines when queued callbacks can execute.

**In simple words:** The Event Loop helps JavaScript handle asynchronous operations without blocking the main execution thread while waiting for them to complete.

### Why do we need the Event Loop?

JavaScript traditionally executes application code on a single main thread, meaning it executes one piece of JavaScript at a time on that thread.

Consider this example:

```javascript
console.log("Start");

setTimeout(() => {
    console.log("Timer completed");
}, 2000);

console.log("End");
```

**Output:**

```text
Start
End
Timer completed
```

**Explanation:**

1. `console.log("Start")` executes immediately.
2. `setTimeout()` schedules a timer through the runtime.
3. JavaScript does not wait for the timer to finish.
4. `console.log("End")` executes immediately.
5. After the timer expires, its callback becomes eligible for execution.
6. The Event Loop allows the callback to execute when the Call Stack is available.

Without asynchronous execution, JavaScript would have to wait for operations such as timers, network requests, and file operations, potentially blocking other work.

### Components of the JavaScript Event Loop

To understand the Event Loop, we need to understand its main components.

#### 1. Call Stack

The Call Stack is a data structure that keeps track of currently executing function calls.

It follows the LIFO (Last In, First Out) principle.

When a function is called, its execution context is pushed onto the Call Stack. When the function finishes, its execution context is removed.

**Example:**

```javascript
function first() {
    console.log("First function");
    second();
}

function second() {
    console.log("Second function");
}

first();
```

**Execution:**

1. `first()` is pushed onto the Call Stack.
2. `second()` is called and pushed onto the Call Stack.
3. `second()` completes and is removed.
4. `first()` completes and is removed.

**Output:**

```text
First function
Second function
```

#### 2. Web APIs / Runtime APIs

JavaScript itself does not provide the underlying implementation for every asynchronous operation.

The runtime environment provides APIs to handle operations such as:

- `setTimeout()` and `setInterval()`
- DOM events such as clicks and keyboard events
- Network requests using `fetch()`
- Other browser-supported asynchronous operations

For example:

```javascript
console.log("Start");

setTimeout(() => {
    console.log("Timer callback");
}, 2000);

console.log("End");
```

The browser runtime manages the timer while JavaScript continues executing the remaining synchronous code.

**Important:** Web APIs are provided by the browser, not by the JavaScript language itself.

In Node.js, asynchronous operations are handled through Node.js APIs and its underlying runtime, including libuv.

#### 3. Callback Queues

When asynchronous operations complete, their callbacks can be scheduled into queues for later execution.

Two important categories to understand are:

**A. Microtask Queue**

The Microtask Queue contains high-priority jobs that are processed after the current synchronous execution finishes and before the next task is processed.

Common examples:

- Promise callbacks (`.then()`, `.catch()`, `.finally()`).
- `queueMicrotask()`.
- The continuation of an `async` function after an `await` expression.

**B. Task Queue (Macrotask Queue)**

The Task Queue contains tasks that are processed by the Event Loop.

Common examples in browsers include:

- `setTimeout()` callbacks.
- `setInterval()` callbacks.
- DOM event callbacks.
- Message events.

**Important:** Microtasks are generally processed before the next task begins. The browser also performs rendering at appropriate points in its event loop.

#### 4. Event Loop

The Event Loop coordinates the execution of synchronous code, microtasks, and tasks.

Its simplified working process:

1. Execute synchronous JavaScript using the Call Stack.
2. When asynchronous operations complete, their callbacks are scheduled in the appropriate queues.
3. Once the current synchronous execution finishes, process the Microtask Queue until it is empty.
4. The Event Loop selects the next eligible task.
5. The selected callback executes on the Call Stack.
6. Microtasks generated during that task are processed before the next task.
7. The cycle continues.

### Event Loop Architecture

```text
                JavaScript Runtime
                       |
                       v
                +-------------+
                | Call Stack  |
                +-------------+
                       |
                       | Executes
                       v
             +--------------------+
             | Synchronous Code   |
             +--------------------+

                       |
              Asynchronous Operations
                       |
             +---------------------+
             | Runtime APIs        |
             |                     |
             | Timers / Network /  |
             | DOM Events           |
             +---------------------+
                       |
                 Callback Ready
                       |
             +---------------------+
             |   Microtask Queue   |
             | Promise / await     |
             +---------------------+

             +---------------------+
             |     Task Queue      |
             | setTimeout / Events |
             +---------------------+
                       |
                       v
                +-------------+
                | Event Loop  |
                +-------------+
                       |
             Checks Call Stack
                       |
                       v
             Executes Eligible Work
```

This is a simplified conceptual diagram. Browser event loops also coordinate rendering and other task sources.

### Example 1: Synchronous Code vs setTimeout()

```javascript
console.log("Start");

setTimeout(() => {
    console.log("Inside setTimeout");
}, 0);

console.log("End");
```

**Output:**

```text
Start
End
Inside setTimeout
```

**Explanation:**

1. `"Start"` executes synchronously.
2. `setTimeout()` schedules its callback as a future task.
3. `"End"` executes synchronously.
4. The current synchronous execution finishes.
5. The timer callback executes when it becomes eligible and the runtime can process it.

**Important:** `setTimeout(callback, 0)` does not mean the callback executes immediately. It means the timer has a zero-millisecond delay, subject to runtime scheduling and other constraints.

### Example 2: Microtask vs Macrotask

```javascript
console.log("Start");

setTimeout(() => {
    console.log("setTimeout");
}, 0);

Promise.resolve().then(() => {
    console.log("Promise");
});

console.log("End");
```

**Output:**

```text
Start
End
Promise
setTimeout
```

**Explanation:**

1. `"Start"` executes synchronously.
2. `setTimeout()` schedules a task.
3. `Promise.resolve().then()` schedules a microtask.
4. `"End"` executes synchronously.
5. The synchronous code finishes.
6. The Microtask Queue is processed first, so `"Promise"` executes.
7. The Event Loop then processes the timer task, so `"setTimeout"` executes.

**Interview rule:** After the current synchronous execution completes, microtasks are processed before the next task.

### Example 3: Multiple Microtasks and Macrotasks

```javascript
console.log("Start");

setTimeout(() => {
    console.log("Timer 1");
}, 0);

Promise.resolve().then(() => {
    console.log("Promise 1");
});

setTimeout(() => {
    console.log("Timer 2");
}, 0);

Promise.resolve().then(() => {
    console.log("Promise 2");
});

console.log("End");
```

**Output:**

```text
Start
End
Promise 1
Promise 2
Timer 1
Timer 2
```

**Explanation:**

- Synchronous code executes first.
- Both Promise callbacks enter the Microtask Queue.
- Both timer callbacks are scheduled as tasks.
- The microtasks execute first, in their scheduling order.
- The timer callbacks execute afterward, in their scheduling order in this example.

### Example 4: Promise vs setTimeout()

```javascript
console.log("Start");

setTimeout(() => {
    console.log("setTimeout");
}, 0);

Promise.resolve().then(() => {
    console.log("Promise 1");

    Promise.resolve().then(() => {
        console.log("Promise 2");
    });
});

console.log("End");
```

**Output:**

```text
Start
End
Promise 1
Promise 2
setTimeout
```

**Explanation:**

1. `"Start"` executes.
2. The timer callback is scheduled.
3. The first Promise callback is scheduled as a microtask.
4. `"End"` executes.
5. `"Promise 1"` executes.
6. During that callback, another Promise callback is scheduled.
7. `"Promise 2"` executes before the next task.
8. `"setTimeout"` executes afterward.

**Important:** Microtasks added while processing the Microtask Queue are also processed before moving to the next task.

### Example 5: async/await and the Event Loop

The `async/await` syntax is built on top of Promises.

When JavaScript encounters `await`, the async function pauses at that point, and its continuation is scheduled as a Promise job when the awaited value settles.

```javascript
console.log("Start");

async function getData() {
    console.log("Inside async function");

    await Promise.resolve();

    console.log("After await");
}

getData();

console.log("End");
```

**Output:**

```text
Start
Inside async function
End
After await
```

**Explanation:**

1. `"Start"` executes synchronously.
2. `getData()` is called.
3. `"Inside async function"` executes synchronously.
4. `await` pauses the async function's execution.
5. The continuation after `await` is scheduled as a microtask.
6. `"End"` executes synchronously.
7. The Microtask Queue is processed.
8. `"After await"` executes.

**Important:** `await` pauses the execution of its surrounding async function, not the entire JavaScript thread.

### Example 6: Promise Executor vs Promise Callback

This is a very common interview question.

```javascript
console.log("Start");

const promise = new Promise((resolve, reject) => {
    console.log("Promise executor");

    resolve();
});

promise.then(() => {
    console.log("Promise callback");
});

console.log("End");
```

**Output:**

```text
Start
Promise executor
End
Promise callback
```

**Explanation:**

- The Promise executor function executes synchronously.
- Calling `resolve()` fulfills the Promise.
- The `.then()` callback is scheduled as a microtask.
- Remaining synchronous code executes first.
- The Promise callback executes afterward.

**Interview tip:** Creating a Promise does not automatically make its executor asynchronous.

### 7. JavaScript Event Loop in Node.js

Node.js also has an Event Loop, but its implementation and scheduling behavior differ from the browser.

Node.js uses libuv to manage its event loop and many asynchronous I/O operations.

Some important Node.js concepts:

| Component | Description |
|---|---|
| Call Stack | Executes JavaScript functions |
| libuv | Provides the event loop and asynchronous I/O support |
| Microtask Queue | Handles Promise-related microtasks |
| `process.nextTick()` Queue | Handles callbacks scheduled using `process.nextTick()` |
| Event Loop Phases | Different phases handle timers, I/O callbacks, polling, checking, and closing callbacks |

Some important Node.js event loop phases:

1. Timers
2. Pending Callbacks
3. Idle, Prepare
4. Poll
5. Check
6. Close Callbacks

**Important Node.js interview distinction:**

- `process.nextTick()` callbacks are processed before Promise microtasks in the usual Node.js scheduling model.
- Promise callbacks are processed as microtasks.
- `setImmediate()` callbacks execute in the Check phase.
- `setTimeout()` callbacks execute in the Timers phase when eligible.

Do not assume that every Node.js output-ordering question follows exactly the same rules as browser JavaScript.

### 8. What Happens When JavaScript Executes a Blocking Operation?

The Event Loop cannot execute another JavaScript callback on the same thread while the Call Stack is busy.

Example:

```javascript
console.log("Start");

const start = Date.now();

while (Date.now() - start < 3000) {
    // Blocking operation
}

console.log("End");

setTimeout(() => {
    console.log("Timer callback");
}, 0);
```

**Output:**

```text
Start
End
Timer callback
```

The loop blocks the main JavaScript thread for approximately three seconds.

Even though JavaScript could schedule other asynchronous work, callbacks cannot execute on that thread until the Call Stack becomes available.

**Real-world impact:**

- UI becomes unresponsive.
- Button clicks may not be handled immediately.
- Animations may freeze.
- Network response callbacks may be delayed.

For CPU-intensive work, we can consider Web Workers in browsers or Worker Threads in Node.js.

### 9. Real-World Example in MERN Stack

Consider a React application that fetches user data from a Node.js backend.

```javascript
console.log("Fetching user...");

fetch("/api/user")
    .then((response) => response.json())
    .then((data) => {
        console.log("User data:", data);
    });

console.log("Request initiated");
```

**Output:**

```text
Fetching user...
Request initiated
User data: { ... }
```

The exact response time depends on the network and server.

**Explanation:**

1. JavaScript starts the fetch operation.
2. The browser handles the network request.
3. JavaScript continues executing other code.
4. When the response is available and the Promise settles, its continuation becomes eligible for microtask execution.
5. The callback executes when the current synchronous execution and higher-priority microtasks allow it.

This is how JavaScript applications can handle network requests without blocking the main thread while waiting for the response.

### 10. Important Interview Questions

**Q1. What is the Event Loop in JavaScript?**

The Event Loop is a mechanism that coordinates synchronous execution and asynchronous callbacks. It checks whether the Call Stack is available and schedules eligible queued work for execution.

**Q2. Is JavaScript single-threaded?**

JavaScript typically executes application code on a single main thread with one Call Stack per execution context. However, browser and Node.js runtimes can perform operations using additional threads and worker mechanisms.

**Q3. What is the difference between Call Stack and Callback Queue?**

- Call Stack: Executes JavaScript functions.
- Callback Queue: Holds callbacks waiting for execution.

**Q4. What is the difference between Microtask Queue and Task Queue?**

Microtasks include Promise callbacks and `queueMicrotask()`. Tasks include timer callbacks and many event callbacks. After the current synchronous execution, microtasks are processed before the next task.

**Q5. Which executes first: Promise or setTimeout?**

In the standard browser example, a Promise `.then()` callback executes before a `setTimeout()` callback when both are scheduled during the same synchronous execution.

**Q6. Does setTimeout(callback, 0) execute immediately?**

No. It schedules a timer callback that becomes eligible after the specified delay. It still needs to wait until the current execution and applicable queued work allow it to run.

**Q7. Does await block the JavaScript thread?**

No. It pauses the surrounding async function and allows other JavaScript work to continue. Its continuation is scheduled when the awaited Promise settles.

**Q8. What happens if the Call Stack never becomes empty?**

Queued callbacks cannot execute on that JavaScript thread. This can make the application unresponsive.

**Q9. What is the difference between Promise executor and Promise.then()?**

The Promise executor runs synchronously when the Promise is created. The `.then()` callback runs asynchronously as a microtask after the Promise settles.

**Q10. What is the role of libuv in Node.js?**

libuv provides Node.js with its event loop, asynchronous I/O support, and thread pool for certain operations.

### 11. Quick Revision

- Event Loop coordinates synchronous and asynchronous JavaScript execution.
- Call Stack executes JavaScript functions.
- Browser Web APIs handle timers, network requests, and DOM events.
- Node.js uses runtime APIs and libuv.
- Microtask Queue contains Promise callbacks and other microtasks.
- Task Queue contains tasks such as timer and event callbacks.
- Synchronous code executes before queued callbacks.
- Microtasks are processed before the next task.
- `setTimeout(callback, 0)` does not execute immediately.
- Promise executor executes synchronously.
- Promise `.then()` callbacks execute as microtasks.
- `await` pauses the surrounding async function, not the entire thread.
- Blocking synchronous code delays callback execution.
- Node.js and browser Event Loops have different scheduling details.

**Remember:**

Synchronous Code :arrow_right: Microtasks :arrow_right: Next Task :arrow_right: Microtasks :arrow_right: Next Task

This is a useful simplified model for understanding browser Event Loop output questions.

## 29. Browser Object Model (BOM)

BOM stands for Browser Object Model.

The Browser Object Model provides JavaScript with interfaces to interact with the browser window and its features.

It allows developers to perform browser-related operations such as:
- Displaying alert messages.
- Opening and closing browser windows.
- Navigating between web pages.
- Accessing browser history.
- Getting information about the browser's location.
- Managing timers.

The `window` object is the central object of the BOM in browsers. It represents the browser window and provides access to many browser APIs.

**Important:** BOM is not part of the JavaScript language itself. It is provided by the browser environment.

### 1. Window Object

The `window` object is the global object in a browser's classic script environment.

It provides access to browser-related properties, methods, and objects.

**Example:**

```javascript
console.log(window);
console.log(window.innerWidth);
console.log(window.innerHeight);
```

We can also access many window properties and methods without explicitly writing `window`.

```javascript
window.alert("Hello!");

alert("Hello!");
```

Both statements call the same browser alert method.

### 2. Important BOM Methods

#### A. alert()

Displays an alert dialog with a message.

```javascript
alert("Welcome to our website!");
```

It displays a message and waits for the user to dismiss the dialog.

#### B. confirm()

Displays a dialog with OK and Cancel buttons.

It returns:
- `true` if the user clicks OK.
- `false` if the user clicks Cancel.

```javascript
const result = confirm("Do you want to delete this record?");

if (result) {
    console.log("Record deleted");
} else {
    console.log("Deletion cancelled");
}
```

#### C. prompt()

Displays a dialog that asks the user to enter some information.

It returns:
- The entered string if the user submits.
- `null` if the user cancels.

```javascript
const name = prompt("Enter your name:");

console.log(name);
```

#### D. open()

Opens a new browser window or tab.

```javascript
window.open(
    "https://www.google.com",
    "_blank"
);
```

Common target values:
- `_blank`: Opens in a new browsing context.
- `_self`: Opens in the current browsing context.

**Important:** Modern browsers may block popups unless `window.open()` is triggered by a direct user action, such as a button click.

#### E. close()

Closes the current browser window or tab when permitted.

```javascript
window.close();
```

**Important:** Browsers generally restrict scripts from closing windows or tabs that were not opened by the script.

#### F. setTimeout()

Executes a callback once after a specified delay.

```javascript
setTimeout(() => {
    console.log("Executed after 2 seconds");
}, 2000);
```

#### G. setInterval()

Executes a callback repeatedly with a specified delay between scheduled executions.

```javascript
const timer = setInterval(() => {
    console.log("Executed repeatedly");
}, 1000);
```

To stop the interval:

```javascript
clearInterval(timer);
```

To cancel a timeout before it executes:

```javascript
const timer = setTimeout(() => {
    console.log("Hello");
}, 5000);

clearTimeout(timer);
```

### 3. Important BOM Objects

The `window` object provides access to several important browser objects.

| Object | Description | Example |
|---|---|---|
| `window` | Represents the browser window | `window.innerWidth` |
| `location` | Provides information about the current URL and navigation | `location.href` |
| `history` | Provides access to browser session history | `history.back()` |
| `navigator` | Provides information about the browser and environment | `navigator.userAgent` |
| `screen` | Provides information about the user's screen | `screen.width` |
| `document` | Represents the loaded HTML document | `document.title` |

#### A. Location Object

The `location` object provides information about the current URL and allows navigation to other URLs.

```javascript
console.log(location.href);
console.log(location.hostname);
console.log(location.pathname);
console.log(location.protocol);
```

Example:

```javascript
// Navigate to another page
location.href = "https://www.google.com";

// Reload current page
location.reload();
```

Important properties:

| Property | Description |
|---|---|
| `href` | Complete URL |
| `hostname` | Domain name |
| `pathname` | URL path |
| `protocol` | URL protocol, such as `https:` |
| `search` | Query string |
| `hash` | URL fragment |

#### B. History Object

The `history` object allows interaction with the browser's session history.

```javascript
// Go to previous page
history.back();

// Go to next page
history.forward();

// Move backward by two entries
history.go(-2);

// Get number of entries in session history
console.log(history.length);
```

We can also modify the current history entry or add a new entry without a full page reload:

```javascript
history.pushState({}, "", "/profile");

history.replaceState({}, "", "/dashboard");
```

#### C. Navigator Object

The `navigator` object provides information about the browser and its environment.

```javascript
console.log(navigator.userAgent);
console.log(navigator.language);
console.log(navigator.onLine);
```

Example:

```javascript
if (navigator.onLine) {
    console.log("Browser is online");
} else {
    console.log("Browser is offline");
}
```

**Note:** `navigator.onLine` is only an indication of network connectivity. It does not guarantee that the internet or a particular server is reachable.

#### D. Screen Object

The `screen` object provides information about the user's display screen.

```javascript
console.log(screen.width);
console.log(screen.height);
console.log(screen.availWidth);
console.log(screen.availHeight);
```

### 4. Difference Between BOM and DOM

This is a very common JavaScript interview question.

**BOM (Browser Object Model):**

BOM provides interfaces to interact with the browser window and browser-related features.

**DOM (Document Object Model):**

DOM represents the HTML document as a tree of objects and allows JavaScript to access and manipulate HTML elements and content.

| Feature | BOM | DOM |
|---|---|---|
| Full form | Browser Object Model | Document Object Model |
| Purpose | Interact with browser features | Interact with HTML document |
| Main object | `window` | `document` |
| Examples | `location`, `history`, `navigator` | `getElementById()`, `querySelector()` |
| Provided by | Browser environment | Browser environment |

**Example of BOM:**

```javascript
// Get current URL
console.log(window.location.href);

// Show browser alert
window.alert("Hello!");
```

**Example of DOM:**

```javascript
// Access an HTML element
const heading = document.getElementById("heading");

// Change its content
heading.textContent = "Hello JavaScript!";
```

**Relationship between BOM and DOM:**

The `document` object is accessible through the `window` object in browsers.

```javascript
console.log(window.document === document); // true
```

### 5. Real-World Use Cases

| Requirement | BOM API |
|---|---|
| Redirect user after login | `location.href` |
| Reload the current page | `location.reload()` |
| Navigate to the previous page | `history.back()` |
| Display a confirmation dialog | `confirm()` |
| Open an external link | `window.open()` |
| Check browser language | `navigator.language` |
| Get screen dimensions | `screen.width` |
| Schedule a delayed operation | `setTimeout()` |

### 6. Important Interview Questions

**Q1. What is BOM in JavaScript?**

BOM stands for Browser Object Model. It provides browser-specific APIs that allow JavaScript to interact with the browser window, navigation, history, screen, and other browser features.

**Q2. Is BOM a part of JavaScript?**

No. BOM is provided by the browser environment, not by the core JavaScript language.

**Q3. What is the window object?**

The `window` object represents the browser window and acts as the global object in a browser's classic script environment. It provides access to browser APIs and global properties.

**Q4. What is the difference between alert(), confirm(), and prompt()?**

- `alert()` displays a message.
- `confirm()` asks the user to confirm an action and returns a Boolean.
- `prompt()` asks the user to enter text and returns a string or null.

**Q5. What is the difference between location.href and location.assign()?**

Both navigate the browser to another URL and create a history entry.

```javascript
location.href = "/profile";

// Equivalent navigation approach
location.assign("/profile");
```

**Q6. What is the difference between location.assign() and location.replace()?**

- `assign()` navigates to a new URL and keeps the current page in session history.
- `replace()` navigates to a new URL and replaces the current history entry.

**Q7. What is the difference between setTimeout() and setInterval()?**

- `setTimeout()` schedules a callback to execute once after a delay.
- `setInterval()` schedules a callback to execute repeatedly at a specified interval.

**Q8. Can JavaScript close a browser window using window.close()?**

Yes, but browsers generally restrict scripts from closing windows that were not opened by the script itself.

### 7. Quick Revision

- BOM stands for Browser Object Model.
- BOM allows JavaScript to interact with browser features.
- `window` is the central browser global object.
- BOM is provided by the browser, not by the JavaScript language itself.
- `alert()` displays a message.
- `confirm()` returns true or false.
- `prompt()` returns entered text or null.
- `open()` opens a browsing context.
- `close()` closes a window when permitted.
- `setTimeout()` executes a callback once after a delay.
- `setInterval()` executes a callback repeatedly.
- `location` handles URL information and navigation.
- `history` handles session history.
- `navigator` provides browser and environment information.
- `screen` provides screen information.
- DOM is used to manipulate the HTML document, whereas BOM is used to interact with browser features.

## 30. Generator functions

A generator-function is defined like a normal function, but whenever it needs to generate a value, it does so with the yield keyword rather than return. The yield statement suspends the function’s execution and sends a value back to the caller, but retains enough state to enable the function to resume where it is left off. When resumed, the function continues execution immediately after the last yield run. 

It is declared using `function*` and returns a Generator object when called.

***Example***
```javascript 
function* generateNumbers() {
  console.log("Start");

  yield 1;
  yield 2;
  yield 3;

  console.log("End");
}

const gen = generateNumbers();

console.log(gen.next());
console.log(gen.next());
console.log(gen.next());
console.log(gen.next());
```

***Output***
```
Start
{ value: 1, done: false }
{ value: 2, done: false }
{ value: 3, done: false }
End
{ value: undefined, done: true }
```
How execution works
1. Calling generateNumbers() creates a generator but does not execute its body.
2. The first gen.next() starts execution and pauses at yield 1.
3. The next calls resume execution from where it paused, reaching yield 2 and then yield 3.
4. The final call completes the function and returns done: true.

## 31. Why do we need modules?

Putting all the code in a single file is impractical, especially when working in groups, modules overcome this problem by dividing code into various files known as modules. Using modules facilitates team co-operation since each member may work on a separate module without interfering with the rest of the application.

## 32. Event handling

A user visiting a website may cause numerous events, such as the click event, which occurs when the user clicks someplace on a webpage. Event handling refers to the process of responding to these events.
Event handlers are your own functions that will be triggered in response to interactions like clicking, hovering, focusing form inputs, and so on.

## 33. Window object vs document object

- `window` represents the browser window.

- `document` represents the HTML page loaded inside that window.

- `document` is accessible as window.document.

## 34. Accessor Functions (Getters and Setters)

JavaScript introduced getter and setter syntax in ECMAScript 5 (ES5).

Getters and setters are special methods that allow us to define custom behavior when accessing or modifying an object's properties.

- **Getter (`get`):** Executes when we read a property.
- **Setter (`set`):** Executes when we assign a value to a property.

They are also known as **accessor properties**.

### 1. Getter

A getter is a special method that executes when we access a property.

**Example:**

```javascript
const user = {
    firstName: "Sajal",
    lastName: "Sharma",

    get fullName() {
        return `${this.firstName} ${this.lastName}`;
    }
};

console.log(user.fullName);

// Output:
// Sajal Sharma
```

**Explanation:**

- `get fullName()` defines a getter.
- When we access `user.fullName`, the getter executes automatically.
- We don't need to call it like a normal function.
- It returns the full name by combining the first and last names.

**Important:** Access a getter like a property, not like a function.

```javascript
console.log(user.fullName);   // Correct
console.log(user.fullName()); // TypeError
```

### 2. Setter

A setter is a special method that executes when we assign a value to a property.

**Example:**

```javascript
const user = {
    firstName: "Sajal",
    lastName: "Sharma",

    set fullName(value) {
        const names = value.split(" ");

        this.firstName = names[0];
        this.lastName = names[1];
    },

    get fullName() {
        return `${this.firstName} ${this.lastName}`;
    }
};

user.fullName = "Rahul Verma";

console.log(user.firstName); // Rahul
console.log(user.lastName);  // Verma
console.log(user.fullName);  // Rahul Verma
```

**Explanation:**

- `set fullName(value)` defines a setter.
- When we assign a value to `user.fullName`, the setter executes automatically.
- The setter splits the supplied value and updates the object's properties.

**Important:** A setter accepts exactly one parameter.

### 3. Real-World Example: Validation Using Setters

Suppose we have a user object and want to prevent negative ages from being assigned.

Without a setter, we would need to validate the value separately every time.

Using a setter, we can centralize the validation logic.

```javascript
const user = {
    _age: 0,

    set age(value) {
        if (value < 0) {
            console.log("Age cannot be negative");
            return;
        }

        this._age = value;
    },

    get age() {
        return this._age;
    }
};

user.age = 25;

console.log(user.age); // 25

user.age = -10;
// Age cannot be negative

console.log(user.age); // 25
```

**Explanation:**

- The setter validates the incoming value.
- If the age is negative, it rejects the assignment.
- Otherwise, it updates `_age`.
- The getter returns the stored age.

**Note:** `_age` is a naming convention indicating an internal property. It does not make the property truly private.

### 4. Getters and Setters in ES6 Classes

Getters and setters can also be defined inside JavaScript classes.

```javascript
class User {
    constructor(name) {
        this._name = name;
    }

    get name() {
        return this._name;
    }

    set name(value) {
        if (!value) {
            console.log("Name is required");
            return;
        }

        this._name = value;
    }
}

const user = new User("Sajal");

console.log(user.name); // Sajal

user.name = "Rahul";

console.log(user.name); // Rahul
```

### 5. Getter vs Setter

| Feature | Getter | Setter |
|---|---|---|
| Keyword | `get` | `set` |
| Purpose | Read a property | Assign or update a property |
| Execution | When property is accessed | When property is assigned |
| Parameters | No parameters | Exactly one parameter |
| Return value | Can return a computed value | Return value is ignored |
| Invocation | `obj.property` | `obj.property = value` |

### 6. Getter vs Normal Function

```javascript
const user = {
    firstName: "Sajal",
    lastName: "Sharma",

    get fullName() {
        return `${this.firstName} ${this.lastName}`;
    },

    getFullName() {
        return `${this.firstName} ${this.lastName}`;
    }
};

// Getter
console.log(user.fullName);

// Normal function
console.log(user.getFullName());
```

**Difference:**

- Getter is accessed like a property.
- A normal function is invoked using parentheses.
- Getters are useful when a property needs custom logic or a computed value.

### 7. Important Points to Remember

1. Getters and setters were introduced in ES5.
2. Getters use the `get` keyword.
3. Setters use the `set` keyword.
4. Getters execute when a property is accessed.
5. Setters execute when a property is assigned.
6. A getter must have zero parameters.
7. A setter must have exactly one parameter.
8. A getter can calculate and return a value dynamically.
9. A setter can validate data before updating a property.
10. Getters and setters are not ordinary function calls; they are accessor properties.

### 8. Important Interview Questions

**Q1. What are getters and setters in JavaScript?**

Getters and setters are accessor properties that allow us to define custom behavior when reading or assigning object properties. Getters use the `get` keyword, while setters use the `set` keyword.

**Q2. Why do we use getters and setters?**

They help us encapsulate property access, perform validation, calculate values dynamically, and control how object properties are read or updated.

**Q3. Can we call a getter like a normal function?**

No. A getter is accessed like a property.

```javascript
obj.name;    // Correct
obj.name();  // Incorrect
```

**Q4. Can a setter return a value?**

A setter can contain a return statement, but the returned value is ignored when assigning to the property.

**Q5. Can we define both getter and setter for the same property?**

Yes. We can define both to control reading and updating the same property.

**Q6. What happens if we define a getter without a setter?**

The property is effectively read-only through normal assignment. In strict mode, assigning to it throws a TypeError; in non-strict mode, the assignment is generally ignored.

**Q7. Are getters and setters useful in React?**

They are available in JavaScript objects and classes, but React applications generally use state, props, and derived values instead of relying heavily on getters and setters for component data.

### 9. Quick Revision

- Accessors were introduced in ES5.
- Getter reads a property using `get`.
- Setter updates a property using `set`.
- Getters are accessed without parentheses.
- Setters are triggered through assignment.
- Getters can return computed values.
- Setters can validate incoming values.
- Both can be defined together for the same property.
- They are useful for controlled property access and encapsulation.

## 35. Shadowing

When a variable declared inside a specific scope shares the same name as a variable declared in an outside scope, variable shadowing occurs. We say that the inner variable shadows the outside variable.

## 36. What Is the `this` Keyword in JavaScript?

The `this` keyword in JavaScript refers to the execution context of a function. Its value depends on how a function is called.

In simple terms, `this` refers to the object associated with the current function call.

For regular functions, the value of `this` is determined dynamically at runtime based on how the function is invoked.

Arrow functions are different because they do not have their own `this`. They inherit it from their surrounding lexical scope.

### One-Line Definition (Interview Ready)

> The `this` keyword in JavaScript refers to the object associated with the current function execution. Its value depends on how the function is called, except for arrow functions, which inherit `this` from their surrounding scope.

### 1. Global Context

When `this` is used in the global execution context:

- In a browser, it refers to the global `window` object.
- In Node.js CommonJS modules, top-level `this` refers to `module.exports`, not the global object.
- In JavaScript ES modules, top-level `this` is `undefined`.

#### Example (Browser)

```javascript
var a = 10;

console.log(a);        // 10
console.log(this.a);   // 10
console.log(window.a); // 10
```

Here, `var` declared at the top level of a classic browser script becomes a property of the global `window` object.

**Important:** Variables declared using `let` and `const` at the top level of a browser script do not become properties of `window`.

```javascript
let a = 10;
const b = 20;

console.log(a);        // 10
console.log(this.a);   // undefined
console.log(window.a); // undefined
```

### 2. Function Context

In a regular function, the value of `this` depends on how the function is called.

#### A. Regular Function (Non-Strict Mode)

When a regular function is called without an explicit object, `this` refers to the global object in non-strict mode.

```javascript
function myFunc() {
  console.log(this);
}

myFunc();

// In a browser's non-strict classic script:
// Output: Window object
```

#### B. Regular Function (Strict Mode)

In strict mode, when a regular function is called without an explicit object, `this` is `undefined`.

```javascript
"use strict";

function myFunc() {
  console.log(this);
}

myFunc();

// Output: undefined
```

**Note:** JavaScript modules automatically run in strict mode.

### 3. Object Method

When a regular function is called as an object method, `this` refers to the object before the dot in the method call.

#### Example

```javascript
const person = {
  name: "Sajal",

  myFunc: function () {
    console.log(this.name);
  }
};

person.myFunc();

// Output: Sajal
```

Here, `this` refers to the `person` object because the function is called using `person.myFunc()`.

**Important:** The object that calls the method determines `this`, not necessarily the object where the function was originally defined.

### 4. Constructor Function

When a function is called using the `new` keyword, `this` refers to the newly created object.

#### Example

```javascript
function Animal(name) {
  this.name = name;
}

const cat = new Animal("Tom");

console.log(cat.name);

// Output: Tom
```

Here:
1. The `new` keyword creates a new object.
2. `this` refers to that newly created object.
3. The `name` property is assigned to the new object.
4. The newly created object is returned automatically.

### 5. Arrow Functions

Arrow functions do not have their own `this` binding. They inherit `this` from their surrounding lexical scope.

This behavior is called **lexical `this`**.

#### Example

```javascript
const person = {
  name: "Sajal",

  myFunc: () => {
    console.log(this.name);
  }
};

person.myFunc();

// In a browser's non-strict classic script,
// Output: undefined (assuming no global name property)
```

Here, the arrow function does not get `this` from the `person` object. It inherits `this` from the surrounding scope.

#### Correct Way: Regular Method with Arrow Function

```javascript
const person = {
  name: "Sajal",

  myFunc: function () {
    const innerFunc = () => {
      console.log(this.name);
    };

    innerFunc();
  }
};

person.myFunc();

// Output: Sajal
```

Here, the arrow function inherits `this` from `myFunc()`, where `this` refers to the `person` object.

### 6. Explicit Binding: call(), apply(), and bind()

JavaScript provides three methods to explicitly control the value of `this`.

#### A. call()

The `call()` method invokes a function immediately and allows us to specify the value of `this` by passing an object as the first argument.

```javascript
const person1 = {
  name: "Sajal"
};

function greet(city) {
  console.log(`Hello ${this.name} from ${city}`);
}

greet.call(person1, "Indore");

// Output: Hello Sajal from Indore
```

#### B. apply()

The `apply()` method works similarly to `call()`, but arguments are passed as an array.

```javascript
const person1 = {
  name: "Sajal"
};

function greet(city, country) {
  console.log(`Hello ${this.name} from ${city}, ${country}`);
}

greet.apply(person1, ["Indore", "India"]);

// Output: Hello Sajal from Indore, India
```

#### C. bind()

The `bind()` method returns a new function with a permanently bound `this` value. It does not execute the function immediately.

```javascript
const person1 = {
  name: "Sajal"
};

function greet() {
  console.log(`Hello ${this.name}`);
}

const newFunc = greet.bind(person1);

newFunc();

// Output: Hello Sajal
```

### 7. Event Handlers and `this`

In traditional DOM event handlers, `this` refers to the DOM element on which the event handler is registered.

#### Example

```javascript
const button = document.querySelector("button");

button.addEventListener("click", function () {
  console.log(this);
});
```

Here, `this` refers to the button element.

However, arrow functions do not receive their own `this` from the event handler.

```javascript
button.addEventListener("click", () => {
  console.log(this);
});
```

Here, `this` is inherited from the surrounding lexical scope, not the button element.

### 8. Difference Between Regular and Arrow Function `this`

| Feature | Regular Function | Arrow Function |
|---|---|---|
| Own `this` | Yes | No |
| How `this` is determined | Depends on how it is called | Inherited from lexical scope |
| Can use `call()` to change `this` | Yes | No |
| Can use `apply()` to change `this` | Yes | No |
| Can use `bind()` to change `this` | Yes | No |
| Constructor function | Yes | No |
| Used as object method | Yes | Usually not suitable when needing the object as `this` |

### 9. Common Interview Follow-Up Questions

**Q1. Is `this` determined by where a function is defined or where it is called?**

For regular functions, `this` is generally determined by how the function is called, not where it is defined. Arrow functions are an exception because they inherit `this` from their surrounding lexical scope.

**Q2. What is the difference between `this` in regular and arrow functions?**

Regular functions have their own `this` binding, which depends on the invocation. Arrow functions do not have their own `this`; they inherit it from their surrounding scope.

**Q3. Can we change the value of `this` in an arrow function using call(), apply(), or bind()?**

No. These methods cannot change the lexical `this` of an arrow function.

**Q4. What happens to `this` in strict mode?**

When a regular function is called without an explicit object, `this` is `undefined` in strict mode. In non-strict mode, it generally refers to the global object.

**Q5. What does `this` refer to inside a constructor function?**

When a constructor function is invoked using `new`, `this` refers to the newly created instance.

**Q6. What is the difference between call(), apply(), and bind()?**

- `call()` invokes a function immediately with arguments passed individually.
- `apply()` invokes a function immediately with arguments passed as an array.
- `bind()` returns a new function with a bound `this` value and does not invoke it immediately.

**Q7. Why should we avoid arrow functions as object methods when we need `this` to refer to the object?**

Because arrow functions do not create their own `this` binding. They inherit `this` from the surrounding scope instead of taking it from the object method invocation.

**Q8. What is lexical `this`?**

Lexical `this` means an arrow function inherits the `this` value from the scope in which it was defined rather than determining it from how the function is called.

### Quick Revision

- **Global context:** `window` in browser scripts; different behavior in Node.js and ES modules.
- **Regular function:** `this` depends on how the function is called.
- **Strict mode:** A regular function called without an object has `this` as `undefined`.
- **Object method:** `this` refers to the object used to invoke the method.
- **Constructor function:** `this` refers to the newly created instance when called with `new`.
- **Arrow function:** Does not have its own `this`; inherits it lexically.
- **`call()`:** Invokes a function with a specified `this` and individual arguments.
- **`apply()`:** Invokes a function with a specified `this` and an array of arguments.
- **`bind()`:** Returns a new function with a specified `this` binding.

## 37. What Are Synchronous and Asynchronous Functions in JavaScript?

JavaScript supports both synchronous and asynchronous operations.

- **Synchronous execution:** Code executes sequentially, and the next operation waits until the current operation completes.
- **Asynchronous execution:** Certain operations can be started without blocking the main JavaScript thread while waiting for their completion. JavaScript can continue executing other code in the meantime.

### One-Line Difference (Interview Ready)

> **Synchronous:** Code executes sequentially, and each operation must complete before the next operation proceeds.
>
> **Asynchronous:** Code can continue executing other operations without waiting for an asynchronous task to complete.

### 1. Synchronous Functions

A synchronous function executes its statements sequentially. The next statement executes only after the current function finishes.

If a synchronous operation takes a long time, it can block the JavaScript thread and delay other operations.

#### Example

```javascript
function first() {
  console.log("First function");
}

function second() {
  console.log("Second function");
}

function third() {
  console.log("Third function");
}

first();
second();
third();

console.log("End");

// Output:
// First function
// Second function
// Third function
// End
```

#### How It Works

1. JavaScript executes `first()`.
2. After `first()` completes, it executes `second()`.
3. After `second()` completes, it executes `third()`.
4. Finally, it executes the last `console.log()` statement.

Each function completes before the next statement proceeds.

### 2. Asynchronous Functions

An asynchronous operation allows JavaScript to continue executing other code while waiting for an operation to complete.

JavaScript commonly uses asynchronous operations for tasks such as:
- API requests.
- Database operations.
- File system operations.
- Timers.
- Network communication.

#### Example

```javascript
console.log("Start");

setTimeout(() => {
  console.log("Inside setTimeout");
}, 2000);

console.log("End");

// Output:
// Start
// End
// Inside setTimeout
```

#### How It Works

1. JavaScript executes `console.log("Start")`.
2. `setTimeout()` schedules a callback to execute after approximately 2 seconds.
3. JavaScript continues executing without waiting for the timer.
4. `console.log("End")` executes.
5. Once the timer expires and the callback is eligible to run, the callback is placed in the task queue.
6. The Event Loop schedules the callback when the call stack is empty.

### 3. Difference Between Synchronous and Asynchronous Functions

| Feature | Synchronous | Asynchronous |
|---|---|---|
| Execution | Sequential | Allows other code to execute while waiting |
| Blocking | Can block the main thread | Non-blocking when implemented using asynchronous APIs |
| Execution flow | Next operation waits for the current operation | Other operations can continue |
| Handling | Direct execution | Callbacks, Promises, async/await |
| Examples | Normal function calls, CPU-intensive calculations | API requests, timers, asynchronous file operations |
| Use case | Simple calculations and sequential operations | Network requests and I/O operations |

### 4. How Does JavaScript Handle Asynchronous Operations?

JavaScript is single-threaded in its main execution model, meaning JavaScript code in a particular execution context runs one task at a time.

However, JavaScript can handle asynchronous operations using the Event Loop and runtime-provided APIs.

The important components are:

**1. Call Stack**

The Call Stack keeps track of currently executing functions. JavaScript executes synchronous code using the Call Stack.

**2. Web APIs / Runtime APIs**

The browser provides APIs such as `setTimeout()`, `fetch()`, and DOM event handling.

Node.js provides runtime capabilities for timers, file system operations, networking, and other asynchronous tasks.

**3. Callback Queue (Task Queue)**

Callbacks from tasks such as timers and DOM events can be queued for execution when they are ready.

**4. Microtask Queue**

Promises' `.then()`, `.catch()`, and `.finally()` callbacks, along with `queueMicrotask()`, are scheduled as microtasks.

Microtasks are processed before the next task is taken from the task queue.

**5. Event Loop**

The Event Loop coordinates execution by checking whether the Call Stack is empty and scheduling eligible queued callbacks.

### 5. Example: Understanding the Event Loop

```javascript
console.log("Start");

setTimeout(() => {
  console.log("setTimeout callback");
}, 0);

Promise.resolve().then(() => {
  console.log("Promise callback");
});

console.log("End");

// Output:
// Start
// End
// Promise callback
// setTimeout callback
```

#### Explanation

1. `Start` is printed because it is synchronous code.
2. `setTimeout()` schedules a timer callback.
3. `Promise.resolve().then()` schedules a microtask.
4. `End` is printed because synchronous execution continues.
5. The Call Stack becomes empty.
6. The Promise microtask executes.
7. The timer callback executes in a subsequent task.

**Important:** Even with `setTimeout(..., 0)`, its callback does not execute immediately.

### 6. Ways to Handle Asynchronous Operations in JavaScript

JavaScript provides different approaches to handle asynchronous operations.

#### A. Callbacks

A callback is a function passed as an argument to another function and executed later.

```javascript
function getData(callback) {
  setTimeout(() => {
    callback("Data received");
  }, 1000);
}

getData((result) => {
  console.log(result);
});

// Output after approximately 1 second:
// Data received
```

**Limitation:** Deeply nested callbacks can create Callback Hell, making code difficult to maintain.

#### B. Promises

A Promise represents the eventual completion or failure of an asynchronous operation.

A Promise has three states:

- Pending
- Fulfilled
- Rejected

```javascript
const getData = new Promise((resolve, reject) => {
  setTimeout(() => {
    resolve("Data received");
  }, 1000);
});

getData
  .then((result) => {
    console.log(result);
  })
  .catch((error) => {
    console.log(error);
  });

// Output after approximately 1 second:
// Data received
```

#### C. Async/Await

`async/await` provides a cleaner way to write Promise-based asynchronous code.

- An `async` function always returns a Promise.
- `await` pauses the execution of the surrounding async function until the Promise settles.
- It does not block the JavaScript main thread while waiting for the Promise.

```javascript
function getData() {
  return new Promise((resolve) => {
    setTimeout(() => {
      resolve("Data received");
    }, 1000);
  });
}

async function fetchData() {
  console.log("Start");

  const result = await getData();

  console.log(result);
  console.log("End");
}

fetchData();

// Output:
// Start
// Data received (after approximately 1 second)
// End
```

### 7. Common Interview Follow-Up Questions

**Q1. Is JavaScript synchronous or asynchronous?**

JavaScript executes code synchronously on its main execution thread by default. However, it supports asynchronous operations through runtime APIs, Promises, callbacks, and the Event Loop.

**Q2. Is JavaScript single-threaded?**

JavaScript's main execution model is single-threaded, meaning one JavaScript task executes at a time on a particular thread. However, browsers and Node.js use additional runtime capabilities and threads to handle certain operations.

**Q3. What is the Event Loop?**

The Event Loop is responsible for coordinating synchronous execution and scheduling asynchronous callbacks when the Call Stack is available.

**Q4. What is Callback Hell?**

Callback Hell occurs when multiple asynchronous operations are nested inside one another, making code difficult to read, debug, and maintain.

**Q5. What is the difference between a Promise and async/await?**

Promises represent the eventual result of an asynchronous operation. `async/await` provides a cleaner syntax for working with Promises.

**Q6. Does await block the JavaScript main thread?**

No. `await` pauses the execution of the surrounding async function until the Promise settles. Other JavaScript code can continue executing.

**Q7. What is the difference between the Microtask Queue and Callback Queue?**

The Microtask Queue contains Promise reaction callbacks and other microtasks. The Callback Queue, commonly called the Task Queue, contains callbacks from tasks such as timers and browser events. Microtasks are processed before the next task is executed.

**Q8. Does setTimeout(fn, 0) execute immediately?**

No. It schedules a callback that becomes eligible after the specified delay. It executes only when the JavaScript runtime can process the scheduled task.

### Quick Revision

- **Synchronous:** Executes sequentially; the next statement waits for the current operation.
- **Asynchronous:** Allows other work to continue while waiting for an operation.
- **Call Stack:** Tracks currently executing functions.
- **Event Loop:** Coordinates execution and scheduling of queued callbacks.
- **Microtask Queue:** Handles Promise callbacks and other microtasks.
- **Callback:** Function passed to another function for later execution.
- **Promise:** Represents the eventual result of an asynchronous operation.
- **Async/Await:** Cleaner syntax for handling Promises.
- **JavaScript:** Synchronous execution model with asynchronous capabilities.

## 38. What Is IIFE (Immediately Invoked Function Expression) in JavaScript?

IIFE stands for **Immediately Invoked Function Expression**.

An IIFE is a JavaScript function that is defined and executed immediately after its creation.

It is commonly used to create a private scope, avoid polluting the global namespace, and encapsulate variables that should not be accessible from outside the function.

### One-Line Definition (Interview Ready)

> IIFE (Immediately Invoked Function Expression) is a function that executes immediately after it is defined. It is commonly used to create a private scope and avoid global variable pollution.

### 1. Syntax of IIFE

```javascript
(function () {
  // Function body
})();
```

The first pair of parentheses converts the function declaration into a function expression, and the second pair of parentheses immediately invokes it.

### 2. Example of IIFE

```javascript
(function () {
  console.log("Hello, IIFE!");
})();

// Output:
// Hello, IIFE!
```

**How It Works:**

1. The function is wrapped inside parentheses, making it a function expression.
2. The second pair of parentheses `()` immediately invokes the function.
3. The function executes without needing to be called separately.

### 3. Different Ways to Write an IIFE

#### A. Named or Anonymous Function IIFE

Anonymous IIFE:

```javascript
(function () {
  console.log("Anonymous IIFE");
})();
```

Named IIFE:

```javascript
(function greet() {
  console.log("Named IIFE");
})();
```

#### B. Arrow Function IIFE

IIFEs can also be written using arrow functions.

```javascript
(() => {
  console.log("Arrow Function IIFE");
})();
```

#### C. IIFE with Parameters

We can pass arguments to an IIFE just like a normal function.

```javascript
(function (name) {
  console.log(`Hello, ${name}!`);
})("Babu");

// Output:
// Hello, Babu!
```

#### D. IIFE with Return Value

An IIFE can also return a value.

```javascript
const result = (function (a, b) {
  return a + b;
})(10, 20);

console.log(result);

// Output:
// 30
```

### 4. Why Do We Use IIFE?

**1. Avoid Global Namespace Pollution**

Variables declared inside an IIFE using `var`, `let`, or `const` are scoped to the function and do not become global variables.

```javascript
(function () {
  var message = "Private Message";
  console.log(message);
})();

console.log(typeof message);

// Output:
// Private Message
// undefined
```

**2. Create a Private Scope**

Variables declared inside an IIFE cannot be directly accessed from outside it.

```javascript
(function () {
  const secret = "My Secret Data";

  console.log(secret);
})();

// Output:
// My Secret Data

// console.log(secret); // ReferenceError
```

**3. Data Encapsulation**

IIFEs can be used to encapsulate data and expose only the functionality we want.

```javascript
const counter = (function () {
  let count = 0;

  return {
    increment: function () {
      count++;
    },

    getCount: function () {
      return count;
    }
  };
})();

counter.increment();
counter.increment();

console.log(counter.getCount());

// Output:
// 2
```

Here, the `count` variable cannot be accessed directly from outside the IIFE. It can only be modified through the exposed methods.

### 5. IIFE vs Normal Function

| Feature | Normal Function | IIFE |
|---|---|---|
| Execution | Called explicitly | Invoked immediately after definition |
| Syntax | Function declaration or expression | Function expression followed by invocation |
| Scope | Function scope | Function scope |
| Reusability | Can be called multiple times | Usually executed once |
| Common use | Reusable functionality | Encapsulation and initialization |

### 6. Common Interview Follow-Up Questions

**Q1. Why do we wrap an IIFE inside parentheses?**

JavaScript treats a function declaration differently from a function expression. Wrapping the function in parentheses makes it a function expression, allowing it to be invoked immediately.

**Q2. Can we pass parameters to an IIFE?**

Yes. We can pass arguments just like a normal function.

```javascript
(function (a, b) {
  console.log(a + b);
})(10, 20);

// Output: 30
```

**Q3. Can an IIFE return a value?**

Yes. An IIFE can return a value, and we can store that value in a variable.

**Q4. Does an IIFE create a new scope?**

Yes. An IIFE creates a function scope. Variables declared inside it are not directly accessible outside the function.

**Q5. Can we use arrow functions as IIFEs?**

Yes. Arrow functions can also be immediately invoked.

```javascript
(() => {
  console.log("IIFE using arrow function");
})();
```

**Q6. Is IIFE still used in modern JavaScript?**

Yes, but its usage has decreased because modern JavaScript provides block scope through `let` and `const`, ES modules, and other ways to encapsulate code.

IIFEs are still useful in certain situations, especially when we need an immediately executed function scope.

**Q7. What is the difference between IIFE and a normal function expression?**

A normal function expression is defined and stored in a variable or passed somewhere for later execution. An IIFE is invoked immediately after its definition.

### Quick Revision

- **IIFE:** Immediately Invoked Function Expression.
- **Execution:** Executes immediately after definition.
- **Syntax:** `(function(){})()`.
- **Scope:** Creates a private function scope.
- **Purpose:** Avoids global namespace pollution and helps encapsulate variables.
- **Parameters:** Supports arguments like normal functions.
- **Return value:** Can return values.
- **Modern usage:** Less common due to ES modules and block-scoped variables, but still useful.

## 39. Pass by Value vs Pass by Reference in JavaScript

In JavaScript, arguments are passed to functions by value. However, the behavior differs depending on whether the value is a primitive or an object reference.

### 1. What Is Pass by Value?

**Pass by Value** means a copy of the variable's value is passed to a function.

Any changes made to the parameter inside the function do not affect the original variable.

**Example:**

```javascript
let num = 10;

function updateValue(value) {
    value = 20;
    console.log("Inside function:", value);
}

updateValue(num);

console.log("Outside function:", num);
```

**Output:**

```text
Inside function: 20
Outside function: 10
```

**Explanation:**

1. `num` contains the value `10`.
2. When `num` is passed to `updateValue()`, its value is copied into `value`.
3. Changing `value` to `20` does not change the original `num`.
4. Therefore, `num` remains `10`.

This happens with primitive data types such as:

- Number
- String
- Boolean
- Undefined
- Null
- BigInt
- Symbol

### 2. What Is Pass by Reference?

In traditional pass-by-reference languages, a function receives a reference to the original variable itself.

Changes made through that reference can affect the original variable.

JavaScript does **not** use traditional pass-by-reference when passing function arguments.

However, objects can produce similar-looking behavior because the value being copied is an object reference.

### 3. How JavaScript Handles Objects

When an object is passed to a function, JavaScript copies the reference value.

Both the original variable and the function parameter initially refer to the same object.

**Example:**

```javascript
let user = {
    name: "Rahul",
    age: 25
};

function updateUser(obj) {
    obj.age = 30;
}

updateUser(user);

console.log(user);
```

**Output:**

```javascript
{
    name: "Rahul",
    age: 30
}
```

**Explanation:**

1. `user` stores a reference to an object.
2. When passed to `updateUser()`, that reference value is copied into `obj`.
3. Both `user` and `obj` refer to the same object.
4. Updating `obj.age` modifies that shared object.
5. Therefore, the change is visible through `user`.

### 4. Important Difference: Reassigning an Object

Now, let's try something different.

```javascript
let user = {
    name: "Rahul",
    age: 25
};

function updateUser(obj) {
    obj = {
        name: "Amit",
        age: 30
    };
}

updateUser(user);

console.log(user);
```

**Output:**

```javascript
{
    name: "Rahul",
    age: 25
}
```

**Why?**

- Initially, `obj` and `user` refer to the same object.
- Inside the function, `obj` is reassigned to a completely new object.
- This only changes the local parameter `obj`.
- The original `user` variable still refers to the original object.

This proves that JavaScript passes the object reference **by value**, not by traditional reference.

### 5. Comparison: Primitive vs Object

| Feature | Primitive Values | Objects |
|---|---|---|
| What gets copied? | Primitive value | Object reference value |
| Can function modify original data? | No, by reassignment | Yes, by modifying object properties |
| Can reassignment affect original variable? | No | No |
| Examples | Number, String, Boolean | Object, Array, Function |

### 6. How to Avoid Modifying the Original Object?

If you don't want a function to modify the original object, create a copy.

**Using the Spread Operator:**

```javascript
let user = {
    name: "Rahul",
    age: 25
};

function updateUser(obj) {
    const copiedUser = { ...obj };
    copiedUser.age = 30;

    console.log("Inside function:", copiedUser);
}

updateUser(user);

console.log("Outside function:", user);
```

**Output:**

```text
Inside function: { name: "Rahul", age: 30 }
Outside function: { name: "Rahul", age: 25 }
```

**Important:** The spread operator creates a shallow copy. Nested objects are still shared unless you copy them separately or use an appropriate deep-cloning approach.

---

### 7. Common Interview Follow-up Questions

**Q1. Does JavaScript support pass by reference?**

No. JavaScript passes all function arguments by value. For objects, the copied value is a reference to the object.

**Q2. Why can we modify an object inside a function but not a number?**

Because modifying an object's property changes the shared object. Reassigning a primitive parameter only changes the local parameter.

**Q3. Are arrays passed by value or reference in JavaScript?**

Arrays are objects, so their reference values are copied when passed to functions. Both variables can initially refer to the same array.

```javascript
let numbers = [1, 2, 3];

function updateArray(arr) {
    arr.push(4);
}

updateArray(numbers);

console.log(numbers);
```

Output:

```text
[1, 2, 3, 4]
```

**Q4. What is the difference between shallow copy and deep copy?**

- **Shallow Copy:** Copies the top-level properties, but nested objects are still shared.
- **Deep Copy:** Creates independent copies of nested objects as well.

**Q5. What happens when we reassign an object parameter inside a function?**

Only the local parameter gets a new reference. The original variable remains unchanged.

---

### 8. Quick Revision

- JavaScript always passes function arguments by value.
- Primitive values are copied directly.
- For objects and arrays, the object reference value is copied.
- Modifying object properties inside a function can affect the original object.
- Reassigning the function parameter does not affect the original variable.
- Use shallow or deep copying when you need to avoid modifying the original object.

**One-Line Interview Answer:**

JavaScript uses pass by value for all function arguments. For objects and arrays, it copies the reference value, which allows functions to modify the original object's properties, but reassignment of the parameter does not change the original variable.

## 40. Why does removing the disabled attribute in DevTools make a button functional in plain HTML/JS, but not in React?
In plain HTML with JavaScript, when we add an onclick handler directly to a button, the event listener is attached at the DOM level. If we remove the disabled attribute using Chrome DevTools, the button immediately becomes functional because the DOM event handler is still intact.

In React, things work differently. React uses a virtual DOM and a synthetic event system to control how elements behave. When we set disabled={true} in React, React doesn’t just set the DOM attribute — it also ensures that the button’s onClick will not fire while React considers it disabled.

So, even if we manually remove the disabled attribute from the real DOM in DevTools, React’s internal state still says the button is disabled, and React’s synthetic event system prevents the onClick from firing. On the next re-render, React may even put the attribute back.

## 41. Undefined vs Not Defined in JavaScript

In JavaScript, `undefined` and `not defined` are two different concepts.

- **Undefined:** A variable has been declared, but it has not been assigned a value. JavaScript initializes it with `undefined`.
- **Not Defined:** A variable does not exist in the accessible scope. Accessing it results in a `ReferenceError`.

### 1. What Is Undefined?

`undefined` is a primitive data type in JavaScript.

When a variable is declared but no value is assigned, JavaScript initializes it with `undefined`.

**Example:**

```javascript
console.log(a); // undefined

var a = 10;

console.log(a); // 10
```

**Output:**

```text
undefined
10
```

**Explanation:**

1. During the creation phase of the execution context, JavaScript allocates memory for the `var` variable.
2. It initializes the variable with `undefined`.
3. During the execution phase, the assignment `a = 10` takes place.
4. Therefore, the first `console.log()` prints `undefined`, and the second prints `10`.

**Another Example:**

```javascript
let name;

console.log(name); // undefined
```

Here, the variable is declared but no value is assigned.

### 2. What Is Not Defined?

Not defined means JavaScript cannot find the variable in the current scope or any accessible outer scope.

When we try to access such a variable, JavaScript throws a `ReferenceError`.

**Example:**

```javascript
console.log(age);
```

**Output:**

```text
ReferenceError: age is not defined
```

**Explanation:**

1. The variable `age` has not been declared in an accessible scope.
2. JavaScript cannot resolve the identifier.
3. Therefore, it throws a `ReferenceError`.

### 3. Difference Between Undefined and Not Defined

| Feature | Undefined | Not Defined |
|---|---|---|
| Meaning | Variable exists but has no assigned value | Variable cannot be found in the accessible scope |
| Memory | Binding exists | No accessible binding exists |
| Value | `undefined` | No value can be retrieved |
| Error | No error when reading a declared, initialized binding | `ReferenceError` when accessing an unresolved identifier |
| Example | `let a; console.log(a)` | `console.log(b)` when `b` is undeclared |

### 4. Connection With the Execution Context

JavaScript executes code using an execution context.

During the creation phase, JavaScript sets up the environment for variables and functions.

For example:

```javascript
console.log(a);
console.log(b);

var a = 10;
let b = 20;
```

**Output:**

```text
undefined

ReferenceError: Cannot access 'b' before initialization
```

**Why does this happen?**

- `var a` is initialized with `undefined` during the creation phase, so accessing it before its assignment returns `undefined`.
- `let b` is also created during the creation phase, but it remains uninitialized until its declaration is evaluated.
- Accessing `b` before initialization results in a `ReferenceError`.

This period is called the **Temporal Dead Zone (TDZ)**.

### 5. What Is the Temporal Dead Zone (TDZ)?

The Temporal Dead Zone is the time between entering a scope and the point where a `let` or `const` variable is initialized.

During this period, the variable exists in the scope but cannot be accessed.

**Example:**

```javascript
console.log(name);

let name = "Rahul";
```

**Output:**

```text
ReferenceError: Cannot access 'name' before initialization
```

**Important:**

- `var` variables are initialized with `undefined`.
- `let` and `const` variables are uninitialized until their declaration is evaluated.
- Accessing `let` or `const` before initialization throws a `ReferenceError`.

### 6. Is Undefined a Data Type in JavaScript?

Yes. `undefined` is a primitive data type.

```javascript
let value;

console.log(typeof value);     // "undefined"
console.log(typeof undefined); // "undefined"
```

Interestingly:

```javascript
console.log(typeof notDeclared); // "undefined"
```

Even though `notDeclared` does not exist, `typeof` does not throw a `ReferenceError` for an undeclared identifier.

However, this exception does not apply to variables in the Temporal Dead Zone:

```javascript
console.log(typeof name);
let name = "Rahul";
```

This still throws a `ReferenceError`.

### 7. Common Interview Follow-up Questions

**Q1. What is the difference between null and undefined?**

- `undefined` means a variable has not been assigned a value.
- `null` represents the intentional absence of an object value.

```javascript
let a;
let b = null;

console.log(a); // undefined
console.log(b); // null
```

**Q2. What is the output of `typeof null`?**

```javascript
console.log(typeof null);
```

Output:

```text
object
```

This is a historical JavaScript behavior and is not an indication that `null` is an object.

**Q3. Can we explicitly assign undefined to a variable?**

Yes.

```javascript
let name = "Rahul";

name = undefined;

console.log(name); // undefined
```

However, assigning `undefined` explicitly is generally less descriptive than using `null` when intentionally representing the absence of a value.

**Q4. Does `typeof` throw an error for an undeclared variable?**

No, not when checking an unresolved identifier.

```javascript
console.log(typeof userName); // "undefined"
```

But accessing it directly throws a `ReferenceError`.

**Q5. Are `let` and `const` variables allocated memory before execution?**

Yes. Their bindings are created when the scope is instantiated, but they remain uninitialized until execution reaches their declarations. They are in the Temporal Dead Zone before that point.

---

### 8. Quick Revision

- `undefined` means a variable exists but has no assigned value.
- Not defined means JavaScript cannot find the variable in the accessible scope.
- Accessing an undeclared variable throws a `ReferenceError`.
- `var` variables are initialized with `undefined`.
- `let` and `const` are uninitialized until their declarations are evaluated.
- The Temporal Dead Zone applies to `let` and `const`.
- `typeof` on an undeclared identifier returns `"undefined"`.

**One-Line Interview Answer:**

Undefined means a variable has been declared and initialized with the default value `undefined`, but not defined means the variable cannot be found in the accessible scope, and accessing it results in a `ReferenceError`.


## 42. Execution Context in JavaScript?

An **Execution Context** is the environment in which JavaScript code is evaluated and executed.

JavaScript creates an execution context to manage variables, functions, scope, and the execution of code.

Every JavaScript program runs inside an execution context.

An execution context has two main components:

1. **Memory Component (Variable Environment):** Stores variables and function declarations.
2. **Code Component (Thread of Execution):** Executes code one line at a time.

### 1. Components of Execution Context

#### A. Memory Component (Variable Environment)

The memory component stores information about variables and functions.

- Variables declared using `var` are initialized with `undefined`.
- Variables declared using `let` and `const` are created but remain uninitialized until their declarations are evaluated.
- Function declarations are stored with their function definitions.

**Example:**

```javascript
var name = "Rahul";

function greet() {
    var message = "Hello";
    console.log(message);
}
```

During the creation phase, JavaScript sets up the bindings for variables and functions in the execution context.

#### B. Code Component (Thread of Execution)

The code component is responsible for executing JavaScript statements.

- JavaScript executes synchronous code sequentially.
- Each statement is evaluated according to the execution flow.
- When a function is called, a new function execution context is created.

JavaScript is generally described as a single-threaded language because synchronous JavaScript code executes on one call stack at a time.

### 2. Types of Execution Context

JavaScript primarily creates two types of execution contexts:

#### A. Global Execution Context (GEC)

The Global Execution Context is created when JavaScript starts executing a script.

**Key points:**

- It is the default execution context.
- It is created once for a given script execution environment.
- It sets up the global environment.
- In a browser classic script, the global `this` value refers to `window`.
- In an ES module, top-level `this` is `undefined`.

**Example:**

```javascript
var a = 10;

function greet() {
    console.log("Hello");
}

console.log(a);
greet();
```

When this code executes, JavaScript first creates the Global Execution Context.

#### B. Function Execution Context (FEC)

A Function Execution Context is created whenever a function is invoked.

Each function call gets its own execution context with its own local bindings and execution state.

**Example:**

```javascript
var a = 10;

function multiply() {
    var b = 20;
    console.log(a * b);
}

multiply();
```

**Explanation:**

1. JavaScript creates the Global Execution Context.
2. It initializes the global bindings.
3. When `multiply()` is called, JavaScript creates a Function Execution Context.
4. The local variable `b` is available inside that function context.
5. After the function completes, its execution context is removed from the call stack.

### 3. Phases of Execution Context

An execution context is commonly explained in two phases:

#### A. Creation Phase (Memory Creation Phase)

During this phase, JavaScript prepares the execution environment before executing the statements.

It:

1. Creates bindings for variables and functions.
2. Initializes `var` declarations with `undefined`.
3. Creates uninitialized bindings for `let` and `const`.
4. Makes function declarations available with their definitions.
5. Sets up the relevant scope and `this` binding.

**Example:**

```javascript
console.log(a);
greet();

var a = 10;

function greet() {
    console.log("Hello JavaScript");
}
```

During the creation phase:

| Identifier | Initial state |
|---|---|
| `a` | `undefined` |
| `greet` | Function definition |

#### B. Execution Phase (Code Execution Phase)

During this phase, JavaScript executes the code statement by statement.

- Values are assigned to variables.
- Expressions are evaluated.
- Functions are invoked.
- New execution contexts are created when functions are called.

**Example:**

```javascript
var a = 10;

function add() {
    var b = 20;
    console.log(a + b);
}

add();
```

**Output:**

```text
30
```

**Explanation:**

1. Global Execution Context is created.
2. `a` is initialized with `undefined` during creation.
3. `add` is stored as a function declaration.
4. During execution, `a` is assigned `10`.
5. `add()` is invoked, creating a Function Execution Context.
6. `b` is assigned `20`.
7. `a + b` evaluates to `30`.
8. The function completes, and its execution context is popped from the call stack.

### 4. What Is the Call Stack?

The Call Stack is a Last In, First Out (LIFO) data structure used by JavaScript to keep track of active execution contexts.

It manages which function is currently executing and where execution should resume after a function finishes.

**Example:**

```javascript
function first() {
    console.log("First");

    second();
}

function second() {
    console.log("Second");

    third();
}

function third() {
    console.log("Third");
}

first();
```

**Output:**

```text
First
Second
Third
```

**Call Stack Execution:**

```text
Step 1: Global Execution Context

Step 2: first() is called

Step 3: second() is called

Step 4: third() is called

Step 5: third() completes and is removed

Step 6: second() completes and is removed

Step 7: first() completes and is removed

Step 8: Global Execution Context remains
```

The stack grows as functions are called and shrinks as functions return.

### 5. Execution Context vs Call Stack

| Execution Context | Call Stack |
|---|---|
| Environment where JavaScript code executes | Data structure that manages active execution contexts |
| Contains execution-related information | Tracks the order of execution |
| Created for global code and function invocations | Pushes and pops execution contexts |
| Manages variables, scope, and `this` | Follows LIFO order |

### 6. Important Interview Follow-up Questions

**Q1. When is the Global Execution Context created?**

It is created when JavaScript begins executing a script.

**Q2. How many Function Execution Contexts are created when a function is called multiple times?**

A new Function Execution Context is created for every function invocation.

**Q3. What happens when a function execution is completed?**

Its execution context is removed from the call stack, and execution resumes in the previous context.

**Q4. What is the difference between the creation phase and execution phase?**

- Creation Phase: Sets up bindings, scope, and other execution-related information.
- Execution Phase: Executes statements and evaluates expressions.

**Q5. Is JavaScript single-threaded?**

JavaScript synchronous execution typically runs on a single thread using a call stack. Browser and Node.js runtimes provide additional mechanisms for handling asynchronous operations.

**Q6. What happens when a function calls itself?**

A new Function Execution Context is created for every recursive invocation and pushed onto the call stack. Excessive recursion can cause a stack overflow.

**Q7. What is a Stack Overflow?**

A stack overflow occurs when the call stack exceeds its available capacity, commonly due to excessive or infinite recursion.

Example:

```javascript
function callMe() {
    callMe();
}

callMe();
```

This eventually results in a `RangeError: Maximum call stack size exceeded` in typical JavaScript environments.

---

### 7. Quick Revision

- Execution Context is the environment where JavaScript code is evaluated and executed.
- It has two commonly described components: Memory Component and Code Component.
- Global Execution Context is created for script execution.
- Function Execution Context is created whenever a function is invoked.
- Creation Phase sets up bindings and execution-related information.
- Execution Phase executes statements.
- Call Stack manages active execution contexts using LIFO order.
- Every function invocation gets its own execution context.

**One-Line Interview Answer:**

An Execution Context is the environment in which JavaScript code is executed. It manages variables, functions, scope, and execution flow. It is commonly explained using two components: the Memory Component (Variable Environment) and the Code Component (Thread of Execution).

## 43.Execution Order of setTimeout(), Promise.then(), and process.nextTick() in Node.js

### 1. What is the Execution Order?

In Node.js, `process.nextTick()`, `Promise.then()`, and `setTimeout()` are used to schedule callbacks for execution at different stages of the asynchronous execution process.

When all three are scheduled during the same synchronous execution in a typical Node.js CommonJS module, their execution order is:

1. Synchronous Code
2. `process.nextTick()` callbacks
3. `Promise.then()` callbacks
4. `setTimeout()` callback (when its timer becomes eligible)

**Important:** This is the typical ordering for callbacks scheduled during the initial synchronous execution of a CommonJS module. More complex execution contexts can produce different ordering details.

### 2. Understanding the Three Mechanisms

#### A. process.nextTick()

`process.nextTick()` is a Node.js-specific API that schedules a callback to execute after the current JavaScript operation completes, before Node.js continues to the next Event Loop phase.

**Example:**

```javascript
console.log("Start");

process.nextTick(() => {
    console.log("Next Tick");
});

console.log("End");
```

**Output:**

```text
Start
End
Next Tick
```

**Explanation:**

- `Start` executes synchronously.
- `process.nextTick()` schedules its callback.
- `End` executes synchronously.
- After the current synchronous execution completes, the nextTick callback executes.

#### B. Promise.then()

`Promise.then()` schedules its callback in the Promise Microtask Queue.

**Example:**

```javascript
console.log("Start");

Promise.resolve().then(() => {
    console.log("Promise");
});

console.log("End");
```

**Output:**

```text
Start
End
Promise
```

**Explanation:**

- `Start` executes synchronously.
- The Promise callback is scheduled as a microtask.
- `End` executes synchronously.
- After synchronous execution finishes, the Promise callback executes.

#### C. setTimeout()

`setTimeout()` schedules a callback to execute after a specified delay.

**Example:**

```javascript
console.log("Start");

setTimeout(() => {
    console.log("Timer");
}, 0);

console.log("End");
```

**Output:**

```text
Start
End
Timer
```

**Explanation:**

- `Start` executes synchronously.
- `setTimeout()` schedules a timer callback.
- `End` executes synchronously.
- The timer callback executes when it becomes eligible and Node.js reaches the appropriate Event Loop processing point.

**Important:** `setTimeout(callback, 0)` does not mean the callback executes immediately.

### 3. Example: All Three in the Same Block

This is the most common interview question.

```javascript
console.log("Start");

setTimeout(() => {
    console.log("setTimeout");
}, 0);

Promise.resolve().then(() => {
    console.log("Promise.then");
});

process.nextTick(() => {
    console.log("process.nextTick");
});

console.log("End");
```

**Output:**

```text
Start
End
process.nextTick
Promise.then
setTimeout
```

#### Step-by-Step Explanation

**Step 1: Synchronous execution**

```javascript
console.log("Start");
```

Output: `Start`

**Step 2: Schedule setTimeout callback**

```javascript
setTimeout(() => {
    console.log("setTimeout");
}, 0);
```

The timer callback is scheduled for later execution.

**Step 3: Schedule Promise callback**

```javascript
Promise.resolve().then(() => {
    console.log("Promise.then");
});
```

The Promise callback is added to the Microtask Queue.

**Step 4: Schedule process.nextTick callback**

```javascript
process.nextTick(() => {
    console.log("process.nextTick");
});
```

The callback is added to Node.js's nextTick queue.

**Step 5: Continue synchronous execution**

```javascript
console.log("End");
```

Output: `End`

**Step 6: Process queued callbacks**

Node.js processes the scheduled callbacks in this order:

1. `process.nextTick()` executes first.
2. Promise microtasks execute next.
3. The timer callback executes when eligible.

### 4. Comparison Between process.nextTick(), Promise.then(), and setTimeout()

| Feature | process.nextTick() | Promise.then() | setTimeout() |
|---|---|---|---|
| Environment | Node.js | Browser and Node.js | Browser and Node.js |
| Scheduling mechanism | Next Tick Queue | Microtask Queue | Timer / Task scheduling |
| Execution | After current operation | After current synchronous execution | When timer becomes eligible |
| Priority in the basic CommonJS example | First | Second | Third |
| Delay parameter | No | No | Yes |
| Common use | Scheduling immediate follow-up work | Promise-based asynchronous operations | Delayed execution |

### 5. Example: Nested Callbacks

Let's understand what happens when callbacks schedule other callbacks.

```javascript
console.log("Start");

process.nextTick(() => {
    console.log("NextTick 1");

    process.nextTick(() => {
        console.log("NextTick 2");
    });
});

Promise.resolve().then(() => {
    console.log("Promise 1");

    process.nextTick(() => {
        console.log("NextTick 3");
    });

    Promise.resolve().then(() => {
        console.log("Promise 2");
    });
});

setTimeout(() => {
    console.log("setTimeout");
}, 0);

console.log("End");
```

**Output in a typical Node.js CommonJS module:**

```text
Start
End
NextTick 1
NextTick 2
Promise 1
Promise 2
NextTick 3
setTimeout
```

### Explanation

1. `Start` and `End` execute synchronously.
2. The initial nextTick queue contains `NextTick 1`.
3. `NextTick 1` executes and schedules `NextTick 2`.
4. `NextTick 2` executes before Promise microtasks.
5. `Promise 1` executes.
6. It schedules `NextTick 3` and `Promise 2`.
7. `Promise 2` executes as part of the ongoing microtask checkpoint.
8. After the microtask checkpoint, Node.js processes `NextTick 3`.
9. The timer callback executes afterward.

**Important interview concept:**

A `process.nextTick()` callback scheduled inside a Promise callback does not interrupt the currently draining Promise microtask queue. It executes after that microtask checkpoint, before Node.js continues to the next Event Loop phase.

### 6. Browser vs Node.js Execution Order

There is an important difference between browser JavaScript and Node.js.

| Feature | Browser | Node.js |
|---|---|---|
| `setTimeout()` | Supported | Supported |
| `Promise.then()` | Supported | Supported |
| `process.nextTick()` | Not available natively | Supported |
| Next Tick Queue | Not available | Available |
| Promise Microtask Queue | Available | Available |

**Browser execution example:**

```javascript
console.log("Start");

setTimeout(() => {
    console.log("setTimeout");
}, 0);

Promise.resolve().then(() => {
    console.log("Promise");
});

console.log("End");
```

**Output:**

```text
Start
End
Promise
setTimeout
```

The browser does not have Node.js's `process.nextTick()` mechanism.

### 7. Important Points About process.nextTick()

- `process.nextTick()` is specific to Node.js.
- It is not one of the libuv Event Loop phases.
- Its callback executes before Promise microtasks at normal scheduling checkpoints.
- Continuously scheduling nextTick callbacks can starve the Event Loop.
- It should not be used unnecessarily when a Promise or another scheduling mechanism is more appropriate.

**Example of Event Loop starvation:**

```javascript
function recursiveNextTick() {
    process.nextTick(recursiveNextTick);
}

recursiveNextTick();

setTimeout(() => {
    console.log("Timer executed");
}, 0);
```

The timer callback may never execute because Node.js keeps processing newly scheduled nextTick callbacks.

### 8. Real-World Use Cases

| Mechanism | Real-world use |
|---|---|
| `process.nextTick()` | Scheduling a callback after the current operation, before the next Event Loop phase |
| `Promise.then()` | Handling API responses, asynchronous operations, and Promise chains |
| `setTimeout()` | Delayed notifications, debouncing, and scheduling future operations |

For example, in a Node.js backend:

```javascript
console.log("Request received");

Promise.resolve().then(() => {
    console.log("Processing Promise");
});

process.nextTick(() => {
    console.log("Next Tick Callback");
});

setTimeout(() => {
    console.log("Delayed Operation");
}, 1000);
```

**Typical output:**

```text
Request received
Next Tick Callback
Processing Promise
Delayed Operation
```

### 9. Important Interview Questions

**Q1. What is the execution order of process.nextTick(), Promise.then(), and setTimeout() in Node.js?**

In a typical Node.js CommonJS module, when all three are scheduled during the same synchronous execution, the order is:

1. Synchronous code
2. `process.nextTick()` callbacks
3. Promise `.then()` callbacks
4. `setTimeout()` callback when its timer becomes eligible.

**Q2. Why does process.nextTick() execute before Promise.then()?**

Node.js maintains a dedicated nextTick queue that is processed before the Promise microtask queue at normal scheduling checkpoints. Therefore, callbacks scheduled using `process.nextTick()` generally execute before Promise callbacks.

**Q3. Is process.nextTick() part of the Event Loop phases?**

No. `process.nextTick()` uses a separate Node.js scheduling mechanism. It is not one of the libuv Event Loop phases.

**Q4. Can process.nextTick() block the Event Loop?**

Yes. If nextTick callbacks continuously schedule more nextTick callbacks, Node.js can keep processing them and delay other Event Loop operations, including timers and I/O callbacks. This behavior is called Event Loop starvation.

**Q5. Does setTimeout(callback, 0) execute immediately?**

No. It schedules a timer callback with a zero-millisecond delay. The callback executes only when the timer becomes eligible and the Event Loop can process it.

**Q6. Does process.nextTick() work in browsers?**

No. `process.nextTick()` is a Node.js-specific API and is not available natively in browsers.

**Q7. What happens when process.nextTick() is called inside a Promise.then() callback?**

The nextTick callback does not interrupt the currently executing microtask checkpoint. It is processed after the current microtask queue is drained, before Node.js continues to the next Event Loop phase.

### 10. Quick Revision

- `process.nextTick()` is a Node.js-specific scheduling mechanism.
- `Promise.then()` schedules a Promise microtask.
- `setTimeout()` schedules a timer callback.
- In a typical CommonJS example, nextTick callbacks execute before Promise microtasks.
- Promise microtasks execute before the next eligible timer task.
- `process.nextTick()` is not a libuv Event Loop phase.
- `setTimeout(callback, 0)` does not execute immediately.
- Excessive nextTick callbacks can cause Event Loop starvation.
- Browser JavaScript does not provide `process.nextTick()`.

**Golden Rule:**

For the basic Node.js CommonJS interview example:

Synchronous Code → process.nextTick() → Promise.then() → setTimeout()

## 44. Prototypal Inheritance vs Class Syntax in JavaScript

### 1. What is Prototypal Inheritance?

JavaScript uses **Prototypal Inheritance**, which means objects can inherit properties and methods directly from other objects through a prototype chain.

Every ordinary JavaScript object has an internal link called `[[Prototype]]`, which points to another object or `null`.

When we try to access a property on an object:

1. JavaScript first searches for the property on the object itself.
2. If the property is not found, it searches in the object's prototype.
3. If it is still not found, it continues searching up the prototype chain.
4. If the property is not found anywhere, JavaScript returns `undefined`.

This mechanism is called the **Prototype Chain**.

#### Example: Basic Prototypal Inheritance

```javascript
const parent = {
    greet() {
        console.log("Hello from parent");
    }
};

const child = {
    name: "Sajal"
};

// Set parent as the prototype of child
Object.setPrototypeOf(child, parent);

child.greet();
console.log(child.name);
```

**Output:**

```text
Hello from parent
Sajal
```

**Explanation:**

- `child` has its own property called `name`.
- `child` does not have a `greet()` method.
- JavaScript searches the prototype of `child`.
- It finds `greet()` inside `parent`.
  - Therefore, `child.greet()` works.

#### Understanding the Prototype Chain

```text
       child object
       ├── name: "Sajal"
       │
       ▼
       parent object
       ├── greet()
       │
       ▼
       Object.prototype
       ├── toString()
       ├── hasOwnProperty()
       │
       ▼
       null
```

This is how JavaScript looks up inherited properties and methods.

### 2. What is the Prototype Property?

This is an important concept because interviewers often confuse developers with `prototype` and `__proto__`.

They are related, but they are not the same.

#### A. prototype

The `prototype` property is available on constructor functions and is used as the prototype for objects created using that constructor with `new`.

Example:

```javascript
function User(name) {
    this.name = name;
}

User.prototype.greet = function () {
    console.log(`Hello, ${this.name}`);
};

const user1 = new User("Sajal");

user1.greet();
```

**Output:**

```text
Hello, Sajal
```

Here:

- `User.prototype` is an object.
- `user1` inherits from `User.prototype`.
- The `greet()` method is shared through the prototype rather than being recreated for every instance.

#### B. **proto**

`__proto__` is a legacy accessor that exposes an object's internal prototype.

```javascript
console.log(user1.__proto__ === User.prototype);

// Output:
// true
```

A better modern way to inspect an object's prototype is:

```javascript
console.log(Object.getPrototypeOf(user1) === User.prototype);

// Output:
// true
```

#### prototype vs **proto**

| Feature            | prototype                                           | **proto**                          |
| ------------------ | --------------------------------------------------- | ---------------------------------- |
| Belongs to         | Constructor functions                               | Objects through a legacy accessor  |
| Purpose            | Defines the prototype used by constructed instances | Gets or sets an object's prototype |
| Example            | `User.prototype`                                    | `user1.__proto__`                  |
| Modern alternative | No direct replacement needed                        | `Object.getPrototypeOf()`          |

**Important:** Not every function has a `prototype` property. For example, arrow functions cannot be used as constructors and do not have a constructor `prototype` property.

### 3. What is Class Syntax in JavaScript?

JavaScript introduced the `class` keyword in ES6 (ES2015).

Class syntax provides a cleaner and more structured way to create objects and implement inheritance.

Although class syntax looks similar to classes in Java or C++, JavaScript still uses prototypes internally for instance inheritance.

#### Example: Creating a Class

```javascript
class User {
    constructor(name) {
        this.name = name;
    }

    greet() {
        console.log(`Hello, ${this.name}`);
    }
}

const user1 = new User("Sajal");
const user2 = new User("Rahul");

user1.greet();
user2.greet();
```

**Output:**

```text
Hello, Sajal
Hello, Rahul
```

**Explanation:**

- `class User` defines a class.
- `constructor()` initializes the object when it is created.
- `new User()` creates a new instance.
- `greet()` is defined on `User.prototype`, so instances share the method.

We can verify this:

```javascript
console.log(
    Object.getPrototypeOf(user1) === User.prototype
);

// Output:
// true
```

This proves that JavaScript classes use prototypes internally.

### 4. Implementing Inheritance Using Constructor Functions

Before ES6, developers commonly implemented inheritance using constructor functions and prototypes.

**Example:**

```javascript
function Animal(name) {
    this.name = name;
}

Animal.prototype.eat = function () {
    console.log(`${this.name} is eating`);
};

function Dog(name, breed) {
    Animal.call(this, name);

    this.breed = breed;
}

// Establish prototype inheritance
Dog.prototype = Object.create(Animal.prototype);

// Restore constructor reference
Dog.prototype.constructor = Dog;

Dog.prototype.bark = function () {
    console.log(`${this.name} is barking`);
};

const dog = new Dog("Tommy", "Labrador");

dog.eat();
dog.bark();
```

**Output:**

```text
Tommy is eating
Tommy is barking
```

**Explanation:**

1. `Animal` is the parent constructor function.
2. `Dog` is the child constructor function.
3. `Animal.call(this, name)` executes the parent constructor with the new Dog instance as `this`.
4. `Object.create(Animal.prototype)` creates an object whose prototype is `Animal.prototype`.
5. `Dog.prototype` is assigned that object.
6. The `constructor` property is restored to `Dog`.
7. The Dog instance can access methods from both `Dog.prototype` and `Animal.prototype`.

**Important:** `Animal.call()` initializes instance properties, whereas `Object.create()` establishes prototype inheritance. Both are needed for this pattern.

### 5. Implementing Inheritance Using Class Syntax

ES6 introduced `extends` and `super` to simplify inheritance.

We can rewrite the previous example using classes.

```javascript
class Animal {
    constructor(name) {
        this.name = name;
    }

    eat() {
        console.log(`${this.name} is eating`);
    }
}

class Dog extends Animal {
    constructor(name, breed) {
        super(name);

        this.breed = breed;
    }

    bark() {
        console.log(`${this.name} is barking`);
    }
}

const dog = new Dog("Tommy", "Labrador");

dog.eat();
dog.bark();
```

**Output:**

```text
Tommy is eating
Tommy is barking
```

**Explanation:**

- `Animal` is the parent class.
- `Dog extends Animal` establishes inheritance.
- `super(name)` calls the parent constructor.
- `Dog` inherits the `eat()` method from `Animal.prototype`.
- `Dog` defines its own `bark()` method.

#### What is super()?

`super()` calls the parent class constructor from a derived class constructor.

Example:

```javascript
class Parent {
    constructor(name) {
        this.name = name;
    }
}

class Child extends Parent {
    constructor(name, age) {
        super(name);

        this.age = age;
    }
}

const child = new Child("Sajal", 27);

console.log(child.name); // Sajal
console.log(child.age);  // 27
```

**Important:**

- In a derived class constructor, you must call `super()` before accessing `this`.
- `super.method()` can also be used to call a parent class method.

### 6. How Does Class Inheritance Work Internally?

Consider:

```javascript
class Animal {
    eat() {
        console.log("Eating");
    }
}

class Dog extends Animal {
    bark() {
        console.log("Barking");
    }
}

const dog = new Dog();
```

The prototype chain looks conceptually like this:

```text
dog instance
    |
    | [[Prototype]]
    ▼
Dog.prototype
    |
    | [[Prototype]]
    ▼
Animal.prototype
    |
    | [[Prototype]]
    ▼
Object.prototype
    |
    ▼
null
```

When we execute:

```javascript
dog.eat();
```

JavaScript:

1. Searches for `eat()` inside `dog`.
2. Does not find it.
3. Searches inside `Dog.prototype`.
4. Does not find it.
5. Searches inside `Animal.prototype`.
6. Finds `eat()` and executes it.

This is prototypal inheritance working behind class syntax.

### 7. Prototypal Inheritance vs Class Syntax

| Feature            | Prototypal Inheritance                   | Class Syntax                            |
| ------------------ | ---------------------------------------- | --------------------------------------- |
| Introduction       | Core JavaScript mechanism                | ES6 (ES2015)                            |
| Approach           | Objects inherit from other objects       | Uses class declarations and expressions |
| Syntax             | `Object.create()`, constructor functions | `class`, `extends`, `super`             |
| Inheritance        | Established through prototype links      | Established using `extends`             |
| Constructor        | Constructor functions are commonly used  | Uses `constructor()`                    |
| Parent constructor | `Parent.call(this, ...)`                 | `super(...)`                            |
| Method sharing     | Methods are placed on prototypes         | Class methods are placed on prototypes  |
| Readability        | Can be more verbose                      | More structured and readable            |

**Important conclusion:**

JavaScript is fundamentally prototype-based. ES6 class syntax provides a more convenient abstraction over the prototype inheritance mechanism, with some additional language semantics.

### 8. Important Differences Between Class Syntax and Constructor Functions

Although class syntax uses prototypes internally, classes are not exactly identical to traditional constructor functions.

Some important differences:

#### A. Classes must be called using new

```javascript
class User {}

User(); // TypeError
```

But a regular constructor function can technically be called without `new`:

```javascript
function User() {
    this.name = "Sajal";
}

User(); // Allowed in non-strict mode, but this may be global
```

Calling a constructor function without `new` is generally unsafe.

#### B. Class methods are non-enumerable

```javascript
class User {
    greet() {}
}

console.log(
    Object.keys(User.prototype)
);

// Output:
// []
```

Class methods are non-enumerable properties on the prototype.

#### C. Class bodies execute in strict mode

JavaScript class bodies automatically execute in strict mode, even if the surrounding script is not strict.

#### D. Classes have temporal dead zone behavior

Class declarations cannot be accessed before their declaration is evaluated.

```javascript
const user = new User();

class User {}
```

This throws a `ReferenceError`.

### 9. Real-World Example: MERN Application

Imagine building an e-commerce application.

We have different types of users:

- Admin
- Customer
- Seller

All users share common properties and methods, such as name, email, and login.

Using class inheritance:

```javascript
class User {
    constructor(name, email) {
        this.name = name;
        this.email = email;
    }

    login() {
        console.log(`${this.name} logged in`);
    }
}

class Admin extends User {
    manageUsers() {
        console.log("Managing users");
    }
}

class Customer extends User {
    placeOrder() {
        console.log("Placing order");
    }
}

const admin = new Admin("Sajal", "admin@example.com");
const customer = new Customer("Rahul", "rahul@example.com");

admin.login();
admin.manageUsers();

customer.login();
customer.placeOrder();
```

**Output:**

```text
Sajal logged in
Managing users
Rahul logged in
Placing order
```

This demonstrates how shared behavior can be inherited while individual classes implement their own functionality.

**Practical note:** In real MERN applications, JavaScript classes are useful in certain domain models and service abstractions, but React components and backend business logic do not always need class inheritance. Composition is often preferable when behavior needs to be combined flexibly.

### 10. Important Interview Questions

**Q1. What is prototypal inheritance in JavaScript?**

Prototypal inheritance is JavaScript's inheritance mechanism in which objects inherit properties and methods from other objects through the prototype chain. When a property is not found on an object, JavaScript searches its prototype and continues up the chain until the property is found or the chain ends.

**Q2. Is JavaScript class-based or prototype-based?**

JavaScript is fundamentally prototype-based. ES6 introduced class syntax to provide a cleaner way to create objects and implement inheritance, but instances still inherit methods through prototypes.

**Q3. What is the difference between prototype and **proto**?**

`prototype` is a property of constructor functions that defines the prototype used by instances created with `new`. `__proto__` is a legacy accessor that exposes an object's internal prototype.

**Q4. What is the difference between Object.create() and new?**

`Object.create()` creates an object with a specified prototype without invoking a constructor function.

`new` creates an instance using a constructor function or class, initializes its `this`, and establishes the appropriate prototype link.

**Q5. What is the purpose of extends in JavaScript?**

The `extends` keyword establishes inheritance between classes. The child class inherits accessible methods and static properties from the parent class through JavaScript's prototype mechanisms.

**Q6. What is the purpose of super()?**

`super()` invokes the parent class constructor from a derived class constructor. It allows the child class to initialize inherited properties before initializing its own properties.

**Q7. Are class methods stored inside every object instance?**

No. Class methods are stored on the class's prototype and shared by all instances. Instance properties initialized in the constructor belong to individual instances.

**Q8. What happens when JavaScript cannot find a property in the prototype chain?**

JavaScript continues searching until it reaches `null`. If the property is not found, the result is `undefined`.

**Q9. Can we achieve inheritance without using the class keyword?**

Yes. JavaScript supports prototypal inheritance directly using `Object.create()`, constructor functions, and prototype manipulation.

**Q10. Is class syntax just syntactic sugar over prototypes?**

Class syntax provides a cleaner abstraction over JavaScript's prototype system, but it also introduces specific semantics such as mandatory `new`, strict-mode class bodies, and special handling of constructors and methods. Therefore, it is more accurate to say that classes are built on top of the prototype system rather than being identical to constructor functions.

### 11. Quick Revision

- JavaScript uses prototypal inheritance internally.
- Objects can inherit properties and methods through their prototype chain.
- Every ordinary object has an internal `[[Prototype]]` link.
- `prototype` is a property commonly found on constructor functions.
- `__proto__` is a legacy accessor for an object's prototype.
- `Object.create()` creates an object with a specified prototype.
- ES6 introduced class syntax in 2015.
- `extends` establishes class inheritance.
- `super()` calls the parent constructor.
- Class methods are stored on the prototype, not duplicated in every instance.
- JavaScript classes are built on the prototype inheritance mechanism.
- Class syntax is more structured and readable, but JavaScript remains prototype-based.

