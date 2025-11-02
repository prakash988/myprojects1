package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionStateResolver}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2023 16:42
 */
@Component
public class BCcProtocolBaseConditionStateResolver {

	/**
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @return available state list
	 */
	public List<BCnProtocolBaseConditionState> resolveAvailableProtocolBaseConditionStateList(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		BCnProtocolBaseConditionState currentState = aProtocolBaseConditionEO != null ? aProtocolBaseConditionEO.getState() : null;

		List<BCnProtocolBaseConditionState> stateList = new ArrayList<>();
		if (currentState == null) {
			append(stateList, BCnProtocolBaseConditionState.IN_PROCESS);
		}
		else if (BCnProtocolBaseConditionState.IN_PROCESS.equals(currentState)) {
			append(stateList, BCnProtocolBaseConditionState.IN_PROCESS);
			boolean isReleasedStateSupported = resolveIsReleasedStateSupported(aProtocolBaseConditionEO);
			if (isReleasedStateSupported) {
				append(stateList, BCnProtocolBaseConditionState.RELEASED);
			}
		}
		else {
			append(stateList, currentState);
		}

		return stateList;
	}

	private boolean resolveIsReleasedStateSupported(BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		if (aProtocolBaseConditionEO == null) {
			return false;
		}
		return !aProtocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().isEmpty();
	}

	private static void append(
			List<BCnProtocolBaseConditionState> aAvailableBonusStateList,
			BCnProtocolBaseConditionState... aProtocolBaseConditionStates) {

		if (aProtocolBaseConditionStates == null) {
			return;
		}

		Collections.addAll(aAvailableBonusStateList, aProtocolBaseConditionStates);
	}
}
