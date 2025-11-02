package com.bcpraha.prj.psafs.bl.facade.admin.finance;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.user.BCiFinancialApprovalUserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.user.BCiFinancialApprovalUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.user.BCigdFinancialApprovalUserBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalUserTOHelper}
 * </p>
 * <p>
 * Description: Financial Approval User TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.08.2022 21:16
 */
@Service
public class BCcFinancialApprovalUserTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiFinancialApprovalUserBrowseViewOTO}
	 *
	 * @param aFinancialApprovalUserBrowseViewOTO OTO to fill
	 * @param aFinancialApprovalUserItemList The financial approval user item list
	 * @param aFinancialApprovalUserItemCount the financial approval user total count
	 * @param aFinancialApprovalUserListExportPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalUserBrowseViewOTO fillFinancialApprovalUserBrowseViewOTO(
			BCigdFinancialApprovalUserBrowseViewOTO aFinancialApprovalUserBrowseViewOTO,
			List<BCiFinancialApprovalUserItemOTO> aFinancialApprovalUserItemList,
			Long aFinancialApprovalUserItemCount,
			BCnPermissionLevel aFinancialApprovalUserListExportPermissionLevel) {

		fillBaseDataList(
				aFinancialApprovalUserBrowseViewOTO,
				aFinancialApprovalUserItemList,
				aFinancialApprovalUserItemCount);

		aFinancialApprovalUserBrowseViewOTO.setFinancialApprovalUserListExportPermissionLevel(
				aFinancialApprovalUserListExportPermissionLevel);

		return aFinancialApprovalUserBrowseViewOTO;
	}

}
