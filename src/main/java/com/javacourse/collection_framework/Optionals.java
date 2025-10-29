package com.javacourse.collection_framework;

import java.util.Optional;

public class Optionals {
    public static void main(String[] args) {
        // creating optional with non-null values
        Optional<String> optionalString = Optional.of("Java");
        System.out.println(optionalString);

        Optional<String> optionalName = Optional.ofNullable("Java");
        System.out.println(optionalName);

        // default values in Optional
//        optionalName.get(); // NEVER USE IT
//        String value = optionalName.orElse("NO VALUE");
        String value = optionalName.orElse(getDefaultValue());
        System.out.println(value);
        // most preferred in case of default value
//        value = optionalName.orElseGet(() -> "DEFAULT VALUE");
        value = optionalName.orElseGet(() -> getDefaultValue());
        System.out.println(value);

        // exception handing in optional
        String val = optionalName.orElseThrow(() -> new RuntimeException("No value present"));
        System.out.println(val);

        Optional<String> someValueOptional = Optional.ofNullable("Developer");
       someValueOptional.ifPresent(e -> System.out.println(e));
       someValueOptional.ifPresentOrElse(e -> System.out.println(e), () -> System.out.println("No value present"));
       String someValue = someValueOptional.filter(e -> e.startsWith("D"))
               .map(e -> "Java " + e)
               .orElseGet(() -> "Some Developer");
        System.out.println(someValue);

        // use optional ONLY as RETURN TYPE
        // DON'T USE optional in Entities, DTOs
    }
    public static String getDefaultValue() {
        System.out.println("Inside getDefaultValue");
        return "DEFAULT VALUE";
    }
}
