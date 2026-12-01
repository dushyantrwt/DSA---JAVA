import java.util.ArrayList;
import java.util.Collections;

public class Practicequestions {

    public static boolean question1(ArrayList<Integer> list) {
        boolean inc = true;
        boolean dec = true;

        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) < list.get(i + 1)) {
                dec = false;
            }
            if (list.get(i) > list.get(i + 1)) {
                inc = false;
            }
        }
        return inc || dec;
    }

    public static ArrayList<Integer> findLonely(ArrayList<Integer> list) {
        ArrayList<Integer> lonelylist = new ArrayList<>();
        Collections.sort(list);
        ;
        for (int i = 1; i < list.size() - 1; i++) {
            if (list.get(i - 1) + 1 < list.get(i) && list.get(i) + 1 < list.get(i + 1)) {
                lonelylist.add(list.get(i));
            }
        }

        if (list.size() == 1) {
            lonelylist.add(list.get(0));
        }
        if (list.size() > 1) {
            if (list.get(0) + 1 < list.get(1)) {
                lonelylist.add(list.get(0));
            }
            if (list.get(list.size() - 2) + 1 < list.get(list.size() - 1)) {
                lonelylist.add(list.get(list.size() - 1));
            }
        }

        return lonelylist;
    }

    public static int question3(ArrayList<Integer> list, int key) {
        int result[] = new int[1000];
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) == key) {
                result[list.get(i + 1) - 1]++;
            }
        }
        int max = Integer.MIN_VALUE;
        int ans = 0;
        for (int i = 0; i < result.length; i++) {
            if (result[i] > max) {
                max = result[i];
                ans = i + 1;
            }
        }
        return ans;
    }

    public static ArrayList<Integer> question4(int n){
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=1;i<=n;i++){
            list.add(i);
        }              
        return list;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(1);
        list.add(5);
        list.add(1);
        list.add(5);
        list.add(1);
        list.add(5);
        list.add(8);
        list.add(5);
        list.add(8);

        // System.out.println(question1(list));
        // System.out.println(findLonely(list));
        // System.out.println(question3(list, 5));
        System.out.println(question4(4));

    }
}
