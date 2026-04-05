package hwss1501;

public class DateTimeParseException extends RuntimeException {
    public DateTimeParseException() {super("Nhập sai định dạng ngày, tháng, năm (dd-MM-yyyy)");}
    public DateTimeParseException(String message) {
        super(message);
    }

}
