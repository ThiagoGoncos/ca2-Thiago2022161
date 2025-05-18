package com.cct.csd.gardastationmanager.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "garda_stations")
public class GardaStation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "station_name", nullable = false)
    private String stationName;

    private String division;

    private String address;

    private Double latitude;

    private Double longitude;

    @Column(name = "original_object_id")
    private Long originalObjectId;

    public GardaStation() {}

    public GardaStation(String stationName, String division, String address,
                        Double latitude, Double longitude, Long originalObjectId) {
        this.stationName = stationName;
        this.division = division;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.originalObjectId = originalObjectId;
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

	public String getDivision() {
		return division;
	}

	public void setDivision(String division) {
		this.division = division;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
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

	public Long getOriginalObjectId() {
		return originalObjectId;
	}

	public void setOriginalObjectId(Long originalObjectId) {
		this.originalObjectId = originalObjectId;
	}
    
}