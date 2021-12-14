import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;
import java.util.Set;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Projections;

public class MongoModule implements DataModule {
	Hashtable<String, List<List<String>>> db = new Hashtable<String, List<List<String>>>();

	MongoModule(Hashtable<String, List<List<String>>> data) {
		this.db = data;
	}

	static List<List<String>> readData(List<Document> db) {

		Set<String> attributeNames = db.get(0).keySet();
//		System.out.print(db);
		List<List<String>> result = new ArrayList<>();
		for (Document each : db) {
			List<String> t = new ArrayList<>();
			for (String attributeName : attributeNames) {

				try {
					String attributeValue = each.get(attributeName).toString();
					t.add(attributeValue);
				} catch (Exception e) {
//					System.out.println(each.get(attributeName) + " " + attributeName + "  " + result.size());
					t.add("0");
				}
			}
			result.add(t);
		}
		return result;
	}

	@Override
	public void getTableNames() {
		Enumeration tableNames = db.keys();
		System.out.println("Table Names are:");
		while (tableNames.hasMoreElements()) {
			System.out.println(tableNames.nextElement());
		}

	}

	@Override
	public List<List<String>> getTableData(String tableName) {
		return db.get(tableName);
	}

	public static Document getColFirst(String dbName, String ColName) {
		String uri = "mongodb+srv://admin:admin@pd-cluster0.z4c1g.mongodb.net/myFirstDatabase?retryWrites=true&w=majority";
		try (MongoClient mongoClient = MongoClients.create(uri)) {
			MongoDatabase database = mongoClient.getDatabase(dbName);
			MongoCollection<Document> collection = database.getCollection(ColName);
			Document dbCol = collection.find().first();
			return dbCol;
		} catch (Exception e) {
			System.out.println("Database connection failed\n" + e);
			return null;
		}

	}

	public static List<Document> getColAll(String dbName, String ColName) {
		String uri = "mongodb+srv://admin:admin@pd-cluster0.z4c1g.mongodb.net/myFirstDatabase?retryWrites=true&w=majority";
		try (MongoClient mongoClient = MongoClients.create(uri)) {
			MongoDatabase database = mongoClient.getDatabase(dbName);
			MongoCollection<Document> collection = database.getCollection(ColName);
			List<Document> dbCol = collection.find().projection(Projections.excludeId()).into(new ArrayList<>());
			return dbCol;
		} catch (Exception e) {
			System.out.println("Database connection failed\n" + e);
			return null;
		}

	}

	public static MongoModule init() {
		Hashtable<String, List<List<String>>> temp = new Hashtable<String, List<List<String>>>();

		Document dbCol = getColFirst("PDTestdb", "EmissionFactors");

		if (dbCol != null) {
//			System.out.print(dbCol.keySet());
			for (String tableName : dbCol.keySet()) {
				if (tableName.equals("Name") || tableName.equals("Version") || tableName.equals("_id")) {
//						System.out.println(tableName + " : " + dbCol.get(tableName));
					continue;
				} else {
					List<Document> docSub = dbCol.getList(tableName, Document.class);
					List<List<String>> tempSub = readData(docSub);
					temp.put(tableName, tempSub);
				}
			}
		} else {
			System.out.println("Database connection failed\n");
		}

		List<Document> dbCol1 = getColAll("PDTestdb", "Conversions");
		List<List<String>> dbCol1Data = readData(dbCol1);
		temp.put("Conversions", dbCol1Data);
		MongoModule ob = new MongoModule(temp);
		return ob;
	}

	public static void main(String[] args) throws Exception {
		Hashtable<String, List<List<String>>> temp = new Hashtable<String, List<List<String>>>();

//		MongoModule ob = new MongoModule(temp);
		MongoModule ob = init();
		System.out.println(ob.getTableData("Mobile Combustion"));
	}

}
