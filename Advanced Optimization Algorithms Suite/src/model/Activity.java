package model;

public class Activity {

    public int id;
    public int start;
    public int finish;

    public Activity(int id, int start, int finish) {
        this.id = id;
        this.start = start;
        this.finish = finish;
    }

    @Override
    public String toString() {
        return "Activity " + id +
               " [Start=" + start +
               ", Finish=" + finish + "]";
    }
}