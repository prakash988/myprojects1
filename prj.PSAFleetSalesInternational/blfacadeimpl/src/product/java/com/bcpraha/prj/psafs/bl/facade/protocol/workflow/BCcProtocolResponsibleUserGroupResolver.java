package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolResponsibleUserGroupResolver}
 * </p>
 * <p>
 * Description: Protocol responsible user group resolver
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
 * @date 28. 9. 2020 22:37:35
 */
@Component
public class BCcProtocolResponsibleUserGroupResolver {

	/**
	 * Resolves available protocol responsible user groups
	 *
	 * @param aCustomerOwnerUserEO Customer owner user EO
	 * @param aProtocolState Protocol state
	 * @return the list of available protocol responsible user groups
	 */
	public BCcProtocolResponsibleUserGroups resolveAvailableProtocolResponsibleUserGroups(
			BCcUserEO aCustomerOwnerUserEO,
			BCnProtocolState aProtocolState) {

		List<BCnProtocolResponsibleUserGroup> availableResponsibleUserGroupList = new ArrayList<>();
		BCnProtocolResponsibleUserGroup defaultResponsibleUserGroup;

		if ((aProtocolState == null)
				|| (BCnProtocolState.CREATING.equals(aProtocolState) || BCnProtocolState.IN_PROCESS.equals(aProtocolState)
				|| BCnProtocolState.WAITING_FOR_FINANCE.equals(aProtocolState)
				|| BCnProtocolState.APPROVED_BY_FINANCE.equals(aProtocolState)
				|| BCnProtocolState.DENIED_BY_FINANCE.equals(aProtocolState))) {

			defaultResponsibleUserGroup = BCnProtocolResponsibleUserGroup.OWNER;

			append(
					availableResponsibleUserGroupList,
					aCustomerOwnerUserEO,
					BCnProtocolResponsibleUserGroup.OWNER,
					BCnProtocolResponsibleUserGroup.MANAGER,
					BCnProtocolResponsibleUserGroup.BACK_OFFICER);
		}
		else if (BCnProtocolState.RELEASED.equals(aProtocolState)
				|| BCnProtocolState.ACTIVE.equals(aProtocolState)
				|| BCnProtocolState.EXPIRED.equals(aProtocolState)
				|| BCnProtocolState.REFUSED.equals(aProtocolState)
				|| BCnProtocolState.CANCELED.equals(aProtocolState)) {
			defaultResponsibleUserGroup = null;
		}
		else {
			throw new IllegalArgumentException("Unknown protocol state [" + aProtocolState + "]!");
		}

		if (!availableResponsibleUserGroupList.contains(defaultResponsibleUserGroup)) {
			defaultResponsibleUserGroup = null;
		}

		return new BCcProtocolResponsibleUserGroups(availableResponsibleUserGroupList, defaultResponsibleUserGroup);
	}

	/**
	 * Appends responsible user groups
	 *
	 * @param aAvailableResponsibleUserGroupList The list of available responsible user groups
	 * @param aCustomerOwnerUserEO Customer owner user EO
	 * @param aResponsibleUserGroups Array of responsible user groups
	 */
	private void append(
			List<BCnProtocolResponsibleUserGroup> aAvailableResponsibleUserGroupList,
			BCcUserEO aCustomerOwnerUserEO,
			BCnProtocolResponsibleUserGroup... aResponsibleUserGroups) {

		if (aResponsibleUserGroups == null) {
			return;
		}

		for (BCnProtocolResponsibleUserGroup responsibleUserGroup : aResponsibleUserGroups) {
			boolean validUserGroup;

			if (BCnProtocolResponsibleUserGroup.OWNER.equals(responsibleUserGroup)) {
				validUserGroup = aCustomerOwnerUserEO != null;
			}
			else {
				validUserGroup = true;
			}

			if (validUserGroup) {
				aAvailableResponsibleUserGroupList.add(responsibleUserGroup);
			}
		}
	}

}
