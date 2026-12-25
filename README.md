# AP CSA — Assignment 08: Class Creation
**Design a class from a spec, then write it: fields, constructors, methods, this, static, and references. Sessions 39-48.**

Yeshivah of Flatbush · AP Computer Science A · 2026-27

---

## How to work

1. **Fork** this repo to your own account (Fork button, top right).
2. Open your fork in a **Codespace** (green Code button > Codespaces tab > Create codespace on main).
3. Do the exercise in class, then the homework. **Commit with a real message** and push.
4. Submit the URL of **your fork** (it must have your username in it) in Google Classroom.
5. Stop your Codespace when you are done.

## Exercises

| Session | File | Type | Name |
|---|---|---|---|
| S39 | `exercises/ClassDesign.md` | Classwork | Design the Book Club App |
| S39 | `exercises/ProjectClassDesign.md` | Homework | Class Design Worksheet: Your Project |
| S40 | `src/Rectangle.java` | Classwork | Rectangle: Private Fields |
| S40 | `src/Lamp.java` | Homework | Lamp: Default Values Lab |
| S41 | `src/Student.java` | Classwork | Student: Three Constructors |
| S41 | `src/Rectangle.java` | Homework | Rectangle Constructors and Point |
| S42 | `src/BankAccount.java` | Classwork | BankAccount: deposit, withdraw, interest |
| S42 | `src/Circle.java` | Homework | Circle Methods |
| S43 | `src/Student.java` | Classwork | Student: Protect the Data |
| S43 | `src/Product.java` | Homework | Product: Getters and Setters |
| S44 | `src/Ticket.java` | Classwork | Shadow Hunt: Fix the Ticket |
| S44 | `src/Pet.java` | Homework | Pet: this Practice and Scope Tracing |
| S45 | `src/Student.java` | Classwork | toString for Student and BankAccount |
| S45 | `src/Product.java` | Homework | toString for Product and Your Project |
| S46 | `src/Counter.java` | Classwork | Counter: One Shared Count |
| S46 | `src/BankAccount.java` | Homework | BankAccount: Account Numbers and Bank Totals |
| S47 | `src/s47/ReferenceLab.java` | Classwork | ReferenceLab: Who Changed My Rectangle? |
| S47 | `src/BankAccount.java` | Homework | BankAccount: transfer, richer, copy |
| S48 | `src/PracticeLog.java` | Classwork | Peer Review #2, then FRQ 2: PracticeLog |
| S48 | `src/WaterBottle.java` | Homework | FRQ 2 Solo: WaterBottle, and Finish M3 |

## Traps to watch for

- **Fields are private, methods are public.** The class guards its own data.
- **A constructor has no return type,** not even void.
- **this.x = x** sets the field. **x = x** does nothing.
- **b = a copies the reference,** not the object.
- **S47 lives in its own folder,** `src/s47`, because it has its own Rectangle.

Slides for every session are in the [apcsa-slides](https://github.com/afarhadi99/apcsa-slides) repo.
