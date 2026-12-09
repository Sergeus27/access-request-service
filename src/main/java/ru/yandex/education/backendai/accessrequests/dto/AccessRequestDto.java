package ru.yandex.education.backendai.accessrequests.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;


public class AccessRequestDto {

    // TODO 1: объяви три приватных поля:
     private UUID id;
     private String visitorName;

    @JsonProperty("visitDate")
    @JsonAlias("dateOfVisit")
     private String visitDate;

    public AccessRequestDto() {}

    // TODO 2: напиши геттеры и сеттеры для каждого поля.
    public UUID getId(){return id;}
    public void setId(UUID id){this.id=id;}
    public String getVisitorName(){return visitorName;}
    public void setVisitorName(String visitorName){this.visitorName=visitorName;}
    public String getVisitDate(){return visitDate;}
    public void setVisitDate(String visitDate){this.visitDate=visitDate;}
    // Шаблон геттера:  public Тип getXxx() { return xxx; }
    // Шаблон сеттера:  public void setXxx(Тип xxx) { this.xxx = xxx; }

    // Например, для visitorName:
    //   public String getVisitorName() { return visitorName; }
    //   public void setVisitorName(String visitorName) { this.visitorName = visitorName; }
    //
    // Сделай то же самое для id и visitDate.
}