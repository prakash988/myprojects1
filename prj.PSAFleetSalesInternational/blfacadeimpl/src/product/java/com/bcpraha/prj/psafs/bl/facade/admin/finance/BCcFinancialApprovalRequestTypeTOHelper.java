package com.bcpraha.prj.psafs.bl.facade.admin.finance;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.request.BCiFinancialApprovalRequestTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiFinancialApprovalRequestTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiFinancialApprovalRequestTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCigdFinancialApprovalRequestTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCigdFinancialApprovalRequestTypeDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestTypeEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestTypeTOHelper}
 * </p>
 * <p>
 * Description: Financial Approval Request Type TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 05.08.2022 15:51
 */
@Service
public class BCcFinancialApprovalRequestTypeTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiFinancialApprovalRequestTypeBrowseViewOTO}
	 *
	 * @param aFinancialApprovalRequestTypeBrowseViewOTO OTO to fill
	 * @param aFinancialApprovalRequestTypeItemList The financial approval request type item list
	 * @param aFinancialApprovalRequestTypeItemCount the financial approval request type total count
	 * @param aFinancialApprovalRequestTypeCreationPermissionLevel the permission level
	 * @param aFinancialApprovalRequestTypeListExportPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalRequestTypeBrowseViewOTO fillFinancialApprovalRequestTypeBrowseViewOTO(
			BCigdFinancialApprovalRequestTypeBrowseViewOTO aFinancialApprovalRequestTypeBrowseViewOTO,
			List<BCiFinancialApprovalRequestTypeItemOTO> aFinancialApprovalRequestTypeItemList,
			Long aFinancialApprovalRequestTypeItemCount,
			BCnPermissionLevel aFinancialApprovalRequestTypeCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalRequestTypeListExportPermissionLevel) {

		fillBaseDataList(
				aFinancialApprovalRequestTypeBrowseViewOTO,
				aFinancialApprovalRequestTypeItemList,
				aFinancialApprovalRequestTypeItemCount);

		aFinancialApprovalRequestTypeBrowseViewOTO.setFinancialApprovalRequestTypeCreationPermissionLevel(
				aFinancialApprovalRequestTypeCreationPermissionLevel);
		aFinancialApprovalRequestTypeBrowseViewOTO.setFinancialApprovalRequestTypeListExportPermissionLevel(
				aFinancialApprovalRequestTypeListExportPermissionLevel);

		return aFinancialApprovalRequestTypeBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalRequestTypeDetailOTO}
	 *
	 * @param aFinancialApprovalRequestTypeDetailOTO OTO to fill
	 * @param aFinancialApprovalRequestTypeEO the source data
	 * @param aFinancialApprovalRequestTypeModificationPermissionLevel the permission level
	 * @param aFinancialApprovalRequestTypeDeletionPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalRequestTypeDetailOTO fillFinancialApprovalRequestTypeDetailOTO(
			BCigdFinancialApprovalRequestTypeDetailOTO aFinancialApprovalRequestTypeDetailOTO,
			BCcFinancialApprovalRequestTypeEO aFinancialApprovalRequestTypeEO,
			BCnPermissionLevel aFinancialApprovalRequestTypeModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalRequestTypeDeletionPermissionLevel) {

		aFinancialApprovalRequestTypeDetailOTO.setFinancialApprovalRequestTypeId(aFinancialApprovalRequestTypeEO.getFinancialApprovalRequestTypeId());
		aFinancialApprovalRequestTypeDetailOTO.setChangeTimestamp(aFinancialApprovalRequestTypeEO.getChangeTimestamp());
		aFinancialApprovalRequestTypeDetailOTO.setFinancialApprovalRequestTypeName(aFinancialApprovalRequestTypeEO.getRequestTypeName());

		aFinancialApprovalRequestTypeDetailOTO.setFinancialApprovalRequestTypeModificationPermissionLevel(
				aFinancialApprovalRequestTypeModificationPermissionLevel);
		aFinancialApprovalRequestTypeDetailOTO.setFinancialApprovalRequestTypeDeletionPermissionLevel(
				aFinancialApprovalRequestTypeDeletionPermissionLevel);

		return aFinancialApprovalRequestTypeDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalRequestTypeDetailOTO}
	 *
	 * @param aFinancialApprovalRequestTypeDetailOTO OTO to fill
	 * @param aFinancialApprovalRequestTypeModificationPermissionLevel the permission level
	 * @param aFinancialApprovalRequestTypeDeletionPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalRequestTypeDetailOTO fillFinancialApprovalRequestTypeDetailOTOForNew(
			BCigdFinancialApprovalRequestTypeDetailOTO aFinancialApprovalRequestTypeDetailOTO,
			BCnPermissionLevel aFinancialApprovalRequestTypeModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalRequestTypeDeletionPermissionLevel) {

		aFinancialApprovalRequestTypeDetailOTO.setFinancialApprovalRequestTypeId(null);
		aFinancialApprovalRequestTypeDetailOTO.setChangeTimestamp(null);
		aFinancialApprovalRequestTypeDetailOTO.setFinancialApprovalRequestTypeName(null);

		aFinancialApprovalRequestTypeDetailOTO.setFinancialApprovalRequestTypeModificationPermissionLevel(
				aFinancialApprovalRequestTypeModificationPermissionLevel);
		aFinancialApprovalRequestTypeDetailOTO.setFinancialApprovalRequestTypeDeletionPermissionLevel(
				aFinancialApprovalRequestTypeDeletionPermissionLevel);

		return aFinancialApprovalRequestTypeDetailOTO;
	}
}
