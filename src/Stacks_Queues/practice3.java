package Stacks_Queues;

public class practice3 {
    public static void main(String[] args) {
        StackQueue queue = new StackQueue(100);

        // 1) 'a' ~ 'e' enqueue
        for (char c = 'a'; c <= 'e'; c++) {
            queue.enqueue(c);
        }
        // 2) 3개 dequeue
        for (int i = 0; i < 3; i++){
            queue.dequeue();
        }
        // 3) 'f' ~ 'j' enqueue
        for (char c = 'f'; c <= 'j'; c++){
            queue.enqueue(c);
        }
        // 4) 3개 dequeue
        for (int i = 0; i < 3; i++){
            queue.dequeue();
        }
        // 5) 'k' ~ 'o' enqueue
        for (char c = 'k'; c <= 'o'; c++){
            queue.enqueue(c);
        }
        // 6) 6개 dequeue
        for (int i = 0; i < 6; i++){
            queue.dequeue();
        }
        // 7) queue 남은 문자 모두 dequeue하면서 순서대로 출력
        while (!queue.isEmpty()){
            System.out.print(queue.dequeue() + " ");
        }
        System.out.println();
    }
}
