import java.io.File;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Set;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

public class MongoModule implements DataModule {
	Hashtable<String, List<List<String>>> db = new Hashtable<String, List<List<String>>>();

	MongoModule(Hashtable<String, List<List<String>>> data) {
		this.db = data;
	}

	static List<List<String>> readCsvFile(String fileName) throws Exception {
		System.out.print("Funcition for reading files!");
		return null;
	}

	static File[] getFileNames(String dirName) {
		System.out.print("Funcition for getting file names!");
		return null;
	}

	@Override
	public void getTableNames() {
		// TODO Auto-generated method stub

	}

	@Override
	public List<List<String>> getTableData(String tableName) {
		// TODO Auto-generated method stub
		return null;
	}

	static MongoModule init() {
		Hashtable<String, List<List<String>>> temp = new Hashtable<String, List<List<String>>>();
		MongoModule ob = new MongoModule(temp);
		return ob;
	}

	public static void main(String[] args) throws Exception {
		Hashtable<String, List<List<String>>> temp = new Hashtable<String, List<List<String>>>();

		String uri = "mongodb+srv://admin:admin@pd-cluster0.z4c1g.mongodb.net/myFirstDatabase?retryWrites=true&w=majority";
		try (MongoClient mongoClient = MongoClients.create(uri)) {
			MongoDatabase database = mongoClient.getDatabase("PDTestdb");
			MongoCollection<Document> collection = database.getCollection("EmissionFactors");
			List<Document> db = collection.find().first().getList("MobileCombustion", Document.class);
			Set<String> attributeNames = db.get(0).keySet();
			System.out.print(db);
			List<List<Object>> result = new ArrayList<>();
			for (Document each : db) {
				List<Object> t = new ArrayList<>();
				for (String attributeName : attributeNames) {

					try {
						Object attributeValue = each.get(attributeName).toString();
						t.add(attributeValue);
					} catch (Exception e) {
						System.out.println(each.get(attributeName) + " " + attributeName + "  " + result.size());
						t.add("0");
					}
				}
				result.add(t);
			}
			System.out.println(result);

		}
//		MongoModule ob = new MongoModule(temp);

//		ob.readCsvFile(" ");
	}

}
