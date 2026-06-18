public class MovieBooking {
        private int bookingId; //예매
        private String movieTitle;
        private String showDate;
        private String showTime;
        private String seatNumber;
        private String customerName;
        private String status;

        public MovieBooking(int bookingId, String movieTitle,
                            String showDate, String showTime,
                            String seatNumber,
                            String customerName,
                            String status) {

            this.bookingId = bookingId;
            this.movieTitle = movieTitle;
            this.showDate = showDate;
            this.showTime = showTime;
            this.seatNumber = seatNumber;
            this.customerName = customerName;
            this.status = status;
        }

        public int getBookingId() {
            return bookingId;
        }

        public String getMovieTitle() {
            return movieTitle;
        }

        public String getShowDate() {
            return showDate;
        }

        public String getSeatNumber() {
            return seatNumber;
        }

        public String getCustomerName() {
            return customerName;
        }

        public String getStatus() {
            return status;
        }

        public void setSeatNumber(String seatNumber) {
            this.seatNumber = seatNumber;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        @Override
        public String toString() {

            return "예매ID : " + bookingId +
                    "\n영화 제목 : " + movieTitle +
                    "\n상영 날짜 : " + showDate +
                    "\n상영 시간 : " + showTime +
                    "\n좌석 번호 : " + seatNumber +
                    "\n예매자 이름 : " + customerName +
                    "\n예매 상태 : " + status + "\n";
        }
    }

