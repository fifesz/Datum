import java.util.Scanner;
public class Datum {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tag, Monat, Jahr angeben: ");
        int tag = scanner.nextInt();
        int monat = scanner.nextInt();
        int jahr = scanner.nextInt();
        boolean schaltjahr = (jahr % 4 ==0 && jahr%100 !=0) || (jahr%400 ==0);
        if (monat <1 || monat >12)
        {System.out.println("Falsche eingabe!");}
        if (monat ==1 || monat ==3 || monat==5 || monat==7 || monat ==8 || monat==10 || monat==12)
        {
            if (tag <1 || tag> 31) System.out.println("Falsch!");
        }
        else if (monat == 4 || monat==6|| monat==9 || monat==11)
        {
            if (tag <1 || tag>30) System.out.println("Falsch!");
        }
        else if (monat == 2)
        {
            if (schaltjahr)
            {
                if (tag < 1 || tag > 29) System.out.println("Falsch!");
            }
            else
            {
                if (tag < 1 || tag > 28) System.out.println("Falsch!");
            }
        }
        int TagebisMonat = 0;
        switch (monat)

    {
        case 1: TagebisMonat=0;
        break;
        case 2: TagebisMonat= 31;
        break;
        case 3:
            if (schaltjahr) TagebisMonat =31+29;
            else TagebisMonat = 31+28;
            break;
            case 4:
                if (schaltjahr) TagebisMonat =31+29+31;
                else TagebisMonat = 31+28+31;
                break;
                case 5:
                    if (schaltjahr) TagebisMonat =31+29+31+30;
                    else TagebisMonat = 31+28+31+30;
                    break;
                    case 6:
                        if (schaltjahr) TagebisMonat =31+29+31+30+31;
                        else TagebisMonat = 31+28+31+30+31;
                        break;
                        case 7:
                            if (schaltjahr) TagebisMonat =31+29+31+30+31+30;
                            else TagebisMonat = 31+28+31+30+31+30;
                            break;
                            case 8:
                                if (schaltjahr) TagebisMonat =31+29+31+30+31+30+31;
                                else TagebisMonat = 31+28+31+30+31+30+31;
                                break;
                                case 9:
                                    if (schaltjahr) TagebisMonat =31+29+31+30+31+30+31+31;
                                    else TagebisMonat = 31+28+31+30+31+30+31+31;
                                    break;
                                    case 10:
                                        if (schaltjahr) TagebisMonat =31+29+31+30+31+30+31+31+30;
                                        else TagebisMonat = 31+28+31+30+31+30+31+31+30;
                                        break;
                                        case 11:
                                            if (schaltjahr) TagebisMonat =31+29+31+30+31+30+31+31+30+31;
                                            else TagebisMonat = 31+28+31+30+31+30+31+31+30+31;
                                            break;
                                            case 12:
                                                if (schaltjahr) TagebisMonat =31+29+31+30+31+30+31+31+30+31+30;
                                                else TagebisMonat = 31+28+31+30+31+30+31+31+30+31+30; }
        int TageGesamt = TagebisMonat+tag;
        System.out.println("Das ist der " +TageGesamt + ". Tag im Jahr.");
    }
}