package Questao3;

import java.util.ArrayList;
import java.util.List;

public class TopicNews implements ISubject {
    private String topicName;
    private List<IObserver> observers = new ArrayList<>();

    public TopicNews(String topicName) {
        this.topicName = topicName;
    }

    @Override
    public void register(IObserver o) {
        observers.add(o);
    }

    @Override
    public void remove(IObserver o) {
        observers.remove(o);
    }

    @Override
    public void notify(String newsTitle) {
        for (IObserver o : observers) {
            o.update(newsTitle, topicName);
        }
    }

    public void publishNews(String newsTitle) {
        System.out.println("\n[TOPICO: " + topicName.toUpperCase() + "] Nova notícia publicada: " + newsTitle);
        notify(newsTitle);
    }
}
