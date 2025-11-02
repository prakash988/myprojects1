package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalStateResolver}
 * </p>
 * <p>
 * Description: Financial Approval State Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 6/20/2022 8:24 PM
 */
@Component
public class BCcFinancialApprovalStateResolver {

	/**
	 * Resolves available bonus states
	 *
	 * @param aFinancialApprovalEO financial approval EO
	 * @return the list of available bonus states
	 */
	public List<BCnFinancialApprovalState> resolveAvailableFinancialApprovalStateList(BCcFinancialApprovalEO aFinancialApprovalEO) {

		BCnFinancialApprovalState financialApprovalState =
				aFinancialApprovalEO != null ? aFinancialApprovalEO.getFinancialApprovalState() : null;

		List<BCnFinancialApprovalState> financialApprovalStateList = new ArrayList<>();
		if (financialApprovalState == null) {
			append(financialApprovalStateList, BCnFinancialApprovalState.IN_PROCESS);
		}
		else if (BCnFinancialApprovalState.IN_PROCESS.equals(financialApprovalState)) {
			append(financialApprovalStateList, BCnFinancialApprovalState.IN_PROCESS, BCnFinancialApprovalState.CANCELED);

			boolean isRunningStateSupported = resolveIsRunningStateSupported(aFinancialApprovalEO);
			if (isRunningStateSupported) {
				append(
						financialApprovalStateList,
						BCnFinancialApprovalState.RUNNING);
			}
		}
		else if (BCnFinancialApprovalState.RUNNING.equals(financialApprovalState)) {
			append(
					financialApprovalStateList,
					BCnFinancialApprovalState.CANCELED);
		}
		else if (BCnFinancialApprovalState.APPROVED.equals(financialApprovalState)) {
			append(
					financialApprovalStateList,
					BCnFinancialApprovalState.WON,
					BCnFinancialApprovalState.LOST);
		}
		else {
			append(financialApprovalStateList, financialApprovalState);
		}

		return financialApprovalStateList;
	}

	private boolean resolveIsRunningStateSupported(BCcFinancialApprovalEO aFinancialApprovalEO) {

		if (aFinancialApprovalEO == null) {
			return false;
		}

		boolean dealerSheetExist = aFinancialApprovalEO.getFinancialApprovalDocumentCollection().stream()
				.anyMatch(e -> e.getFinancialApprovalDocumentType().isDealSheet());
		return dealerSheetExist;
	}

	/**
	 * Appends financial approval states
	 *
	 * @param aAvailableFinancialApprovalStateList The list of available financial approval states
	 * @param aBonusStates Array of financial approval states to be appended
	 */
	private static void append(
			List<BCnFinancialApprovalState> aAvailableFinancialApprovalStateList,
			BCnFinancialApprovalState... aBonusStates) {

		if (aBonusStates == null) {
			return;
		}

		Collections.addAll(aAvailableFinancialApprovalStateList, aBonusStates);
	}
}
