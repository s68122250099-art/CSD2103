import java.util.Stack;
import java.util.EmptyStackException;

/*
 * กรณีศึกษาที่ 2: Stack
 * ระบบ Undo ในโปรแกรมจดบันทึก
 *
 * โจทย์: ผู้ใช้ทำคำสั่งตามลำดับ แล้วต้อง Undo คำสั่งล่าสุดก่อนเสมอ
 * ใช้ Stack<String> เพราะหลักการ Undo คือ "คำสั่งล่าสุดต้องถูกยกเลิกก่อน"
 * ซึ่งตรงกับหลักการทำงานของ Stack ที่เป็นแบบ LIFO (Last In, First Out)
 */

public class StackCaseStudy {

    public static void main(String[] args) {

        // ---------- 1. เพิ่มคำสั่งทั้งหมดลงใน Stack ----------
        Stack<String> commandStack = new Stack<>();
        commandStack.push("Type Data");
        commandStack.push("Type Structure");
        commandStack.push("Delete Structure");
        commandStack.push("Type Algorithm");
        commandStack.push("Type Java");

        System.out.println("===== ระบบ Undo ในโปรแกรมจดบันทึก =====");

        // ---------- 2. แสดงคำสั่งทั้งหมดใน Stack ----------
        // Stack เก็บจากล่างขึ้นบน แต่คำสั่งที่ push ล่าสุดจะอยู่บนสุด (ท้าย Stack)
        System.out.println("1. คำสั่งทั้งหมดใน Stack (จากบนสุด/ล่าสุด ไปหาล่างสุด/แรกสุด):");
        printStackTopFirst(commandStack);

        // ---------- 3. Undo คำสั่งล่าสุด 2 ครั้ง ----------
        System.out.println("\n2. ทำการ Undo 2 ครั้ง:");
        for (int i = 1; i <= 2; i++) {
            String undoneCommand = safePop(commandStack);
            if (undoneCommand != null) {
                // ---------- 4. แสดงคำสั่งที่ถูก Undo ----------
                System.out.println("   Undo ครั้งที่ " + i + " -> ยกเลิกคำสั่ง: \"" + undoneCommand + "\"");
            } else {
                System.out.println("   Undo ครั้งที่ " + i + " -> ไม่สามารถ Undo ได้ เพราะ Stack ว่าง");
            }
        }

        // ---------- 5. แสดงสถานะของ Stack หลังจาก Undo ----------
        System.out.println("\n3. สถานะของ Stack หลังจาก Undo:");
        printStackTopFirst(commandStack);

        // ---------- 7. อธิบายหลักการ LIFO ----------
        System.out.println("\n4. คำอธิบาย: Stack ใช้หลักการ LIFO (Last In, First Out)");
        System.out.println("   หมายความว่าคำสั่งที่ถูกเพิ่ม (push) เข้า Stack เป็นลำดับสุดท้าย");
        System.out.println("   จะเป็นคำสั่งแรกที่ถูกดึงออก (pop) เมื่อทำการ Undo");
        System.out.println("   จึงเหมาะกับระบบ Undo ที่ต้องย้อนกลับคำสั่งล่าสุดก่อนเสมอ");
    }

    // ---------- 6. ตรวจสอบก่อน pop() ว่า Stack ว่างหรือไม่ ----------
    // เมธอดนี้ตรวจสอบด้วย isEmpty() ก่อนเรียก pop() เพื่อป้องกัน EmptyStackException
    private static String safePop(Stack<String> stack) {
        if (stack.isEmpty()) {
            return null;
        }
        try {
            return stack.pop();
        } catch (EmptyStackException e) {
            // กรณีป้องกันซ้ำอีกชั้น (ในทางปฏิบัติจะไม่เกิดขึ้นเพราะเช็ค isEmpty() ไปแล้ว)
            return null;
        }
    }

    // เมธอดช่วยแสดงผล Stack จากบนสุด (คำสั่งล่าสุด) ไปหาล่างสุด (คำสั่งแรกสุด)
    private static void printStackTopFirst(Stack<String> stack) {
        if (stack.isEmpty()) {
            System.out.println("   (Stack ว่าง ไม่มีคำสั่งเหลืออยู่)");
            return;
        }
        for (int i = stack.size() - 1; i >= 0; i--) {
            System.out.println("   [" + (stack.size() - i) + "] " + stack.get(i));
        }
    }
}
