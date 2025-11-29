import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;

import java.util.Scanner;

public class Result {

    public static void main(String[] args) {

        try {
            String pdfPath = "C:/Users/EDUNEXT/Downloads/result.pdf";
            java.awt.Desktop.getDesktop().browse(new java.io.File(pdfPath).toURI());

            PdfWriter writer = new PdfWriter(pdfPath);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter Student Name: ");
            String StudentName = sc.nextLine();

            System.out.println("Enter Father Name: ");
            String FatherName = sc.nextLine();

            System.out.println("Enter Date of Birth (DOB): ");
            String DOB = sc.nextLine();

//            System.out.println("Enter Student Image Path: ");
//            String imagePath = sc.nextLine();   // user image path

            ImageData imgData = ImageDataFactory.create("C:/Users/EDUNEXT/Downloads/1738311269695_IMG_7458.jpg");
            Image studentImg = new Image(imgData).setWidth(100).setHeight(90);

            // -----------------------------
            // TABLE 1 — STUDENT PROFILE
            // -----------------------------

            document.add(new Paragraph("Student Report Card")
                    .setBold()
                    .setFontSize(20)
                    .setMarginBottom(20));

            float[] colWidth = {150F, 150F, 150F, 150F, 100F};
            Table profileTable = new Table(colWidth);

            // Image Cell
            Cell imgCell = new Cell(4, 1);
            imgCell.add(studentImg);

            profileTable.addCell("Student Name");
            profileTable.addCell(StudentName);
            profileTable.addCell("Roll No");
            profileTable.addCell("012");
            profileTable.addCell(imgCell);

            profileTable.addCell("Father Name");
            profileTable.addCell(FatherName);
            profileTable.addCell("Class");
            profileTable.addCell("10th A");

            profileTable.addCell("Date of Birth");
            profileTable.addCell(DOB);
            profileTable.addCell("Admission No");
            profileTable.addCell("2025202629");

            profileTable.addCell("Address");
            profileTable.addCell(new Cell(1, 3).add(new Paragraph("New Delhi, India")));

            document.add(profileTable);
            document.add(new Paragraph("\n")); // space between tables

            // -----------------------------
                     //MARKS TABLE
            // -----------------------------

            document.add(new Paragraph("Marks Details")
                    .setBold()
                    .setFontSize(16)
                    .setMarginTop(10)
                    .setMarginBottom(10));

            float[] marksCol = {250F, 150F, 150F, 150F};
            Table marksTable = new Table(marksCol);

            marksTable.addHeaderCell("Subject Code");
            marksTable.addHeaderCell("Subject");
            marksTable.addHeaderCell("Marks Obtained");
            marksTable.addHeaderCell("Max marks");

            marksTable.addCell("Mathematics");
            marksTable.addCell("Math 100");
            marksTable.addCell("85");
            marksTable.addCell("100");

            marksTable.addCell("Science");
            marksTable.addCell("Sci 101");
            marksTable.addCell("90");
            marksTable.addCell("100");

            marksTable.addCell("English");
            marksTable.addCell("Eng 102");
            marksTable.addCell("88");
            marksTable.addCell("100");

            marksTable.addCell("Hindi");
            marksTable.addCell("Hin 104");
            marksTable.addCell("98");
            marksTable.addCell("100");

            marksTable.addCell("EVS");
            marksTable.addCell("EVS 105");
            marksTable.addCell("100");
            marksTable.addCell("100");

            document.add(marksTable);
            document.add(new Paragraph("\n"));

            // -----------------------------
            // TABLE 3 — SIGNATURE TABLE
            // -----------------------------

            document.add(new Paragraph("Signatures")
                    .setBold()
                    .setFontSize(16)
                    .setMarginTop(20));

//            float[] signCol = {300F, 300F};
//            Table signTable = new Table(signCol);
//
//            signTable.addCell("Class Teacher Signature");
//            signTable.addCell("Principal Signature");


            float[] signCol = {300F, 300F};
            Table signTable = new Table(signCol);

            ImageData CTSimgData = ImageDataFactory.create("C:/Users/EDUNEXT/Desktop/My Web Sites/Shree_pric_sign.png");
            Image CTSsignImg = new Image(CTSimgData).setWidth(100).setHeight(60);

            ImageData PSimgData = ImageDataFactory.create("C:/Users/EDUNEXT/Desktop/My Web Sites/signprincipal.png");
            Image PSsignImg = new Image(PSimgData).setWidth(100).setHeight(60);

            signTable.addCell(new Cell().add(new Paragraph("Class Teacher Signature").setBold()));
            signTable.addCell(new Cell().add(new Paragraph("Principal Signature").setBold()));

            signTable.addCell(new Cell().add(CTSsignImg));
            signTable.addCell(new Cell().add(PSsignImg));

            document.add(signTable);

            // -----------------------------
            //Grade Structure Table
            // -----------------------------

            document.add(new Paragraph("Grade Structure")
                    .setBold()
                    .setFontSize(16)
                    .setMarginTop(10)
                    .setMarginBottom(10));

            float[] gradeCol = {175F, 175F, 175F, 175F};
            Table gradeTable = new Table(gradeCol);

            gradeTable.addHeaderCell("Grade Structre");
            gradeTable.addHeaderCell(" ");

            gradeTable.addHeaderCell("100-90");
            gradeTable.addHeaderCell("A+");

            gradeTable.addHeaderCell("90-80");
            gradeTable.addHeaderCell("A");

            gradeTable.addHeaderCell("80-70");
            gradeTable.addHeaderCell("B+");

            gradeTable.addHeaderCell("70-60");
            gradeTable.addHeaderCell("B");

            gradeTable.addHeaderCell("60-50");
            gradeTable.addHeaderCell("B");

            gradeTable.addHeaderCell("50-40");
            gradeTable.addHeaderCell("C+");

            gradeTable.addHeaderCell("40-33");
            gradeTable.addHeaderCell("D");

            gradeTable.addHeaderCell("32-0");
            gradeTable.addHeaderCell("E");

            gradeTable.addHeaderCell(" ");
            gradeTable.addHeaderCell(" ");

            document.add(gradeTable);
            document.add(new Paragraph("\n"));


            // -----------------------------
            // CLOSE DOCUMENT
            // -----------------------------

            document.close();
            System.out.println("PDF Created Successfully at: " + pdfPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
