package programmer.zaman.now.application;

public class StackTraceApp {
    static void main() {
         try {
             sampleError();
         } catch (RuntimeException exception) {
             exception.printStackTrace();
         }
    }

    public  static void sampleError(){
        try {
            String[] names = {
                    "Eko", "Kurniawan", "Khanneddy"
            };

            System.out.println(names[100]);
        } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }
    }
