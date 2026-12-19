package com.ty.hospitalapp.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Items {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int iid;
	private String itemName;
	private int cost;
	private int quantity;
	@ManyToOne
	@JoinColumn
	MedOrder medOrders;

	public int getIid() {
		return iid;
	}

	public void setIid(int iid) {
		this.iid = iid;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public int getCost() {
		return cost;
	}

	public void setCost(int cost) {
		this.cost = cost;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public MedOrder getMedOrders() {
		return medOrders;
	}

	public void setMedOrders(MedOrder medOrders) {
		this.medOrders = medOrders;
	}

	@Override
	public String toString() {
		return "Items [iid=" + iid + ", itemName=" + itemName + ", cost=" + cost + ", quantity=" + quantity
				+ ", medOrders=" + medOrders + "]";
	}

}
