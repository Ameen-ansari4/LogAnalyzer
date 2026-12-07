package entries;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

public class Entry{
    public LocalDateTime timestamp;
    public LogLevel loglevel;
    public String message;

    public Entry(LocalDate date, LocalTime time, LogLevel loglevel, String message){
        this.timestamp = LocalDateTime.of(date, time);
        this.loglevel = loglevel;
        this.message = message;
    }
    public Entry(String entry){
        String data[] = entry.split(" ", 4);
        this.timestamp = LocalDateTime.of(LocalDate.parse(data[0]), LocalTime.parse(data[1]));
        this.setLoglevel(data[2]);
        this.message = data[3];
    }

    public void setLoglevel(String lglvl){
        if(lglvl == null) return;
        switch(lglvl.toUpperCase().trim()){
            case "INFO":
                this.loglevel = LogLevel.INFO;
                break;
            case "WARN":
                this.loglevel = LogLevel.WARN;
                break;
            case "ERROR":
                this.loglevel = LogLevel.ERROR;
                break;
            default:
                this.loglevel = LogLevel.INFO;
                break;
        }
    }
    public String toString(){
        return timestamp.toLocalDate()+" "+timestamp.toLocalTime() +" "+loglevel+" "+message;
    }
}
