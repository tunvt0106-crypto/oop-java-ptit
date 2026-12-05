import java.io.*;
import java.util.*;

public class J07023 {
    static int[] dem(String tenFile) throws Exception {
        int[] tanSuat = new int[10000];
        try (ObjectInputStream in = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(tenFile), 1 << 16))) {
            ArrayList<?> danhSach = (ArrayList<?>) in.readObject();
            for (Object giaTri : danhSach) {
                tanSuat[(Integer) giaTri]++;
            }
        }
        return tanSuat;
    }

    static boolean thuanNghich(int n) {
        int banDau = n, dao = 0;
        while (n > 0) {
            dao = dao * 10 + n % 10;
            n /= 10;
        }
        return dao == banDau;
    }

    public static void main(String[] args) throws Exception {
        boolean[] nguyenTo = new boolean[10000];
        Arrays.fill(nguyenTo, true);
        nguyenTo[0] = nguyenTo[1] = false;
        for (int i = 2; i * i < 10000; i++) {
            if (nguyenTo[i]) {
                for (int j = i * i; j < 10000; j += i) {
                    nguyenTo[j] = false;
                }
            }
        }

        int[] dem1 = dem("DATA1.in");
        int[] dem2 = dem("DATA2.in");
        StringBuilder ketQua = new StringBuilder();
        for (int i = 2; i < 10000; i++) {
            if (dem1[i] > 0 && dem2[i] > 0 && nguyenTo[i] && thuanNghich(i)) {
                ketQua.append(i).append(' ').append(dem1[i]).append(' ')
                        .append(dem2[i]).append('\n');
            }
        }
        System.out.print(ketQua);
    }
}
