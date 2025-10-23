import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class w2053281_PlaneManagement {

    //Arrays for the 4 rows in the seating plan
    public static int[] seat_row_a = new int[14];
    public static int[] seat_row_b = new int[12];
    public static int[] seat_row_c = new int[12];
    public static int[] seat_row_d = new int[14];

    //this array store information of tickets
    public static Ticket[] ticket = new Ticket[52];

    //this calculate the number of tickets booked
    public static int ticket_count = 0;

//task 1 of the coursework
    public static void main(String[] arg) {
//arrays representing rows a, b, c, and d of seating, with all of the seats starting empty
        for (int i = 0; i <= seat_row_a.length-1 ; i++) {
            seat_row_a[i] = 0;
        }
        for (int i = 0; i <= seat_row_b.length-1 ; i++) {
            seat_row_b[i] = 0;
        }
        for (int i = 0; i <= seat_row_c.length-1; i++) {
            seat_row_c[i] = 0;
        }
        for (int i = 0; i <= seat_row_d.length-1 ; i++) {
            seat_row_d[i] = 0;
        }
        ///scanner for getting inputs
        Scanner Input = new Scanner(System.in);

        int Menu;
        boolean repeat_controller = true;
        do {
            do {
                //welcome massege displaying
                System.out.println("""
                        Welcome to the Plane Management application!
                                press Enter to Continue
                        """
                );
                //using a scanner object to get the menu option display
                String Enter = Input.nextLine();
                ///Menu displaying
                System.out.println("""
                        ******************************************
                        *              MENU OPTIONS              *
                        ******************************************
                                                
                            1) Buy a seat
                            2) Cancel a seat
                            3) Find first available seat
                            4) Show seating plan
                            5) Print tickets information and total sales
                            6) Search ticket
                            0) Quit
                                                
                        *******************************************
                                                
                        "Please select an option:
                                                
                        """);
                ///getting inputs for the options in the menu using the method for validation which made using exception handling
                Menu = read_int(Input);

                if (Menu > 6) {
                    System.out.println("Enter a valid input!");
                }

            } while (Menu > 6);
            //for valid inputs using switch method for selecting the  right option
            switch (Menu) {
                case 0:
                    //exiting the programme
                    System.out.println("BYE");
                    System.exit(0);
                    break;

                case 1:
                    System.out.println("buy a seat");
                    //directing to buy a seat
                    buy_seat();
                    break;

                case 2:
                    System.out.println("cancel a seat");
                    //directing to cancel a seat
                    cancel_seat();
                    break;

                case 3:
                    System.out.println("find a first available seat");
                    //directing to find the first available seat
                    find_first_available();
                    break;

                case 4:
                    System.out.println("Show seating plan");
                    //directing to find the seating plan
                    show_seating_plan();
                    break;

                case 5:
                    System.out.println("Print tickets information and total sales");
                    //directing to print ticket information and total sales
                    print_tickets_info();
                    break;

                case 6:
                    System.out.println("Search ticket");
                    //directing for searching rhe ticket
                    search_ticket();
                    break;
            }
        } while (repeat_controller);
    }

    // Task 3 of the course work
    // the method of buy seat
    public static void buy_seat() {
        //when ticket count is reached over 52 printing no seats are available
        if (ticket_count < 52) {

            Scanner input = new Scanner(System.in);

            String nameInput;
            String surnameInput;
            String emailInput;

            //getting user information and pass them to validate
            do {
                System.out.println("Enter the name? ");
                nameInput = input.nextLine();
            } while (!validateName(nameInput));

            do {
                System.out.println("Enter the surname? ");
                surnameInput = input.nextLine();
            } while (!validateName(surnameInput));

            do {
                System.out.println("Enter the email? ");
                emailInput = input.nextLine();
            } while (!validateEmail(emailInput));

            //creating Person object and read the person to save on the ticket array
            Person person = new Person(nameInput, surnameInput, emailInput);

            // the object of class Ticket that read all the values to store on ticket array
            Ticket tkt = new Ticket();

            System.out.println("\n");

            boolean loop_controller = true;
            int ticketNumber = 0;
            char Row_letter = 0;
            while (loop_controller) {

                String[] temp = Data_validation();

                int Seat_number = Integer.parseInt(temp[1]) - 1;
                Row_letter = temp[0].charAt(0);

                ticketNumber = Set_ticket_Number(Row_letter, Seat_number);

                // set ticket object ready to save
                tkt.setSeat(Seat_number+1);
                tkt.setRow(Row_letter);
                tkt.setPrice(set_ticket_price(Seat_number));
                tkt.setPerson(person);

                if (Row_letter == 'a') {
                    if (seat_row_a[Seat_number] == 1) {
                        System.out.println(Seat_number + 1 + " seat in row " + Row_letter + " has already booked! try another seat");
                    } else {
                        seat_row_a[Seat_number] = 1;
                        System.out.println("you have booked the " + (Seat_number + 1) + "  seat of the Row " + Row_letter);
                        ticket_count++;
                        ticket[ticketNumber] = tkt;
                        ticket[ticketNumber].print_values();
                        loop_controller = false;
                    }
                } else if (Row_letter == 'b') {
                    if (seat_row_b[Seat_number] == 1) {
                        System.out.println(Seat_number + 1 + " seat in row " + Row_letter + " has already booked! try another seat");
                    } else {
                        seat_row_b[Seat_number] = 1;
                        System.out.println("you have booked the " + (Seat_number + 1) + "  seat of the Row " + Row_letter);
                        ticket_count++;
                        ticket[ticketNumber] = tkt;
                        ticket[ticketNumber].print_values();
                        loop_controller = false;
                    }
                } else if (Row_letter == 'c') {
                    if (seat_row_c[Seat_number] == 1) {
                        System.out.println(Seat_number + 1 + " seat in row " + Row_letter + " has already booked! try another seat");
                    } else {
                        seat_row_c[Seat_number] = 1;
                        System.out.println("you have booked the " + (Seat_number + 1) + "  seat of the Row " + Row_letter);
                        ticket_count++;
                        ticket[ticketNumber] = tkt;
                        ticket[ticketNumber].print_values();
                        loop_controller = false;
                    }
                } else if (Row_letter == 'd') {
                    if (seat_row_d[Seat_number] == 1) {
                        System.out.println(Seat_number + 1 + " seat in row " + Row_letter + " has already booked! try another seat");
                    } else {
                        seat_row_d[Seat_number] = 1;
                        System.out.println("you have booked the " + (Seat_number + 1) + "  seat of the Row " + Row_letter);
                        ticket_count++;
                        ticket[ticketNumber] = tkt;
                        ticket[ticketNumber].print_values();
                        loop_controller = false;
                    }
                }
                ticket[ticketNumber].save(Row_letter, Seat_number);
            }
            System.out.println("ticket count is : " + ticket_count + "\n\n");
        } else {
            System.out.println("Seats are not available!");
        }
    }

//validating row letters and seat numbers
// return validated values with a string array
    public static String[] Data_validation() {
        // array to return values
        String[] Data_validation_array = new String[2];

        Scanner buy_seat = new Scanner(System.in);
        char Row_letter = 0;
        int Seat_number = 0;

        // variable that control the loop
        boolean loopcntl = false;

        //iteration to take valid row letter
        do {
            System.out.println("Enter the row Letter? ");
            String temp = buy_seat.nextLine().toLowerCase();
            int Input_length = temp.length();

            if (Input_length == 1) {
                Row_letter = temp.charAt(0);
                switch (Row_letter) {
                    case 'a', 'b', 'c', 'd':
                        loopcntl = false;
                        break;
                    default:
                        System.out.println("Enter correct row letter A-D");
                        loopcntl = true;
                }
            } else {
                loopcntl = true;
                System.out.println("Enter only one letter! A-D");
            }
        } while (loopcntl);

        //iteration to take valid seat number
        do {
            System.out.println("enter the seat number? ");
            Seat_number = read_int(buy_seat);
            switch (Row_letter) {
                case 'a':
                case 'd':
                    if (Seat_number < 1 || Seat_number > 14) {
                        System.out.println("Please enter a valid seat number!");
                        loopcntl = true;
                    }
                    else {
                        loopcntl = false;
                    }
                    break;
                case 'b':
                case 'c':
                    if (Seat_number < 1 || Seat_number > 12) {
                        System.out.println("Please enter a valid seat number!");
                        loopcntl = true;
                    } else {
                        loopcntl = false;
                    }
                    break;
            }
        } while (loopcntl);


        Data_validation_array[0] = String.valueOf(Row_letter);
        Data_validation_array[1] = String.valueOf(Seat_number);

        return Data_validation_array;
    }

//Task 4 of the course work
// canceling seat which booked before and if the seat is not an booked seat showing that this seat is not booked before
    public static void cancel_seat() {

        boolean loop_controller = true;
        do {
            String[] temp = Data_validation();
            int Seat_number = Integer.parseInt(temp[1]) - 1;
            char Row_letter = temp[0].charAt(0);
            int ticketNumber = Set_ticket_Number(Row_letter, Seat_number);
            Scanner cancelseat = new Scanner(System.in);
            Ticket tkt = new Ticket();


            if (Row_letter == 'a') {
                if (seat_row_a[Seat_number] == 0) {

                    System.out.println((Seat_number+1) + " seat in " + " row " + Row_letter + " is not a booked seat ");
                    System.out.println("Press enter to go to main menu");
                    String enter = cancelseat.nextLine();
                    break;

                } else {
                    seat_row_a[Seat_number] = 0;
                    ticket[ticketNumber] = null;

                    System.out.println((Seat_number+1) + "in Row " + Row_letter + " is canceled");
                    tkt.cancel_seat_text_file(Row_letter,Seat_number);
                    loop_controller = false;
                }
            } else if (Row_letter == 'b') {
                if (seat_row_b[Seat_number] == 0) {
                    System.out.println((Seat_number+1) + " seat in " + " row " + Row_letter + " is not a booked seat ");
                    System.out.println("Press enter to go to main menu");
                    String enter = cancelseat.nextLine();
                    break;
                } else {
                    seat_row_b[Seat_number] = 0;
                    ticket[ticketNumber] = null;

                    System.out.println((Seat_number+1) + "in Row " + Row_letter + " is canceled");
                    tkt.cancel_seat_text_file(Row_letter,Seat_number);
                    loop_controller = false;
                }
            } else if (Row_letter == 'c') {
                if (seat_row_c[Seat_number] == 0) {
                    System.out.println((Seat_number+1) + " seat in " + " row " + Row_letter + " is not a booked seat ");
                    System.out.println("Press enter to go to main menu");
                    String enter = cancelseat.nextLine();
                    break;
                } else {
                    seat_row_c[Seat_number] = 0;
                    ticket[ticketNumber] = null;

                    System.out.println((Seat_number+1) + "in Row " + Row_letter + " is canceled");
                    tkt.cancel_seat_text_file(Row_letter,Seat_number);
                    loop_controller = false;
                }
            } else if (Row_letter == 'd') {
                if (seat_row_d[Seat_number] == 0) {
                    System.out.println((Seat_number+1) + " seat in " + " row " + Row_letter + " is not a booked seat ");
                    System.out.println("Press enter to go to main menu");
                    String enter = cancelseat.nextLine();
                    break;
                } else {
                    seat_row_d[Seat_number] = 0;
                    ticket[ticketNumber] = null;

                    System.out.println((Seat_number+1) + "in Row " + Row_letter + " is canceled");
                    tkt.cancel_seat_text_file(Row_letter,Seat_number);
                    loop_controller = false;
                }
            }
        } while (loop_controller == true);
    }
//Task 5 of the course work
// searching for the first available seat with using assending order
    public static void find_first_available() {
        for (int i = 0; i <= 13; i++) {
            seat_row_a[i] = 0;
            if (seat_row_a[i] == 0) {
                System.out.println("The first available seat is " + i + " in row A");
                return;
            }
        }
        for (int i = 0; i <= 11; i++) {
            seat_row_b[i] = 0;
            if (seat_row_b[i] == 0) {
                System.out.println("The first available seat is " + i + " in row B");
                return;
            }
        }
        for (int i = 0; i <= 11; i++) {
            seat_row_c[i] = 0;
            if (seat_row_c[i] == 0) {
                System.out.println("The first available seat is " + i + " in row c");
                return;
            }
        }
        for (int i = 0; i <= 13; i++) {
            seat_row_d[i] = 0;
            if (seat_row_d[i] == 0) {
                System.out.println("The first available seat is " + i + " in row d");
                return;
            }
        }
    }
    //Task 6 of the coursework
//demonstrate the seating plan
// if the seat is available to book print O and if sold out print X
    public static void show_seating_plan() {
        System.out.println("\n \n");


        for (int i = 0; i <= seat_row_a.length - 1; i++) {
            if (seat_row_a[i] == 1) {
                System.out.print("X ");//using x to represent the booked seat
            } else {
                System.out.print(seat_row_a[i] + " ");
            }

        }
        System.out.println();
        for (int i = 0; i <= seat_row_b.length - 1; i++) {
            if (seat_row_b[i] == 1) {
                System.out.print("X ");
            } else {
                System.out.print(seat_row_b[i] + " ");
            }
        }
        System.out.println();
        for (int i = 0; i <= seat_row_c.length - 1; i++) {

            if (seat_row_c[i] == 1) {
                System.out.print("X ");
            } else {
                System.out.print(seat_row_c[i] + " ");
            }
        }
        System.out.println();
        for (int i = 0; i <= seat_row_d.length - 1; i++) {
            if (seat_row_d[i] == 1) {
                System.out.print("X ");
            } else {
                System.out.print(seat_row_d[i] + " ");
            }
        }
        System.out.println("\n \n");
    }
//take valid integer for all program when an integer is needed
    public static int read_int(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                scanner.next();
                System.out.println("Please enter a valid integer!");
            } finally {
                scanner.nextLine();
            }
        }
    }
//setting the ticket price according to the seat number and return the price
    public static double set_ticket_price(int seat_number) {
        double ticket_price = 0;
        switch (seat_number) {
            case 1, 2, 3, 4, 5:
                ticket_price = 200;
                break;
            case 6, 7, 8, 9:
                ticket_price = 150;
                break;
            default:
                ticket_price = 180;
                break;
        }
        return ticket_price;
    }

//validating name and surname - take only characters
// return false if the input is valid
    public static boolean validateName(String input) {
        return input.matches("[a-zA-Z]+");
    }

//validating input to take valid email address and
// return false if the email address is valid.
    public static boolean validateEmail(String input) {
        String emailRegex = "^(.+)@(.+)$";
        Pattern style = Pattern.compile(emailRegex);
        Matcher same = style.matcher(input);
        return same.matches();
    }

    //set the variable value for address the array of tickets.
    // value range 0 to 52
    public static int Set_ticket_Number(char Row_letter , int Seat_number) {
        int TN = 1;
        if (Row_letter == 'a') {
            TN = Seat_number;
        } else if (Row_letter == 'b') {
            TN = Seat_number + 14;
        } else if (Row_letter == 'c') {
            TN = Seat_number + 26;
        } else if (Row_letter == 'd') {
            TN = Seat_number + 38;
        }
        return TN;
    }

    // task 10 of coursework
    //print all the information of tickets which sold and calculate and outputs the total amount of sale
    public static void print_tickets_info(){

        w2053281_PlaneManagement pln_m = new w2053281_PlaneManagement();
        double sales=0.0;
        int count = 1;

        for (int i = 0; i < pln_m.ticket.length; i++){
            if (ticket[i] != null){
                System.out.println(count);
                pln_m.ticket[i].print_values();
                sales+=ticket[i].Get_Price();
                System.out.println("--------------------------------------");
                count++;
            }

        }
        System.out.println("Total sale - " + sales);
    }
// task 11 of course work
// method to search tickets which takes validated input from Data_validation method
    public static void search_ticket(){
        String [] temp= Data_validation();
        int Seat_number = Integer.parseInt(temp[1])-1;
        char Row_letter = temp[0].charAt(0);

        int ticket_checker=Set_ticket_Number(Row_letter,Seat_number);


        if (ticket[ticket_checker]==null){
            System.out.println((Seat_number+1) +" in  row "+ Row_letter+ " is an available seat ");
        }
        else {
            ticket[ticket_checker].print_values();
        }
    }
}