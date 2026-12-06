package spring.web.example.services;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import spring.web.example.dtos.PersonDTO;
import spring.web.example.repositories.Database;

@Service
public class ReadWriteService {

    private final Database repository;

    public int nextPersonId() {
        return repository.nextPersonId();
    }

    public int personCount() {
        return repository.personCount();
    }

    public Map<Integer, PersonDTO> getAllPersons() {
        return repository.getAllPersons();
    }

    public void addNewPerson(PersonDTO personDTO) {
        repository.addPerson(personDTO);
    }

    public void updatePerson(PersonDTO personDTO, Integer id) {
        repository.updatePerson(personDTO, id);
    }

    public void partialUpdatePerson(PersonDTO personDTO, Integer id) {
        repository.partialUpdatePerson(personDTO, id);
    }

    public void deletePerson(Integer id) {
        repository.deletePerson(id);
    }

    @Autowired
    public ReadWriteService(Database repository) {
        this.repository = repository;
    }
}
