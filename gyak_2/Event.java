class Event{
     String name;
     String description;
     int day;
     int hour;

    public Event(String name, String description){
        this.name =name;
        this.description = description;
    }

    public Event(String name, String description, int day, int hour){
        this.name = name;
        this.description = description;
        this.day = day;
        this.hour = hour;
    }
    public Event(String name, String description, int day){
        this.name = name;
        this.description = description;
        this.day = day;
    }

    public String getName(){
        return this.name;
    }
    public void setName(String name){
         this.name = name;
    }

    public String getDescription(){
        return this.description;
    }

    public void setDescription(String d){
        this.description = d;
    }

    public int getDay(){
        return this.day;
    }

    public void setDay(int d){
        this.day = d;
    }
    public int getHour(){
        return this.hour;
    }

    public void setHour(int h){
        this.hour = h;
    }

    public String toString(){
        return "Esemény neve: " +name+ ". Leírás: " + description + ", " + day + "-n " + hour + "-kor";
    }
}