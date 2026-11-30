import java.util.Locale;
import java.util.Scanner;

enum ClientType{
    HUMAN("human"),
    BUSINESS("business");

    private final String value;

    ClientType(String value){
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}

    public class Main {
        static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);

        float sum = input.nextFloat();
        float payment = input.nextFloat();
        float percent = input.nextFloat()/100;
        String typeStr = input.next();
        float result = 0;
        input.close();

        ClientType type = ClientType.valueOf(typeStr.toUpperCase());

        Check(sum, payment, percent, typeStr);

        switch (type){
            case ClientType.HUMAN:
                CreditHuman(sum, payment, percent, result);
                break;
            case ClientType.BUSINESS:
                CreditBusines(sum, payment, percent, result);
                break;
        }

    }



    public static void Check( float sum, float payment, float percent, String type){
            if (!"human".equals(type) && !"human".equals(type))  {
                    System.out.println("Неверный тип клиента");
                    System.exit(1);
            }

            if (sum <= 0 || payment <= 0 || 0 > percent || percent > 1){
                System.out.println("Неверный тип данных");
                System.exit(1);
            }
    }


    public static float CreditHuman(float sum, float payment, float percent, float result){
        int month = 0;
        float stsum = sum + (sum*percent);
        result += sum * percent;
        float a = 0;
        sum += result;
            while( sum > 0 ){
                month += 1;
                sum -= payment;
                if (month % 12 == 0){
                    a = (sum * percent);
                    result += a;
                    sum += a;
                    if(stsum <= sum){
                        System.out.println("Кредит выплатить невозможно");
                        System.exit(1);
                    }
                }
            }
        System.out.println("Переплата: " + result);
            return result;
    }
    public static float CreditBusines(float sum, float payment, float percent, float result){
            int month = 0;
            float stsum = sum + (sum * percent);
            float a = 0;
            while(sum > 0){
                month += 1;
                sum -= payment;
                if(month % 12 ==0){
                    a = (sum * percent);
                    result += a;
                    sum += a;
                    if(stsum <= sum){
                        System.out.println("Кредит выплатить невозможно");
                        System.exit(1);
                    }
                }
            }
            System.out.println("Переплата: " + result);
            return result;

        }

}

