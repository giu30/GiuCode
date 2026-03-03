package test.giu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

import javax.security.auth.Subject;

import com.filenet.api.collection.DocumentSet;
import com.filenet.api.collection.IndependentObjectSet;
import com.filenet.api.collection.StringList;
import com.filenet.api.constants.AutoUniqueName;
import com.filenet.api.constants.DefineSecurityParentage;
import com.filenet.api.constants.RefreshMode;
import com.filenet.api.core.Document;
import com.filenet.api.core.Domain;
import com.filenet.api.core.Factory;
import com.filenet.api.core.Folder;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.core.ReferentialContainmentRelationship;
import com.filenet.api.property.Properties;
import com.filenet.api.property.Property;
import com.filenet.api.util.Id;
import com.filenet.api.util.UserContext;

public class CopySearchConfigPDF {
	public static void main(String[] args) throws Exception {
		Domain domain = doConnection();
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
		copyCaseProperties( os, "{C0CEBC9A-0000-C21E-A865-55213DDF7CE0}");
	}

	public static void copyCaseProperties(ObjectStore os, String originId) throws Exception {
		String methodName = "copyCaseProperties";
		try {

			Document docOrigin = Factory.Document.fetchInstance(os, new Id(originId), null);
			Properties originProps = docOrigin.getProperties();
			Property property = null;
			String entryTemplateId = "";

			Document newDoc = Factory.Document.createInstance(os, "ACI_ExportSearchPDFConfiguration");
			Properties docProps = newDoc.getProperties();
			Iterator propsIterator = originProps.iterator();

			while (propsIterator.hasNext()) {
				property = (Property) propsIterator.next();

				if (property.getPropertyName().startsWith("ACI_")) {

					docProps.putObjectValue(property.getPropertyName(), property.getObjectValue());

				}

			}
			docProps.putValue("DocumentTitle","Search Config - Determine e Allegati");
			docProps.putObjectValue("EntryTemplateId",originProps.getIdValue("EntryTemplateId"));
			docProps.putObjectValue("EntryTemplateObjectStoreName", "DMS");
			newDoc.save(RefreshMode.REFRESH);
			newDoc.checkin(null, null);
			newDoc.save(com.filenet.api.constants.RefreshMode.REFRESH);
			Folder folder =Factory.Folder.fetchInstance(os, "/Config/Config Export Search PDF", null);
			ReferentialContainmentRelationship rcr = folder.file(newDoc, AutoUniqueName.AUTO_UNIQUE, "Search Config - Determine e Allegati",
					DefineSecurityParentage.DO_NOT_DEFINE_SECURITY_PARENTAGE);
			rcr.save(RefreshMode.NO_REFRESH);
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception(e);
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
