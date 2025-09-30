import java.util.Arrays;

public class Main {

    public static int[] plusOne(int[] digits) {
        int n = digits.length;

        for (int i = n - 1; i >= 0; i--) {
            // თუ ციფრი 9-ზე ნაკლებია მაშინ მას უკრალოდ დავუმატერთ 1-ს
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            // თუ რიცხვი არის 9 მაშინ ან რიცხვზე 1-ის დამატება სწორ რიცხვს არ მოგვცემს, ამიტომ ამ რიცხვს ვანულებთ და თავიდან ვიწყებთ ლუპს რომ გავზარდოთ შემდეგი როცხვი
            digits[i] = 0;
        }

        // თუ აქამდე მოვედით ეს იმას ნიშნავს რომ საწყისი ყველა ციფრი იყო 9-იანი და ახლა ყველა განულებულია,
        // ახლა უბრალოდ ვქმნით ახალ მასივს რომლის მე-0-ე წევრი არის 1 და დანარჩენი 0-იანები
        int[] result = new int[n + 1];
        result[0] = 1;
        return result;
    }


    public static void main(String[] args) {
        System.out.println(Arrays.toString(plusOne(new int[]{9,8,9})));
        System.out.println(Arrays.toString(plusOne(new int[]{9,9,9})));
        System.out.println(Arrays.toString(plusOne(new int[]{2,9,9})));
    }
}