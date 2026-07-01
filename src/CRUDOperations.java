import java.util.HashMap;

public class CRUDOperations {
    public static void main(String[] args) {
        Employee obj1 = new Employee("Akash", 1);
        Employee obj2 = new Employee("Akash", 1);

        // Putting the employees into the map
        obj1.putEmp();
        obj2.putEmp();
        Employee.printAll();
        // Getting the employee name
        String name = obj1.getEmp();
        System.out.println(name);
        // Updating the employee details
         obj1.updateEmp("Akash",5);
        Employee.printAll();
        // Deleting the Employee details
        obj1.deleteEmp();
        Employee.printAll();
    }
}

class Employee {
    public String name;
    public int id;


    static HashMap<Integer, String> mp = new HashMap<>();

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }
  // create operation
    public void putEmp() {
        mp.put(id, name);
    }
// read operation
    public String getEmp() {
        return mp.get(id);
    }
    // update operation
    public void updateEmp(String name, int id) {
        mp.remove(this.id); //removing the previous id
        this.name = name;
        this.id = id;
        mp.put(id, name);
    }

    // delete operation
    public void deleteEmp() {
        mp.remove(id);
    }
    public static void printAll() {
        System.out.println(mp.size());
    }
}
