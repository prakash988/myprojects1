package com.bcpraha.prj.psafs.bl.facade.bonus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;

/**
 * <p>
 * Title: {@link BCcBonusStateResolver}
 * </p>
 * <p>
 * Description: bonus state resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/29/2021 9:28 PM
 */
@Component
public class BCcBonusStateResolver {

	/**
	 * Resolves available bonus states
	 *
	 * @param aBonusEO the bonus EO
	 * @param aBonusOwnerAreaId the identifier of the bonus owner area
	 * @return the list of available bonus states
	 */
	public List<BCnBonusState> resolveAvailableBonusStateList(BCcBonusEO aBonusEO, BCcDataId aBonusOwnerAreaId) {

		BCnBonusState bonusState = aBonusEO != null ? aBonusEO.getBonusState() : null;

		List<BCnBonusState> bonusStateList = new ArrayList<>();
		if (bonusState == null) {
			append(bonusStateList, BCnBonusState.IN_PROCESS);
		}
		else if (BCnBonusState.IN_PROCESS.equals(bonusState)) {
			append(bonusStateList, BCnBonusState.IN_PROCESS, BCnBonusState.CANCELLED);

			boolean isReleasedStateSupported = resolveIsReleasedStateSupported(aBonusEO, aBonusOwnerAreaId);
			if (isReleasedStateSupported) {
				append(
						bonusStateList,
						BCnBonusState.RELEASED);
			}
		}
		else {
			append(bonusStateList, bonusState);
		}

		return bonusStateList;
	}

	private boolean resolveIsReleasedStateSupported(BCcBonusEO aBonusEO, BCcDataId aBonusOwnerAreaId) {

		if (aBonusEO == null) {
			return false;
		}

		BCnBonusState bonusState = aBonusEO.getBonusState();

		if (BCnBonusState.IN_PROCESS.equals(bonusState)
				&& aBonusOwnerAreaId != null
				&& !aBonusEO.getBonusCustomerCollection().isEmpty()
				&& !aBonusEO.getBonusProtocolCollection().isEmpty()
				&& !aBonusEO.getBonusLevelCollection().isEmpty()
				&& aBonusEO.getBonusPaymentScheduleType() != null
				&& aBonusEO.getBonusPaymentRecipientType() != null
				&& aBonusEO.getBonusCalculationType() != null
				&& aBonusEO.getTotalTargetVolume() != null
				&& (aBonusEO.getPricePerCar() != null
				|| BCnBonusCalculationType.AMOUNT_PER_CAR.equals(aBonusEO.getBonusCalculationType())
				|| BCnBonusCalculationType.AMOUNT_PER_THRESHOLD.equals(aBonusEO.getBonusCalculationType()))) {
			return true;
		}

		return false;
	}

	/**
	 * Appends bonus states
	 *
	 * @param aAvailableBonusStateList The list of available bonus states
	 * @param aBonusStates Array of bonus states to be appended
	 */
	private static void append(
			List<BCnBonusState> aAvailableBonusStateList,
			BCnBonusState... aBonusStates) {

		if (aBonusStates == null) {
			return;
		}

		Collections.addAll(aAvailableBonusStateList, aBonusStates);
	}
}
