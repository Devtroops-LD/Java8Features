package com.java8.optional;

import java.util.Optional;

/**
 * SNIPPET 23 - Optional map() and flatMap()
 *
 * map() and flatMap() allow transforming the value inside an Optional
 * without manually checking isPresent() — enabling fluent null-safe chains.
 *
 * Key interview points:
 *  - map(Function): transforms the value if present; returns Optional<R>
 *  - flatMap(Function): use when the mapper itself returns Optional<R> (avoids Optional<Optional<R>>)
 *  - Chaining map/flatMap creates elegant null-safe pipelines (like Streams)
 *  - filter() can be combined to conditionally transform or discard the value
 */
public class S23_OptionalMapFlatMap {

    static class Address {
        String city;
        Address(String city) { this.city = city; }
    }

    static class User {
        String name;
        Optional<Address> address; // Optional field (the address might not exist)

        User(String name, Address address) {
            this.name = name;
            this.address = Optional.ofNullable(address);
        }
    }

    public static void main(String[] args) {

        Optional<String> name = Optional.of("  alice  ");

        // ---- 1. map(): transform value inside Optional ----
        Optional<String> upperName = name.map(String::trim)
                                         .map(String::toUpperCase);
        System.out.println("Mapped: " + upperName); // Optional[ALICE]

        // ---- 2. map() on empty Optional does nothing (stays empty) ----
        Optional<String> empty = Optional.empty();
        Optional<Integer> length = empty.map(String::length);
        System.out.println("Empty mapped: " + length); // Optional.empty

        // ---- 3. map() with method reference: extract field ----
        Optional<User> userOpt = Optional.of(new User("Bob", new Address("New York")));
        // Chain: get user -> get address -> get city  (all null-safe)
        Optional<String> city = userOpt.map(u -> u.address)
                                       .flatMap(addr -> addr) // addr is Optional<Address>
                                       .map(a -> a.city);
        System.out.println("\nCity: " + city.orElse("Unknown")); // New York

        // ---- 4. flatMap() — when the mapper returns Optional<Optional<T>> problem ----
        // Without flatMap — would give Optional<Optional<Address>>:
        // Optional<Optional<Address>> badNested = userOpt.map(u -> u.address);

        // With flatMap — correctly gives Optional<Address>:
        Optional<Address> address = userOpt.flatMap(u -> u.address);
        System.out.println("Address present: " + address.isPresent()); // true

        // ---- 5. Chain through null-address user ----
        Optional<User> noAddressUser = Optional.of(new User("Charlie", null));
        Optional<String> noCity = noAddressUser.flatMap(u -> u.address)
                                               .map(a -> a.city);
        System.out.println("No-address city: " + noCity.orElse("Unknown")); // Unknown

        // ---- 6. Practical: safe nested property access ----
        System.out.println("\n=== Null-Safe Property Chain ===");
        String result1 = getUser(1)
            .flatMap(u -> u.address)
            .map(a -> a.city)
            .map(String::toUpperCase)
            .orElse("CITY UNKNOWN");
        System.out.println("User 1 city: " + result1);

        String result2 = getUser(99)
            .flatMap(u -> u.address)
            .map(a -> a.city)
            .orElse("No user found");
        System.out.println("User 99 city: " + result2);

        // ---- 7. map() to check string length only if non-empty ----
        Optional<String> email = Optional.of("alice@example.com");
        boolean isValidLength = email.map(String::length).filter(len -> len >= 5).isPresent();
        System.out.println("\nEmail valid length: " + isValidLength);
    }

    static Optional<User> getUser(int id) {
        if (id == 1) return Optional.of(new User("Alice", new Address("San Francisco")));
        return Optional.empty();
    }
}
