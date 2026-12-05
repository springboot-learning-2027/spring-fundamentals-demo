package spring.web.example.controllers.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import spring.web.example.dtos.PersonDTO;
import spring.web.example.dtos.RestResponseDTO;
import spring.web.example.services.ReadWriteService;

@RestController
@RequestMapping("/rest")
public class RestResponseController {

    private final ReadWriteService service;

    /* GET */
    @GetMapping("")
    public ResponseEntity<RestResponseDTO> getAllPersons() {
        return new ResponseEntity<>(restResponseDTO("REFRESHED"), HttpStatus.OK);
    }

    /* POST */
    @PostMapping("")
    public ResponseEntity<RestResponseDTO> addNewPerson(@RequestBody PersonDTO personDTO) {
        service.addNewPerson(personDTO);
        return new ResponseEntity<>(restResponseDTO("PERSON ADDED"), HttpStatus.CREATED);
    }

    /* PUT */
    @PutMapping("/{id}")
    public ResponseEntity<RestResponseDTO> updatePerson(
            @PathVariable("id") Integer id,
            @RequestBody PersonDTO personDTO) {
        service.updatePerson(personDTO, id);
        return new ResponseEntity<>(restResponseDTO("PERSON UPDATED"), HttpStatus.ACCEPTED);
    }

    /* PATCH: partial update */
    @PatchMapping("/{id}")
    public ResponseEntity<RestResponseDTO> partialUpdatePerson(
            @PathVariable("id") Integer id,
            @RequestBody PersonDTO personDTO) {
        service.partialUpdatePerson(personDTO, id);
        return new ResponseEntity<>(restResponseDTO("PERSON PATCHED"), HttpStatus.ACCEPTED);
    }

    /* DELETE */
    @DeleteMapping("")
    public ResponseEntity<RestResponseDTO> deletePerson(@RequestParam("id") Integer id) {
        service.deletePerson(id);
        return new ResponseEntity<>(restResponseDTO("PERSON DELETED"), HttpStatus.ACCEPTED);
    }

    public RestResponseDTO restResponseDTO(String status) {
        return new RestResponseDTO(status, service.personCount(), service.nextPersonId(), service.getAllPersons(),
                null);
    }

    @Autowired
    public RestResponseController(ReadWriteService service) {
        this.service = service;
    }
}
