# Question 1

```javascript
function outer() {
    let count = 0;

    return function inner() {
        count++;
        console.log(count);
    };
}

const fn1 = outer();
const fn2 = outer();

fn1();
fn1();
fn2();
fn1();
fn2();
```

**Output:**

```text
1
2
1
3
2
```

**Explanation**

fn1 and fn2 have separate lexical environments and separate count variables.

# Question 2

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

**Explanation**

1. `var greet` is hoisted and initialized with `undefined`.
2. `greet()` is executed before the assignment.
3. JavaScript tries to call `undefined` as a function.
4. Therefore, a `TypeError` occurs.

# Question 3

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

# Question 4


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

# Question 5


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

# Question 6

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

# Question 7

```javascript
function multiplyBy(multiplier) {
    return function (number) {
        return number * multiplier;
    };
}

const double = multiplyBy(2);
const triple = multiplyBy(3);

console.log(double(5));
console.log(triple(5));
```

**Output:**

```text
10
15
```

**Explanation:**

- `multiplyBy(2)` creates a function that remembers `multiplier = 2`.
- `multiplyBy(3)` creates another function that remembers `multiplier = 3`.
- Each returned function retains its own lexical environment.

# Question 8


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

**Explanation**

1. `var` has function scope, not block scope.
2. All three callbacks close over the same `i` binding.
3. The loop completes before the callbacks execute.
4. At that point, `i` has become `4`.
5. Therefore, all callbacks print `4`.

# Question 9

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

**Explanation**

`let` creates a separate loop binding for each iteration, so each callback retains access to its corresponding value.

# Question 10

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

**Explanation**

The IIFE creates a separate function scope for each iteration. Each callback closes over its own `j` parameter.

# Question 11

```javascript
const user = {
    name: "Sajal"
};

function greet(city) {
    console.log(`${this.name} lives in ${city}`);
}

const newGreet = greet.bind(user, "Indore");

newGreet.call({ name: "Rahul" }, "Bhopal");
```

**Output**

```text
Sajal lives in Indore
```

**Explanation**

`bind()` permanently binds `this` to `user` and fixes the first argument as `"Indore"`. A later `call()` cannot override either.

# Question 12

```javascript
function multiply(a, b) {
    return a * b;
}

const double = multiply.bind(null, 2);

console.log(double(5));
console.log(double(10));
```

**Output**

```text
10
20
```

**Explanation**

- bind(null, 2) creates a new function.

- The first argument 2 is already provided.

- The remaining argument is supplied when calling double().

# Question 13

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

**Output**

```text
My name is Sajal, I live in Indore, India
```

**Explanation**

1. `bind()` creates a new function.
2. It binds `this` to the `user` object.
3. `"Indore"` is provided as the first argument in advance.
4. The returned function is stored in `newFunction`.
5. When `newFunction("India")` is called, the original function executes.