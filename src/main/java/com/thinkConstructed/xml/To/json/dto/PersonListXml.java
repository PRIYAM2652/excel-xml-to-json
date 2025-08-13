package com.thinkConstructed.xml.To.json.dto;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.List;

@XmlRootElement(name = "persons")
public class PersonListXml {

    private List<PersonXml> persons;

    public PersonListXml() {}

    @XmlElement(name = "person")
    public List<PersonXml> getPersons() {
        return persons;
    }

    public void setPersons(List<PersonXml> persons) {
        this.persons = persons;
    }
}
