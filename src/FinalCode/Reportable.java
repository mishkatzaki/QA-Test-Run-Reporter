package FinalCode;


        public interface Reportable {


            //    static withinTimeLimit(int duration).
            int MAX_DURATION = 5;
            String getId();
            String  getType();
            boolean isPassed();

            default String formatLine(){

                return getId() + " " + getType() + " "
                        + (isPassed() ? "PASS" : "FAIL");

//                }
//                else{
//                    System.out.println(getId()      + getType() + "IS FAILED");
//                }
            };
            static boolean withinTimeLimit(int duration){
                return  (duration<=MAX_DURATION);
            }
        }



