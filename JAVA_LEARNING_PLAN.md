# Java Learning Plan - Build a Library Manager

This project is your Java learning path. Do not wait until you "finish Java" to build something: grow this one app in small steps.

## How to use this plan

- Work 1 to 3 hours a day, 5 to 6 days a week. Move on when the checkpoint passes, not because a week ended.
- Type the code yourself. Use tutorials and AI to understand an error or a concept, not to paste a finished solution.
- Before running code, predict what it will print or do.
- After a feature works, deliberately break one small thing and read the error.
- End each session with 3 to 5 lines in your own words in `LEARNING_NOTES.md` (create it when you start).
- Make a small Git commit each day. Example: `Day 2: fine calculation`.

## Keep it simple

At the beginning, skip deep multithreading, JVM internals, design-pattern lists, microservices, Kafka, Docker, and security. They are useful later, but they are not needed to build the first version.

If a task feels too big, complete only the **Must** items. A 12-week plan can safely take 16 weeks.

---

## Project destination

By the end, this repository will contain a full-stack Library Manager:

```text
Angular UI -> Spring Boot REST API -> PostgreSQL database
```

Its main objects are `Book`, `Member`, and `Loan`. Its core rules are simple:

- A member has a borrowing limit.
- A book cannot be borrowed when no copies are available.
- A fine is charged after 14 days.

---

## Daily session shape

1. **Build (about 60 to 120 min):** complete one small feature.
2. **Break (10 to 20 min):** change one line or test an odd input; read the full error.
3. **Practice (15 to 30 min):** solve one small logic problem without searching for the answer.
4. **Notes and push (10 min):** write what you learned and commit the change.

### Daily finish checklist

- [ ] I typed the important code myself.
- [ ] I predicted at least one result before running it.
- [ ] I read and explained one error or surprising result.
- [ ] I wrote short notes in my own words.
- [ ] I committed today's work.

---

## Week 1 - Console Library Manager

Goal: build a working command-line app before worrying about frameworks.

### Day 1 - Setup, types, and debugging

**Build**

- [ ] Install JDK 21, IntelliJ IDEA Community, and Git if they are not already installed.
- [ ] In `Main.java`, print a welcome message and today's date.
- [ ] Create variables for one book: `title`, `author`, `price`, `totalCopies`, and `isAvailable`.
- [ ] Print those details on one line.
- [ ] Add a breakpoint and step through the program while watching the variable values.

**Try breaking it**

- [ ] Compare `5 / 2` with `5.0 / 2`.
- [ ] Try assigning text to an `int`; read the compiler error.
- [ ] Remove one semicolon; find where IntelliJ reports the error.

**Checkpoint:** create a tiny Java project, run it, and explain `int`, `double`, and `boolean` using your own variables.

### Day 2 - Decisions and methods

**Build**

- [ ] Write `isOverdue(int daysBorrowed)`; it returns `true` after 14 days.
- [ ] Write `calculateFine(int daysBorrowed)`: 0 through day 14, Rs. 5/day for days 15-30, then Rs. 10/day after that.
- [ ] Write `getBorrowLimit(String memberType)` using `switch`: `STUDENT` = 3, `FACULTY` = 10, otherwise 0.
- [ ] Test each method from `main` with a few values.

**Checkpoint:** explain what a method parameter and return type are using `calculateFine`.

### Day 3 - Arrays, loops, and strings

**Build**

- [ ] Store five books in arrays for titles, prices, and copies.
- [ ] Print every book with a `for` loop.
- [ ] Search titles without caring about upper/lower case.
- [ ] Print the most expensive book and total stock value.

**Try breaking it**

- [ ] Use `i <= titles.length` in a loop and read the array-bounds error.
- [ ] Compare two strings with `==`, then with `.equals()`.

**Checkpoint:** explain why `.equals()` is needed for strings.

### Day 4 - User input and a menu

**Build**

- [ ] Use `Scanner` to show a menu in a `while` loop.
- [ ] Include: list books, search by title, check fine, check borrow limit, and exit.
- [ ] Handle an invalid menu choice and show the menu again.
- [ ] Handle non-number input without crashing.

**Checkpoint:** give the app strange input for two minutes. It should keep running.

### Day 5 - First real object: `Book`

**Build**

- [ ] Create `Book.java` with title, author, price, total copies, available copies, and a constructor.
- [ ] Add `toString()` so printing a book is readable.
- [ ] Replace the parallel arrays with an array of `Book` objects.
- [ ] Keep the Day 4 menu working.

**Checkpoint:** explain: "`Book` is the blueprint; one `Book` variable is an actual book."

### Day 6 - Protect rules: `Member` and `Loan`

**Build**

- [ ] Make `Book` fields `private`; use getters where needed.
- [ ] Add `borrowCopy()` and `returnCopy()` so copies cannot become negative or exceed the total.
- [ ] Create `Member` with a name, member type, borrowed count, and `canBorrow()`.
- [ ] Create `Loan` with a book, member, days borrowed, and fine calculation.
- [ ] Add borrow and return choices to the menu.

**Checkpoint:** explain why fields are private even though getters exist.

### Day 7 - Rebuild and review

- [ ] Make a new empty project or folder.
- [ ] Recreate `Book` and the menu from memory for 45 minutes before looking at old code.
- [ ] Compare the two versions and write down what you missed.
- [ ] Demonstrate list, search, borrow, return, and fine calculation.

**Week 1 score (0, 1, or 2 each):**

| Question | Score |
| --- | --- |
| `==` vs `.equals()` | |
| `int` vs `double`; why `5 / 2` is 2 | |
| Class vs object | |
| Why fields are private | |
| What a constructor does | |

**Pass:** 7 or more out of 10, and you can make a small live change (for example, add `GUEST` with a limit of 1). Otherwise repeat Days 5-6 for two more days.

---

## Phase checkpoints

### Phase 0 - Setup and first contact (2-3 days)

Learn: JDK, compiling, `main`, IntelliJ debugger, Git.

- [ ] Print "Library open" and today's date.
- [ ] Use a breakpoint and step through a variable change.

**Checkpoint:** create and run a new Java project without looking anything up.

### Phase 1 - Core Java (Weeks 1-2)

Learn: variables, primitive types, `String`, conditions, loops, arrays, methods, and `Scanner`.

- [ ] Console menu: list books, search books, exit.
- [ ] Overdue and fine methods work.

**Checkpoint:** show a tiny example of `int` vs `Integer` and `==` vs `.equals()`.

### Phase 2 - Object-oriented Java (Weeks 3-4)

Learn: classes, constructors, `this`, encapsulation, inheritance, overriding, interfaces, abstract classes, polymorphism.

- [ ] Keep `Book`, `Member`, and `Loan` as classes.
- [ ] Make `Member` abstract; add `StudentMember` (limit 3) and `FacultyMember` (limit 10).
- [ ] Create a `FineCalculator` interface with two implementations (flat fine and daily fine).

**Checkpoint:** point to your code and explain where encapsulation, inheritance, polymorphism, and abstraction appear.

### Phase 3 - Collections, errors, and streams (Weeks 5-6)

Learn: `ArrayList`, `HashMap`, `HashSet`, exceptions, custom exceptions, lambdas, streams, `Optional`, `equals()`, `hashCode()`.

- [ ] Store books in a `Map<String, Book>` keyed by ISBN.
- [ ] Add `BookNotAvailableException` and `BorrowLimitExceededException`.
- [ ] Use streams to list overdue loans, fines per member, and books sorted by title.
- [ ] Put two books with the same ISBN in a `HashSet`; observe the result before and after implementing `equals()` and `hashCode()`.

**Checkpoint:** explain why the `HashSet` changed from two items to one.

### Phase 4 - Spring Boot REST API (Weeks 7-8)

Learn: Spring Boot, constructor dependency injection, Controller -> Service -> Repository layers, JSON, HTTP status codes.

- [ ] Create a Spring Boot app with Spring Web.
- [ ] Add `GET /books`, `GET /books/{id}`, `POST /books`, `POST /loans`, and `PUT /loans/{id}/return`.
- [ ] Convert an unavailable-book error into a clear HTTP 409 response.
- [ ] Test every endpoint with IntelliJ HTTP Client or Postman.

**Checkpoint:** draw the request path from the HTTP request to the controller, service, data, and back.

### Phase 5 - Database with JPA (Weeks 9-10)

Learn: basic SQL, JPA entities, relationships, repositories, transactions.

- [ ] Start with H2, then move to PostgreSQL.
- [ ] Turn `Book`, `Member`, and `Loan` into related entities.
- [ ] Write a query for a member's overdue loans; also write it in plain SQL.

**Checkpoint:** explain what happens in the database when `bookRepository.save(book)` runs.

### Phase 6 - Connect Angular (Week 11)

Learn: CORS, calling your own API, showing API errors in the UI.

- [ ] List books in Angular.
- [ ] Add a borrow button.
- [ ] Show the unavailable-book 409 response clearly.
- [ ] Fix the first CORS error yourself after reading it.

**Checkpoint:** demo the complete app in five minutes as if the viewer were an interviewer.

### Phase 7 - Polish and interview readiness (Week 12)

- [ ] Add 3-5 JUnit/Mockito tests for borrowing rules.
- [ ] Improve the repository README: purpose, how to run, and a small architecture diagram.
- [ ] Practice a two-minute project explanation: what it does, architecture, one difficult bug, and the next feature.

**Checkpoint:** answer interview questions with: what it is -> where you used it in this project -> one trade-off or gotcha.

---

## Weekly review

Once a week, do this without notes:

- [ ] Rebuild one small class or method from memory.
- [ ] Make one live change to the app (not just an explanation).
- [ ] Explain one concept through your own code.
- [ ] Review your Git commits and notes.
- [ ] From Week 5 onward, solve one easy arrays/strings/`HashMap` problem in 20 minutes.

## When stuck

- Work on an error for 30 minutes first.
- Record the exact error, what you expected, and what you tried.
- Ask for a hint or explanation, not finished code.
- If you miss several days, restart with one very small task. Do not try to catch up all at once.

## Useful references

- [Official Java learning resources](https://dev.java/learn/)
- [Spring guides](https://spring.io/guides)
- [Spring Initializr](https://start.spring.io/)
