package com.thinkConstructed.xml.To.json.service;

import com.thinkConstructed.xml.To.json.dto.PersonListXml;
import com.thinkConstructed.xml.To.json.dto.PersonXml;
import com.thinkConstructed.xml.To.json.model.Person;
import com.thinkConstructed.xml.To.json.repository.PersonRepository;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class XmlService {

    @Autowired
    private final PersonRepository repository;

    public List<Person> convertAndSave(MultipartFile file) throws Exception {
        JAXBContext context = JAXBContext.newInstance(PersonListXml.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        InputStream inputStream = file.getInputStream();
        PersonListXml personList = (PersonListXml) unmarshaller.unmarshal(inputStream);

        List<Person> people = personList.getPersons().stream()
                .map(p -> new Person(null, p.getName(), p.getAge(), p.getEmail() != null ? p.getEmail() : null))
                .collect(Collectors.toList());

        return repository.saveAll(people);
    }
}