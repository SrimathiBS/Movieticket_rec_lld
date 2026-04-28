import Model.*;
import Service.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MovieService ms = new MovieService();
        ShowTimeService sts = new ShowTimeService();
        SeatService ss = new SeatService();
        BookingService bs = new BookingService();
        ScreenService scrService = new ScreenService();
        int id=0,screenid=0;
        String title=null,language=null,sname=null,date=null,time=null;
       /* // Sample data
        Movie m1 = new Movie(1, "Leo", "Tamil");
        ms.addMovie(m1);

        Screen scr = new Screen(1, "Screen 1");
        sts.addShow(new ShowTime(1, m1, scr, "2026-04-28", "10AM"));
         */
        //Screen scr = new Screen(1, "Screen 1");
        while (true) {
            System.out.println("1.Add movie");
            System.out.println("2.Search Movie by title");
            System.out.println("3.Search Movie language");
            System.out.println("4.Add show");
            System.out.println("5.Check if Show is available");
            System.out.println("6.Book Ticket");
            System.out.println("7.Add Screen");
            System.out.println("8.View Screens");
            System.out.println("9.Exit");
            System.out.println("Enter your choice :");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.println("Enter movie id: ");
                     id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter movie name");
                     title=sc.nextLine();
                    System.out.println("Enter movie's language");
                    language=sc.nextLine();
                    ms.addMovie(new Movie(id,title,language));
                    break;

                case 2:
                    System.out.print("Enter movie name: ");
                    String name = sc.nextLine();
                    ms.searchByTitle(name);
                    break;
                case 3:
                    System.out.println("Enter movie's language ");
                    String movielang= sc.nextLine();
                    ms.searchByLanguage(movielang);
                    break;
                case 4:
                    //int id, Movie movie, Screen screen, String date, String tim
                    System.out.println("Enter id");
                     id=sc.nextInt();
                    System.out.println("Enter movie id: ");
                    id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter movie name");
                    title=sc.nextLine();
                    System.out.println("Enter movie's language");
                    language=sc.nextLine();
                    Movie movie=new Movie(id,title,language);
                    System.out.println("Enter Screen id ");
                    screenid=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Screen name ");
                    sname=sc.nextLine();
                    Screen screen=new Screen(screenid, sname);
                    System.out.println("Enter Date ");
                    date= sc.nextLine();
                    System.out.println("Enter time ");
                    time=sc.nextLine();
                    sts.addShow(new ShowTime(id,movie,screen,date,time));
                    break;
              /*  case 4:
                   // Movie m1 = new Movie(1, "Leo", "Tamil");id,title,language
                   // ms.addMovie(m1);
                    System.out.println("Enter movie id: ");
                     id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter movie name");
                     title=sc.nextLine();
                    System.out.println("Enter movie's language");
                     language=sc.nextLine();

                    sts.showByMovie(new Movie(id,title,language));
                    break;
              */
                case 5:
                    System.out.println("Enter show id ");
                    int showid=sc.nextInt();
                    sts.getShow(showid);
                    break;
                case 6:
                    System.out.print("Enter Show ID: ");
                    int sid = sc.nextInt();
                    ShowTime show = sts.getShow(sid);

                    ss.showSeats();

                    System.out.print("Number of seats: ");
                    int n = sc.nextInt();

                    ArrayList<Seat> selected = new ArrayList<>();

                    for (int i = 0; i < n; i++) {
                        System.out.print("Select seat: ");
                        int sn = sc.nextInt();
                        Seat s = ss.selectSeat(sn);

                        if (s != null) selected.add(s);
                        else System.out.println("Seat not available");
                    }

                    Booking booking = bs.book(sid, show, selected);

                    ETicket ticket = new ETicket();
                    ticket.generate(booking);
                    break;


                case 7:
                    System.out.print("Enter Screen ID: ");
                    int sid2 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Screen Name: ");
                     sname = sc.nextLine();

                    scrService.addScreen(new Screen(sid2, sname));
                    break;

                case 8:

                    scrService.viewScreens();
                    break;
                case 9:
                    System.out.println("Exited");
                    return;
                default:
                    System.out.println("not valid choice");
                    break;
            }
        }
    }
}