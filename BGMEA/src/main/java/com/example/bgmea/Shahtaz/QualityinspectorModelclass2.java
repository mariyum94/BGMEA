package com.example.bgmea.Shahtaz;

import java.io.Serializable;
import java.time.LocalDate;

public class QualityinspectorModelclass2 implements Serializable {

    private String batchId;
    private String name;
    private LocalDate date;
    private String status;

    public QualityinspectorModelclass2(String batchId, String name, LocalDate date, String status) {
        this.batchId = batchId;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public String getBatchId() {
        return batchId;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "QualityinspectorModelclass2{" +
                "batchId='" + batchId + '\'' +
                ", name='" + name + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                '}';
    }
}