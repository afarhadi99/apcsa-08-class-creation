# Class Design: the Book Club App (S39)

## The spec

- A school book club tracks its members and its books.
- Each book has a title, an author, and a page count.
- Each member has a name and a grade level.
- A member can mark a book as read.
- A member can report how many books and how many pages they have read.
- The club has a name and a meeting room number.
- The club can announce its next meeting with its name and room.

## 1. Nouns
List every noun. Cross out (`~~like this~~`) the ones that are just one value.

-

## 2. Classes
Which nouns keep several details or actions of their own?

-

## 3. Class boxes
Copy this box once for each class. Private variables with types on top, method signatures below. No method bodies.

```
+--------------------------------+
| ClassName                      |
+--------------------------------+
| - type name                    |
+--------------------------------+
| + returnType method(type name) |
+--------------------------------+
```

## 4. Change request: books get a rating
Which class changes? In how many places?

## 5. Impact
Name one user this design could exclude or expose, and why.
