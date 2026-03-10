package com.java8.defaultstatic;

import java.util.Arrays;
import java.util.List;

/**
 * SNIPPET 44 - Interface Evolution with Default Methods
 *
 * Default methods solve the core problem of evolving a public API:
 * adding new methods to an interface without breaking all existing implementations.
 *
 * Real example from JDK: Collection.stream(), Iterable.forEach(),
 * Map.getOrDefault(), List.sort(), Comparator.reversed() — all added in Java 8
 * as default methods without breaking existing implementations.
 *
 * Key interview points:
 *  - Before Java 8: adding a method to an interface broke ALL implementors
 *  - Default methods allow additive API changes while maintaining compatibility
 *  - This is how the JDK team added Stream support to existing collections
 *  - Template method pattern can be implemented using default + abstract methods
 */
public class S44_InterfaceEvolution {

    // Simulates a "Java 7" version of a logging interface
    interface LoggerV1 {
        void log(String message);
        void error(String message);
    }

    // Simulates adding features in "Java 8" via default methods
    // (No existing implementation breaks!)
    interface LoggerV2 extends LoggerV1 {

        // New method — with default implementation (backward compatible)
        default void warn(String message) {
            log("[WARN] " + message);
        }

        default void debug(String message) {
            log("[DEBUG] " + message);
        }

        // Static factory — returns a simple implementation
        static LoggerV2 getSimpleLogger(String name) {
            return new LoggerV2() {
                @Override
                public void log(String message)   { System.out.println("[" + name + "] " + message); }
                @Override
                public void error(String message) { System.out.println("[" + name + "][ERROR] " + message); }
            };
        }
    }

    // OLD implementation — only implements V1 methods, still compiles in V2!
    static class SimpleLogger implements LoggerV1 {
        private final String name;
        SimpleLogger(String name) { this.name = name; }

        @Override public void log(String msg)   { System.out.println("[" + name + "] " + msg); }
        @Override public void error(String msg) { System.out.println("[" + name + "][ERROR] " + msg); }
    }

    // NEW implementation — overrides some defaults
    static class PrefixLogger implements LoggerV2 {
        private final String prefix;
        PrefixLogger(String prefix) { this.prefix = prefix; }

        @Override public void log(String msg)   { System.out.println(prefix + " INFO  | " + msg); }
        @Override public void error(String msg) { System.out.println(prefix + " ERROR | " + msg); }

        @Override
        public void warn(String msg) {
            System.out.println(prefix + " WARN  | " + msg); // custom warn behavior
        }
        // debug() still uses LoggerV2's default
    }

    public static void main(String[] args) {

        // ---- Old SimpleLogger: does not know about V2 defaults ----
        SimpleLogger oldLogger = new SimpleLogger("App");
        oldLogger.log("Application starting");
        oldLogger.error("Something failed");
        // oldLogger.warn() — not available on V1 type (but available if cast to V2)

        // ---- PrefixLogger uses both overridden and default methods ----
        System.out.println();
        PrefixLogger newLogger = new PrefixLogger("[MyApp]");
        newLogger.log("Server started on port 8080");
        newLogger.warn("Low memory detected");
        newLogger.debug("Entering processRequest()"); // uses default from V2
        newLogger.error("Database connection failed");

        // ---- Static factory method ----
        System.out.println();
        LoggerV2 factoryLogger = LoggerV2.getSimpleLogger("Factory");
        factoryLogger.log("Factory logger created");
        factoryLogger.warn("This uses the default warn");
        factoryLogger.debug("Debug via default");

        // ---- Demonstrating the evolution: old code still works ----
        System.out.println("\n=== Old code using LoggerV1 reference ===");
        LoggerV1 legacyRef = oldLogger; // V1 reference to old impl
        legacyRef.log("Legacy log");
        legacyRef.error("Legacy error");
        // legacyRef.warn() — not visible through V1 reference (compile error)
    }
}
