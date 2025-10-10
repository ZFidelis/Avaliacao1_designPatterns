package Questao4;

public class StatisticsDecorator extends ReportDecorator {

    public StatisticsDecorator(IReport repo) {
        super(repo);
    }

    @Override
    public String reportContent() {
        return repo.reportContent() + ", Estatisticas";
    }
    
}
