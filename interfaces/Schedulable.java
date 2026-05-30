package interfaces;

import java.time.LocalDateTime;

public interface Schedulable {
    boolean schedule(LocalDateTime dateTime);
    boolean cancel();
    String getScheduleStatus();
}
