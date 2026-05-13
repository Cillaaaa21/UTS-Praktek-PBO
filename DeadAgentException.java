// Exception custom untuk menangani agent yang mati
public class DeadAgentException extends Exception {

    public DeadAgentException(String message) {
        super(message);
    }
}