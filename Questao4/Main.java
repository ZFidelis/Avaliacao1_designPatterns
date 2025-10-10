package Questao4;

public class Main {
    public static void main(String[] args) {
        IReport report = new BaseReport();
        System.out.println("1. Etapa: " + report.reportContent());

        report = new StatisticsDecorator(report);
        System.out.println("2. Etapa: " + report.reportContent());

        report = new PdfDecorator(report);
        System.out.println("3. Etapa: " + report.reportContent());
    }
}
