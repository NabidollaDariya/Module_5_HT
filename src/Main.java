public class Main {

    static class ConfigurationManager {
        private static ConfigurationManager instance;
        private String setting;

        private ConfigurationManager() { }

        public static ConfigurationManager getInstance() {
            if (instance == null) {
                instance = new ConfigurationManager();
            }
            return instance;
        }

        public void setSetting(String value) {
            this.setting = value;
        }

        public String getSetting() {
            return setting;
        }
    }

    static class Report {
        String header;
        String content;
        String footer;

        public String toString() {
            return header + "\n" + content + "\n" + footer;
        }
    }

    interface ReportBuilder {
        void setHeader(String h);
        void setContent(String c);
        void setFooter(String f);
        Report getReport();
    }

    static class TextReportBuilder implements ReportBuilder {
        Report report = new Report();
        public void setHeader(String h) { report.header = h; }
        public void setContent(String c) { report.content = c; }
        public void setFooter(String f) { report.footer = f; }
        public Report getReport() { return report; }
    }

    static class ReportDirector {
        public Report makeReport(ReportBuilder builder, String h, String c, String f) {
            builder.setHeader(h);
            builder.setContent(c);
            builder.setFooter(f);
            return builder.getReport();
        }
    }

    static class Product implements Cloneable {
        String name;
        int quantity;

        Product(String n, int q) { name = n; quantity = q; }

        public Product clone() {
            return new Product(name, quantity);
        }
    }

    static class Order implements Cloneable {
        Product product;
        String payment;

        public Order clone() {
            Order copy = new Order();
            copy.product = product.clone();
            copy.payment = payment;
            return copy;
        }
    }

    public static void main(String[] args) {

        ConfigurationManager c1 = ConfigurationManager.getInstance();
        c1.setSetting("Dark Mode");
        ConfigurationManager c2 = ConfigurationManager.getInstance();
        System.out.println("Singleton: " + (c1 == c2));
        System.out.println("Setting: " + c2.getSetting());


        ReportDirector director = new ReportDirector();
        Report report = director.makeReport(new TextReportBuilder(),
                "Header", "Content", "Footer");
        System.out.println("\nReport:\n" + report);


        Order order1 = new Order();
        order1.product = new Product("Laptop", 1);
        order1.payment = "Card";

        Order order2 = order1.clone();
        order2.product.quantity = 2;

        System.out.println("\nOriginal quantity: " + order1.product.quantity);
        System.out.println("Cloned quantity: " + order2.product.quantity);
    }
}
