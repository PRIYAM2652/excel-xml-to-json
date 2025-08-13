package com.thinkConstructed.xml.To.json.util;

import com.thinkConstructed.xml.To.json.model.Person;
import org.apache.poi.ss.usermodel.*;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelHelper {

    public static List<Person> parseExcel(InputStream is) {
        List<Person> personList = new ArrayList<>();
        try {
            Workbook workbook = WorkbookFactory.create(is);
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();
            rows.next(); // skip header

            while (rows.hasNext()) {
                Row row = rows.next();
                Person person = new Person();
                person.setName(row.getCell(0).getStringCellValue());
                person.setEmail(row.getCell(1).getStringCellValue());
                person.setAge((int) row.getCell(2).getNumericCellValue());
                personList.add(person);
            }
            workbook.close();
        } catch (Exception e) {
            throw new RuntimeException("Excel parse error: " + e.getMessage());
        }
        return personList;
    }
}
