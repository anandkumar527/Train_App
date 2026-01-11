package com.Anand.Train.service;


import com.Anand.Train.entity.Train;
import com.Anand.Train.repository.TrainRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainService {

	private TrainRepo trainRepo;

	public TrainService (TrainRepo trainRepo){
		this.trainRepo=trainRepo;
	}

	public List <Train> getAllTrains(){
		return trainRepo.findAll ();
	}

	public Train addTrain(Train train){
		return trainRepo.save(train);
	}
}
