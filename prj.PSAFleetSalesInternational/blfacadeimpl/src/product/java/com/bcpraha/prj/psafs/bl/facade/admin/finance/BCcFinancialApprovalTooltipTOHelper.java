package com.bcpraha.prj.psafs.bl.facade.admin.finance;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.tooltip.BCiFinancialApprovalTooltipItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiFinancialApprovalTooltipBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiFinancialApprovalTooltipDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCigdFinancialApprovalTooltipBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCigdFinancialApprovalTooltipDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTooltipEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTooltipTOHelper}
 * </p>
 * <p>
 * Description: Financial Approval Field Tooltip TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.08.2022 14:58
 */
@Service
public class BCcFinancialApprovalTooltipTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiFinancialApprovalTooltipBrowseViewOTO}
	 *
	 * @param aFinancialApprovalTooltipBrowseViewOTO OTO to fill
	 * @param aFinancialApprovalTooltipItemList The financial approval tooltip item list
	 * @param aFinancialApprovalTooltipItemCount the financial approval tooltip total count
	 * @param aFinancialApprovalTooltipCreationPermissionLevel the permission level
	 * @param aFinancialApprovalTooltipListExportPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalTooltipBrowseViewOTO fillFinancialApprovalTooltipBrowseViewOTO(
			BCigdFinancialApprovalTooltipBrowseViewOTO aFinancialApprovalTooltipBrowseViewOTO,
			List<BCiFinancialApprovalTooltipItemOTO> aFinancialApprovalTooltipItemList,
			Long aFinancialApprovalTooltipItemCount,
			BCnPermissionLevel aFinancialApprovalTooltipCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTooltipListExportPermissionLevel) {

		fillBaseDataList(
				aFinancialApprovalTooltipBrowseViewOTO,
				aFinancialApprovalTooltipItemList,
				aFinancialApprovalTooltipItemCount);

		aFinancialApprovalTooltipBrowseViewOTO.setFinancialApprovalTooltipCreationPermissionLevel(
				aFinancialApprovalTooltipCreationPermissionLevel);
		aFinancialApprovalTooltipBrowseViewOTO.setFinancialApprovalTooltipListExportPermissionLevel(
				aFinancialApprovalTooltipListExportPermissionLevel);

		return aFinancialApprovalTooltipBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalTooltipDetailOTO}
	 *
	 * @param aFinancialApprovalTooltipDetailOTO OTO to fill
	 * @param aFinancialApprovalTooltipEO the source data
	 * @param aFinancialApprovalTooltipModificationPermissionLevel the permission level
	 * @param aFinancialApprovalTooltipDeletionPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalTooltipDetailOTO fillFinancialApprovalTooltipDetailOTO(
			BCigdFinancialApprovalTooltipDetailOTO aFinancialApprovalTooltipDetailOTO,
			BCcFinancialApprovalTooltipEO aFinancialApprovalTooltipEO,
			BCnPermissionLevel aFinancialApprovalTooltipModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTooltipDeletionPermissionLevel) {

		aFinancialApprovalTooltipDetailOTO.setFinancialApprovalTooltipId(aFinancialApprovalTooltipEO.getFinancialApprovalTooltipId());
		aFinancialApprovalTooltipDetailOTO.setFinancialApprovalFieldType(aFinancialApprovalTooltipEO.getFinancialApprovalFieldType());
		aFinancialApprovalTooltipDetailOTO.setTooltip(aFinancialApprovalTooltipEO.getTooltip());
		aFinancialApprovalTooltipDetailOTO.setCreatedByUserName(resolveDisplayName(aFinancialApprovalTooltipEO.getCreatedBy()));
		aFinancialApprovalTooltipDetailOTO.setCreatedAt(aFinancialApprovalTooltipEO.getCreatedAt());
		aFinancialApprovalTooltipDetailOTO.setChangedByUserName(resolveDisplayName(aFinancialApprovalTooltipEO.getChangedBy()));
		aFinancialApprovalTooltipDetailOTO.setChangedAt(aFinancialApprovalTooltipEO.getChangedAt());

		aFinancialApprovalTooltipDetailOTO.setFinancialApprovalTooltipModificationPermissionLevel(
				aFinancialApprovalTooltipModificationPermissionLevel);
		aFinancialApprovalTooltipDetailOTO.setFinancialApprovalTooltipDeletionPermissionLevel(
				aFinancialApprovalTooltipDeletionPermissionLevel);

		aFinancialApprovalTooltipDetailOTO.setChangeTimestamp(aFinancialApprovalTooltipEO.getChangeTimestamp());

		return aFinancialApprovalTooltipDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalTooltipDetailOTO}
	 *
	 * @param aFinancialApprovalTooltipDetailOTO OTO to fill
	 * @param aFinancialApprovalTooltipModificationPermissionLevel the permission level
	 * @param aFinancialApprovalTooltipDeletionPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalTooltipDetailOTO fillFinancialApprovalTooltipDetailOTOForNew(
			BCigdFinancialApprovalTooltipDetailOTO aFinancialApprovalTooltipDetailOTO,
			BCnPermissionLevel aFinancialApprovalTooltipModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTooltipDeletionPermissionLevel) {

		aFinancialApprovalTooltipDetailOTO.setFinancialApprovalTooltipId(null);
		aFinancialApprovalTooltipDetailOTO.setFinancialApprovalFieldType(null);
		aFinancialApprovalTooltipDetailOTO.setTooltip(null);
		aFinancialApprovalTooltipDetailOTO.setCreatedByUserName(null);
		aFinancialApprovalTooltipDetailOTO.setCreatedAt(null);
		aFinancialApprovalTooltipDetailOTO.setChangedByUserName(null);
		aFinancialApprovalTooltipDetailOTO.setChangedAt(null);

		aFinancialApprovalTooltipDetailOTO.setChangeTimestamp(null);

		aFinancialApprovalTooltipDetailOTO.setFinancialApprovalTooltipModificationPermissionLevel(
				aFinancialApprovalTooltipModificationPermissionLevel);
		aFinancialApprovalTooltipDetailOTO.setFinancialApprovalTooltipDeletionPermissionLevel(
				aFinancialApprovalTooltipDeletionPermissionLevel);

		return aFinancialApprovalTooltipDetailOTO;
	}
}
