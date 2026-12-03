import java.util.Scanner;

void main() {
    Scanner keyboard = new Scanner(System.in);
    int[][] base = new int[2][2];
    int[][] result = new int[4][4];

    System.out.println("2x2 행렬의 원소 4개를 입력하세요 : ");
    for (int row = 0; row < base.length; row++) {
        for (int col = 0; col < base[row].length; col++) {
            base[row][col] = keyboard.nextInt();
        }
    }

    // 4x4 행렬의 4개 사분면에 1배, 2배, 3배, 4배 배치
    for (int row = 0; row < base.lengtimport java.util.Scanner;

    void main() {
        Scanner keyboard = new Scanner(System.in);
        int[][] base = new int[2][2];
        int[][] result = new int[4][4];

        System.out.println("2x2 행렬의 원소 4개를 입력하세요 : ");
        for (int row = 0; row < base.length; row++) {
            for (int col = 0; col < base[row].length; col++) {
                base[row][col] = keyboard.nextInt();
            }
        }

        // 4x4 행렬의 4개 사분면에 1배, 2배, 3배, 4배 배치
        for (int row = 0; row < base.length; row++) {
            for (int col = 0; col < base[row].length; col++) {
                result[row][col] = base[row][col];             // 좌측 상단 (1배)
                result[row][col + 2] = base[row][col] * 2;     // 우측 상단 (2배)
                result[row + 2][col] = base[row][col] * 3;     // 좌측 하단 (3배)
                result[row + 2][col + 2] = base[row][col] * 4; // 우측 하단 (4배)
            }
        }

        System.out.println("\n==== 완성된 4x4 행렬 ====");
        for (int row = 0; row < result.length; row++) {
            for (int col = 0; col < result[row].length; col++) {
                System.out.printf("%4d", result[row][col]);
            }
            System.out.println();
        }
    }h; row++) {
        for (int col = 0; col < base[row].length; col++) {
            result[row][col] = base[row][col];             // 좌측 상단 (1배)
            result[row][col + 2] = base[row][col] * 2;     // 우측 상단 (2배)
            result[row + 2][col] = base[row][col] * 3;     // 좌측 하단 (3배)
            result[row + 2][col + 2] = base[row][col] * 4; // 우측 하단 (4배)
        }
    }

    System.out.println("\n==== 완성된 4x4 행렬 ====");
    for (int row = 0; row < result.length; row++) {
        for (int col = 0; col < result[row].length; col++) {
            System.out.printf("%4d", result[row][col]);
        }
        System.out.println();
    }
}