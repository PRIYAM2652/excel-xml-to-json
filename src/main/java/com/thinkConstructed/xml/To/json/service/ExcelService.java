package com.thinkConstructed.xml.To.json.service;

import com.thinkConstructed.xml.To.json.model.Person;
import com.thinkConstructed.xml.To.json.repository.PersonRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class ExcelService {

    private final PersonRepository personRepository;

    public ExcelService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<Person> parseAndSave(MultipartFile file) throws Exception {
        List<Person> persons = new ArrayList<>();

        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();

            boolean isFirstRow = true;
            while (rows.hasNext()) {
                Row row = rows.next();
                if (isFirstRow) { // Skip header
                    isFirstRow = false;
                    continue;
                }

                Person person = new Person();
                person.setName(row.getCell(0).getStringCellValue());
                person.setEmail(row.getCell(1).getStringCellValue());
                person.setAge((int) row.getCell(2).getNumericCellValue());

                persons.add(person);
            }

            return personRepository.saveAll(persons);
        } catch (Exception e) {
            throw new Exception("Failed to parse Excel file: " + e.getMessage());
        }
    }
}
