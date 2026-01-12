public class RecursiveCountHi {

    public static int countHi(String text){ // ChatGPT Helped :D
        if (text.length() < 2) {
            return 0; // Base case
        }

        if (text.charAt(0) == 'h' && text.charAt(1) == 'i'){
            return 1 + countHi(text.substring(1));
        } else {
            return countHi(text.substring(1));
        }
    }

    public static void main(String[] args) {
        System.out.println(countHi("xxhix"));
        System.out.println(countHi("ajsdkjashhiajksd"));
    }
}
