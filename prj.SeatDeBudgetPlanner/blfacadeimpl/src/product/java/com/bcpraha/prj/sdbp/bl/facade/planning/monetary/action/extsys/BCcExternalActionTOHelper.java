package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalBankActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalIncentiveActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys.BCigdExternalBankActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys.BCigdExternalIncentiveActionBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcExternalActionTOHelper}
 * </p>
 * <p>
 * Description: External system TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 17:10
 */
@Service
public class BCcExternalActionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCigdExternalIncentiveActionBrowseViewOTO}
	 *
	 * @param aExternalIncentiveActionBrowseViewOTO OTO to fill
	 * @param aData item list data
	 * @param aExternalIncentiveActionSummaryItemOTO external incentive action summary item
	 * @param aTotalCount total item count,
	 * @param aExternalIncentiveActionExportListPermissionLevel permission level
	 * @param aExternalActionDataUpdatingPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdExternalIncentiveActionBrowseViewOTO fillExternalIncentiveActionBrowseViewOTO(
			BCigdExternalIncentiveActionBrowseViewOTO aExternalIncentiveActionBrowseViewOTO,
			List<BCiExternalIncentiveActionItemOTO> aData,
			BCiExternalIncentiveActionItemOTO aExternalIncentiveActionSummaryItemOTO,
			Long aTotalCount,
			BCnPermissionLevel aExternalIncentiveActionExportListPermissionLevel,
			BCnPermissionLevel aExternalActionDataUpdatingPermissionLevel) {

		fillBaseDataList(aExternalIncentiveActionBrowseViewOTO, aData, aTotalCount);

		aExternalIncentiveActionBrowseViewOTO.setSummaryItem(aExternalIncentiveActionSummaryItemOTO);
		aExternalIncentiveActionBrowseViewOTO.setExternalIncentiveActionExportListPermissionLevel(
				aExternalIncentiveActionExportListPermissionLevel);
		aExternalIncentiveActionBrowseViewOTO.setExternalActionDataUpdatingPermissionLevel(aExternalActionDataUpdatingPermissionLevel);

		return aExternalIncentiveActionBrowseViewOTO;
	}

	/**
	 * Fills {@link BCigdExternalBankActionBrowseViewOTO}
	 *
	 * @param aBankActionBrowseViewOTO OTO to fill
	 * @param aData item list data
	 * @param aExternalBankActionSummaryItemOTO external bank action summary item
	 * @param aTotalCount total item count
	 * @param aExternalBankActionExportListPermissionLevel permission level
	 * @param aExternalActionDataUpdatingPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdExternalBankActionBrowseViewOTO fillExternalBankActionBrowseViewOTO(
			BCigdExternalBankActionBrowseViewOTO aBankActionBrowseViewOTO,
			List<BCiExternalBankActionItemOTO> aData,
			BCiExternalBankActionItemOTO aExternalBankActionSummaryItemOTO,
			Long aTotalCount,
			BCnPermissionLevel aExternalBankActionExportListPermissionLevel,
			BCnPermissionLevel aExternalActionDataUpdatingPermissionLevel) {

		fillBaseDataList(aBankActionBrowseViewOTO, aData, aTotalCount);

		aBankActionBrowseViewOTO.setSummaryItem(aExternalBankActionSummaryItemOTO);
		aBankActionBrowseViewOTO.setExternalBankActionExportListPermissionLevel(aExternalBankActionExportListPermissionLevel);
		aBankActionBrowseViewOTO.setExternalActionDataUpdatingPermissionLevel(aExternalActionDataUpdatingPermissionLevel);

		return aBankActionBrowseViewOTO;
	}

}
