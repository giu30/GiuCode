package test.giu;

import java.security.AccessController;
import java.util.Date;

import javax.security.auth.Subject;

import com.filenet.api.core.Connection;
import com.filenet.api.core.Domain;
import com.filenet.api.core.EntireNetwork;
import com.filenet.api.core.Factory;
import com.filenet.api.core.Folder;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.util.Id;
import com.filenet.api.util.UserContext;

import filenet.jpe.general.VWTrace;
import filenet.vw.integrator.CMUserContext;
import filenet.vw.server.Configuration;

public class Utils {

	private static boolean serverLog = true;

	public static void main(String[] args) throws Exception {
		PdfOperations pdfOp = new PdfOperations();
		Domain domain = Utils.getDomain();
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
		Folder caseF = Factory.Folder.fetchInstance(os, new Id("{3086AD95-0000-C313-8FBC-F4EB8D85E021}"), null);
		caseF.get_PathName();
		System.out.println("path:" + caseF.get_PathName());

		//pdfOp.createPdfImage("DMS", caseF.get_PathName(), "2025", 20);

	pdfOp.setAnnotation("DMS", caseF.get_PathName(), "Direzione sistemi informativi ed innovazione", new Date(),
			39);
	}

	public static void printLog(String text, Object[] args) {
		if (serverLog) {
			VWTrace.trace(text, args);
		} else {
			System.out.printf(text, args);
			System.out.println();
		}
	}

	public static boolean isIdValid(String id) {
		return id != null && !id.isEmpty();
	}

	public static Domain getDomain() {
		Domain localDomain = null;
		try {
			if (serverLog) {
				Subject sub = Subject.getSubject(AccessController.getContext());
				if (sub == null) {
					sub = UserContext.getAmbientSubject();
				}
				if (sub == null) {
					sub = CMUserContext.getSubject();
				}
				String ceURI = Configuration.GetCEURI(null, null);
				Connection conn = Factory.Connection.getConnection(ceURI);
				UserContext uc = new UserContext();
				uc.pushSubject(sub);
				UserContext.set(uc);
				EntireNetwork entireNetwork = Factory.EntireNetwork.fetchInstance(conn, null);
				localDomain = entireNetwork.get_LocalDomain();
			} else {
				localDomain = localConnection();
			}
		} catch (Exception e) {

			throw e;
		}
		return localDomain;
	}

	private static Domain localConnection() {
//		com.filenet.api.core.Connection connTarget = Factory.Connection
//				.getConnection("http://win-1gpq0nalnpb:9080/wsi/FNCEWS40MTOM");
//		Subject subject = UserContext.createSubject(connTarget, "dadmin", "dadmin", "FileNetP8WSI");
//		
//		com.filenet.api.core.Connection connTarget = Factory.Connection
//				.getConnection("http://corsofdm-ibmicp4a.apps.colocp4.aciinfo.local/wsi/FNCEWS40MTOM");
//		Subject subject = UserContext.createSubject(connTarget, "DMSAdmin", "U29mVv@8", "FileNetP8WSI");

		com.filenet.api.core.Connection connTarget = Factory.Connection
				.getConnection("http://sviaps026std.aciinfo.local//wsi/FNCEWS40MTOM");

//		com.filenet.api.core.Connection connTarget = Factory.Connection
//				.getConnection("https://cpe-ibm-cp4ba.apps.sviocp4.aciinfo.local/wsi/FNCEWS40MTOM");
		Subject subject = UserContext.createSubject(connTarget, "DMSAdmin", "U29mVv@8", "FileNetP8WSI");

		UserContext.get().pushSubject(subject);
		Domain domain = Factory.Domain.fetchInstance(connTarget, null, null);
		return domain;
	}

}
