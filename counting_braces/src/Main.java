public class Main {

    public static void generate(int n) {
        backtrack("", 0, 0, n);
    }

    // current - სტრინგი რომელსაც ვბილდავთ,
    // open = გამოყენებული "{"-ის რაოდენობა
    // close = გამოყენებული "}"-ის რაოდენობა
    // n = მაქსიმალური წყვილების რაოდენობა

    private static void backtrack(String current, int open, int close, int n) {
        // ყველა ვალიდური სტრინგი უნდა იყოს 2*n სიგრძის და მათ მხოლოდ მაშინ დავბეჭდავთ
        // ეს გვჭირდება რადგან სტრინგები ნაბიჯ-ნაბიჯ ავაწყოთ
        if (current.length() == 2 * n) {
            System.out.println(current);
            return;
        }

        // ვიყენებთ რეკურსიას (მეთოდში თავისი თავის გამოძახებას)
        // არსებულ სტრინგს ვამატებთ "{"-ს თუ მათი რაოდენობა ნაკლებია n-ზე
        if (open < n) {
            backtrack(current + "{", open + 1, close, n);
        }

        // აქაც ვიყენებთ რეკურსიას
        // ჩვენ შეგვიძლია დავამატოთ } თუ close < open (ანუ იმაზე მეტი ფრჩხილის დახურვა არ შეგვიძლია ვიდრე გახსნილი გვაქვს).
        if (close < open) {
            backtrack(current + "}", open, close + 1, n);
        }


        // ყოველ ნაბიჯზე შესაძლებელია ორი სვლა, დაემატოს ან "{" ან "}", რეკურსია ამთავრებს ჯერ ერთს და შემდეგ მეორეს
        // საბოლოო ჯამში ვიკვლევთ decision tree-ის depth-first search(DFS)-ით და ვბილდავთ სტრინგებს ცალცალკე

    }

    public static void main(String[] args) {
        int n = 3;
        generate(n);
    }
}