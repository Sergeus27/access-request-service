package ru.yandex.education.backendai.accessrequests.dto;

import java.util.UUID;

public class AccessRequestDto {

    // TODO 1: объяви три приватных поля:
     private UUID id;
     private String visitorName;
     private String dateOfVisit;

    public AccessRequestDto() {}

    // TODO 2: напиши геттеры и сеттеры для каждого поля.
    public UUID getId(){return id;}
    public void setId(UUID id){this.id=id;}
    public String getVisitorName(){return visitorName;}
    public void setVisitorName(String visitorName){this.visitorName=visitorName;}
    public String getDateOfVisit(){return dateOfVisit;}
    public void setDateOfVisit(String dateOfVisit){this.dateOfVisit=dateOfVisit;}
    // Шаблон геттера:  public Тип getXxx() { return xxx; }
    // Шаблон сеттера:  public void setXxx(Тип xxx) { this.xxx = xxx; }

    // Например, для visitorName:
    //   public String getVisitorName() { return visitorName; }
    //   public void setVisitorName(String visitorName) { this.visitorName = visitorName; }
    //
    // Сделай то же самое для id и dateOfVisit.
}