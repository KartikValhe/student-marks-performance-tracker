package utilities;

// ===== StudentResultPdfGenerator.java =====
// iText 5.x version

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class StudentResultPdfGenerator {

    private static final int MAX_MARKS_PER_SUBJECT = 100; // no max in DB, so assume 100/subject

    public static File generateForStudent(Connection con, String studentId, boolean openAfterSave) throws Exception {

        // 1) Fetch student
        String sSql = "SELECT student_id, rollno, first_name, middle_name, last_name, " +
                      "`class` AS class, email, phoneno FROM students WHERE student_id = ?";
        String roll="", fn="", mn="", ln="", cls="", email="", phone="";
        try (PreparedStatement ps = con.prepareStatement(sSql)) {
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new IllegalArgumentException("Student not found: " + studentId);
                roll  = n(rs.getString("rollno"));
                fn    = n(rs.getString("first_name"));
                mn    = n(rs.getString("middle_name"));
                ln    = n(rs.getString("last_name"));
                cls   = n(rs.getString("class"));
                email = n(rs.getString("email"));
                phone = n(rs.getString("phoneno"));
            }
        }
        String fullName = (fn + " " + (mn.isEmpty() ? "" : (mn + " ")) + ln).trim();

        // 2) Fetch result summary (use your existing aggregated values)
        String rSql = "SELECT total_marks, percentage, status FROM result WHERE student_id = ?";
        Integer totalMarks = null;
        Double percentage = null;
        String status = "N/A";
        try (PreparedStatement ps = con.prepareStatement(rSql)) {
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    totalMarks = rs.getInt("total_marks");
                    percentage = rs.getDouble("percentage");
                    status     = n(rs.getString("status"));
                }
            }
        }

        // 3) Fetch marks (subject_id + marks_obtained)
        // ✅ Fetch marks with subject names (join subjects table)
        String mSql = "SELECT s.subject_name, m.marks_obtained " +
                      "FROM marks m JOIN subjects s ON m.subject_id = s.subject_id " +
                      "WHERE m.student_id = ? ORDER BY s.subject_id";

        Map<String, Integer> marksMap = new LinkedHashMap<>();

        try (PreparedStatement ps = con.prepareStatement(mSql)) {
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String subjName = rs.getString("subject_name");
                    int marks = rs.getInt("marks_obtained");
                    marksMap.put(subjName, marks);
                }
            }
        }


        // If result row missing, compute fallback total/percent from marks:
        /*if (totalMarks == null) {
            int calcTotal = marksMap.values().stream().mapToInt(Integer::intValue).sum();
            int subjCount = Math.max(marksMap.size(), 1);
            double calcPercent = ((double)calcTotal / (subjCount * MAX_MARKS_PER_SUBJECT)) * 100.0;
            totalMarks = calcTotal;
            percentage = calcPercent;
            status = (percentage >= 40.0) ? "Pass" : "Fail";
        }*/

        // 4) Prepare file
        File outDir = new File(System.getProperty("user.home"), "Documents");
        if (!outDir.exists()) outDir.mkdirs();
        File outFile = new File(outDir, "StudentResult_" + studentId + ".pdf");

        // 5) Build PDF
        Document doc = new Document();
        PdfWriter.getInstance(doc, new FileOutputStream(outFile));
        doc.open();

        Font titleFont   = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.BLACK);
        Font subTitleFont= FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.DARK_GRAY);
        Font labelFont   = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);
        Font normalFont  = FontFactory.getFont(FontFactory.HELVETICA, 10);

        Paragraph title = new Paragraph("STUDENT RESULT CARD", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        doc.add(title);
        doc.add(new Paragraph(" "));

        // Student Info
        PdfPTable info = new PdfPTable(2);
        info.setWidthPercentage(100);
        info.setWidths(new float[]{25f, 75f});
        addInfoRow(info, "Student ID", studentId, labelFont, normalFont);
        addInfoRow(info, "Name",       fullName,  labelFont, normalFont);
        addInfoRow(info, "Roll No",    roll,      labelFont, normalFont);
        addInfoRow(info, "Class",      cls,       labelFont, normalFont);
        addInfoRow(info, "Email",      email,     labelFont, normalFont);
        addInfoRow(info, "Phone",      phone,     labelFont, normalFont);
        doc.add(info);

        // Marks table
        Paragraph marksHead = new Paragraph("Marks Details", subTitleFont);
        marksHead.setSpacingBefore(6f);
        marksHead.setSpacingAfter(6f);
        doc.add(marksHead);

        PdfPTable table = new PdfPTable(3);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{50f, 25f, 25f});
        addHeaderCell(table, "Subject");
        addHeaderCell(table, "Marks");
        addHeaderCell(table, "Max Marks");

        if (marksMap.isEmpty()) {
            PdfPCell c = new PdfPCell(new Phrase("No marks available.", normalFont));
            c.setColspan(3);
            c.setHorizontalAlignment(Element.ALIGN_CENTER);
            c.setPadding(8f);
            table.addCell(c);
        } else {
            for (Map.Entry<String, Integer> e : marksMap.entrySet()) {
                String subjLabel = e.getKey();  // actual subject name

                table.addCell(new Phrase(subjLabel, normalFont));
                table.addCell(new Phrase(String.valueOf(e.getValue()), normalFont));
                table.addCell(new Phrase(String.valueOf(MAX_MARKS_PER_SUBJECT), normalFont));
            }
        }
        doc.add(table);

        // Summary
        doc.add(new Paragraph(" "));
        Paragraph sumHead = new Paragraph("Summary", subTitleFont);
        sumHead.setSpacingBefore(6f);
        sumHead.setSpacingAfter(6f);
        doc.add(sumHead);

        int subjCount = Math.max(marksMap.size(), 1);
        int totalMax = subjCount * MAX_MARKS_PER_SUBJECT;

        PdfPTable summary = new PdfPTable(2);
        summary.setWidthPercentage(60);
        summary.setWidths(new float[]{40f, 60f});
        addInfoRow(summary, "Total Marks", totalMarks + " / " + totalMax, labelFont, normalFont);
        addInfoRow(summary, "Percentage",  String.format("%.2f%%", percentage), labelFont, normalFont);
        addInfoRow(summary, "Status",      status, labelFont, normalFont);
        doc.add(summary);

        doc.close();

        // 6) Open after save
        if (openAfterSave && Desktop.isDesktopSupported()) {
            try { Desktop.getDesktop().open(outFile); } catch (Exception ignore) {}
        }
        return outFile;
    }

    // ---------- helpers ----------
    private static String n(String s) { return s == null ? "" : s.trim(); }

    private static void addHeaderCell(PdfPTable table, String text) {
        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, BaseColor.WHITE);
        PdfPCell cell = new PdfPCell(new Phrase(text, headerFont));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setBackgroundColor(new BaseColor(33, 150, 243));
        cell.setPadding(6f);
        table.addCell(cell);
    }

    private static void addInfoRow(PdfPTable t, String label, String value, Font lf, Font vf) {
        PdfPCell l = new PdfPCell(new Phrase(label, lf));
        l.setBackgroundColor(new BaseColor(245, 245, 245));
        l.setPadding(6f);
        l.setBorderColor(BaseColor.LIGHT_GRAY);
        t.addCell(l);

        PdfPCell v = new PdfPCell(new Phrase(value, vf));
        v.setPadding(6f);
        v.setBorderColor(BaseColor.LIGHT_GRAY);
        t.addCell(v);
    }
}

