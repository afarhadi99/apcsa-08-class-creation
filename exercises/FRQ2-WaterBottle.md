# FRQ 2 Practice: WaterBottle (S48 homework)

**Class Design · 7 points · 20 minutes, on paper first**

A `WaterBottle` object keeps track of how much water is in a bottle. Write the complete class `WaterBottle`, including the constructor, the methods, and any instance or static variables you need. Your implementation must meet all specifications and match the example.

- `WaterBottle(int capacityMl)` creates a bottle with the given capacity. The bottle starts **full**.
- `int drink(int ml)` removes up to `ml` from the bottle and returns the amount actually removed. A request of 0 or less removes nothing and returns 0. It never removes more than what remains.
- `void refill()` fills the bottle to its capacity.
- `boolean isEmpty()` returns `true` when nothing remains.
- `double percentFull()` returns how full the bottle is, from 0.0 to 100.0.
- `static int getBottleCount()` returns how many `WaterBottle` objects have ever been created.

## Example

| Statement | Result |
|---|---|
| `WaterBottle b = new WaterBottle(500);` | a full 500 ml bottle |
| `b.drink(200)` | returns 200 |
| `b.percentFull()` | returns 60.0 |
| `b.drink(400)` | returns 300, because only 300 ml remain |
| `b.isEmpty()` | returns true |
| `b.refill(); b.percentFull()` | returns 100.0 |
| `WaterBottle.getBottleCount()` | returns 1 |

## Score yourself (7 points)

| Points | For | My score |
|---|---|---|
| 1 | Class header and private variables | |
| 1 | Constructor sets the capacity and starts full | |
| 2 | `drink`: ignores 0 or less, never removes more than remains, returns the amount removed | |
| 1 | `percentFull` uses double division | |
| 1 | `isEmpty` and `refill` | |
| 1 | Static count goes up once per bottle | |
| **7** | **Total** | |
