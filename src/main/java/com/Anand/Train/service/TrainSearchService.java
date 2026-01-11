package com.Anand.Train.service;


import com.Anand.Train.entity.TrainSchedule;
import com.Anand.Train.repository.TrainScheduleRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainSearchService {

	private TrainScheduleRepo trainScheduleRepo;

	public TrainSearchService(TrainScheduleRepo trainScheduleRepo){
		this.trainScheduleRepo=trainScheduleRepo;
	}

	public List<TrainSchedule> findTrainByStationCode ( String sourceCode , String destinationCode ) {
		return trainScheduleRepo.
				findBySource_StationCodeAndDestination_StationCode(sourceCode,destinationCode);
	}

	public List<TrainSchedule> findTrainByStationName ( String sourceName , String destinationName ) {
		return trainScheduleRepo.
				findBySource_StationNameAndDestination_StationName(sourceName,destinationName);

	}
}
