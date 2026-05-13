package org.example.JavaPrograms;

public class LeftRightUpperCase {

    private static boolean test(String s1) {
        int leftCount = 0;
        int rightCount = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (!Character.isUpperCase(s1.charAt(i)))
            {
                leftCount = i;
                break;
            }
        }

        for(int i = s1.length()-1; i>-1; i--){
            if (!Character.isUpperCase(s1.charAt(i)))
            {
                rightCount = s1.length() - i - 1;
                break;
            }
        }

        boolean flag;

        if(Math.abs(rightCount-leftCount)<=1)
            flag = true;
        else flag = false;

        return flag;
    }

    public static void main(String[] args) {

        System.out.println(test("AAxyzBB"));
        System.out.println(test("AAAxyzB"));
    }
}
