package mystery.gen;

import mystery.model.*;

import java.util.List;

public class TruthPrinter {

    public static void print(Truth truth) {

        List<Person> cast = truth.people();
        Crime crime = truth.crime();

        System.out.print(" ".repeat(10));
        for(Person person : cast) {
            if(person.equals(crime.killer())) {
                System.out.printf("%15s", "↓ killer");
            } else if(person.equals(crime.victim())) {
                System.out.printf("%15s", "↓ victim");
            } else {
                System.out.print(" ".repeat(15));
            }
        }
        System.out.println();

        System.out.print(" ".repeat(10));
        for (Person person : cast) {
            System.out.printf("%15s", person.name());
        }

        System.out.println();

        for(int t = 0; t < Time.SLOTS; t++) {
            if(t == crime.slot()) {
                System.out.printf("%10s", "*" + Time.label(t));
            } else {
                System.out.printf("%10s", Time.label(t));
            }
            for(Person person : cast) {
                Room[] schedule = truth.positions()[person.id()];
                System.out.printf("%15s", schedule[t].name());
            }
            System.out.println();
        }
    }

}
