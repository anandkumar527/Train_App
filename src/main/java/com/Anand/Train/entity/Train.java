package com.Anand.Train.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "train")
public class Train {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String trainName;

	private String trainNumber;

	@OneToMany(mappedBy = "train",cascade =CascadeType.ALL,fetch =FetchType.LAZY)
	@JsonManagedReference
	private List <TrainSchedule> schedules;

	public Train(){

	}


	public Train ( Long id , String trainName , String trainNumber , List <TrainSchedule> schedules   ) {
		this.id = id;
		this.trainName = trainName;
		this.trainNumber = trainNumber;
		this.schedules = schedules;
	}

	public long getId () {
		return id;
	}

	public void setId ( long id ) {
		this.id = id;
	}

	public String getTrainName () {
		return trainName;
	}

	public void setTrainName ( String trainName ) {
		this.trainName = trainName;
	}

	public String getTrainNumber () {
		return trainNumber;
	}

	public void setTrainNumber ( String trainNumber ) {
		this.trainNumber = trainNumber;
	}

	public List <TrainSchedule> getSchedules () {
		return schedules;
	}

	public void setSchedules ( List <TrainSchedule> schedules ) {
		this.schedules = schedules;
	}
}
