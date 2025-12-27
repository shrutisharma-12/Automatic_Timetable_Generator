package com.atg.service;

import com.atg.dto.TimetableDTO;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.opencsv.CSVWriter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.StringWriter;
import java.util.List;
import java.util.stream.Stream;

@Service
@Slf4j
public class ExportService {

    public byte[] exportToPDF(List<TimetableDTO> timetables, String title) {
        try {
            Document document = new Document(PageSize.A4.rotate());
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            PdfWriter.getInstance(document, out);
            
            document.open();
            
            // Add title
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph titlePara = new Paragraph(title, titleFont);
            titlePara.setAlignment(Element.ALIGN_CENTER);
            titlePara.setSpacingAfter(20);
            document.add(titlePara);
            
            // Create table
            PdfPTable table = new PdfPTable(8);
            table.setWidthPercentage(100);
            
            // Add headers
            addTableHeader(table, new String[]{
                "Day", "Time", "Class", "Subject", "Teacher", "Room", "Semester", "Year"
            });
            
            // Add data
            for (TimetableDTO tt : timetables) {
                addTableCell(table, tt.getDay());
                addTableCell(table, tt.getStartTime() + " - " + tt.getEndTime());
                addTableCell(table, tt.getClassName());
                addTableCell(table, tt.getSubjectName());
                addTableCell(table, tt.getTeacherName());
                addTableCell(table, tt.getRoomName());
                addTableCell(table, tt.getSemester() != null ? tt.getSemester() : "");
                addTableCell(table, tt.getYear() != null ? tt.getYear().toString() : "");
            }
            
            document.add(table);
            document.close();
            
            return out.toByteArray();
        } catch (Exception e) {
            log.error("Error generating PDF", e);
            throw new RuntimeException("Failed to generate PDF", e);
        }
    }

    public String exportToCSV(List<TimetableDTO> timetables) {
        try {
            StringWriter stringWriter = new StringWriter();
            CSVWriter csvWriter = new CSVWriter(stringWriter);
            
            // Add headers
            String[] headers = {
                "Day", "Start Time", "End Time", "Class", "Subject", 
                "Teacher", "Room", "Semester", "Year"
            };
            csvWriter.writeNext(headers);
            
            // Add data
            for (TimetableDTO tt : timetables) {
                String[] data = {
                    tt.getDay(),
                    tt.getStartTime().toString(),
                    tt.getEndTime().toString(),
                    tt.getClassName(),
                    tt.getSubjectName(),
                    tt.getTeacherName(),
                    tt.getRoomName(),
                    tt.getSemester() != null ? tt.getSemester() : "",
                    tt.getYear() != null ? tt.getYear().toString() : ""
                };
                csvWriter.writeNext(data);
            }
            
            csvWriter.close();
            return stringWriter.toString();
        } catch (Exception e) {
            log.error("Error generating CSV", e);
            throw new RuntimeException("Failed to generate CSV", e);
        }
    }

    private void addTableHeader(PdfPTable table, String[] headers) {
        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);
        for (String header : headers) {
            PdfPCell cell = new PdfPCell();
            cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
            cell.setBorderWidth(1);
            cell.setPhrase(new Phrase(header, headerFont));
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setPadding(5);
            table.addCell(cell);
        }
    }

    private void addTableCell(PdfPTable table, String text) {
        Font cellFont = FontFactory.getFont(FontFactory.HELVETICA, 9);
        PdfPCell cell = new PdfPCell(new Phrase(text, cellFont));
        cell.setPadding(4);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell);
    }
}
