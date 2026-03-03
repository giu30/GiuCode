package test.giu;
import com.filenet.api.collection.DocumentSet;
import com.filenet.api.core.Document;
import com.filenet.api.core.Factory;
import com.filenet.api.core.ObjectStore;
import com.filenet.api.query.SearchSQL;
import com.filenet.api.query.SearchScope;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
public class FileNetQueryService {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 getDocumentiPerMese(null, 2, 2028);

	}
	public static List<Document> getDocumentiPerMese(ObjectStore objectStore, int mese, int anno) {
        List<Document> documenti = new ArrayList<>();
        
        // Calcola le date di inizio e fine del mese
        Calendar calInizio = Calendar.getInstance();
        calInizio.set(anno, mese - 1, 1, 0, 0, 0);
        calInizio.set(Calendar.MILLISECOND, 0);
        Date dataInizio = calInizio.getTime();
        
        Calendar calFine = Calendar.getInstance();
        calFine.set(anno, mese - 1, 1);
        calFine.set(Calendar.DAY_OF_MONTH, calFine.getActualMaximum(Calendar.DAY_OF_MONTH));
        calFine.set(Calendar.HOUR_OF_DAY, 23);
        calFine.set(Calendar.MINUTE, 59);
        calFine.set(Calendar.SECOND, 59);
        calFine.set(Calendar.MILLISECOND, 999);
        Date dataFine = calFine.getTime();
        
        
        System.out.println("start: "+ formatDateForFileNet(dataInizio));
        System.out.println("end: "+ formatDateForFileNet(dataFine));
        // Costruisci la query SQL
//        String queryString = "SELECT TOP 1000 d.Id, d.DateCreated, d.DocumentTitle, d.Creator " +
//                           "FROM Document d " +
//                           "WHERE d.DateCreated >= " + formatDate(dataInizio) + 
//                           " AND d.DateCreated <= " + formatDate(dataFine) + 
//                           " ORDER BY d.DateCreated DESC";
//        
//        try {
//            SearchSQL searchSQL = new SearchSQL(queryString);
//            SearchScope searchScope = new SearchScope(objectStore);
//            
//            DocumentSet docSet = (DocumentSet) searchScope.fetchObjects(searchSQL, null, null, true);
//            Iterator<Document> iterator = docSet.iterator();
//            
//            while (iterator.hasNext()) {
//                Document doc = iterator.next();
//                documenti.add(doc);
//            }
//            
//        } catch (Exception e) {
//            System.err.println("Errore durante la query FileNet: " + e.getMessage());
//            e.printStackTrace();
//        }
        
        return documenti;
    }
    
    /**
     * Formatta una data per la query FileNet
     */
    private static String formatDate(Date data) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(data);
        return String.format("%04d%02d%02dT%02d%02d%02d.000Z",
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH) + 1,
                cal.get(Calendar.DAY_OF_MONTH),
                cal.get(Calendar.HOUR_OF_DAY),
                cal.get(Calendar.MINUTE),
                cal.get(Calendar.SECOND));
    }
    private static String formatDateForFileNet(Date data) {
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'");
        return sdf.format(data);
    }
}
