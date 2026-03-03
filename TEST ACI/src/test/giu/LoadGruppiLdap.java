package test.giu;

import java.io.File;
import java.util.Iterator;
import java.util.Scanner;

import javax.security.auth.Subject;

import com.filenet.api.collection.GroupSet;
import com.filenet.api.collection.StringList;
import com.filenet.api.collection.UserSet;
import com.filenet.api.constants.AutoUniqueName;
import com.filenet.api.constants.DefineSecurityParentage;
import com.filenet.api.constants.RefreshMode;
import com.filenet.api.core.Document;
import com.filenet.api.core.Domain;
import com.filenet.api.core.Factory;
import com.filenet.api.core.Folder;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.core.ReferentialContainmentRelationship;
import com.filenet.api.security.Group;
import com.filenet.api.security.User;
import com.filenet.api.util.Id;
import com.filenet.api.util.UserContext;
import com.filenet.apiimpl.core.UserImpl;

public class LoadGruppiLdap {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		load();
	}

	private static void load() throws Exception {
		Domain domain = doConnection();
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);

		Folder folder = Factory.Folder.fetchInstance(os, "/Config", null);

		String filePath = new File("/Users/De_Medici/Desktop/GruppiLdap.csv").getAbsolutePath();
		Scanner scanner = new Scanner(new File(filePath));
		int i = 1;
		Integer counter;
		StringList chiaviList = Factory.StringList.createList();
		StringList valoriList = Factory.StringList.createList();
		while (scanner.hasNextLine()) {
			String line = scanner.nextLine();
			String[] columns = line.split(";");
			String codice = columns[0];
			String nome = columns[1];
			chiaviList.add(codice);
			valoriList.add(nome);
			
			
//			Group gruppo = Factory.Group.fetchInstance(domain.getConnection(), nome, null);
//			UserSet us = gruppo.get_Users();
//			Iterator<User> gIt2 = us.iterator();
//			int ii = 0;
//			while (gIt2.hasNext()) {
//				ii = ii + 1;
//				User us1 = (UserImpl) gIt2.next();
//			}
//			System.out.println(ii + " - " + nome);
//
			i++;
		}
		createDocumentWithoutContent(os, folder, chiaviList, valoriList);
//		String direzione = "36536";
//		int counter = 5;
//		

	}

	public static Document createDocumentWithoutContent(ObjectStore os, Folder folder, StringList chiaviList,
			StringList valoriList) throws Exception {
		String nome = "Gruppi LDAP";
		Document doc = Factory.Document.createInstance(os, "ACI_Configurazione");
		
		doc.getProperties().putValue("DocumentTitle", nome);
		doc.getProperties().putValue("ACI_Chiave", chiaviList);
		doc.getProperties().putValue("ACI_Valore", valoriList);
		
		doc.getProperties().putValue("EntryTemplateId",new Id("{500C958F-0000-C711-8AF2-1D7384783E20}"));
		doc.getProperties().putValue("EntryTemplateObjectStoreName", os.get_Id().toString());
		
		doc.save(com.filenet.api.constants.RefreshMode.REFRESH);

		doc.checkin(null, null);
		doc.save(com.filenet.api.constants.RefreshMode.REFRESH);

		ReferentialContainmentRelationship rcr = folder.file(doc, AutoUniqueName.AUTO_UNIQUE, nome,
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
