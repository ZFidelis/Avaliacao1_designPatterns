package Questao4;

public abstract class ReportDecorator implements IReport {
    protected IReport repo;

    public ReportDecorator(IReport repo) {
        this.repo = repo;
    }
}
