public class Main {

    // ვამოწმწბთ გადმოწოდებული სიტყვა პალინდრომია თუ არა, პალინდრომის წესია: ეს არის სიტყვა რომელიც წინიდანაც და უკნიდანაც ერთნაირად უნდა იკითხებოდეს
    private static boolean isPalindrome(String s, int left, int right){
        // იქამდე სანამ მარცხენა მხრის მთვლელი ინტეჯერი ნაკლებია მარჯვენაზე, ანუ შუა ასო ბგერის ჩათვლით
        // თუ char-ები ერთმანეთის ტოლია მარცხნიდანაც და მარჯვნიდანაც
        while (left < right) {
            // თუ char-ები ერთმანეთის ტოლი არაა მარცხნიდანაც და მარჯვნიდანაც მაშინ ეს პალინდრომი არაა, ვაბრუნებთ false-ს
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        // სხვა შემთხვევაში, ანუ თუ თოლია ეს სიტყვა პალინდრომია
        return true;
    }

    //გვაქვს დამხმარე ლოგიკა ახლა კი უნდა გავარკვიოთ 1 დამატებითი char-ის მოშორებით ის თუ მაინცაა პალინდრომი
    private static String validatePalindrome(String s){
        // საწყისი წერტილი მარცხნიდან
        int left = 0;
        //საწყისი წერტილი მარჯვნიდან, ვაკლებთ 1-ს რადგან .length() მეთოდი გვაძლევს ზომას ჩვენ კი კვჭირდება მანიპულაცია ინდეექსებზე
        int right = s.length() - 1;


        while (left < right) {
            // თუ მარცხნიდან და მარჯვნიდან შესაბამისი char-ები არ ემთხვევა, ეს იმას ნიშნავს რომ ეს სიტყვა უნდა შევამოწმოთ ზემოთ დაწერილი მეთოდით:
            if (s.charAt(left) != s.charAt(right)) {
                // ამისთვის ვუშვებთ ორ შემთხვევას თუ ზედმეტი ასო მარცხნივ გვაქვს ან მარჯვნივ გვაქვს
                // ამ შემთხვევებს კი უბრალოთ იმით ვამოწმებთ რომ ან მარცხნიდან ვტოვებთ ამ char-ს ან მარჯვნიდან
                if (isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1)) {
                    // თუ დანარჩენი ასოები წარმატებით შემოწმდა ვაბრუნებთ "YES"-ს ანუ მხოლოდ ერთი ზედმეტი ასოა
                    return "YES";
                } else {
                    // თუ არა ესეიგი ან მეტი ზედმეტი ასო გვაქვს ან ეს სიტყვა პალინდრომი არც ყოფილა
                    return "NO";
                }
            }
            left++;
            right--;
        }

        return "YES";
    }

    public static void main(String[] args) {
        System.out.println(validatePalindrome("abca"));
        System.out.println(validatePalindrome("racecar"));
        System.out.println(validatePalindrome("abcdef"));
    }
}