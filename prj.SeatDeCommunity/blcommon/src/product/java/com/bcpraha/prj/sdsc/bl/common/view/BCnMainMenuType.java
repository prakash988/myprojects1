package com.bcpraha.prj.sdsc.bl.common.view;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnMainMenuType}
 * </p>
 * <p>
 * Description: Main menu type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.11.2018 14:29
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnMainMenuType {

	ADMIN("admin"),
	COMPETITION("competition"),
	COMMUNITY("community"),
	SALES("sales"),
	PARTICIPATION("participation"),
	HOME("home");

	private final String groupName;

	BCnMainMenuType(String aGroupName) {
		groupName = aGroupName;
	}

	/**
	 * @return the name of the menu group
	 */
	public String getGroupName() {
		return groupName;
	}

}
