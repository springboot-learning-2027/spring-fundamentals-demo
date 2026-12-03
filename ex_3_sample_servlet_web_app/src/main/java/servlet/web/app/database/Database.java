package servlet.web.app.database;

import java.util.LinkedHashMap;
import java.util.Map;

import servlet.web.app.model.Person;

public class Database {

    private static int personCount = 0;
    private static Map<Integer, Person> personDB = new LinkedHashMap<>();

    public static Map<Integer, Person> getAllPersons() {
        return personDB;
    }

    public static void addPerson(Person person) {
        personDB.put(++personCount, person);
    }

    public static void updatePerson(Person person, Integer id) {
        Person personInDB = personDB.get(id);
        if (personInDB == null)
            throw new RuntimeException("Person with id '" + id + "' was not found !!!");
        personInDB.setFirstName(person.getFirstName());
        personInDB.setLastName(person.getLastName());
        personInDB.setCallName(person.getCallName());
    }

    public static void partialUpdatePerson(Person person, Integer id) {
        Person personInDB = personDB.get(id);
        if (personInDB == null)
            throw new RuntimeException("Person with id '" + id + "' was not found !!!");
        if (person.getFirstName() != null)
            personInDB.setFirstName(person.getFirstName());
        if (person.getLastName() != null)
            personInDB.setLastName(person.getLastName());
        if (person.getCallName() != null)
            personInDB.setCallName(person.getCallName());
    }

    public static void deletePerson(Integer id) {
        Person personInDB = personDB.get(id);
        if (personInDB == null)
            throw new RuntimeException("Person with id '" + id + "' was not found !!!");
        personDB.remove(id);
    }
}
