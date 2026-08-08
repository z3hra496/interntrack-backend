package com.interntrack.interntrack.service;

import com.interntrack.interntrack.entity.Intern;
import com.interntrack.interntrack.repository.InternRepository;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;

import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.io.IOException;

@Service
public class ExcelService {

    private final InternRepository internRepository;

    public ExcelService(InternRepository internRepository) {
        this.internRepository = internRepository;
    }
    public void importExcel(MultipartFile file) throws IOException {
        InputStream inputStream = file.getInputStream();
        Workbook workbook = WorkbookFactory.create(inputStream);
        Sheet sheet = workbook.getSheetAt(0);
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;
            Intern intern = new Intern();
            intern.setName(row.getCell(0).getStringCellValue());
            intern.setSurname(row.getCell(1).getStringCellValue());
            intern.setUniversity(row.getCell(2).getStringCellValue());
            intern.setDepartment(row.getCell(3).getStringCellValue());
            intern.setGrade((int) row.getCell(4).getNumericCellValue());

            intern.setProgramType(row.getCell(5).getStringCellValue());

            intern.setPhone(row.getCell(6).getStringCellValue());

            intern.setEmail(row.getCell(7).getStringCellValue());

            intern.setStartDate(row.getCell(8).getStringCellValue());

            intern.setEndDate(row.getCell(9).getStringCellValue());

            intern.setReferenceName(row.getCell(10).getStringCellValue());

            intern.setProjectName(row.getCell(11).getStringCellValue());

            intern.setJobDescription(row.getCell(12).getStringCellValue());
        }

    }

}
