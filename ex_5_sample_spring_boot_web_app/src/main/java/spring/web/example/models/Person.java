package spring.web.example.models;

import spring.web.example.dtos.PersonDTO;

public class Person {

    private String firstName;
    private String lastName;
    private String callName;

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getCallName() {
        return callName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setCallName(String callName) {
        this.callName = callName;
    }

    @Override
    public String toString() {
        return "Person [firstName=" + firstName + ", lastName=" + lastName + ", callName=" + callName + "]";
    }

    public Person() {
    }

    public Person(PersonDTO personDTO) {
        this();
        this.firstName = personDTO.getFirstName();
        this.lastName = personDTO.getLastName();
        this.callName = personDTO.getCallName();
    }

}
