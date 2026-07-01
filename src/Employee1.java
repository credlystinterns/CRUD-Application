public class Employee1 implements Comparable<Employee1>{
    private int id;
    private String name;
    public Employee1(Integer id , String name ) {
        this.id = id ;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int compareTo(Employee1 o) {
//        return this.id - o.id ;
//        return this.name.compareTo(o.name);
        int comp = this.name.compareTo(o.name);
        if(comp!=0){
            return comp;
        }
        return this.id - o.id ;
    }

}
