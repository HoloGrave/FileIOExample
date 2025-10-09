import java.io.Serializable;
/**
 * Parent class of all media items<br>
 * Several methods to be overwritten by child classes
 */
public class MediaItem implements Serializable{

    String id;
    String title;

    public void summary(){}
    public String write(){return null;}
}
