import java.util.Comparator;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
//        FutureTask ft=new FutureTask(new Callable() {
//            @Override
//            public Object call() throws Exception {
//                return "hello world";
//            }
//        });
//        new Thread(ft).start();
//        System.out.println(ft.get());
        //System.out.println("ID\t账号\t\t\t\t密码\t\t\t\t性别\t\t年龄\t\t\t姓名\t\t联系方式\t\t\t\t地址");
//        BigDecimal bd1=new BigDecimal("499.9");
//        BigDecimal bd2=new BigDecimal("5");
//        BigDecimal multiply = bd1.multiply(bd2);
//        System.out.println(multiply);

//冒泡排序，选择排序
//        int[] arr = {12, 8, 23, 15, 13, 5, 65, 48, 20, 6};
//        // maoPao(arr);
//        choiceSort(arr);

        Stream<Integer> stream = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Optional<Integer> min = stream.min(Comparator.comparingInt(o -> o));
        if (min.isPresent()) {
            System.out.println(min.get());
        }

    }

    public static void choiceSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[minIndex] >= arr[j]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = temp;
            }

        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void maoPao(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] >= arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
