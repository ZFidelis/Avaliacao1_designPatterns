package Questao4;

public class AnalyticsDecorator extends ReportDecorator {

    public AnalyticsDecorator(IReport repo) {
        super(repo);
    }

    @Override
    public String reportContent() {
        return repo.reportContent() + ", Gráficos";
    }
    
}
