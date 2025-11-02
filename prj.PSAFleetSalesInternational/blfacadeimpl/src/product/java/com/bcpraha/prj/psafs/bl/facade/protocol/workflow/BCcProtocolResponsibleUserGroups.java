package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;

/**
 * <p>
 * Title: {@link BCcProtocolResponsibleUserGroups}
 * </p>
 * <p>
 * Description: Protocol responsible user groups
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 28. 9. 2020 22:27:42
 */
public class BCcProtocolResponsibleUserGroups {

	private final List<BCnProtocolResponsibleUserGroup> availableResponsibleUserGroupList;
	private final BCnProtocolResponsibleUserGroup defaultResponsibleUserGroup;

	/**
	 * Constructs {@link BCcProtocolResponsibleUserGroups}
	 *
	 * @param aAvailableResponsibleUserGroupList The list of available responsible user groups
	 * @param aDefaultResponsibleUserGroup The default responsible user group
	 */
	public BCcProtocolResponsibleUserGroups(
			List<BCnProtocolResponsibleUserGroup> aAvailableResponsibleUserGroupList,
			BCnProtocolResponsibleUserGroup aDefaultResponsibleUserGroup) {
		super();
		availableResponsibleUserGroupList = aAvailableResponsibleUserGroupList;
		defaultResponsibleUserGroup = aDefaultResponsibleUserGroup;
	}

	/**
	 * @return the availableResponsibleUserGroupList
	 */
	public List<BCnProtocolResponsibleUserGroup> getAvailableResponsibleUserGroupList() {
		return availableResponsibleUserGroupList;
	}

	/**
	 * @return the defaultResponsibleUserGroup
	 */
	public BCnProtocolResponsibleUserGroup getDefaultResponsibleUserGroup() {
		return defaultResponsibleUserGroup;
	}

}
