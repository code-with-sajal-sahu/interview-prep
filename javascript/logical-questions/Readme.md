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

# Question 13.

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

**Output**

```text
Start
End
Promise
setTimeout
```

**Explanation**

1. "Start" executes synchronously.
2. setTimeout() schedules a task.
3. Promise.resolve().then() schedules a microtask.
4. "End" executes synchronously.
5. The synchronous code finishes.
6. The Microtask Queue is processed first, so "Promise" executes.
7. The Event Loop then processes the timer task, so "setTimeout" executes.

# Question 14.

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

**Output**

```text
Start
End
Promise 1
Promise 2
Timer 1
Timer 2
```

**Explanation**

1. Synchronous code executes first.
2. Both Promise callbacks enter the Microtask Queue.
3. Both timer callbacks are scheduled as tasks.
4. The microtasks execute first, in their scheduling order.
5. The timer callbacks execute afterward, in their scheduling order in this example.

# Question 15.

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

**Output**

```text
Start
End
Promise 1
Promise 2
setTimeout
```

**Explanation**

1. `"Start"` executes.
2. The timer callback is scheduled.
3. The first Promise callback is scheduled as a microtask.
4. `"End"` executes.
5. `"Promise 1"` executes.
6. During that callback, another Promise callback is scheduled.
7. `"Promise 2"` executes before the next task.
8. `"setTimeout"` executes afterward.

**Important:** Microtasks added while processing the Microtask Queue are also processed before moving to the next task.

# Question 16.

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

# Question 17.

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

# Question 18.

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

# Question 19. 

```javascript
const user = {
    _name: "John",

    get name() {
        console.log("Getter called");
        return this._name;
    },

    set name(value) {
        console.log("Setter called");
        this._name = value;
    }
};

user.name = "Sajal";
console.log(user.name);
```

**Output**

```text
Setter called
Getter called
Sajal
```

**Explanation**

1. user.name = "Sajal" :arrow_right: Setter executes and updates this._name.

2. console.log(user.name) :arrow_right: Getter executes.

3. Getter returns "Sajal".

4. console.log() prints "Sajal".


# Question 20.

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

**Step-by-Step Explanation**

*Step 1: Synchronous execution*

```javascript
console.log("Start");
```

Output: `Start`

*Step 2: Schedule setTimeout callback*

```javascript
setTimeout(() => {
    console.log("setTimeout");
}, 0);
```

The timer callback is scheduled for later execution.

*Step 3: Schedule Promise callback*

```javascript
Promise.resolve().then(() => {
    console.log("Promise.then");
});
```

The Promise callback is added to the Microtask Queue.

*Step 4: Schedule process.nextTick callback*

```javascript
process.nextTick(() => {
    console.log("process.nextTick");
});
```

The callback is added to Node.js's nextTick queue.

*Step 5: Continue synchronous execution*

```javascript
console.log("End");
```

Output: `End`

*Step 6: Process queued callbacks*

Node.js processes the scheduled callbacks in this order:

1. `process.nextTick()` executes first.
2. Promise microtasks execute next.
3. The timer callback executes when eligible.

# Question 21.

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

**Explanation**

1. `Start` and `End` execute synchronously.
2. The initial nextTick queue contains `NextTick 1`.
3. `NextTick 1` executes and schedules `NextTick 2`.
4. `NextTick 2` executes before Promise microtasks.
5. `Promise 1` executes.
6. It schedules `NextTick 3` and `Promise 2`.
7. `Promise 2` executes as part of the ongoing microtask checkpoint.
8. After the microtask checkpoint, Node.js processes `NextTick 3`.
9. The timer callback executes afterward.

# Question 22.

```javascript
const parent = {
    name: "Parent",

    greet() {
        console.log(`Hello ${this.name}`);
    }
};

const child = Object.create(parent);

child.name = "Child";

child.greet();

console.log(child.hasOwnProperty("name"));
console.log(child.hasOwnProperty("greet"));
```

**Output**

```text
Hello Child
true
false
```

**Explanation**

- `child.name` is its own property, so `this.name` is `"Child"`.
- `greet()` is inherited from `parent`, but `this` refers to `child` when called as `child.greet()`.
- `hasOwnProperty("name")` returns `true` because `name` belongs directly to `child`.
- `hasOwnProperty("greet")` returns `false` because `greet` belongs to its prototype.

# Question 23.

What will be the value of count

```jsx
const [count, setCount] = useState(0);

const increment = () => {
  setCount(count + 1);
  setCount(count + 1);
  setCount(count + 1);
};
```
Answer:
```text
1
```
**Explanation**

All three calls use the same `count` value from the current render.

If `count` is `0`, all three calls request the value `1`.

# Question 24

```jsx
const [count, setCount] = useState(0);

const increment = () => {
  setCount(prev => prev + 1);
  setCount(prev => prev + 1);
  setCount(prev => prev + 1);
};
```

Answer:
```text
3
```

**Explanation**

Each updater function receives the result of the previous update, so React processes them in sequence.

