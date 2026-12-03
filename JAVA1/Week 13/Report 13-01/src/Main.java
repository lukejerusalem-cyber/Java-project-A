import java.util.Scanner;

void main() {
    Scanner keyboard = new Scanner(System.in);
    String[][] timetable = new String[6][5]; // [1~6교시][월~금]
    String[] days = {"월", "화", "수", "목", "금"};

    while (true) {
        System.out.print("수업 요일 입력 (월, 화, 수, 목, 금 / 종료: 끝) : ");
        String dayInput = keyboard.next();
        if (dayInput.equals("끝")) {
            break;
        }

        int col = -1;
        for (int i = 0; i < days.length; i++) {
            if (days[i].equals(dayInput)) {
                col = i;
                break;
            }
        }
        if (col == -1) {
            System.out.println("ERROR : 요일을 정확히 입력하세요.\n");
            continue;
        }

        System.out.print("교시 입력 (1 ~ 6) : ");
        int period = keyboard.nextInt();
        if (period < 1 || period > 6) {
            System.out.println("ERROR : 교시는 1~6 사이로 입력하세요.\n");
            continue;
        }
        int row = period - 1;

        // 중복 입력 체크
        if (timetable[row][col] != null) {
            System.out.printf("ERROR : %s요일 %d교시에는 이미 [%s] 수업이 있습니다!\n\n",
                    days[col], period, timetable[row][col]);
            continue;
        }

        System.out.print("수업명 입력 : ");
        timetable[row][col] = keyboard.next();
        System.out.println("-> 시간표에 등록되었습니다.\n");
    }

    // 전체 시간표 출력
    System.out.println("\n==================== 이번 학기 시간표 ====================");
    System.out.println("교시\t\t월\t\t화\t\t수\t\t목\t\t금");
    System.out.println("----------------------------------------------------------");
    for (int row = 0; row < timetable.length; row++) {
        System.out.printf("%d교시\t", row + 1);
        for (int col = 0; col < timetable[row].length; col++) {
            String subject = (timetable[row][col] == null) ? "-" : timetable[row][col];
            System.out.printf("%-8s", subject);
        }
        System.out.println();
    }
    System.out.println("==========================================================");
}