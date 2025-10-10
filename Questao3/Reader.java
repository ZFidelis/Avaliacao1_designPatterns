package Questao3;

public class Reader implements IObserver {
    private String name;

    public Reader(String name) {
        this.name = name;
    }

    @Override
    public void update(String newsTitle, String topic) {
        System.out.println("O Leitor [" + name + "] foi notificado da noticia [" + newsTitle + "] referente ao topico [" + topic + "]");
    }
    
}
