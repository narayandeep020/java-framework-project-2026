# Hibernate Loading
Loading refers to how Hibernate retrieves associated entities when you fetch a parent entity.
- Performance: Minimize database round-trips and  data transfer.
- Simplicity: Avoid manual data fetching in application code.
- Correctness: Ensure data is available when needed (no NullPointerException or LazyInitializationException).

## Hibernate - Eager/Lazy Loading
Eager and Lazy Loading in Hibernate are strategies that define how related data is fetched from the database. 

**LAZY Loading** - LAZY is used to delay the loading of associated entities until they are actually accessed. This helps optimize performance by avoiding unnecessary data retrieval at the time of the main entity loading.

**EAGER Loading** - EAGER means the associated entity is loaded immediately along with the main entity. It ensures that related data is always available at the time of fetching the parent entity.

Source: 
- [https://www.javathinking.com/blog/eager-lazy-loading-in-hibernate-baeldung/](https://www.javathinking.com/blog/eager-lazy-loading-in-hibernate-baeldung/)

- [https://www.geeksforgeeks.org/java/hibernate-eager-lazy-loading/](https://www.geeksforgeeks.org/java/hibernate-eager-lazy-loading/)