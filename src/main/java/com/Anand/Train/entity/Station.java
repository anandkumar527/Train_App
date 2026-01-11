package com.Anand.Train.entity;


import com.Anand.Train.controller.Test;
import jakarta.persistence.*;

@Entity
@Table (name = "stations")

public class Station extends Test {



	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private long id;

	private String stationName;

	private String stationCode;

	public Station(){

	}

	public Station ( long id , String stationName , String stationCode ) {
		this.id = id;
		this.stationName = stationName;
		this.stationCode = stationCode;
	}


	public long getId () {
		return id;
	}

	public void setId ( long id ) {
		this.id = id;
	}

	public String getStationName () {
		return stationName;
	}

	public void setStationName ( String stationName ) {
		this.stationName = stationName;
	}

	public String getStationCode () {
		return stationCode;
	}

	public void setStationCode ( String stationCode ) {
		this.stationCode = stationCode;
	}
}
