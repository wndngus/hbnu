import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MovieBookingManager manager = new MovieBookingManager();

        while (true) {

            System.out.println("\n===== 영화 예매 관리 시스템 =====");
            System.out.println("1. 영화 예매 등록");
            System.out.println("2. 예매 취소");
            System.out.println("3. 전체 예매 내역 조회");
            System.out.println("4. 예매자 이름 검색");
            System.out.println("5. 좌석 번호 변경");
            System.out.println("6. 영화별 예매 내역 확인");
            System.out.println("7. 이미 예매된 좌석 확인");
            System.out.println("8. 남은 좌석 확인");
            System.out.println("9. 영화 예매 정보 전체 출력");
            System.out.println("0. 종료");


            System.out.print("메뉴 선택 : ");
            int menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {

                case 1:

                    System.out.print("예매번호 : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("영화 제목 : ");
                    String movie = sc.nextLine();

                    System.out.print("상영 날짜 : ");
                    String date = sc.nextLine();

                    System.out.print("상영 시간 : ");
                    String time = sc.nextLine();

                    System.out.print("좌석 번호 : ");
                    String seat = sc.nextLine();

                    System.out.print("예매자 이름 : ");
                    String name = sc.nextLine();

                    manager.addBooking(
                            new MovieBooking(
                                    id,
                                    movie,
                                    date,
                                    time,
                                    seat,
                                    name,
                                    "예매완료"
                            )
                    );

                    break;

                case 2:

                    System.out.print("취소할 예매번호 : ");
                    int cancelId = sc.nextInt();

                    manager.cancelBooking(cancelId);

                    break;

                case 3:

                    manager.showAll();

                    break;

                case 4:

                    System.out.print("검색할 이름 : ");

                    String searchName = sc.nextLine();

                    manager.searchByName(searchName);

                    break;

                case 5:

                    System.out.print("예매번호 : ");
                    int changeId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("새 좌석 번호 : ");
                    String newSeat = sc.nextLine();

                    manager.changeSeat(changeId, newSeat);

                    break;

                case 6:

                    System.out.print("영화 제목 : ");

                    String movieName = sc.nextLine();

                    manager.showMovie(movieName);

                    break;

                case 7:

                    manager.showReservedSeat();

                    break;

                case 8:

                    manager.showRemainSeat();

                    break;

                case 9:

                    manager.sortByDate();

                    break;

                case 0:

                    System.out.println("프로그램 종료");

                    return;

                default:

                    System.out.println("잘못된 입력입니다.");
            }

        }

    }

}
