import java.util.Scanner;
class PassChecker  {

    int passLength = 12;

    public boolean Check(String Password) {
        return Password.length() >= passLength;
    }

    public boolean CheckUC(String Password) {

        for (int i = 0; i < Password.length(); i++) {

            char val = Password.charAt(i);
            int N_V = val;

            if (N_V >= 65 && N_V <= 90) {
                return true;
            }
        }

        return false;
    }

    public boolean CheckLC(String Password) {

        for (int i = 0; i < Password.length(); i++) {

            char val = Password.charAt(i);
            int N_V = val;

            if (N_V >= 97 && N_V <= 122) {
                return true;
            }
        }

        return false;
    }

    public boolean CheckCD(String Password) {

        for (int i = 0; i < Password.length(); i++) {

            char val = Password.charAt(i);

            if (val >= '0' && val <= '9') {
                return true;
            }
        }

        return false;
    }


    public boolean CheckSC(String Password) {
        int temp=0;
        for (int i = 0; i < Password.length(); i++) {

            char val = Password.charAt(i);
            if(!((val >= 65 && val <= 90) || (val >= 97 && val <= 122) ||  (val >= '0' && val <= '9'))){
                return true;
           }
        }
   
   return false;
  }
}

class PasswordChecker {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
         
        PassChecker pc = new PassChecker();

        String password = in.nextLine();

        System.out.println("Length: " + pc.Check(password));
        System.out.println("Uppercase: " + pc.CheckUC(password));
        System.out.println("Lowercase: " + pc.CheckLC(password));
        System.out.println("Digit: " + pc.CheckCD(password));
        System.out.println("Special Character: " + pc.CheckSC(password));
    }
}
