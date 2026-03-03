package test.giu;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Calendar;

import javax.security.auth.Subject;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream.AppendMode;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationText;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;

import com.filenet.api.core.ContentTransfer;
import com.filenet.api.core.Document;
import com.filenet.api.core.Domain;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.util.Id;
import com.filenet.api.util.UserContext;

public class TestAnnotation4 {

	public static void main(String[] args) throws Exception {
		// PDDocument realDoc = PDDocument.load(new File("C:/determina.pdf"));
		Domain domain = doConnection();
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
		Document doc = Factory.Document.fetchInstance(os, new Id("{301F6695-0000-C110-8743-0E2AF9211247}"), null);

		ContentTransfer contentElement = (ContentTransfer) doc.get_ContentElements().get(0);
		InputStream inStream = contentElement.accessContentStream();

		byte[] pdf = getBytesFromInputStream(inStream);
		PDDocument document = PDDocument.load(pdf); // PDDocument.load(pdf);
		float x = document.getPages().get(0).getMediaBox().getWidth();
		float y = document.getPages().get(0).getMediaBox().getHeight();

// ANNOTATION		
		PDDocument document2 =  PDDocument.load(new File("C:/DeterminaFirmataValida(annotation)bis.pdf"));
		PDAnnotation freeText2 = (PDAnnotation) document2.getPage(0).getAnnotations().get(1);
		COSBase cb = freeText2.getCOSObject().getCOSObject();
//		COSObjectKey coK = cb.getKey();

		PDRectangle rect = new PDRectangle(x - 302, y - 22, 300, 20);
		PDAnnotationText freeText = new  PDAnnotationText();
		PDBorderStyleDictionary bs = new PDBorderStyleDictionary();
		bs.setWidth(0);
//		freeText.setBorderStyle(bs);
		freeText.setRectangle(rect);
		String content = "Direzione sistemi....";
		freeText.getAppearanceState();
		freeText.getAppearanceState();
		freeText.getAnnotationName();
		freeText.getAnnotationFlags();
//		freeText.setCreationDate(Calendar.getInstance());
		freeText.setAnnotationName("MYAnn");
		freeText.setPrinted(true);
		
		freeText.constructAppearances();
		PDAppearanceDictionary appearance = new PDAppearanceDictionary();
		PDAppearanceStream appearanceStream = new PDAppearanceStream(new COSStream());
		
//		appearance = freeText2.getAppearance(); //così funziona
		
//		freeText.getCOSObject().getCOSObject().setKey(coK);
		//freeText.setAppearance(appearance);

		String richContent = "<body xmlns=\"http://www.w3.org/1999/xhtml\">"
				+ "<p style=\"font-family:Helvetica;font-size:8pt;color:#696969;text-align:right;\">" + content
				+ "</p><br><p style=\"font-family:Helvetica;font-size:8pt;color:#696969;text-align:right;\">Determina XX del XX</p></body>";
//		freeText.setRichContents(content);
		freeText.setContents(content);
		// freeText.getCOSObject().setKey(freeText2.getCOSObject().getKey());
		// freeText.getCOSObject().setItem("AP",
		// freeText2.getCOSObject().getItem("AP"));
	//freeText.getCOSObject().setItem("AP",(document.getPage(0).getAnnotations().get(0)).getCOSObject().getItem("AP"));
		document.getPage(0).getAnnotations().add(freeText);
		document.getPage(0).getAnnotations().get(0);
// FINE ANNOTATION		

//		addTextToLayer(document, 0, "MyLayer", 30, 600, "Text in new layer 'MyLayer'");
////		addTextToLayer(document, 0, "MyOtherLayer", 230, 550, "Text in new layer 'MyOtherLayer'");
////		addTextToLayer(document, 0, "MyLayer", 30, 500, "Text in existing layer 'MyLayer'");
////		addTextToLayer(document, 0, "MyOtherLayer", 230, 450, "Text in existing layer 'MyOtherLayer'");
//
//		
//		COSDictionary dictionary = document.getDocumentCatalog().getCOSObject();
//		// vvv--- new 
//		dictionary.removeItem(COSName.PERMS);
//		// ^^^--- new 
//		dictionary.setNeedToBeUpdated(true);
//		
//
		document.getPage(0).getAnnotations().get(1).getCOSObject().setNeedToBeUpdated(true);
document.getPage(0).getCOSObject().setNeedToBeUpdated(true);
//		COSDictionary dictionary = document.getDocumentCatalog().getCOSObject();
//		dictionary.setNeedToBeUpdated(true);
//		dictionary = (COSDictionary) dictionary.getDictionaryObject(COSName.ACRO_FORM);
//		dictionary.setNeedToBeUpdated(true);
//		COSArray array = (COSArray) dictionary.getDictionaryObject(COSName.FIELDS);
//		array.setNeedToBeUpdated(true);

		// document.saveIncremental(null); (new File("C:/determina firmata 6.pdf"));

		OutputStream ostr = new FileOutputStream(new File("C:/DeterminaFirmataValida(annotation)copy2.pdf"));
		//document.save(ostr);
		document.saveIncremental(ostr);
		// document.saveIncrementalForExternalSigning(ostr);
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

	private static void addTextToLayer(PDDocument document, int pageNumber, String layerName, float x, float y,
			String text) throws IOException {
		PDDocumentCatalog catalog = document.getDocumentCatalog();
		PDOptionalContentProperties ocprops = catalog.getOCProperties();
		if (ocprops == null) {
			ocprops = new PDOptionalContentProperties();
			catalog.setOCProperties(ocprops);
		}
		PDOptionalContentGroup layer = null;
		if (ocprops.hasGroup(layerName)) {
			layer = ocprops.getGroup(layerName);
		} else {
			layer = new PDOptionalContentGroup(layerName);
			ocprops.addGroup(layer);
		}

		PDPage page = (PDPage) document.getPage(pageNumber);

		PDResources resources = page.getResources();
		if (resources == null) {
			resources = new PDResources();
			page.setResources(resources);
		}
		PDPageContentStream contentStream = new PDPageContentStream(document, page, AppendMode.APPEND, false, true);
		contentStream.beginMarkedContent(COSName.OC, layer);
		contentStream.beginText();
		contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
		contentStream.newLineAtOffset(x, y);
		contentStream.showText(text);
		contentStream.endText();
		contentStream.endMarkedContent();
		contentStream.close();
		layer.getCOSObject().setNeedToBeUpdated(true);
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