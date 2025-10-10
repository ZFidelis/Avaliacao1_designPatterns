package Questao4;

public class PdfDecorator extends ReportDecorator {

    public PdfDecorator(IReport repo) {
        super(repo);
    }

    @Override
    public String reportContent() {
        return repo.reportContent() + ", PDF";
    }
    
}
