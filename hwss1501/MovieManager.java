package hwss1501;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MovieManager implements manager<Movie> {
    ArrayList<Movie> list = new ArrayList<>();
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    @Override
    public void add(Movie item) {
        list.add(item);
    }

    @Override
    public void remove(Movie item) {
        list.remove(item);
    }

    @Override
    public void display() {
        for (Movie item : list) {
            System.out.println("Movie{id="+item.getId()+", title="+"'"+item.getTitle() + " ', director='"+item.getDirector()+" ', releaseDate="+dtf.format(item.getReleaseDate())+", rating="+item.getRating()+"}");
        }
    }

    @Override
    public void find(int index) {
        System.out.println("Movie{id="+list.get(index).getId()+", title="+"'"+list.get(index).getTitle() + " ', director='"+list.get(index).getDirector()+" ', releaseDate="+dtf.format(list.get(index).getReleaseDate())+", rating="+list.get(index).getRating()+"}");
    }

    @Override
    public void filter(int index) {
        System.out.println("Movie{id="+list.get(index).getId()+", title="+"'"+list.get(index).getTitle() + " ', director='"+list.get(index).getDirector()+" ', releaseDate="+dtf.format(list.get(index).getReleaseDate())+", rating="+list.get(index).getRating()+"}");
    }
}
