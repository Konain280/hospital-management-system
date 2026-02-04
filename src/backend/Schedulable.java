package backend;

public interface Schedulable {
    boolean isAvailable(String date, String time);
}
