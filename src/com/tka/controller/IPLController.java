package com.tka.controller;

import java.util.List;

import com.tka.entity.Player;
import com.tka.service.IPLService;

public class IPLController {

	private IPLService iplservice = null;

	public List<Player> getAllPlayers() {

		iplservice = new IPLService();

		System.out.println("In IPLController.getAllPlayers method");

		List<Player> allplayers_list = iplservice.getAllPlayers();
		return allplayers_list;
	}

	public List<Player> getAllPlayers(String tn) {
		
		iplservice = new IPLService();
		
		List<Player> allplayers_list = iplservice.getAllPlayers(tn);
		return allplayers_list;
	}

}
