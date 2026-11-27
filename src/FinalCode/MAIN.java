package FinalCode;

import java.util.Scanner;

public class MAIN {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
//        INPUT
//        First line: integer n.
//        Next n lines: TYPE ID DURATION RESULT
//        TYPE is API or UI. ID is a single word.
//                RESULT is an HTTP status code for API; 0 or 1 for UI.
        int n =input.nextInt();
        TestCase [] tests = new TestCase[n];

        for(int i=0;i<n;i++) {
            String type = input.next();
            String id = input.next();
            int duration = input.nextInt();
            int result = input.nextInt();
            if (type.equals("API")) {
                tests[i] = new ApiTest(id, duration, result);

            } else if (type.equals("UI")) {
                tests[i] = new UiTest(id, duration, result);
            }
        }

//            PASSED: p
//            FAILED: f
//            TOTAL_DURATION: t
            int passed =0 ,failed=0, totalduration =0;

//        OUTPUT
//        For each test, in the original input order:
//        ID TYPE PASS
//                or
//        ID TYPE FAIL

        for(int  j=0;j<n;j++){
             TestCase test = tests[j];
            System.out.print(test.formatLine());
            totalduration+= test.getDuration();

            if(test.isPassed()){
                passed  ++;

         }else failed++;


        }

        System.out.println("PASSED: " + passed);
        System.out.println("FAILED: " + failed);
        System.out.println("TOTAL_DURATION: " + totalduration);

        input.close();
    }
}
