package com.bcpraha.prj.psafs.bl.facade.admin.finance;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.document.BCiFinancialApprovalDocumentTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiFinancialApprovalDocumentTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiFinancialApprovalDocumentTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCigdFinancialApprovalDocumentTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCigdFinancialApprovalDocumentTypeDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentTypeEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalDocumentTypeTOHelper}
 * </p>
 * <p>
 * Description: Financial Approval Document Type T O Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 7:26
 */
@Service
public class BCcFinancialApprovalDocumentTypeTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiFinancialApprovalDocumentTypeBrowseViewOTO}
	 *
	 * @param aFinancialApprovalDocumentTypeBrowseViewOTO TO to fill
	 * @param aFinancialApprovalDocumentTypeItemList financial approval document type item list
	 * @param aFinancialApprovalDocumentTypeItemCount financial approval document type item count
	 * @param aFinancialApprovalDocumentTypeCreationPermissionLevel financial approval document type creation permission level
	 * @param aFinancialApprovalDocumentTypeListExportPermissionLevel financial approval document type list export permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalDocumentTypeBrowseViewOTO fillFinancialApprovalDocumentTypeBrowseViewOTO(
			BCigdFinancialApprovalDocumentTypeBrowseViewOTO aFinancialApprovalDocumentTypeBrowseViewOTO,
			List<BCiFinancialApprovalDocumentTypeItemOTO> aFinancialApprovalDocumentTypeItemList,
			Long aFinancialApprovalDocumentTypeItemCount,
			BCnPermissionLevel aFinancialApprovalDocumentTypeCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalDocumentTypeListExportPermissionLevel) {

		fillBaseDataList(aFinancialApprovalDocumentTypeBrowseViewOTO, aFinancialApprovalDocumentTypeItemList, aFinancialApprovalDocumentTypeItemCount);

		aFinancialApprovalDocumentTypeBrowseViewOTO.setFinancialApprovalDocumentTypeCreationPermissionLevel(aFinancialApprovalDocumentTypeCreationPermissionLevel);
		aFinancialApprovalDocumentTypeBrowseViewOTO.setFinancialApprovalDocumentTypeListExportPermissionLevel(aFinancialApprovalDocumentTypeListExportPermissionLevel);

		return aFinancialApprovalDocumentTypeBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalDocumentTypeDetailOTO}
	 *
	 * @param aFinancialApprovalDocumentTypeDetailOTO TO to fill
	 * @param aFinancialApprovalDocumentTypeEO financial approval document type eo
	 * @param aFinancialApprovalDocumentTypeModificationPermissionLevel financial approval document type modification permission level
	 * @param aFinancialApprovalDocumentTypeDeletionPermissionLevel financial approval document type deletion permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalDocumentTypeDetailOTO fillFinancialApprovalDocumentTypeDetailOTO(
			BCigdFinancialApprovalDocumentTypeDetailOTO aFinancialApprovalDocumentTypeDetailOTO,
			BCcFinancialApprovalDocumentTypeEO aFinancialApprovalDocumentTypeEO,
			BCnPermissionLevel aFinancialApprovalDocumentTypeModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalDocumentTypeDeletionPermissionLevel) {

		aFinancialApprovalDocumentTypeDetailOTO.setFinancialApprovalDocumentTypeId(aFinancialApprovalDocumentTypeEO.getFinancialApprovalDocumentTypeId());
		aFinancialApprovalDocumentTypeDetailOTO.setFinancialApprovalDocumentTypeName(aFinancialApprovalDocumentTypeEO.getDocumentTypeName());
		aFinancialApprovalDocumentTypeDetailOTO.setChangeTimestamp(aFinancialApprovalDocumentTypeEO.getChangeTimestamp());

		aFinancialApprovalDocumentTypeDetailOTO.setFinancialApprovalDocumentTypeModificationPermissionLevel(aFinancialApprovalDocumentTypeModificationPermissionLevel);
		aFinancialApprovalDocumentTypeDetailOTO.setFinancialApprovalDocumentTypeDeletionPermissionLevel(aFinancialApprovalDocumentTypeDeletionPermissionLevel);

		return aFinancialApprovalDocumentTypeDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalDocumentTypeDetailOTO} for new
	 *
	 * @param aFinancialApprovalDocumentTypeDetailOTO TO to fill
	 * @param aFinancialApprovalDocumentTypeModificationPermissionLevel financial approval document type modification permission level
	 * @param aFinancialApprovalDocumentTypeDeletionPermissionLevel financial approval document type deletion permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalDocumentTypeDetailOTO fillFinancialApprovalDocumentTypeDetailOTOForNew(
			BCigdFinancialApprovalDocumentTypeDetailOTO aFinancialApprovalDocumentTypeDetailOTO,
			BCnPermissionLevel aFinancialApprovalDocumentTypeModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalDocumentTypeDeletionPermissionLevel) {

		aFinancialApprovalDocumentTypeDetailOTO.setFinancialApprovalDocumentTypeId(null);
		aFinancialApprovalDocumentTypeDetailOTO.setFinancialApprovalDocumentTypeName(null);
		aFinancialApprovalDocumentTypeDetailOTO.setChangeTimestamp(null);

		aFinancialApprovalDocumentTypeDetailOTO.setFinancialApprovalDocumentTypeModificationPermissionLevel(aFinancialApprovalDocumentTypeModificationPermissionLevel);
		aFinancialApprovalDocumentTypeDetailOTO.setFinancialApprovalDocumentTypeDeletionPermissionLevel(aFinancialApprovalDocumentTypeDeletionPermissionLevel);

		return aFinancialApprovalDocumentTypeDetailOTO;
	}
}
