import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Image;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.io.image.ImageData;


import java.util.Scanner;

public class StudentProfilePDF {

    public static void main(String[] args) {

        try {
//            String pdfPath = "C:/Users/EDUNEXT/Desktop/student_profile.pdf";
            String pdfPath = "C:/Users/EDUNEXT/Downloads/student_profile.pdf";
            java.awt.Desktop.getDesktop().browse(new java.io.File(pdfPath).toURI());


            PdfWriter writer = new PdfWriter(pdfPath);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            document.add(new Paragraph("Student Profile")
                    .setBold()
                    .setFontSize(20)
                    .setMarginBottom(20));

            float[] colWidth = {150F, 150F, 150F, 150F, 100F};
            Table table = new Table(colWidth);
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Student Name: ");
            String StudentName=sc.nextLine();
            System.out.println("Enter Student Father Name: ");
            String FatherName=sc.nextLine();
            System.out.println("Enter Student DOB: ");
            String DOB=sc.nextLine();
//            System.out.println("Enter image file path: ");
//            String imagePath = sc.nextLine();
//
//            try {
//                ImageData imgData = ImageDataFactory.create(imagePath);
//                Image studentImg = new Image(imgData).setWidth(100).setHeight(90);
//
//                // Now you can add studentImg into your table
//            }
//            catch (Exception e) {
//                System.out.println("Image not found! Please check the path.");
//                e.printStackTrace();
//            }

            ImageData imgData = ImageDataFactory.create("C:/Users/EDUNEXT/Downloads/1738311269695_IMG_7458.jpg");
            Image studentImg = new Image(imgData).setWidth(100).setHeight(90);

            Cell imgCell = new Cell(4,5);
            imgCell.add(studentImg);

            // Making Cell Here...
            table.addCell("Student Name");
            table.addCell(StudentName);
            table.addCell("Roll No");
            table.addCell("012");
            table.addCell(imgCell);

            table.addCell("Father Name");
            table.addCell(FatherName);
            table.addCell("Class");
            table.addCell("10th A");

            table.addCell("Date of Birth");
            table.addCell(DOB);
            table.addCell("Admission No");
            table.addCell("2025202629");

            table.addCell("Date of Birth");
            table.addCell(new Cell(1, 3).add(new Paragraph("021")));


            document.add(table);

            // Marks Tanle


//           Image studentImg = new Image(
//                   ImageDataFactory.create("C:/Users/EDUNEXT/Desktop/image/download.jpg") // change file name
//            );
//            studentImg.setWidth(150);
//           studentImg.setHeight(150);
//            studentImg.setMarginTop(20);
//
//            Cell imgCell = new Cell(2, 1);
//            imgCell.add(studentImg);
//
//           document.add(new Paragraph("\nStudent Photo:"));
//           document.add(studentImg);
//
//            Image signImg = new Image(
//                    ImageDataFactory.create("C:/Users/EDUNEXT/Desktop/sign.png") // change file name
//            );
//            signImg.setWidth(120);
//            signImg.setHeight(50);
//            signImg.setMarginTop(20);
//
//            document.add(new Paragraph("\nSignature:"));
//            document.add(signImg);


            document.close();

            System.out.println("PDF Created Successfully at: " + pdfPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}