package Questao3;

public interface ISubject {
    void register(IObserver o);
    void remove(IObserver o);
    void notify(String newsTitle);
}
