# System Design: LRU Cache

## 1. Overview

An **LRU (Least Recently Used) Cache** is a fixed-capacity cache eviction policy designed to serve frequently accessed data with low latency. When the cache reaches capacity, incoming data is placed at the front (most recently used) and the least recently used entry is evicted to make room.
---

## 2. Requirements

### Functional Requirements

* Add or update key-value entries in the cache.
* Retrieve cached values by key.
* Enforce a fixed capacity by evicting the least recently used entry when full.
* Promote an entry to the most-recently-used position whenever it is accessed or updated.

### Non-Functional Requirements

* **Low latency:** Fast lookups, insertions, and updates.
* **Memory efficiency:** Bounded footprint with predictable eviction.
* **Consistency:** Accurate ordering and key-to-node mapping under mutations.
* **Scalability:** Cleanly adaptable to multi-threaded or distributed caching layers.



---

## 3. Core Data Structures & Working

To achieve constant-time operations, the cache combines two structures:

* **Hash Map (`key -> node`):** Provides $O(1)$ direct lookup to locate any cache entry without scanning.
* **Doubly Linked List:** Maintains usage order from **head** (most recently used) to **tail** (least recently used) and supports $O(1)$ splicing, promotion, and tail eviction.

### Operation Flows

* **On `get(key)`:** Look up the node in the hash map. If missing, return `-1`. If present, move the node to the head and return its value.
* **On `put(key, value)`:**
* If `key` exists: update its value, move the node to the head.
* If `key` is new: create a node, insert at the head, and add to the hash map. If size exceeds capacity `s`, detach and evict the tail node and remove its key from the hash map.





---

## 4. API / Interface

* **`LRUCache(capacity)`:** Initializes a cache instance with fixed capacity `s`.
* **`get(key) -> value | -1`:** Returns the cached value and marks the key as most recently used; returns `-1` if absent.
* **`put(key, value)`:** Inserts or updates the key-value pair at the head, evicting the tail if capacity is exceeded.



---

## 5. Complexity Analysis

| Operation | Time Complexity | Space Complexity | Notes |
| --- | --- | --- | --- |
| `get(key)` | $O(1)$ | — | Hash map lookup + DLL move *(your draft had a typo noting $O(n)$)* |
| `put(key, value)` | $O(1)$ | — | Hash map insert/delete + DLL head insert / tail eviction |
| Overall Cache | — | $O(s)$ | Proportional to capacity `s` (keys, values, and pointers)

 |

---

## 6. Common Use Cases

* **Databases:** Buffer pools and query/page caches.
* **Operating Systems:** Virtual memory page replacement.
* **Compilers & Tooling:** Caching intermediate AST/IR results or optimization passes.


