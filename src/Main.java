import java.util.HashMap;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        String arr[] = new String[5];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.next();
        }
       // key - value pair - id-name pair;
        HashMap<Integer,String> mp = new HashMap<>();
        Operations obj = new Operations();
        // create operation
        for (int i = 0; i < arr.length; i++) {
             obj.createName(mp,i+1,arr[i]);
        }
        for(int key:mp.keySet()){
            if(mp.get(key)!=null) {
                System.out.println(key + ":" + mp.get(key));
            }
        }
        // read operation
        int read = sc.nextInt();
        String s = obj.getName(mp,read);
        System.out.println(s);
        // update operation
        int update = sc.nextInt();
        String add = sc.next();
        obj.addName(mp,update,add);
        // delete operation
        int del =  sc.nextInt();
        obj.deleteName(mp,del);


        for(int key:mp.keySet()){
            if(mp.get(key)!=null) {
                System.out.println(key + ":" + mp.get(key));
            }
        }
    }

}
class Operations{
 // CREATE operation
    public void createName(HashMap<Integer, String> mp, int idx, String name) {
        if (!mp.containsKey(idx)) {
            mp.put(idx, name);
        }
    }

    // READ operation
    public String getName(HashMap<Integer,String> mp , int idx){
        return mp.get(idx);
    }
    // UPDATE operation
    public void addName(HashMap<Integer,String> mp , int idx , String name){
        mp.put(idx,name);
    }
     // DELETE Operation
    public void deleteName(HashMap<Integer,String> mp , int idx){
        mp.remove(idx);

    }

}