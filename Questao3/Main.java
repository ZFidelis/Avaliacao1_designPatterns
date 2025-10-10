package Questao3;

public class Main {
    public static void main(String[] args) {
        TopicNews sport = new TopicNews("Esportes");
        TopicNews tech = new TopicNews("Tecnologia");

        Reader jeremias = new Reader("Jeremias"); 
        Reader jefferson = new Reader("Jefferson"); 

        sport.register(jefferson);
        tech.register(jefferson);

        tech.register(jeremias);

        sport.publishNews("Santos x Demonios resulta em vitória do lado da casa!");
        tech.publishNews("Se tu deu npm install em um dia aí de Setembro, tu pode ter sido hackeado!");
    }
}
