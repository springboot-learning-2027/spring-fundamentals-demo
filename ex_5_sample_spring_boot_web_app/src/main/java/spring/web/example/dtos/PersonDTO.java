package spring.web.example.dtos;

import java.beans.ConstructorProperties;

import org.springframework.beans.factory.annotation.Autowired;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import spring.web.example.models.Person;

@JsonPropertyOrder({ "firstName", "lastName", "callName" })
public class PersonDTO {

    private final String firstName;
    private final String lastName;
    private final String callName;

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getCallName() {
        return callName;
    }

    @Override
    public String toString() {
        return "PersonDTO [firstName=" + firstName + ", lastName=" + lastName + ", callName=" + callName + "]";
    }

    @Autowired
    @ConstructorProperties({ "firstName", "lastName", "callName" })
    public PersonDTO(String firstName, String lastName, String callName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.callName = callName;
    }

    // public PersonDTO(Person person) {
    // this.firstName = person.getFirstName();
    // this.lastName = person.getLastName();
    // this.callName = person.getCallName();
    // }

    public static PersonDTO fromEntity(Person person) {
        return new PersonDTO(
                person.getFirstName(),
                person.getLastName(),
                person.getCallName());
    }

}
