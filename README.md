# GraalVM + Apache Jena

Experiment with GraalVM and [Apache Jena](https://jena.apache.org/).

Requires Java 25.

Package as stand-alone JAR: `mvn package`.
Run this with `java -jar target/jena-graalvm-reproducer-1.0.0-SNAPSHOT.jar example.ttl`.

Build a native executable: `mvn package -Pnative`.
This requires a GraalVM runtime to be the current Java runtime.
