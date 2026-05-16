Task 2 Analysis

1. What is the exact cause of ConcurrentModificationException in Java?

ConcurrentModificationException occurs when a collection is modified while it is being iterated using an Iterator or enhanced for-loop. The iterator detects that the collection structure has changed unexpectedly during iteration.

Example:
Removing elements from an ArrayList inside a for-each loop can trigger this exception.

---

2. What code pattern at line 142 most likely triggered this error?

The most likely issue is modifying the same ArrayList during iteration.

Example pattern:

for (Transaction tx : transactions) {
    if (condition) {
        transactions.remove(tx);
    }
}

This causes ConcurrentModificationException because the collection is structurally modified while the iterator is active.

---

3. Provide the minimal code change (one or two lines) that resolves this safely.

Use Iterator.remove() instead of modifying the collection directly.

Example:

Iterator<Transaction> iterator = transactions.iterator();

while (iterator.hasNext()) {
    Transaction tx = iterator.next();

    if (condition) {
        iterator.remove();
    }
}