import java.util.Scanner;

public class adivinho {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()) {
            boolean isStack = true;
            boolean isQueue = true;
            boolean isPriorityQueue = true;

            int loop = sc.nextInt();

            int[] stack = new int[loop];
            int stackSize = 0;

            int[] queue = new int[loop];
            int queueFront = 0;
            int queueBack = 0;

            int[] priorityQueue = new int[loop];
            int priorityQueueSize = 0;

            for (int i = 0; i < loop; i++) {
                int instrucao = sc.nextInt();
                int valor = sc.nextInt();

                // insercao
                if (instrucao == 1) {
                    if (isStack) {
                        stack[stackSize] = valor;
                        stackSize++;
                    }

                    if (isQueue) {
                        queue[queueBack] = valor;
                        queueBack++;
                    }

                    if (isPriorityQueue) {
                        int pos = priorityQueueSize;
                        while (pos > 0 && priorityQueue[pos - 1] > valor) {
                            priorityQueue[pos] = priorityQueue[pos - 1];
                            pos--;
                        }
                        priorityQueue[pos] = valor;
                        priorityQueueSize++;
                    }
                
                //remocao
                } else if (instrucao == 2) {
                    if (stackSize == 0 || stack[stackSize - 1] != valor) {
                        isStack = false;
                    } else {
                        stackSize--;
                    }

                    if (queueFront == queueBack || queue[queueFront] != valor) {
                        isQueue = false;
                    } else {
                        queueFront++;
                    }

                    if (priorityQueueSize == 0 || priorityQueue[priorityQueueSize - 1] != valor) {
                        isPriorityQueue = false;
                    } else {
                        priorityQueueSize--;
                    }
                }

                // se ja identificou que nao e nunhuma estrutura conhecida, pare.
                if (!isStack && !isQueue && !isPriorityQueue) {
                    for (int j = i + 1; j < loop; j++) {
                        sc.nextInt();
                        sc.nextInt();
                    }
                    break;
                }
            }

            // resposta
            int possibilidades = 0;
            if (isStack) {
                possibilidades++;
            }
            if (isQueue) {
                possibilidades++;
            }
            if (isPriorityQueue) {
                possibilidades++;
            }

            if (possibilidades == 0) {
                System.out.println("impossible");
            } else if (possibilidades > 1) {
                System.out.println("not sure");
            } else if (isStack) {
                System.out.println("stack");
            } else if (isQueue) {
                System.out.println("queue");
            } else {
                System.out.println("priority queue");
            }
        }

        sc.close();
    }
}
