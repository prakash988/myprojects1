package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCcProtocolStateResolver}
 * </p>
 * <p>
 * Description: Protocol state resolver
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
 * @date 28. 9. 2020 21:21:35
 */
@Component
public class BCcProtocolStateResolver {

	/**
	 * Resolves available protocol states
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO the customer
	 * @param aProtocolEO the protocol EO
	 * @param aOverlappingProtocolExists Indicates whether any overlapping customer contract
	 * 		exists or not
	 * 		not
	 * @param aMasterCustomerExists Indicates whether master customer exists or not
	 * @return the list of available protocol states
	 */
	public List<BCnProtocolState> resolveAvailableProtocolStateList(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCcProtocolEO aProtocolEO,
			boolean aOverlappingProtocolExists,
			boolean aMasterCustomerExists) {

		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		BCnProtocolState protocolState = aProtocolEO == null ? BCnProtocolState.CREATING : aProtocolEO.getProtocolState();

		boolean owner;
		boolean manager;
		boolean backOffice = BCnUserRole.NATIONAL_BACK_OFFICE.equals(userRole);

		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			owner = BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER.equals(userRole);
			manager =
					BCnUserRole.SUPERVISOR.equals(userRole) || BCnUserRole.INTERNATIONAL_POA.equals(userRole) || BCnUserRole.NATIONAL_POA.equals(
							userRole) || BCnUserRole.NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER.equals(userRole);
		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			owner = BCnUserRole.NATIONAL_ZONE_MANAGER.equals(userRole);
			manager =
					BCnUserRole.SUPERVISOR.equals(userRole) || BCnUserRole.INTERNATIONAL_POA.equals(userRole) || BCnUserRole.NATIONAL_POA.equals(
							userRole) || BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER.equals(userRole);
		}
		else {
			throw new IllegalStateException("Unsupported customer care type [" + customerCareType + "]!");
		}

		List<BCnProtocolState> availableProtocolStateList = new ArrayList<>();
		if (!owner && !manager && !backOffice) {
			availableProtocolStateList.add(protocolState);
			return availableProtocolStateList;
		}

		if ((protocolState == null) || (BCnProtocolState.CREATING.equals(protocolState))) {
			append(
					availableProtocolStateList,
					BCnProtocolState.IN_PROCESS);
		}
		else if (BCnProtocolState.IN_PROCESS.equals(protocolState) || BCnProtocolState.APPROVED_BY_FINANCE.equals(protocolState)) {
			append(
					availableProtocolStateList,
					protocolState);

			boolean releaseStateSupported = resolveIsReleaseStateSupported(aProtocolEO);
			if (releaseStateSupported) {
				append(availableProtocolStateList, BCnProtocolState.RELEASED);
			}

			append(
					availableProtocolStateList,
					BCnProtocolState.CANCELED);
		}
		else if (BCnProtocolState.WAITING_FOR_FINANCE.equals(protocolState) || BCnProtocolState.DENIED_BY_FINANCE.equals(protocolState)) {
			append(
					availableProtocolStateList,
					protocolState,
					BCnProtocolState.CANCELED);
		}
		else if (BCnProtocolState.RELEASED.equals(protocolState)
				|| BCnProtocolState.ACTIVE.equals(protocolState)
				|| BCnProtocolState.EXPIRED.equals(protocolState)) {
			append(
					availableProtocolStateList,
					protocolState);
			if (aProtocolEO.getOriginType().isMigration()) {
				append(
						availableProtocolStateList,
						BCnProtocolState.CANCELED);
			}
		}
		else if (BCnProtocolState.REFUSED.equals(protocolState)) {
			append(availableProtocolStateList, protocolState);
		}
		else if (BCnProtocolState.CANCELED.equals(protocolState)) {
			append(availableProtocolStateList, protocolState);
		}
		else {
			throw new IllegalArgumentException("Unsupported protocol state [" + protocolState + "]!");
		}

		return availableProtocolStateList.stream().distinct().sorted(Comparator.naturalOrder()).collect(Collectors.toList());
	}

	/**
	 * Resolves whether the protocol can be released
	 *
	 * @param aProtocolEO the protocol
	 * @return true if the protocol can be released
	 */
	private boolean resolveIsReleaseStateSupported(BCcProtocolEO aProtocolEO) {
		if (aProtocolEO == null) {
			return false;
		}

		return aProtocolEO.getProtocolCarModelCollection().stream().anyMatch(e -> !e.isDeleted());
	}

	/**
	 * Appends protocol states
	 *
	 * @param aAvailableProtocolStateList The list of available protocol states
	 * @param aProtocolStates Array of protocol states to be appended
	 */
	private static void append(
			List<BCnProtocolState> aAvailableProtocolStateList,
			BCnProtocolState... aProtocolStates) {

		if (aProtocolStates == null) {
			return;
		}

		Collections.addAll(aAvailableProtocolStateList, aProtocolStates);
	}

}
