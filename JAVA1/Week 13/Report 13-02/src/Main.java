import java.util.Scanner;

void main() {
    Scanner keyboard = new Scanner(System.in);
    String[] morse = {
            ".-",   "-...", "-.-.", "-..",  ".",    "..-.", "--.",  "....", "..",   ".---", // A ~ J
            "-.-",  ".-..", "--",   "-.",   "---",  ".--.", "--.-", ".-.",  "...",  "-",    // K ~ T
            "..-",  "...-", ".--",  "-..-", "-.--", "--.."                                  // U ~ Z
    };

    System.out.print("영어 문장을 입력하세요 : ");
    String input = keyboard.nextLine().toUpperCase();

    System.out.print("모스 부호 변환 결과 : ");
    for (int i = 0; i < input.length(); i++) {
        char ch = input.charAt(i);
        if (ch >= 'A' && ch <= 'Z') {
            System.out.print(morse[ch - 'A'] + " ");
        } else if (ch == ' ') {
            System.out.print("  ");
        }
    }
    System.out.println();
}