package com.cct.csd.gardastationmanager.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "garda_stations") 
public class GardaStation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @Column(name = "station_name", nullable = false, length = 200)
    private String stationName; 

    @Column(name = "address", length = 255)
    private String address; 
    
    @Column(name = "district", length = 100)
    private String district; 

    @Column(name = "county", length = 100)
    private String county; 

    @Column(name = "phone_number", length = 50)
    private String phoneNumber; 

    @Column(name = "latitude")
    private Double latitude; 

    @Column(name = "longitude")
    private Double longitude; 

    public GardaStation() {
    }

    public GardaStation(String stationName, String address, String district, String county, String phoneNumber, Double latitude, Double longitude) {
        this.stationName = stationName;
        this.address = address;
        this.district = district;
        this.county = county;
        this.phoneNumber = phoneNumber;
        this.latitude = latitude;
        this.longitude = longitude;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getCounty() {
		return county;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public Double getLatitude() {
		return latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}
	
	 @Override
	    public String toString() {
	        return "GardaStation{" +
	               "id=" + id +
	               ", stationName='" + stationName + '\'' +
	               ", address='" + address + '\'' +
	               ", district='" + district + '\'' +
	               ", county='" + county + '\'' +
	               ", phoneNumber='" + phoneNumber + '\'' +
	               ", latitude=" + latitude +
	               ", longitude=" + longitude +
	               '}';
	    }
}
