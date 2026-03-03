package test.giu;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import javax.security.auth.Subject;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.util.Matrix;

import com.filenet.api.collection.ContentElementList;
import com.filenet.api.constants.AutoClassify;
import com.filenet.api.constants.CheckinType;
import com.filenet.api.constants.RefreshMode;
import com.filenet.api.constants.ReservationType;
import com.filenet.api.core.ContentTransfer;
import com.filenet.api.core.Document;
import com.filenet.api.core.Domain;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.util.Id;
import com.filenet.api.util.UserContext;

public class TestPDFLayer {

	public static void main(String[] args) throws Exception {
		//PDDocument realDoc = PDDocument.load(new File("C:/determina.pdf"));
		Domain domain = doConnection();
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
		Document doc = Factory.Document.fetchInstance(os, new Id("{A03E6095-0000-CD13-B19B-8B4A0047F9B3}"), null);

		ContentTransfer contentElement = (ContentTransfer) doc.get_ContentElements().get(0);
		InputStream inStream = contentElement.accessContentStream();

		byte[] pdf = getBytesFromInputStream(inStream);
		PDDocument realDoc = PDDocument.load(pdf);
		PDPageContentStream contentStream = new PDPageContentStream(realDoc, realDoc.getPage(0),
				PDPageContentStream.AppendMode.APPEND, true, true);
		contentStream.setFont(PDType1Font.HELVETICA, 8);
		contentStream.setNonStrokingColor(Color.GRAY);
		
		// for first Line
		contentStream.beginText();
		// For adjusting location of text on page you need to adjust this two values
		float x = realDoc.getPages().get(0).getMediaBox().getWidth();
		float y = realDoc.getPages().get(0).getMediaBox().getHeight();
		
		float pagewidth = realDoc.getPages().get(0).getMediaBox().getWidth();
		String txt = "prima riga";
	    float text_width = (PDType1Font.HELVETICA.getStringWidth(txt) / 1000.0f) * 8;
	    float z = pagewidth - ((1 * 2) + text_width);
		
		
	    contentStream.newLineAtOffset( z, y-10);
		//contentStream.newLineAtOffset( x-150, y-10);
		contentStream.showText(txt);
		contentStream.endText();
		
		contentStream.beginText();
		txt = "e questa invece è la seconda, molto più lunga";
		text_width = (PDType1Font.HELVETICA.getStringWidth(txt) / 1000.0f) * 8;
	     z = pagewidth - ((1 * 2) + text_width);
		contentStream.setFont(PDType1Font.HELVETICA, 8);
		contentStream.newLineAtOffset( z, y-18);
		contentStream.showText(txt);
		contentStream.endText();
		contentStream.close();
//	        PDPageContentStream contentStream = new PDPageContentStream(realDoc, realDoc.getPage(0));
//	        contentStream.setNonStrokingColor(Color.DARK_GRAY);
//
//	        //Drawing a rectangle 
//	        contentStream.addRect(200, 650, 100, 100);
//
//	        //Drawing a rectangle
//	        contentStream.fill();
//
//	        System.out.println("rectangle added");
//
//	        //Closing the ContentStream object
//	        contentStream.close();

//	        //Begin the Content stream 
//	        contentStream.beginText(); 
//	         
//	        //Setting the font to the Content stream  
////	        contentStream.setFont(P, 12);
//
//	        //Setting the position for the line 
//	        contentStream.newLineAtOffset(25, 500);
//
//	        String text = "This is the sample document and we are adding content to it.";
//
//	        //Adding text in the form of string 
//	        contentStream.showText(text);      
//
//	        //Ending the content stream
//	        contentStream.endText();
//
//	        System.out.println("Content added");

		// Closing the content stream
		contentStream.close();
//	        PDAnnotationFreeText pdAnn = new PDAnnotationFreeText();
//	        pdAnn.setRichContents("XXXXXXXXXXXXXXXXXXXXXXXXXXX");
//	        List<PDAnnotation> list = realDoc.getPage(0).getAnnotations();
//	        list.add(pdAnn);
//realDoc.getPage(0).setAnnotations(list);
//	        HashMap<Integer, String> overlayGuide = new HashMap<Integer, String>();
//	        for(int i=0; i<realDoc.getNumberOfPages(); i++){
//	            overlayGuide.put(i+1, "C:/determina.pdf");
//	        }
//	        Overlay overlay = new Overlay();
//	        overlay.setInputPDF(realDoc);
//	        overlay.setOverlayPosition(Overlay.Position.BACKGROUND);
//	        overlay.overlay(overlayGuide);
		
		
		realDoc.save(new File("C:/determina firmata 2.pdf"));
		
		
//		ByteArrayOutputStream out = new ByteArrayOutputStream();
//		realDoc.save(out);
//		doc.checkout(ReservationType.EXCLUSIVE, null, null, null);
//		doc.save(RefreshMode.REFRESH);
//
//		doc = (Document) doc.get_Reservation();
//		ContentTransfer ctObject = Factory.ContentTransfer.createInstance();
//		InputStream fileIS = new ByteArrayInputStream(out.toByteArray());
//
//		ContentElementList contentList = Factory.ContentTransfer.createList();
//		ctObject.setCaptureSource(fileIS);
//		ctObject.set_RetrievalName("modificato.pdf");
//		contentList.add(ctObject);
//
//		doc.set_ContentElements(contentList);
//		doc.save(RefreshMode.REFRESH);
//		doc.checkin(AutoClassify.DO_NOT_AUTO_CLASSIFY, CheckinType.MAJOR_VERSION);
//		doc.save(RefreshMode.NO_REFRESH);
		
		
		System.out.println("end");
	}
	
	private static byte[] getBytesFromInputStream(InputStream is) throws Exception {
		ByteArrayOutputStream os = new ByteArrayOutputStream();
		byte[] buffer = new byte[0xFFFF];
		for (int len = is.read(buffer); len != -1; len = is.read(buffer)) {
			os.write(buffer, 0, len);
		}
		return os.toByteArray();
	}
	
	private static Domain doConnection() {
//		com.filenet.api.core.Connection connTarget = Factory.Connection
//		.getConnection("http://win-1gpq0nalnpb:9080/wsi/FNCEWS40MTOM");
//		com.filenet.api.core.Connection connTarget = Factory.Connection
//				.getConnection("https://sviaps022std.aciinfo.local/wsi/FNCEWS40MTOM/");
//		com.filenet.api.core.Connection connTarget = Factory.Connection
//				.getConnection("https://cpe-ibmicp4a.apps.colocp4.aciinfo.local/wsi/FNCEWS40MTOM/");

//		com.filenet.api.core.Connection connTarget = Factory.Connection
//				.getConnection("http://corsofdm-ibmicp4a.apps.colocp4.aciinfo.local/wsi/FNCEWS40MTOM");

//		com.filenet.api.core.Connection connTarget = Factory.Connection
//				.getConnection("https://c-bpm.serviziaci.it/wsi/FNCEWS40MTOM");
		com.filenet.api.core.Connection connTarget = Factory.Connection
				.getConnection("http://sviaps026std.aciinfo.local/wsi/FNCEWS40MTOM");

//		com.filenet.api.core.Connection connTarget = Factory.Connection
//				.getConnection("http://172.16.204.147:9080/wsi/FNCEWS40MTOM/");

//		com.filenet.api.core.Connection connTarget = Factory.Connection
//				.getConnection("https://c-bpm.serviziaci.it/wsi/FNCEWS40MTOM/");

		// com.filenet.api.core.Connection connTarget = Factory.Connection
		// .getConnection("http://slaawcwipw01.risorse.enel:20362/wsi/FNCEWS40MTOM/");
		Subject subject = UserContext.createSubject(connTarget, "DMSAdmin", "U29mVv@8", "FileNetP8WSI");
//		Subject subject = UserContext.createSubject(connTarget, "dadmin", "dadmin", "FileNetP8WSI");
		UserContext.get().pushSubject(subject);
		Domain domain = Factory.Domain.fetchInstance(connTarget, null, null);
		System.out.println("Connesso");

		return domain;
	}
}