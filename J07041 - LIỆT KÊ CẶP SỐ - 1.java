import java.io.*;
import java.util.*;

public class J07041 {
    public static void main(String[] args) throws Exception {
        StringBuilder out = new StringBuilder();
        try (ObjectInputStream in = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream("DATA.in"), 1 << 16)) {
            protected ObjectStreamClass readClassDescriptor()
                    throws IOException, ClassNotFoundException {
                ObjectStreamClass moTa = super.readClassDescriptor();
                String ten = moTa.getName();
                if (ten.equals("Pair") || ten.endsWith(".Pair")) {
                    ObjectStreamField[] truong = moTa.getFields();
                    if (truong.length == 2
                            && truong[0].getName().equals("first")
                            && truong[0].getTypeCode() == 'I'
                            && truong[1].getName().equals("second")
                            && truong[1].getTypeCode() == 'I') {
                        return ObjectStreamClass.lookup(Pair.class);
                    }
                }
                return moTa;
            }
        }) {
            ArrayList<?> danhSach = (ArrayList<?>) in.readObject();
            danhSach.sort((a, b) -> Integer.compare(((Pair) a).first, ((Pair) b).first));
            HashSet<Long> daGap = new HashSet<>();
            for (Object phanTu : danhSach) {
                Pair cap = (Pair) phanTu;
                long khoa = ((long) cap.first << 32) | (cap.second & 0xffffffffL);
                if (cap.first < cap.second && daGap.add(khoa)) {
                    out.append('(').append(cap.first).append(", ")
                            .append(cap.second).append(")\n");
                }
            }
        }
        System.out.print(out);
    }
}

class Pair implements Serializable {
    int first, second;
}
