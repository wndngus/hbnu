import java.util.ArrayList;

public class MovieBookingManager {

    ArrayList<MovieBooking> bookingList = new ArrayList<>();


    public void addBooking(MovieBooking booking){

        for(MovieBooking b : bookingList){

            if(b.getSeatNumber().equals(booking.getSeatNumber())
                    && b.getStatus().equals("예매완료")){

                System.out.println("이미 예매된 좌석입니다.");
                return;
            }
        }

        bookingList.add(booking);

        System.out.println("예매 완료");
    }


    public void cancelBooking(int id){

        for(MovieBooking b : bookingList){

            if(b.getBookingId()==id){

                b.setStatus("취소");

                System.out.println("예매 취소 완료");

                return;
            }

        }

        System.out.println("해당 예매번호가 없습니다.");
    }


    public void showAll(){

        for(MovieBooking b : bookingList){

            System.out.println(b);

        }

    }


    public void searchByName(String name){

        for(MovieBooking b : bookingList){

            if(b.getCustomerName().equals(name)){

                System.out.println(b);

            }

        }

    }

    public void changeSeat(int id, String newSeat){

        for(MovieBooking b : bookingList){

            if(b.getSeatNumber().equals(newSeat)
                    && b.getStatus().equals("예매완료")){

                System.out.println("이미 예약된 좌석");

                return;
            }

        }


        for(MovieBooking b : bookingList){

            if(b.getBookingId()==id){

                b.setSeatNumber(newSeat);

                System.out.println("좌석 변경 완료");

                return;

            }

        }

    }


    public void showMovie(String movie){

        for(MovieBooking b : bookingList){

            if(b.getMovieTitle().equals(movie)){

                System.out.println(b);

            }

        }

    }



    public void showReservedSeat(){

        for(MovieBooking b : bookingList){

            if(b.getStatus().equals("예매완료")){

                System.out.println(b.getSeatNumber());

            }

        }

    }



    public void showRemainSeat(){

        int totalSeat=50;

        int reserved=0;


        for(MovieBooking b : bookingList){

            if(b.getStatus().equals("예매완료")){

                reserved++;

            }

        }

        System.out.println("남은 좌석 : "+(totalSeat-reserved));

    }



    public void sortByDate(){


        bookingList.sort(
                (a,b)->b.getShowDate().compareTo(a.getShowDate())
        );


        System.out.println("-- 상영날짜의 내림차순");


        for(MovieBooking b : bookingList){

            System.out.println(b);

        }

    }

}