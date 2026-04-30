package D_DependencyInversion;

public class UserService {
    Database db;
    UserService(Database db){
        this.db=db;
    }
    void saveUser(String name){
        db.save(name);
    }
}
