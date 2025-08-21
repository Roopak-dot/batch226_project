package com.tka.service;

import java.util.ArrayList;
import java.util.List;

import com.tka.dao.IPLDao;
import com.tka.entity.Player;

public class IPLService {

	private IPLDao ipldao = null;

	public List<Player> getAllPlayers() {
		System.out.println("In IPLService.getAllPlayers method");

		ipldao = new IPLDao();
		List<Player> allplayers_list = ipldao.getAllPlayers();
		return allplayers_list;
	}

	public List<Player> getAllPlayers(String tn) {
		
		List<Player> smalllist = new ArrayList<>();
		List<Player> allplayers = this.getAllPlayers();
		
		for(Player player : allplayers) {
			if(player.getTname().equalsIgnoreCase(tn)) {
				smalllist.add(player);
			}
		}
		return smalllist;
	}

}
