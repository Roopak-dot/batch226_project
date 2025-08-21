package com.tka.user;

import java.util.List;

import com.tka.controller.IPLController;
import com.tka.entity.Player;

public class IPLUser {

	public static void main(String[] args) {
		
		System.out.println("Welcome to IPL User Management System");
		System.out.println("In IPLUser class");
		
		IPLController iplcontroller = new IPLController();
		//List<Player> allplayers_list = iplcontroller.getAllPlayers();
		List<Player> allplayers_list1 = iplcontroller.getAllPlayers("csk");
		
		System.out.println("All player list: \n" +allplayers_list1);
		System.out.println("End of IPLUser class main method");
	}

}
