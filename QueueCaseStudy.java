import java.util.LinkedList;
import java.util.Queue;

/*
 * กรณีศึกษาที่ 3: Queue
 * ระบบคิวผู้ป่วยในคลินิกสุขภาพ
 *
 * โจทย์: ผู้ป่วยลงทะเบียนตามลำดับ ต้องได้รับบริการตามลำดับก่อนหลัง (First Come, First Served)
 * ใช้ Queue<String> เพราะหลักการคิวผู้ป่วยตรงกับหลักการ FIFO (First In, First Out)
 * ของ Queue พอดี คือใครมาก่อนต้องได้รับบริการก่อน
 */

public class QueueCaseStudy {

    public static void main(String[] args) {

        System.out.println("===== ระบบคิวผู้ป่วยในคลินิกสุขภาพ =====");

        // ---------- 1. เพิ่มผู้ป่วย P001 ถึง P005 ลงใน Queue ----------
        Queue<String> patientQueue = new LinkedList<>();
        patientQueue.offer("P001");
        patientQueue.offer("P002");
        patientQueue.offer("P003");
        patientQueue.offer("P004");
        patientQueue.offer("P005");

        System.out.println("1. สถานะคิวเริ่มต้น: " + patientQueue);

        // ---------- 2. เรียกผู้ป่วยออกจากคิว 2 คน ----------
        System.out.println("\n2. เรียกผู้ป่วยเข้ารับบริการ (นำออกจากคิว 2 คน):");
        for (int i = 1; i <= 2; i++) {
            String servedPatient = safeRemove(patientQueue);
            if (servedPatient != null) {
                System.out.println("   ให้บริการผู้ป่วย: " + servedPatient);
            } else {
                System.out.println("   ไม่สามารถเรียกผู้ป่วยได้ เพราะคิวว่าง");
            }
        }

        // ---------- 3. เพิ่มผู้ป่วยใหม่ P006 และ P007 เข้า Queue ----------
        patientQueue.offer("P006");
        patientQueue.offer("P007");
        System.out.println("\n3. มีผู้ป่วยใหม่ลงทะเบียนเพิ่ม: P006, P007");

        // ---------- 4. แสดงผู้ป่วยคนถัดไปด้วย peek() ----------
        System.out.println("\n4. ผู้ป่วยคนถัดไปที่จะได้รับบริการ (peek()): " + patientQueue.peek());

        // ---------- 5. แสดงจำนวนผู้ป่วยที่ยังรออยู่ด้วย size() ----------
        System.out.println("\n5. จำนวนผู้ป่วยที่ยังรออยู่ (size()): " + patientQueue.size() + " คน");

        // ---------- 6. แสดงสถานะของ Queue หลังจากดำเนินการทั้งหมด ----------
        System.out.println("\n6. สถานะของ Queue หลังจากดำเนินการทั้งหมด: " + patientQueue);

        // ---------- 8. อธิบายหลักการ FIFO ----------
        System.out.println("\n7. คำอธิบาย: Queue ใช้หลักการ FIFO (First In, First Out)");
        System.out.println("   หมายความว่าผู้ป่วยที่ลงทะเบียน (enqueue) เข้าคิวก่อน");
        System.out.println("   จะเป็นคนที่ได้รับการเรียกออกจากคิว (dequeue) เพื่อรับบริการก่อน");
        System.out.println("   จึงเหมาะกับระบบคิวผู้ป่วยที่ต้องการความเป็นธรรมตามลำดับการมาถึง");
    }

    // ---------- 7. ตรวจสอบก่อน remove() ว่า Queue ว่างหรือไม่ ----------
    // ใช้ isEmpty() ตรวจสอบก่อนเรียก remove() เพื่อป้องกัน
    // java.util.NoSuchElementException ที่จะเกิดขึ้นถ้าเรียก remove() ตอนคิวว่าง
    private static String safeRemove(Queue<String> queue) {
        if (queue.isEmpty()) {
            return null;
        }
        return queue.remove();
    }
}
