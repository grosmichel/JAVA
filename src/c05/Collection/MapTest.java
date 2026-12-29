package c05.Collection;
import java.util.HashMap;
import java.util.Map;

public class MapTest {
    static void main(String[] args) {
        Map<String,Integer> profile = new HashMap<>();
        profile.put("나이",29);
        profile.put("키",179);
        profile.put("떡국",29);
        System.out.println(profile);
        System.out.println(profile.get("나이"));
        System.out.println(profile.keySet());
        System.out.println(profile.entrySet());
        System.out.println(profile.values());
    }
}
