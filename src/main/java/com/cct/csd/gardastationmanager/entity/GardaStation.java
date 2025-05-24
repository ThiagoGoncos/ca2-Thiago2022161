package com.cct.csd.gardastationmanager.entity;

import jakarta.persistence.*;

// This class maps to the "garda_stations" table in the database
@Entity
@Table(name = "garda_stations")
public class GardaStation {

    // Primary key, auto-incremented
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Custom column name for this field and it's required (not null)
    @Column(name = "station_name", nullable = false)
    private String stationName;

    // Other station details (will use default column names)
    private String address;
    private String district;
    private String county;
    private String phone;
    private Double latitude;
    private Double longitude;

    // Empty constructor required by JPA
    public GardaStation() {}

    // Constructor used when creating a new station with all fields
    public GardaStation(String stationName, String address, String district, String county,
                        String phone, Double latitude, Double longitude) {
        this.stationName = stationName;
        this.address = address;
        this.district = district;
        this.county = county;
        this.phone = phone;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters and setters for each field (used by Spring/JPA)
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

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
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
}