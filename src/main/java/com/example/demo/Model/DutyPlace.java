package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DutyPlace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer dutyPlaceId;

    private String dutyPlaceType;
    private String dutyPlaceName;
    private String dutyPlaceAddress;
    

    public DutyPlace() {}

    public DutyPlace(String dutyPlaceType, String dutyPlaceName, String dutyPlaceAddress) {
        this.dutyPlaceType = dutyPlaceType;
        this.dutyPlaceName = dutyPlaceName;
        this.dutyPlaceAddress = dutyPlaceAddress;
    }

    public void setId(Integer dutyPlaceId) {
        this.dutyPlaceId = dutyPlaceId;
    }

    public void setDutyPlaceType(String dutyPlaceType) {
        this.dutyPlaceType = dutyPlaceType;
    }

    public void setDutyPlaceName(String dutyPlaceName) {
        this.dutyPlaceName = dutyPlaceName;
    }

    public void setDutyPlaceAddress(String dutyPlaceAddress) {
        this.dutyPlaceAddress = dutyPlaceAddress;
    }

    public Integer getDutyPlaceId() {
        return dutyPlaceId;
    }

    public String getDutyPlaceType() {
        return dutyPlaceType;
    }

    public String getDutyPlaceName() {
        return dutyPlaceName;
    }

    public String getDutyPlaceAddress() {
        return dutyPlaceAddress;
    }
}
