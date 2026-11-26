import java.util.Scanner;

void main() {
    Scanner keyboard = new Scanner(System.in);

    // 1. 자료 구조 초기화 (PDF 자료 구조도 반영)
    String[][] class1 = {
            {"0501003", "홍길동"},
            {"0501007", "최순실"},
            {"0501013", "박주영"},
            {"0501024", "박찬호"},
            {"0501026", "이순신"}
    };
    String[][] class2 = {
            {"0502003", "김철수"},
            {"0502007", "이영희"},
            {"0502013", "강감찬"},
            {"0502024", "유관순"},
            {"0502026", "안중근"}
    };

    String[][][] grade = {class1, class2};
    String[] subject = {"국어", "영어", "수학"};

    // 반별 인원이 달라도 ArrayIndexOutOfBoundsException이 나지 않도록 최대 인원으로 크기 지정
    int maxStudents = Math.max(class1.length, class2.length);
    int[][][] score = new int[grade.length][maxStudents][3];   // [반][학생][국어, 영어, 수학]
    int[][][] result = new int[grade.length][maxStudents][3];  // [반][학생][총점, 반석차, 학년석차]
    float[][] avg = new float[grade.length][maxStudents];      // [반][학생] 평균

    // 2. 성적 입력 및 총점/평균 계산
    for (int i = 0; i < grade.length; i++) {
        for (int j = 0; j < grade[i].length; j++) {
            int k = 0;
            while (k < subject.length) {
                System.out.printf("[%d반] %s 학생의 %s 성적 : ", i + 1, grade[i][j][1], subject[k]);
                int input = keyboard.nextInt();
                if (input >= 0 && input <= 100) {
                    score[i][j][k] = input;
                    k++;
                } else {
                    System.out.println("ERROR : 성적은 0점에서 100점 사이의 값이어야 합니다.");
                }
            }
            result[i][j][0] = score[i][j][0] + score[i][j][1] + score[i][j][2];
            avg[i][j] = result[i][j][0] / 3.0f;
            System.out.println();
        }
    }

    // 3. 각 반별로 총점 기준 내림차순 정렬 (출력 시 학급 등수로 정렬)
    for (int c = 0; c < grade.length; c++) {
        for (int i = 0; i < grade[c].length - 1; i++) {
            for (int j = i + 1; j < grade[c].length; j++) {
                if (result[c][i][0] < result[c][j][0]) {
                    String[] tempInfo = grade[c][i];
                    grade[c][i] = grade[c][j];
                    grade[c][j] = tempInfo;

                    int[] tempScore = score[c][i];
                    score[c][i] = score[c][j];
                    score[c][j] = tempScore;

                    int[] tempResult = result[c][i];
                    result[c][i] = result[c][j];
                    result[c][j] = tempResult;

                    float tempAvg = avg[c][i];
                    avg[c][i] = avg[c][j];
                    avg[c][j] = tempAvg;
                }
            }
        }

        // 반 석차 부여 및 동점자 처리
        for (int i = 0; i < grade[c].length; i++) {
            result[c][i][1] = i + 1;
        }
        for (int i = 0; i < grade[c].length - 1; i++) {
            if (result[c][i][0] == result[c][i + 1][0]) {
                result[c][i + 1][1] = result[c][i][1];
            }
        }
    }

    // 4. 학년 석차 계산 (전체 반 학생 총점 비교)
    for (int c1 = 0; c1 < grade.length; c1++) {
        for (int s1 = 0; s1 < grade[c1].length; s1++) {
            int gRank = 1;
            for (int c2 = 0; c2 < grade.length; c2++) {
                for (int s2 = 0; s2 < grade[c2].length; s2++) {
                    if (result[c2][s2][0] > result[c1][s1][0]) {
                        gRank++;
                    }
                }
            }
            result[c1][s1][2] = gRank;
        }
    }

    // 5. 최종 출력 (반별 학급 등수순 정렬 및 학급 평균 출력)
    for (int c = 0; c < grade.length; c++) {
        float classAvgSum = 0.0f;
        System.out.printf("%d반\n", c + 1);
        System.out.println("******************************************************************");
        System.out.println("   학번     이름    국어   영어   수학   총점    평균   반석차  학년석차");
        System.out.println("******************************************************************");

        for (int s = 0; s < grade[c].length; s++) {
            System.out.printf("%8s %6s %5d %6d %6d %6d %8.2f %5d %7d\n",
                    grade[c][s][0], grade[c][s][1],
                    score[c][s][0], score[c][s][1], score[c][s][2],
                    result[c][s][0], avg[c][s], result[c][s][1], result[c][s][2]);
            classAvgSum += avg[c][s];
        }
        System.out.println("******************************************************************");
        System.out.printf("학급 평균 : %f\n\n", classAvgSum / grade[c].length);
    }
}