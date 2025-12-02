import java.util.UUID;


public class Tea {

    private UUID id;
    private String name;
    private teaType type;
    private int temperature;
    private int rating;
    private boolean favourite;

    public Tea (String name, teaType type, int temperature, int rating, boolean favourite){
        setName(name);
        setType(type);
        setTemperature(temperature);
        setRating(rating);
        setFavourite(favourite);
    }

    public UUID getId(){ return id; }

    public String getName(){  return name; }

    public teaType getType(){ return type; }

    public int getTemperature(){ return temperature; }

    public int getRating(){ return  rating; }

    public boolean isFavourite(){ return favourite; }


    public void setName(String name){
        if((name == null || name.isBlank())){
            throw new IllegalArgumentException("Please write the tea's name.");
        }
        this.name = name;
    }

    public void setType(teaType type){
        this.type = type;
    }

    public void setTemperature(int temperature){
        if(temperature < 75 || temperature > 95){
            throw new IllegalArgumentException("Please write a valid temperature between 75-95");
        }
        this.temperature = temperature;
    }

    public void setRating(int rating){
        if(rating < 0 || rating > 5){
            throw new IllegalArgumentException("Please write a rating between 1-5.");
        }
        this.rating = rating;
    }

    public void setFavourite(boolean favourite){
        this.favourite = favourite;
    }

    public enum teaType {
        BLACK,
        GREEN,
        WHITE,
        INFUSION,
        MATCHA,
        OTHER;

    }

}
