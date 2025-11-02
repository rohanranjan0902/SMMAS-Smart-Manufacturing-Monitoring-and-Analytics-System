package com.smmas.controller;

import java.io.ByteArrayOutputStream;
import java.time.Instant;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.smmas.model.SensorData;
import com.smmas.repository.SensorDataRepository;

@RestController
@RequestMapping("/api/report")
public class ReportController {
    private final SensorDataRepository repo;
    public ReportController(SensorDataRepository repo){ this.repo = repo; }

    @GetMapping(value = "/monthly", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> monthly(@RequestParam String machineId){
        List<SensorData> list = repo.findAll(); // Keep simple; in real use, filter by time and machine
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Document doc = new Document(PageSize.A4);
        PdfWriter.getInstance(doc, baos);
        doc.open();
        doc.add(new Paragraph("SMMAS Monthly Report - " + machineId));
        doc.add(new Paragraph("Generated: " + Instant.now()));
        doc.add(Chunk.NEWLINE);
        PdfPTable table = new PdfPTable(5);
        table.addCell(new PdfPCell(new Phrase("Timestamp")));
        table.addCell(new PdfPCell(new Phrase("Temp")));
        table.addCell(new PdfPCell(new Phrase("Pressure")));
        table.addCell(new PdfPCell(new Phrase("Humidity")));
        table.addCell(new PdfPCell(new Phrase("Vibration")));
        for (SensorData s: list){
            table.addCell(String.valueOf(s.getTimestamp()));
            table.addCell(String.valueOf(s.getTemperature()));
            table.addCell(String.valueOf(s.getPressure()));
            table.addCell(String.valueOf(s.getHumidity()));
            table.addCell(String.valueOf(s.getVibration()));
        }
        doc.add(table);
        doc.close();
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report.pdf")
            .contentType(MediaType.APPLICATION_PDF)
            .body(baos.toByteArray());
    }
}
