package D_DependencyInversion;

public class MongoDatabase implements Database{
    @Override
    public void save(String data) {
        System.out.println("mongoDB "+data);
    }
}
