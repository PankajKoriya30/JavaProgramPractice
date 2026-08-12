public class ReverseStringWithoutFunction {

    public static void main(String args[]){

        ReverseStringWithoutFunction reverse = new ReverseStringWithoutFunction();
        System.out.println(reverse.reverseUsingTocharArray("Vamika koriya"));
        System.out.println(reverse.reverseUsingcharAt("Vamika koriya"));
        System.out.println(reverse.reverseUsingStringBuilder("Vamika koriya"));

    }

    public String reverseUsingTocharArray(String str){
        String reverse = "";
        char[] chars = str.toCharArray();
        for (int i=chars.length-1; i>=0; i--){

            reverse = reverse + chars[i];
        }
        return reverse;
    }

    public String reverseUsingcharAt(String str){
        String reverse = "";
        for (int i=str.length()-1; i>=0; i--){
            reverse = reverse + str.charAt(i);
        }
        return reverse;
    }

    public String reverseUsingStringBuilder(String str){
        StringBuilder sb = new StringBuilder(str);
        return sb.reverse().toString();
    }
}
