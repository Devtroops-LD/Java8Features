# Java 8 Concepts — 50 Interview Code Snippets

A comprehensive collection of **50 runnable Java 8 code snippets** organized by feature,
designed to help you crack QA/Dev interviews. Every file is self-contained, heavily
commented, and highlights the key points interviewers ask about.

---

## Project Structure

```
Java8Concepts/
├── pom.xml
└── src/main/java/com/java8/
    ├── lambdas/              → S01 – S05
    ├── functionalinterfaces/ → S06 – S10
    ├── streams/              → S11 – S20
    ├── optional/             → S21 – S25
    ├── methodreferences/     → S26 – S30
    ├── datetime/             → S31 – S35
    ├── collectors/           → S36 – S40
    ├── defaultstatic/        → S41 – S45
    └── completablefuture/    → S46 – S50
```

---

## How to Run

### Using Maven
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.java8.lambdas.S01_BasicLambda"
```

### Using javac directly
```bash
find src -name "*.java" > sources.txt
javac -d out @sources.txt
java -cp out com.java8.lambdas.S01_BasicLambda
```

---

## Snippet Index

### Package: `lambdas` — Lambda Expressions

| File | Topic | Key Concepts |
|------|-------|-------------|
| `S01_BasicLambda.java` | Basic Lambda Syntax | No-param, single-param, multi-param, block body, anonymous class vs lambda |
| `S02_LambdaWithCollections.java` | Lambdas with Collections | forEach, removeIf, replaceAll, sort with lambda |
| `S03_LambdaComparator.java` | Sorting with Comparator | Comparator.comparing, thenComparing, reversed, nullsLast |
| `S04_LambdaVariableCapture.java` | Variable Capture | Effectively final, instance/static field access, loop variable capture |
| `S05_LambdaChaining.java` | Lambda Chaining | Predicate.and/or/negate, Function.andThen/compose |

---

### Package: `functionalinterfaces` — Core Functional Interfaces

| File | Topic | Key Concepts |
|------|-------|-------------|
| `S06_PredicateExample.java` | Predicate\<T\> | test, and, or, negate, filter, reusable filter method |
| `S07_FunctionExample.java` | Function\<T,R\> | apply, andThen, compose, UnaryOperator, BiFunction |
| `S08_ConsumerExample.java` | Consumer\<T\> | accept, andThen, BiConsumer, side-effect pipelines |
| `S09_SupplierExample.java` | Supplier\<T\> | get, lazy evaluation, orElseGet vs orElse, factory pattern |
| `S10_BiFunctionBiPredicate.java` | Bi- Variants | BiFunction, BiPredicate, BinaryOperator, reduce |

---

### Package: `streams` — Stream API (10 snippets)

| File | Topic | Key Concepts |
|------|-------|-------------|
| `S11_StreamBasics.java` | Creating Streams | of, generate, iterate, range, rangeClosed, builder, empty |
| `S12_StreamFilterMap.java` | filter() and map() | Lazy intermediates, mapToDouble, peek for debugging |
| `S13_StreamReduce.java` | reduce() | Identity, Optional variant, product, max, string concat, running sum |
| `S14_StreamFlatMap.java` | flatMap() | Flatten nested lists, split sentences, flatMapToInt |
| `S15_StreamDistinctSortedLimit.java` | Shaping Streams | distinct, sorted, limit, skip, pagination pattern |
| `S16_StreamCollect.java` | collect() to Collections | toList, toSet, toCollection, toMap, duplicate key merge |
| `S17_StreamMatchFind.java` | Match & Find | anyMatch, allMatch, noneMatch, findFirst, findAny, short-circuit |
| `S18_StreamNumericOperations.java` | Numeric Streams | IntStream, LongStream, DoubleStream, summaryStatistics, boxed |
| `S19_ParallelStreams.java` | Parallel Streams | parallelStream, forEachOrdered, thread safety, when NOT to parallelize |
| `S20_StreamGroupingPartitioning.java` | Group & Partition | groupingBy, partitioningBy, multi-level grouping |

---

### Package: `optional` — Optional\<T\>

| File | Topic | Key Concepts |
|------|-------|-------------|
| `S21_OptionalBasics.java` | Optional Basics | of, ofNullable, empty, isPresent, get, NoSuchElementException |
| `S22_OptionalOrElse.java` | Unwrapping Values | orElse (eager) vs orElseGet (lazy), orElseThrow, ifPresent |
| `S23_OptionalMapFlatMap.java` | Transforming Values | map, flatMap, null-safe property chains |
| `S24_OptionalFilter.java` | Conditional Values | filter, validation pipelines, password validator example |
| `S25_OptionalRealWorld.java` | Real-World Patterns | Service layer patterns, stream + Optional, anti-patterns |

---

### Package: `methodreferences` — Method References

| File | Topic | Key Concepts |
|------|-------|-------------|
| `S26_StaticMethodReference.java` | Static Method Ref | `ClassName::staticMethod` — Math::abs, Integer::parseInt |
| `S27_InstanceMethodReference.java` | Bound Instance Ref | `instance::method` — System.out::println, obj::method |
| `S28_ArbitraryInstanceMethodRef.java` | Unbound Instance Ref | `ClassName::instanceMethod` — String::toUpperCase, String::length |
| `S29_ConstructorReference.java` | Constructor Ref | `ClassName::new`, array constructor, Stream.toArray |
| `S30_MethodRefSummary.java` | All 4 Types | Side-by-side comparison: static, bound, unbound, constructor |

---

### Package: `datetime` — Date/Time API

| File | Topic | Key Concepts |
|------|-------|-------------|
| `S31_LocalDateExample.java` | LocalDate | Arithmetic, Period, ChronoUnit, TemporalAdjusters, isLeapYear |
| `S32_LocalTimeExample.java` | LocalTime | Arithmetic, Duration, truncation, elapsed time measurement |
| `S33_LocalDateTimeExample.java` | LocalDateTime | Combining date+time, withHour, isEqual vs equals |
| `S34_ZonedDateTimeExample.java` | ZonedDateTime | ZoneId, Instant, withZoneSameInstant, ZoneOffset, DST |
| `S35_DateTimeFormatter.java` | DateTimeFormatter | Custom patterns, locale-aware, parsing, thread-safety vs SimpleDateFormat |

---

### Package: `collectors` — Collectors API

| File | Topic | Key Concepts |
|------|-------|-------------|
| `S36_CollectorsJoining.java` | joining() | Delimiter, prefix/suffix, StringJoiner, merge, CSV/SQL/HTML |
| `S37_CollectorsGroupingBy.java` | groupingBy() | counting, averagingInt, mapping, TreeMap, multi-level nesting |
| `S38_CollectorsStatistics.java` | Statistics | summingDouble, averagingDouble, summarizingDouble, minBy, maxBy |
| `S39_CollectorsPartitioningBy.java` | partitioningBy() | Always two groups, downstream, email/salary validation |
| `S40_CustomCollector.java` | Custom Collector | Collector.of(), supplier/accumulator/combiner/finisher, top-N, frequency map |

---

### Package: `defaultstatic` — Default & Static Interface Methods

| File | Topic | Key Concepts |
|------|-------|-------------|
| `S41_DefaultMethods.java` | Default Methods | Optional override, interface.super.method(), backward compatibility |
| `S42_StaticMethodsInInterface.java` | Static Methods | Factory pattern, not inherited, Validator builder example |
| `S43_MultipleInterfaceDefaults.java` | Diamond Problem | Conflict resolution rules: class > specific interface > parent interface |
| `S44_InterfaceEvolution.java` | Interface Evolution | Adding methods without breaking existing implementations (like JDK did) |
| `S45_DefaultVsAbstract.java` | Default vs Abstract | Comparison table, when to use each, state/constructors/access |

---

### Package: `completablefuture` — CompletableFuture

| File | Topic | Key Concepts |
|------|-------|-------------|
| `S46_CompletableFutureBasics.java` | Basics | runAsync, supplyAsync, get vs join, completedFuture, isDone |
| `S47_CompletableFutureThenApply.java` | Chaining | thenApply (map), thenAccept (consume), thenRun (fire-forget) |
| `S48_CompletableFutureCombine.java` | Combining | thenCompose (flatMap/sequential), thenCombine (parallel), acceptEither |
| `S49_CompletableFutureException.java` | Error Handling | exceptionally (catch), handle (try-catch-return), whenComplete (observe) |
| `S50_CompletableFutureAllOfAnyOf.java` | Coordination | allOf (wait all), anyOf (first wins), Fan-Out/Fan-In pattern |

---

## Key Java 8 Interview Topics Covered

| Topic | Interview Question Examples |
|-------|-----------------------------|
| **Lambda** | What is a lambda? What is effectively final? |
| **Functional Interfaces** | Difference between Predicate, Function, Consumer, Supplier? |
| **Streams** | What is lazy evaluation? Difference between map and flatMap? |
| **Optional** | Why Optional? orElse vs orElseGet? When NOT to use Optional? |
| **Method References** | What are the 4 types of method references? |
| **Date/Time** | Why new Date API? DateTimeFormatter thread safety? |
| **Collectors** | How does groupingBy work? Write a custom Collector? |
| **Default Methods** | How is the diamond problem resolved? Default vs abstract class? |
| **CompletableFuture** | thenCompose vs thenCombine? How to handle async exceptions? |

---

## Java 8 Feature Quick Reference

```
Lambda:           (params) -> expression  |  (params) -> { body; }
Method Ref:       Class::staticMethod  |  obj::method  |  Class::method  |  Class::new
Stream pipeline:  source → intermediate (lazy) → terminal (eager)
Optional:         of / ofNullable / empty → map → filter → orElseGet
Date API:         LocalDate / LocalTime / LocalDateTime / ZonedDateTime (all immutable)
CompletableFuture: supplyAsync → thenApply → thenCompose / thenCombine → exceptionally
```

---

## Requirements

- Java 8+
- Maven 3.x (optional, for build)
