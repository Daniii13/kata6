package software.ulpgc.arquitecture.viewmodel;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Histogram implements Iterable<Integer> {

    private final Map<Integer, Integer> values;
    private final Map<String, String> labels;

    public Histogram(Map<String, String> labels) {
        this.labels = labels;
        this.values = new HashMap<>();
    }

    public void add(int bin) {
        values.put(bin, count(bin) + 1);
    }

    public Integer count(int bin) {
        return values.getOrDefault(bin, 0);
    }


    @Override
    public Iterator<Integer> iterator() {
        return values.keySet().iterator();
    }

    public int size() {
        return values.size();
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    public String title(){
        return labels.getOrDefault("title", "");
    }

    public String x(){
        return labels.getOrDefault("x", "");
    }

    public String y(){
        return labels.getOrDefault("y", "");
    }

    public String legend(){
        return labels.getOrDefault("legend", "");
    }
}
