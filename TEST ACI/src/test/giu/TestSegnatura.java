package test.giu;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.security.auth.Subject;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream.AppendMode;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;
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

public class TestSegnatura {

	public static void main(String[] args) throws Exception {
		//PDDocument realDoc = PDDocument.load(new File("C:/determina.pdf"));
		Domain domain = doConnection();
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
		Document doc = Factory.Document.fetchInstance(os, new Id("{A03E6095-0000-CD13-B19B-8B4A0047F9B3}"), null);

		ContentTransfer contentElement = (ContentTransfer) doc.get_ContentElements().get(0);
		InputStream inStream = contentElement.accessContentStream();

		byte[] pdf = getBytesFromInputStream(inStream);
		PDDocument document = PDDocument.load(pdf);
	

		addTextToLayer(document, 0, "MyLayer", 30, 600, "Text in new layer 'MyLayer'");
//		addTextToLayer(document, 0, "MyOtherLayer", 230, 550, "Text in new layer 'MyOtherLayer'");
//		addTextToLayer(document, 0, "MyLayer", 30, 500, "Text in existing layer 'MyLayer'");
//		addTextToLayer(document, 0, "MyOtherLayer", 230, 450, "Text in existing layer 'MyOtherLayer'");

		
		
		
		//document.saveIncremental(null); (new File("C:/determina firmata 6.pdf"));
		
		 OutputStream ostr = new FileOutputStream(new File("C:/determina firmata 6.pdf"));
		    document.saveIncrementalForExternalSigning(ostr);
		    document.close();
		    ostr.close();
		
		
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
	private static void addTextToLayer(PDDocument document, int pageNumber, String layerName, float x, float y, String text) throws IOException
	{
	    PDDocumentCatalog catalog = document.getDocumentCatalog();
	    PDOptionalContentProperties ocprops = catalog.getOCProperties();
	    if (ocprops == null)
	    {
	        ocprops = new PDOptionalContentProperties();
	        catalog.setOCProperties(ocprops);
	    }
	    PDOptionalContentGroup layer = null;
	    if (ocprops.hasGroup(layerName))
	    {
	        layer = ocprops.getGroup(layerName);
	    }
	    else
	    {
	        layer = new PDOptionalContentGroup(layerName);
	        ocprops.addGroup(layer);
	    }

	    PDPage page = (PDPage) document.getPage(pageNumber);

	    PDResources resources = page.getResources();
	    if (resources == null)
	    {
	        resources = new PDResources();
	        page.setResources(resources);
	    }

	    PDFont font = PDType1Font.HELVETICA;

	    PDPageContentStream contentStream = new PDPageContentStream(document, page, AppendMode.APPEND, true, true);
	    contentStream.beginMarkedContent(COSName.OC, layer);
	    contentStream.beginText();
	    contentStream.setFont(font, 12);
	    contentStream.newLineAtOffset(x, y);
	    contentStream.showText(text);
	    contentStream.endText();
	    contentStream.endMarkedContent();
	    contentStream.close();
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