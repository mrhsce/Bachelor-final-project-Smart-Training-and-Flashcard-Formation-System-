package com.iust.staf.main.model.items;

import com.iust.staf.helper.simple.Helper;

public class NavDrawerItem {
	
	public 	String 	title;
	public 	int 	icon;

	public NavDrawerItem(int titleId, int icon){
		this.title = Helper.getContext().getString(titleId);
		this.icon = icon;
	}
}
