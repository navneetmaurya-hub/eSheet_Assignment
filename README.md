# Local Mock Cart

A small Java program that drafts a local cart for a fictional retailer. No payments or customer data.

## Setup and run
Requires JDK 11 or later. No external libraries.

```
javac Cart.java
java Cart
```

This runs the demo first, then the three tests. Source code: [Cart.java](Cart.java)

## Mock data
| ID | Product | Price (INR) | Stock |
|----|---------|-------------|-------|
| P1 | Tea     | 50          | 3     |
| P2 | Soap    | 25          | 1     |

The cart starts empty.

## Logic
```
setQuantity(id, qty):
    if product unknown, or qty < 0, or qty > stock: reject, cart unchanged
    else if qty == 0: remove item
    else: cart[id] = qty

add(id, qty):
    if qty <= 0: reject
    setQuantity(id, current quantity + qty)
```

## Output
```
1) Add 2 Tea and 1 Soap
  Tea x 2 = INR 100
  Soap x 1 = INR 25
  Draft total: INR 125
2) Try to add 2 more Tea
  Rejected: Only 3 Tea in stock
  Tea x 2 = INR 100
  Soap x 1 = INR 25
  Draft total: INR 125
3) Change Soap quantity to 0
  Tea x 2 = INR 100
  Draft total: INR 100

Tests:
PASS: draft total is 125
PASS: over-stock rejected, cart unchanged
PASS: zero quantity removes item
```

## Tests
1. Draft total of 2 Tea and 1 Soap is INR 125.
2. An over-stock request is rejected and the cart is unchanged.
3. Setting a quantity to zero removes the item (total INR 100).

## Key assumptions
- **Authorization:** one trusted local user owns the cart, so there is no login. A real system must verify cart ownership on the server.
- Prices and stock come from the catalog, not from user input.
- The cart is a draft: it does not reserve or reduce stock.
- The cart is stored in memory and is lost when the program ends.

## Screenshot
<img width="1917" height="1010" alt="Screenshot 2026-12-27 130947" src="https://github.com/user-attachments/assets/662a7e1f-bb5f-458d-a328-24eb21bdbafa" />
