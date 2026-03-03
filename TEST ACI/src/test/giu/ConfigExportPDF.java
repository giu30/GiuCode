package test.giu;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;

import javax.security.auth.Subject;

import com.filenet.api.collection.IndependentObjectSet;
import com.filenet.api.collection.RepositoryRowSet;
import com.filenet.api.constants.DatabaseType;
import com.filenet.api.constants.TypeID;
import com.filenet.api.core.ContentTransfer;
import com.filenet.api.core.Document;
import com.filenet.api.core.Domain;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.property.Property;
import com.filenet.api.query.RepositoryRow;
import com.filenet.api.query.SearchSQL;
import com.filenet.api.query.SearchScope;
import com.filenet.api.util.Id;
import com.filenet.api.util.UserContext;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.Strictness;
import com.google.gson.stream.JsonReader;

public class ConfigExportPDF {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Domain domain = doConnection();
		ObjectStore os = Factory.ObjectStore.fetchInstance(domain, "DMS", null);
		Document template = Factory.Document.fetchInstance(os, new Id("{403ADF9A-0000-CE19-A443-6468764822E7}"), null);
		ContentTransfer contentElement = (ContentTransfer) template.get_ContentElements().get(1);
		InputStream is = contentElement.accessContentStream();

		JsonReader reader = new JsonReader(new InputStreamReader(is, StandardCharsets.UTF_8));

		// ⚠️ Permette JSON non perfettamente valido
		// reader.setStrictness(Strictness.LENIENT);

		Gson gson = new Gson();
		// JsonElement json = gson.fromJson(reader, JsonElement.class);

		JsonObject root = gson.fromJson(reader, JsonObject.class);

		JsonObject resultsDisplay = root.getAsJsonObject("resultsDisplay");

		boolean sortAsc = resultsDisplay.get("sortAsc").getAsBoolean();
		String sortBy = resultsDisplay.get("sortBy").getAsString();
		int maxResults = resultsDisplay.get("maxResults").getAsInt();
		boolean showContentSummary = resultsDisplay.get("showContentSummary").getAsBoolean();

		JsonArray columnsArray = resultsDisplay.getAsJsonArray("columns");

		System.out.println("sortAsc = " + sortAsc);
		System.out.println("sortBy = " + sortBy);
		System.out.println("maxResults = " + maxResults);
		System.out.println("showContentSummary = " + showContentSummary);

		System.out.println("\nCOLUMNS:");
		SearchScope search = new SearchScope(os);
		SearchSQL sqlObject = new SearchSQL();

		for (JsonElement col : columnsArray) {
			System.out.println(" - " + col.getAsString());
			String queryPT = "SELECT [Cardinality], [ClassDescription], [Creator], [DataType], [DateCreated], [DateLastModified], [DescriptiveText], [DisplayName], [Id], [IsHidden], [IsNameProperty], [IsValueRequired], [LastModifier], [ModificationAccessRequired], [Name], [Owner], [PersistenceType], [PropertyDisplayCategory], [RequiresUniqueElements], [Settability], [SymbolicName] FROM [PropertyTemplate] "
					+ "WHERE [SymbolicName] = '" + col.getAsString() + "'";

			sqlObject.setQueryString(queryPT);
			RepositoryRowSet myRows = search.fetchRows(sqlObject, null, null, null);
			Iterator<RepositoryRowSet> iterator = myRows.iterator();
			if (iterator.hasNext()) {
				RepositoryRow fnrow = (RepositoryRow) iterator.next();
				Integer dataType = fnrow.getProperties().getInteger32Value("DataType");
				String dataTypeStr = getDataType(dataType);
				String display = fnrow.getProperties().getStringValue("DisplayName");
				System.out.println(display);
			}

		}

//		byte[] file = getBytesFromInputStream(inStream);
//		String jsonString = new String(file, StandardCharsets.UTF_8);
//		Gson gson = new Gson();
//		JsonElement json = gson.fromJson(jsonString, JsonElement.class);
//		// Converte il Java Bean in JSON
//		//String jsonString = gson.toJson(hrProfile);
		System.out.println("end");
	}

	private static String getDataType(Integer type) {
		String typeStr = "";
		switch (type) {
		case TypeID.STRING_AS_INT:
			typeStr = "String";
			break;
		case TypeID.DATE_AS_INT:
			typeStr = "Date";
			break;
		case TypeID.LONG_AS_INT:
			typeStr = "Integer";
			break;
		case TypeID.DOUBLE_AS_INT:
			typeStr = "Float";
			break;
		case TypeID.BOOLEAN_AS_INT:
			typeStr = "Boolean";
			break;
		}
		System.out.println(typeStr);
		return typeStr;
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
