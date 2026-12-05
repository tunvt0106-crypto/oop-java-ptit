package danhsachsinhvien1;

import java.io.*;
import java.text.*;
import java.util.*;

public class J07013 {
    public static void main(String[] args) throws Exception {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("SV.in")) {
            protected ObjectStreamClass readClassDescriptor() throws IOException, ClassNotFoundException {
                ObjectStreamClass descriptor = super.readClassDescriptor();
                if (descriptor.getName().equals("danhsachsinhvien1.SinhVien")) {
                    return ObjectStreamClass.lookup(SinhVien.class);
                }
                return descriptor;
            }
        }) {
            ArrayList<?> danhSach = (ArrayList<?>) in.readObject();
            for (Object sinhVien : danhSach) {
                System.out.println(sinhVien);
            }
        }
    }
}


class SinhVien implements Serializable {
    private String ma, ten, lop;
    private Date ngaysinh;
    private float gpa;

    public SinhVien(int id, String ten, String lop, String ngaysinh, float gpa) throws ParseException {
        this.ma = String.format("B20DCCN%03d", id);
        this.ten = ten;
        this.lop = lop;
        SimpleDateFormat dinhDang = new SimpleDateFormat("dd/MM/yyyy");
        dinhDang.setTimeZone(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
        this.ngaysinh = dinhDang.parse(ngaysinh);
        this.gpa = gpa;
    }

    public String toString() {
        SimpleDateFormat dinhDang = new SimpleDateFormat("dd/MM/yyyy");
        dinhDang.setTimeZone(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
        return String.format(Locale.US, "%s %s %s %s %.2f", ma, ten, lop,
                dinhDang.format(ngaysinh), gpa);
    }
}

