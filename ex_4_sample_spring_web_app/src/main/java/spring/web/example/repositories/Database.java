package spring.web.example.repositories;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import spring.web.example.dtos.PersonDTO;
import spring.web.example.models.Person;

@Repository
public class Database {

    private int personCount = 0;
    private Map<Integer, Person> personDB = new LinkedHashMap<>();

    public int nextPersonId() {
        return personCount + 1;
    }

    public int personCount() {
        return this.personDB.size();
    }

    public Map<Integer, PersonDTO> getAllPersons() {
        Map<Integer, PersonDTO> allPersons = new LinkedHashMap<>();
        this.personDB.keySet().forEach(key -> {
            allPersons.put(key, PersonDTO.fromEntity(personDB.get(key)));
        });
        return allPersons;
    }

    public void addPerson(PersonDTO personDTO) {
        personDB.put(++personCount, new Person(personDTO));
        System.out.println("[CREATED]: id='" + personCount + "': " + getAllPersons().get(personCount));
    }

    public void updatePerson(PersonDTO personDTO, Integer id) {
        Person personInDB = personDB.get(id);
        if (personInDB == null)
            throw new RuntimeException("Person with id '" + id + "' was not found !!!");
        personInDB.setFirstName(personDTO.getFirstName());
        personInDB.setLastName(personDTO.getLastName());
        personInDB.setCallName(personDTO.getCallName());
        System.out.println("[UPDATED]: id='" + id + "': " + getAllPersons().get(id));
    }

    public void partialUpdatePerson(PersonDTO personDTO, Integer id) {
        Person personInDB = personDB.get(id);
        if (personInDB == null)
            throw new RuntimeException("Person with id '" + id + "' was not found !!!");
        if (personDTO.getFirstName() != null)
            personInDB.setFirstName(personDTO.getFirstName());
        if (personDTO.getLastName() != null)
            personInDB.setLastName(personDTO.getLastName());
        if (personDTO.getCallName() != null)
            personInDB.setCallName(personDTO.getCallName());
        System.out.println("[PATCHED]: id='" + id + "': " + getAllPersons().get(id));
    }

    public void deletePerson(Integer id) {
        Person personInDB = personDB.get(id);
        if (personInDB == null)
            throw new RuntimeException("Person with id '" + id + "' was not found !!!");
        Person deletedPerson = personDB.remove(id);
        System.out.println("[DELETED]: id='" + id + "': " + PersonDTO.fromEntity(deletedPerson));
    }
}
