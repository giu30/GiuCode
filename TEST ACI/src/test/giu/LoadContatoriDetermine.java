package test.giu;

import java.io.File;
import java.util.Scanner;

import javax.security.auth.Subject;

import com.filenet.api.constants.AutoUniqueName;
import com.filenet.api.constants.DefineSecurityParentage;
import com.filenet.api.constants.RefreshMode;
import com.filenet.api.core.Document;
import com.filenet.api.core.Domain;
import com.filenet.api.core.Factory;
import com.filenet.api.core.Folder;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.core.ReferentialContainmentRelationship;
import com.filenet.api.util.UserContext;

public class LoadContatoriDetermine {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		load();
	}

	private static void load() throws Exception {
		Domain domain = doConnection();
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);

		Folder folder = Factory.Folder.fetchInstance(os, "/Config/Sequence/Determine", null);

		String filePath = new File("/Users/De_Medici/Desktop/ContatoriDetermine_0411.csv").getAbsolutePath();
		boolean isFirstLine = true;
		String anno = "2025";
		Scanner scanner = new Scanner(new File(filePath));
		int i = 1;
		Integer counter;
		while (scanner.hasNextLine()) {
			String line = scanner.nextLine();

//			if (isFirstLine) {
//				isFirstLine = false;
//				continue;
//			}

			String[] columns = line.split(";");
			String direzione = columns[0];
			String contatore = columns[1];


			//System.out.println(i + " - direzione: " + direzione + ", contatore: " + contatore );
			
			counter= Integer.valueOf(contatore);
			createDocumentWithoutContent(os, folder, direzione, counter, anno);
			
			System.out.println(i + "  - direzione: " + direzione + ", contatore: " + contatore );
			i++;
		}
		
		
		
//		String direzione = "36536";
//		int counter = 5;
//		
//		createDocumentWithoutContent(os, folder, direzione, counter, anno);

	}

	public static Document createDocumentWithoutContent(ObjectStore os, Folder folder, String direzione, int counter, String anno)
			throws Exception {

		Document doc = Factory.Document.createInstance(os, "ACI_SequenceDetermine");

		doc.getProperties().putValue("DocumentTitle", "SEQ - " + direzione);
		doc.getProperties().putValue("ACI_OrganoEmittente", direzione);
		doc.getProperties().putValue("ACI_Anno", anno);
		doc.getProperties().putValue("ACI_Sequence", counter);
		doc.save(com.filenet.api.constants.RefreshMode.REFRESH);

		doc.checkin(null, null);
		doc.save(com.filenet.api.constants.RefreshMode.REFRESH);

		ReferentialContainmentRelationship rcr = folder.file(doc, AutoUniqueName.AUTO_UNIQUE, "SEQ - " + direzione,
				DefineSecurityParentage.DO_NOT_DEFINE_SECURITY_PARENTAGE);
		rcr.save(RefreshMode.NO_REFRESH);
		
		return doc;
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
