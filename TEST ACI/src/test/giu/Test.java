package test.giu;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Properties;

import javax.security.auth.Subject;

import com.filenet.api.admin.ClassDefinition;
import com.filenet.api.admin.PropertyDefinition;
import com.filenet.api.collection.ContentElementList;
import com.filenet.api.collection.GroupSet;
import com.filenet.api.collection.PropertyDefinitionList;
import com.filenet.api.collection.RepositoryRowSet;
import com.filenet.api.collection.StringList;
import com.filenet.api.collection.UserSet;
import com.filenet.api.constants.RefreshMode;
import com.filenet.api.core.Annotation;
import com.filenet.api.core.ContentTransfer;
import com.filenet.api.core.Document;
import com.filenet.api.core.Domain;
import com.filenet.api.core.Factory;
import com.filenet.api.core.Folder;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.exception.EngineRuntimeException;
import com.filenet.api.query.RepositoryRow;
import com.filenet.api.query.SearchSQL;
import com.filenet.api.query.SearchScope;
import com.filenet.api.security.Group;
import com.filenet.api.security.User;
import com.filenet.api.util.Id;
import com.filenet.api.util.UserContext;
import com.filenet.apiimpl.core.GroupImpl;
import com.filenet.apiimpl.core.UserImpl;

public class Test {

	public static void main(String[] args) throws Exception {

		
//		Properties props = new Properties();
//		   String propertiesString = "codice:999999;descrizione:Uff Provv Disc;nominativo:Firmatario Speciale;matricola:XXXXXX;codiceFiscale:XXX777XXX777XXX777";
//		   String formatted = propertiesString.replace(";", "\n");
//		props.load((new StringReader(formatted)));
//		 props.getProperty("matricola");
		// getMetadatiDetermina();
		Domain domain = doConnection();

		
		
		User userTo = Factory.User.fetchInstance(domain.getConnection(), "685322", null);
		System.out.println("#email: " + userTo.get_Email());
		GroupSet gs = userTo.get_MemberOfGroups();
		Iterator<Group> gIt = gs.iterator();
		while (gIt.hasNext()) {
			System.out.println("- " + ((Group) gIt.next()).get_DisplayName());
		}
		
		Group gruppo = Factory.Group.fetchInstance(domain.getConnection(), "Utenti Pra Forli'", null);
//		Group gruppo = Factory.Group.fetchInstance(domain.getConnection(), "ACI_GestImmob_Redattore", null);
		GroupSet gs1 =gruppo.get_Groups();
		Iterator<Group> gIt1 = gs1.iterator();
		System.out.println("########### Groups: >"); 
		while (gIt1.hasNext()) {
			System.out.println("- " + ((Group) gIt1.next()).get_DisplayName());
		}
		
		GroupSet gs2 =gruppo.get_MemberOfGroups();
		Iterator<Group> gIt2 = gs2.iterator();
		System.out.println("########### MemberOfGroups: >");
		while (gIt2.hasNext()) {
			System.out.println("- " + ((Group) gIt2.next()).get_DisplayName());
		}
		
		UserSet us = gruppo.get_Users();
		if (us != null) {
			java.util.Iterator<UserImpl> iter = us.iterator();
			System.out.println("########### users: >");
			while (iter.hasNext()) {
					User us1 = (UserImpl) iter.next();
					System.out.println(us1.get_ShortName() + " >>> "+ us1.get_DisplayName() );
//					System.out.println("- " + us1.get_DisplayName() + "-" + us1.get_Name() );
			}
		}
//		System.out.println(userTo.get_DistinguishedName());
		// TODO Auto-generated method stub
//		 checkUser();
//		 checkDoc();
//			Domain domain = doConnection();
//			ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
//			Folder folder = Factory.Folder.fetchInstance(os, new Id("{B0945B95-0000-C714-ADB8-37692714D5BC}"), null);
//			manageAnnotation(os, folder);
		System.out.println("end");
	}
	private static void getMetadatiDetermina() {
		Domain domain = doConnection();
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
		ClassDefinition determinaClass = Factory.ClassDefinition.fetchInstance(os, "ACI_DocumentoDetermina", null);
		PropertyDefinitionList propList = determinaClass.get_PropertyDefinitions() ;
		
		java.util.Iterator<PropertyDefinition> iter = propList.iterator();
		
		
		PropertyDefinition prop = null;
		while (iter.hasNext()) {
			prop = (PropertyDefinition) iter.next();
			System.out.println(prop.get_DisplayName() + ";" + prop.get_SymbolicName() + ";" + prop.get_DataType() + ";" + prop.get_Cardinality() +  ";" + prop.get_IsSystemOwned());
		}
		
		System.out.println("end");
	}
	private static void manageAnnotation(ObjectStore os , Folder folder) throws EngineRuntimeException{
		String content = "";
		try {
			// Create File object with annotation content.
			content = "[{\"currentFolderAsParent\":true,\"fileTypes\":[\"PDF\"],\"type\":\"document\",\"entryTemplateVsId\":\"{B091F792-0000-C21B-9196-6512ABB60EDF}\"}]";

			// Create Annotation object and set Folder as the annotated object.
			Annotation annObject = Factory.Annotation.createInstance(os, "CmXTFolderPreferences");
			annObject.set_AnnotatedObject(folder);
			java.io.InputStream is = new java.io.ByteArrayInputStream(content.getBytes("UTF-8"));
			ContentTransfer ctObject = Factory.ContentTransfer.createInstance();
			ContentElementList contentList = (ContentElementList) Factory.ContentTransfer.createList();
			ctObject.setCaptureSource(is);
			// ctObject.set_RetrievalName("file");
			ctObject.set_ContentType("text/json");

			// Add ContentTransfer object to list.
			contentList.add(ctObject);
			annObject.set_ContentElements(contentList);
			annObject.set_MimeType("application/x-icn-folderprefs-templates");
			annObject.save(RefreshMode.REFRESH);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}

	}
	private static void getDoc() throws Exception{
		Domain domain = doConnection();
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
		Document doc = Factory.Document.fetchInstance(os,new Id("{40B9FA94-0000-C21B-A118-82354BB67876}"), null);
		ContentTransfer ele = (ContentTransfer)doc.get_ContentElements().get(0);
		InputStream inStream = ele.accessContentStream();
		File attach = File.createTempFile("pippo", ".pdf");
//		byte[] pdf = getBytesFromInputStream(inStream);
		
	}
	
	
	private static byte[] getBytesFromInputStream(InputStream is) throws Exception {
		ByteArrayOutputStream os = new ByteArrayOutputStream();
		byte[] buffer = new byte[0xFFFF];
		for (int len = is.read(buffer); len != -1; len = is.read(buffer)) {
			os.write(buffer, 0, len);
		}
		return os.toByteArray();
	}
	private static void checkDoc() {
		Domain domain = doConnection();
			ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
		
			Document doc = null;

			SearchScope search = new SearchScope(os);
			SearchSQL sqlObject = new SearchSQL();
			String pathName = "/IBM Case Manager/Solution Deployments/Gestione Determine/Case Types/ACI_Determina/Cases/2025/02/06/0204/000000150003";
			String queryCases = "Select ID, AGID_FirmatoDigitalmente  From ACI_DocumentoDetermina d  WITH EXCLUDESUBCLASSES WHERE d.This INFOLDER '"+pathName+"' AND IsCurrentVersion= TRUE";
			sqlObject.setQueryString(queryCases);
			RepositoryRowSet myRows = search.fetchRows(sqlObject, null, null, null);
			boolean determinaPresente = false;
			boolean determinaFirmata = false;
			for (Iterator iterator = myRows.iterator(); iterator.hasNext();) {
				 determinaPresente = true;
				RepositoryRow fnrow = (RepositoryRow) iterator.next();
				boolean firmato= fnrow.getProperties().getBooleanValue("AGID_FirmatoDigitalmente");
				if (firmato) {
					determinaFirmata = true;
					break;
				}
				Id id = fnrow.getProperties().getIdValue("ID");
				System.out.println(id);
			}
			
			
			
		
	}
	private static void checkUser() {
		Domain domain = doConnection();
//	
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
//00_Tutte le utenze ACI
		User user = Factory.User.fetchInstance(domain.getConnection(), "672087", null);
		GroupSet gs = user.get_MemberOfGroups();
		System.out.println("email: " + user.get_Email());
		System.out.println("display: " + user.get_DisplayName());
		System.out.println("name: " + user.get_Name());
		System.out.println("short: " + user.get_ShortName());
		System.out.println("dist: " + user.get_DistinguishedName());
		gs = user.get_MemberOfGroups();
		if (gs != null) {
			java.util.Iterator<GroupImpl> iter = gs.iterator();
			while (iter.hasNext()) {
				System.out.println("- " + ((GroupImpl) iter.next()).get_DisplayName());
			}
		}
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

		com.filenet.api.core.Connection connTarget = Factory.Connection
				.getConnection("https://c-bpm.serviziaci.it/wsi/FNCEWS40MTOM");
//		com.filenet.api.core.Connection connTarget = Factory.Connection
//				.getConnection("http://sviaps026std.aciinfo.local/wsi/FNCEWS40MTOM");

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
