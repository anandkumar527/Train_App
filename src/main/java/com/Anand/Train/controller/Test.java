package com.Anand.Train.controller;

import com.Anand.Train.entity.Station;
import com.Anand.Train.entity.Train;
import com.Anand.Train.entity.TrainSchedule;
import com.Anand.Train.repository.StationRepo;
import com.Anand.Train.repository.TrainRepo;
import com.Anand.Train.repository.TrainScheduleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/test")
public class Test {

	@Autowired
	StationRepo stationRepo;

	@Autowired
	TrainRepo trainRepo;

	@Autowired
	TrainScheduleRepo trainScheduleRepo;

	@GetMapping
	public void test(){
		// ---------- Stations ----------
		Station patna   = new Station(1, "Patna", "PNB");
		Station mumbai  = new Station(2, "Mumbai Central", "CTS");
		Station kolkata = new Station(3, "Kolkata", "KOAA");
		Station jaipur  = new Station(4, "Jaipur Raj", "JPR");
		Station ranchi  = new Station(5, "Ranchi", "RNC");
		Station delhi   = new Station(6, "New Delhi", "NDLS");

		stationRepo.saveAll (
				List.of (patna,mumbai,kolkata,jaipur,ranchi)
		);

		// ---------- Trains ----------
		Train rajdhani  = new Train(null, "Rajdhani Express", "12604", null);
		Train shatabdi  = new Train(null, "Shatabdi Express", "12009", null);
		Train duronto   = new Train(null, "Duronto Express", "12245", null);
		Train vandeBharat = new Train(null, "Vande Bharat Express", "22436", null);
		Train garibRath = new Train(null, "Garib Rath Express", "12909", null);
		Train janShatabdi = new Train(null, "Jan Shatabdi Express", "12055", null);
		Train tejas     = new Train(null, "Tejas Express", "22119", null);
		Train samparkKranti = new Train(null, "Sampark Kranti Express", "12649", null);
		Train humsafar  = new Train(null, "Humsafar Express", "22913", null);
		Train mahamana  = new Train(null, "Mahamana Express", "22417", null);


		trainRepo.saveAll(
				List.of(rajdhani, shatabdi, duronto, vandeBharat, garibRath, janShatabdi, tejas, samparkKranti, humsafar, mahamana)
		);

		// ---------- Train Schedules ----------
		TrainSchedule ts1  = new TrainSchedule(null, rajdhani, patna, delhi, "06:00", "14:00");
		TrainSchedule ts2  = new TrainSchedule(null, rajdhani, delhi, mumbai, "15:00", "22:00");

		TrainSchedule ts3  = new TrainSchedule(null, shatabdi, patna, jaipur, "07:00", "13:00");
		TrainSchedule ts4  = new TrainSchedule(null, shatabdi, jaipur, delhi, "13:30", "18:00");

		TrainSchedule ts5  = new TrainSchedule(null, duronto, mumbai, kolkata, "20:00", "06:00");

		TrainSchedule ts6  = new TrainSchedule(null, vandeBharat, patna, ranchi, "08:00", "11:00");
		TrainSchedule ts7  = new TrainSchedule(null, vandeBharat, ranchi, kolkata, "11:30", "15:30");

		TrainSchedule ts8  = new TrainSchedule(null, garibRath, patna, delhi, "16:00", "06:00");

		TrainSchedule ts9  = new TrainSchedule(null, janShatabdi, ranchi, patna, "09:00", "13:00");

		TrainSchedule ts10 = new TrainSchedule(null, tejas, mumbai, jaipur, "05:30", "14:00");

		TrainSchedule ts11 = new TrainSchedule(null, samparkKranti, kolkata, delhi, "18:00", "10:00");

		TrainSchedule ts12 = new TrainSchedule(null, humsafar, delhi, mumbai, "21:00", "12:00");

		TrainSchedule ts13 = new TrainSchedule(null, mahamana, patna, kolkata, "06:30", "13:30");

		trainScheduleRepo.saveAll(
				List.of(ts1, ts2, ts3, ts4, ts5, ts6, ts7, ts8, ts9, ts10, ts11, ts12, ts13)
		);

		System.out.println ("Data inserted in Database.......");
	}
}
