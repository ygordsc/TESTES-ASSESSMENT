module org.infnet.testesassessment {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;
    requires org.apache.httpcomponents.client5.httpclient5;
    requires org.apache.httpcomponents.httpcore;
    requires org.apache.httpcomponents.httpclient;
    requires static lombok;

    opens org.infnet.testesassessment.ViaCEP.domain to com.google.gson;
}