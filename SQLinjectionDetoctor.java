
import java.util.*;
import java.util.regex.Pattern;

class SQLinjectionDetoctor{
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        String[] patterns = {
            "(?i)\\bOR\\b\\s+\\d+\\s*=\\s*\\d+",
            "(?i)\\bOR\\b\\s+['\"]\\s*=\\s*['\"].*?['\"]",
            "(?i)UNION\\s+SELECT",
            "(?i)DROP\\s+TABLE",
            "(?i)DELETE\\s+FROM",
            "(?i)UPDATE\\s+\\w+\\s+SET",
            "--",
            "/\\*",
            ";"
        };

        System.out.println("Enter the input:");
        String input = in.nextLine();

        boolean is_Malicious = false;

        for (String pattern : patterns) {

            if (Pattern.compile(pattern).matcher(input).find()) {
                is_Malicious = true;
                break;
            }
        }

        if (is_Malicious) {
            System.out.println("######## SQL Injection Detected !!!!");
        } else {
            System.out.println("SQL Injection Not Detected");
        }

        in.close();
    }
}
