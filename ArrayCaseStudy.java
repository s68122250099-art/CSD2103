/*
 * กรณีศึกษาที่ 1: Array
 * ระบบวิเคราะห์คะแนนสอบก่อนเรียนของนักศึกษา
 *
 * โจทย์: มีนักศึกษา 10 คน เก็บคะแนนไว้ใน Array
 * ต้องหา ผลรวม, ค่าเฉลี่ย, คะแนนสูงสุด, คะแนนต่ำสุด,
 * จำนวนคนที่ได้ >= 7 คะแนน และรายชื่อ (ลำดับ) คนที่ได้ < 5 คะแนน
 */

public class ArrayCaseStudy {

    public static void main(String[] args) {

        // เก็บคะแนนสอบก่อนเรียนของนักศึกษา 10 คน (index 0-9 คือคนที่ 1-10)
        int[] scores = {6, 8, 4, 9, 7, 5, 10, 3, 8, 2};

        // ---------- 1. คะแนนรวม ----------
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }

        // ---------- 2. คะแนนเฉลี่ย ----------
        // ใช้ (double) เพื่อให้ได้ผลลัพธ์เป็นทศนิยม ไม่ใช่การหารจำนวนเต็ม
        double average = (double) sum / scores.length;

        // ---------- 3. คะแนนสูงสุด และ 4. คะแนนต่ำสุด ----------
        int max = scores[0];
        int min = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > max) {
                max = scores[i];
            }
            if (scores[i] < min) {
                min = scores[i];
            }
        }

        // ---------- 5. จำนวนนักศึกษาที่ได้คะแนนตั้งแต่ 7 ขึ้นไป ----------
        int countPass = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 7) {
                countPass++;
            }
        }

        // ---------- 6. รายชื่อ (ลำดับที่) นักศึกษาที่ควรทบทวนเพิ่มเติม (คะแนน < 5) ----------
        System.out.println("===== ระบบวิเคราะห์คะแนนสอบก่อนเรียน =====");
        System.out.print("คะแนนของนักศึกษาทั้ง 10 คน: ");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i] + " ");
        }
        System.out.println();

        System.out.println("1. คะแนนรวมทั้งหมด        = " + sum);
        System.out.printf ("2. คะแนนเฉลี่ย            = %.2f%n", average);
        System.out.println("3. คะแนนสูงสุด             = " + max);
        System.out.println("4. คะแนนต่ำสุด             = " + min);
        System.out.println("5. จำนวนนักศึกษาที่ได้ >= 7 คะแนน = " + countPass + " คน");

        System.out.println("6. นักศึกษาที่ควรได้รับการทบทวนเพิ่มเติม (คะแนน < 5):");
        boolean hasLowScore = false;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] < 5) {
                System.out.println("   - นักศึกษาคนที่ " + (i + 1) + " ได้คะแนน " + scores[i]);
                hasLowScore = true;
            }
        }
        if (!hasLowScore) {
            System.out.println("   - ไม่มีนักศึกษาที่ต้องทบทวนเพิ่มเติม");
        }

        /*
         * การวิเคราะห์ Time Complexity เบื้องต้น
         * โปรแกรมนี้ใช้ลูป for วนอ่านค่าใน Array ทั้งหมด 4 รอบ (แยกทำงานคนละหน้าที่)
         * แต่ละรอบวิ่งผ่านข้อมูลทั้งหมด n ตัว จึงมี Time Complexity รวมเท่ากับ O(n)
         * (การรวมหลายลูปที่วิ่ง n ครั้งต่อกัน ยังถือเป็น O(n) เพราะ n เป็นตัวแปรเดียวที่กำหนดขนาดข้อมูล)
         */
    }
}
