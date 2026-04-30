package S_SingleResponsibility;

import java.security.spec.RSAOtherPrimeInfo;

public class StudentRepository {
    void saveToDatabase(Student s){
        System.out.println("Saving " + s.name + "to DB");
    }
}
