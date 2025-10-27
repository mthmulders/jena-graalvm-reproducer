package it.mulders.jenagraal;

import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.apache.jena.ontapi.OntModelFactory;
import org.apache.jena.ontapi.OntSpecification;

public class App {
    public static void main(final String... args) {
        var path = Paths.get(args[0]);
        System.out.printf("Reading %s%n", path);
        try (var input = Files.newInputStream(path)) {
            var model = OntModelFactory.createModel(OntSpecification.OWL2_DL_MEM).read(input, "", "TTL");
            System.out.printf("Model has %,d statements.%n", model.size());
            model.hierarchyRoots()
                .forEach(c -> System.out.printf("Found hiearchy root %s.%n", c.getURI()));
        } catch (final Exception e) {
            System.err.printf("Error reading %s: %s%n", path, e.getMessage());
        }
    }
}