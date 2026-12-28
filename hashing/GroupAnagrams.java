import java.util.*;

public class GroupAnagrams {
    static List<List<String>> groupanagrams(String[] strs){
        if(strs==null||strs.length==0){
            return new ArrayList<>();
        }
        HashMap<String,List<String>>map=new HashMap<>();
        for(String s:strs){
            char[] ch=s.toCharArray();
            Arrays.sort(ch);
            String key=new String(ch);
            map.computeIfAbsent(key, k->new ArrayList<>());
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }
    public static void main(String[] args) {
        String[] s={"eat","tea","tan","ate","nat","bat"};
        List<List<String>> r=groupanagrams(s);
        System.out.println(r);
    }
}
