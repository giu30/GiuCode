package test.giu;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationFreeText;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.apache.pdfbox.util.Matrix;

import com.filenet.api.collection.ContentElementList;
import com.filenet.api.collection.IndependentObjectSet;
import com.filenet.api.constants.AutoClassify;
import com.filenet.api.constants.CheckinType;
import com.filenet.api.constants.RefreshMode;
import com.filenet.api.constants.ReservationType;
import com.filenet.api.core.ContentTransfer;
import com.filenet.api.core.Document;
import com.filenet.api.core.Domain;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.query.SearchSQL;
import com.filenet.api.query.SearchScope;

public class PdfOperations {

	public static void main(String[] args)throws Exception {

		setAnnotation(new Date(), 5);
		System.out.println("end");
	}

	public static void setAnnotation( Date dataEmissione, int progressivo)
			throws Exception {

		PDDocument document = Loader.loadPDF(new File("C:\\Users\\De_Medici\\Downloads\\Determina1.pdf")); // PDDocument.load(pdf);
		PDPage page = document.getPages().get(0);
		float x = page.getMediaBox().getWidth();
		float y = page.getMediaBox().getHeight();

// ANNOTATION		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String dataStr = sdf.format(dataEmissione);
		String content = "Determinazione " + progressivo + " del " + dataStr;
		PDFont font = new PDType1Font(FontName.HELVETICA_BOLD);
		float text_width = (font.getStringWidth(content) / 1000.0f) * 11;
		float pagewidth = document.getPages().get(0).getMediaBox().getWidth();
		float z = pagewidth - ((1 * 2) + text_width);
		z = pagewidth - text_width;

		PDRectangle rect = new PDRectangle(x - text_width - 10, y - 20, text_width, 10);
		PDRectangle rect2 = new PDRectangle(x - 10, y - 20, x - 10, 20);
		PDAnnotationFreeText freeText = new PDAnnotationFreeText();
		PDBorderStyleDictionary bs = new PDBorderStyleDictionary();
		bs.setWidth(0);
		freeText.setBorderStyle(bs);
		freeText.setRectangle(rect);

		freeText.getAppearanceState();
		freeText.getAppearanceState();
		freeText.getAnnotationName();
		freeText.getAnnotationFlags();
		freeText.setCreationDate(Calendar.getInstance());
		freeText.setAnnotationName("AnnotationDetermina");
		freeText.setPrinted(true);

		String richContent = "<body xmlns=\"http://www.w3.org/1999/xhtml\">"
				+ "<p style=\"font-family:Helvetica;font-size:10pt;text-align:right;\">" + content
				+ "</p><br><p style=\"font-family:'Helvetica';font-size:8pt;color:#696969;text-align:right;\"></p></body>";
		freeText.setRichContents(richContent);
		freeText.setContents(richContent);

		// freeText.setContents(content);
		PDAppearanceDictionary appearance = new PDAppearanceDictionary();
		appearance.setNormalAppearance(createAppearanceStream(document, freeText, content));
		freeText.setAppearance(appearance);
		freeText.setReadOnly(true);
		page.getAnnotations().add(freeText);
		page.getAnnotations().get(0);
// FINE ANNOTATION		

		appearance.getCOSObject().setNeedToBeUpdated(true);
		freeText.getCOSObject().setNeedToBeUpdated(true);
		page.getResources().getCOSObject().setNeedToBeUpdated(true);
		page.getCOSObject().setNeedToBeUpdated(true);
		document.getDocumentCatalog().getPages().getCOSObject().setNeedToBeUpdated(true);
		document.getDocumentCatalog().getCOSObject().setNeedToBeUpdated(true);

		// OutputStream ostr = new FileOutputStream(new
		// File("C:/DeterminaFirmataValida(annotation)copy2.pdf"));
//		document.saveIncremental(ostr);
//		ostr.close();

		document.saveIncremental(new FileOutputStream("C:\\Users\\De_Medici\\Downloads\\Determina ann.pdf"));
		document.close();
		System.out.println("end");
	}

	private Document getFnDocument(ObjectStore os, String casePath) throws Exception {

		SearchScope scope = new SearchScope(os);
		String sqlString = "SELECT[Id], [Name], [DocumentTitle] FROM [ACI_DocumentoDetermina] WITH EXCLUDESUBCLASSES WHERE [ACI_DocumentoDetermina].this INSUBFOLDER '"
				+ casePath + "'";
		SearchSQL sql = new SearchSQL();
		sql.setQueryString(sqlString);
		IndependentObjectSet objSet = scope.fetchObjects(sql, null, null, false);
		Document doc = null;
		Iterator<IndependentObjectSet> iterator = objSet.iterator();
		if (iterator.hasNext()) {
			doc = (Document) iterator.next();

		}
		doc = Factory.Document.fetchInstance(os, doc.get_Id(), null);

		return doc;
	}

	private byte[] getBytesFromInputStream(InputStream is) throws Exception {
		ByteArrayOutputStream os = new ByteArrayOutputStream();
		byte[] buffer = new byte[0xFFFF];
		for (int len = is.read(buffer); len != -1; len = is.read(buffer)) {
			os.write(buffer, 0, len);
		}
		return os.toByteArray();
	}

//	public void createPdfImage(String osName, String casePath, String anno, int progressivo) throws Exception {
//		System.setProperty("sun.java2d.cmm", "sun.java2d.cmm.kcms.KcmsServiceProvider");
//		Domain domain = Utils.getDomain();
//		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, osName, null);
//		StringList config = getConfiguration(os);
//		String dpi =config.get(31).toString();
//		Document doc = getFnDocument(os, casePath);
//		ContentTransfer contentElement = (ContentTransfer) doc.get_ContentElements().get(0);
//		InputStream inStream = contentElement.accessContentStream();
//
//		byte[] pdf = getBytesFromInputStream(inStream);
//		PDDocument inputDocument = Loader.loadPDF(pdf);
//
//		PDDocument outputDocument = new PDDocument();
//
//		PDFRenderer renderer = new PDFRenderer(inputDocument);
//		BufferedImage image;
//		for (int i = 0; i < inputDocument.getNumberOfPages(); i++) {
//			image = renderer.renderImageWithDPI(i, Float.parseFloat(dpi),ImageType.RGB);
//
//			PDPage originalPage = inputDocument.getPage(i);
//			PDRectangle originalSize = originalPage.getMediaBox();
//
//			PDPage newPage = new PDPage(new PDRectangle(originalSize.getWidth(), originalSize.getHeight()));
//			outputDocument.addPage(newPage);
//
//			PDImageXObject pdImage = LosslessFactory.createFromImage(outputDocument, image);
//
//			PDPageContentStream contentStream = new PDPageContentStream(outputDocument, newPage);
//
//			contentStream.drawImage(pdImage, 0, 0, originalSize.getWidth(), originalSize.getHeight());
//
//			contentStream.close();
//
//			System.out.printf("Processata pagina %d di %d%n", i + 1, inputDocument.getNumberOfPages());
//		}
//
//		ByteArrayOutputStream out = new ByteArrayOutputStream();
//		outputDocument.save(out);
//		InputStream fileIS = new ByteArrayInputStream(out.toByteArray());
//		createFnDoc( os,  casePath,  anno,  progressivo,  fileIS);
//		inputDocument.close();
//		outputDocument.close();
//	}

//	private void createFnDoc(ObjectStore os, String casePath, String anno, int progressivo, InputStream fileIS) {
//		Domain domain = Utils.getDomain();
//		os = Factory.ObjectStore.fetchInstance(domain, os.get_Name(), null);
//		Document doc = Factory.Document.createInstance(os, "ACI_DeterminaPerPubblicazione");
//		Properties props = doc.getProperties();
//		String docTitle = "Determinazione " + progressivo + "-" + anno + " per pubblicazione.pdf";
//		props.putValue("DocumentTitle", docTitle);
//		props.putValue("ACI_StatoOCR", "Non Richiesto");
//		
//		ContentTransfer ctObject = Factory.ContentTransfer.createInstance();
//		ContentElementList contentList = Factory.ContentTransfer.createList();
//		ctObject.setCaptureSource(fileIS);
//		ctObject.set_RetrievalName(docTitle);
//		contentList.add(ctObject);
//
//		Folder caseFolder = Factory.Folder.fetchInstance(os, casePath, null);
//		doc.set_ContentElements(contentList);
//		doc.checkin(AutoClassify.DO_NOT_AUTO_CLASSIFY, CheckinType.MAJOR_VERSION);
//		doc.save(RefreshMode.REFRESH);
//		ReferentialContainmentRelationship rcr = caseFolder.file(doc, AutoUniqueName.AUTO_UNIQUE, docTitle,
//				DefineSecurityParentage.DEFINE_SECURITY_PARENTAGE);
//		rcr.save(RefreshMode.NO_REFRESH);
//
//	}

	private static void modifyAppearanceStream(PDAppearanceStream aps, PDAnnotation ann, String content) throws IOException {
		PDAppearanceContentStream apsContent = null;

		PDRectangle rect = ann.getRectangle();
		rect = new PDRectangle(0, 0, rect.getWidth(), rect.getHeight()); // need to be relative - this is mega important
																			// because otherwise it appears as if
																			// nothing is printed
		aps.setBBox(rect); // set bounding box to the dimensions of the annotation itself

		// embed our unicode font (NB: yes, this needs to be done otherwise
		// aps.getResources() == null which will cause NPE later during setFont)
		PDResources res = new PDResources();
//		     _fontName = res.add(_font).getName(); // okay I create _font elsewhere
		aps.setResources(res);

		// draw directly on the XObject's content stream
		apsContent = new PDAppearanceContentStream(aps);
		apsContent.beginText();
		PDFont font = new PDType1Font(FontName.HELVETICA_BOLD);
		apsContent.setFont(font,11);
		apsContent.setNonStrokingColor(Color.black);
		apsContent.setTextMatrix(Matrix.getTranslateInstance(0, 1));
//		 apsContent.showText(ann.getContents());
		apsContent.showText(content);
		apsContent.newLine();
		apsContent.endText();
		apsContent.close();

		aps.getResources().getCOSObject().setNeedToBeUpdated(true);
		aps.getCOSObject().setNeedToBeUpdated(true);
	}

	private static  PDAppearanceStream createAppearanceStream(final PDDocument document, PDAnnotation ann, String content)
			throws IOException {
		PDAppearanceStream aps = new PDAppearanceStream(document);
		modifyAppearanceStream(aps, ann, content);
		return aps;
	}
//	private StringList getConfiguration(ObjectStore os) throws Exception {
//		Document configDoc = Factory.Document.fetchInstance(os, "/Config/ACI Config", null);
//		StringList config = configDoc.getProperties().getStringListValue("ACI_Valore");
//		return config;
//	}
}