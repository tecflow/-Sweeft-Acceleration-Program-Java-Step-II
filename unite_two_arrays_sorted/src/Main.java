import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static List<Integer> merge(List<Integer> list1, List<Integer> list2) {
        List<Integer> result = new ArrayList<>();
        // ლისტების ტრექერები
        int i = 0;
        int j = 0;

        // ვადარებთ ადგილებით შესაბამის ელემენტებს ლისტებში და ვამატებთ იმის მიხედვით თუ რომელი უფრო ნაკლებია (ან თუ ტოლია ვამატებთ პირველი ლისტიდან)
        // i და j მაშინ იზრდება როდესაც, შესაბამისად list1-დან ან list2-დან რიცხვს დავამატებთ ახალ ლისტში, ამიტომ ასე არც ერთ რიცხვს არ ვტოვებთ
        while (i < list1.size() && j < list2.size()) {
            if (list1.get(i) <= list2.get(j)) {
                result.add(list1.get(i));
                i++;
            } else {
                result.add(list2.get(j));
                j++;
            }
        }

        // თუ ან i and j პირველი გახდა მაქსიმალური რიცხვი ანუ list.length() ეს გააჩერებს ლუპს
        // მაგრამ ან პირველ და ან მეორე ლესტში რიცხვები ისევ იქნება დარჩენილი და მათ ყველას უბრალოდ ბოლოში ვუმატებთ რადგან
        // როცხვები რომლებიც დარჩება იქნება მაქსიმალურები რადგან თავიდანვე დასორტილ ლისტებს ვემუშავებით
        while (i < list1.size()) {
            result.add(list1.get(i));
            i++;
        }

        while (j < list2.size()) {
            result.add(list2.get(j));
            j++;
        }

        return result;
    }

    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1, 2, 4);
        List<Integer> list2 = Arrays.asList(1, 3, 4);
        System.out.println(merge(list1, list2));
    }
}