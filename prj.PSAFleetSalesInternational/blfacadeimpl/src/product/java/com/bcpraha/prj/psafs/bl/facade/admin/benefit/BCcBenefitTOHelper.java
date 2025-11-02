package com.bcpraha.prj.psafs.bl.facade.admin.benefit;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.benefit.BCiBenefitItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiBenefitBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiBenefitDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCigdBenefitBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCigdBenefitDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcBenefitTOHelper}
 * </p>
 * <p>
 * Description: Benefit TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.05.2021 12:28
 */
@Service
public class BCcBenefitTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiBenefitBrowseViewOTO}
	 *
	 * @param aBenefitBrowseViewOTO OTO to fill
	 * @param aBenefitItemList The benefit item list
	 * @param aBenefitItemCount the benefit total count
	 * @param aBenefitCreationPermissionLevel the permission level
	 * @param aBenefitListExportPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdBenefitBrowseViewOTO fillBenefitBrowseViewOTO(
			BCigdBenefitBrowseViewOTO aBenefitBrowseViewOTO,
			List<BCiBenefitItemOTO> aBenefitItemList,
			Long aBenefitItemCount,
			BCnPermissionLevel aBenefitCreationPermissionLevel,
			BCnPermissionLevel aBenefitListExportPermissionLevel) {

		fillBaseDataList(aBenefitBrowseViewOTO, aBenefitItemList, aBenefitItemCount);

		aBenefitBrowseViewOTO.setBenefitCreationPermissionLevel(aBenefitCreationPermissionLevel);
		aBenefitBrowseViewOTO.setBenefitListExportPermissionLevel(aBenefitListExportPermissionLevel);

		return aBenefitBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiBenefitDetailOTO}
	 *
	 * @param aBenefitDetailOTO OTO to fill
	 * @param aBenefitEO the source data
	 * @param aMarketFieldPermissionLevel the permission level
	 * @param aBenefitModificationPermissionLevel the permission level
	 * @param aBenefitDeletionPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdBenefitDetailOTO fillBenefitDetailOTO(
			BCigdBenefitDetailOTO aBenefitDetailOTO,
			BCcBenefitEO aBenefitEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aBenefitModificationPermissionLevel,
			BCnPermissionLevel aBenefitDeletionPermissionLevel) {

		fillMarketContextAwareOTO(aBenefitDetailOTO, aBenefitEO.getMarket(), aMarketFieldPermissionLevel);

		aBenefitDetailOTO.setBenefitId(aBenefitEO.getBenefitId());
		aBenefitDetailOTO.setChangeTimestamp(aBenefitEO.getChangeTimestamp());
		aBenefitDetailOTO.setBenefitCode(aBenefitEO.getBenefitCode());
		aBenefitDetailOTO.setBenefitName(aBenefitEO.getBenefitName());
		aBenefitDetailOTO.setDefaultDescription(aBenefitEO.getDefaultDescription());

		aBenefitDetailOTO.setCreatedAt(aBenefitEO.getCreatedAt());
		aBenefitDetailOTO.setCreatedByUserName(resolveDisplayName(aBenefitEO.getCreatedBy()));
		aBenefitDetailOTO.setChangedAt(aBenefitEO.getChangedAt());
		aBenefitDetailOTO.setChangedByUserName(resolveDisplayName(aBenefitEO.getChangedBy()));

		aBenefitDetailOTO.setBenefitModificationPermissionLevel(aBenefitModificationPermissionLevel);
		aBenefitDetailOTO.setBenefitDeletionPermissionLevel(aBenefitDeletionPermissionLevel);

		return aBenefitDetailOTO;
	}

	/**
	 * Fills {@link BCiBenefitDetailOTO}
	 *
	 * @param aBenefitDetailOTO OTO to fill
	 * @param aMarketEO the default market
	 * @param aMarketFieldPermissionLevel the permission level
	 * @param aBenefitModificationPermissionLevel the permission level
	 * @param aBenefitDeletionPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdBenefitDetailOTO fillBenefitDetailOTOForNew(
			BCigdBenefitDetailOTO aBenefitDetailOTO,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aBenefitModificationPermissionLevel,
			BCnPermissionLevel aBenefitDeletionPermissionLevel) {

		fillMarketContextAwareOTO(aBenefitDetailOTO, aMarketEO, aMarketFieldPermissionLevel);

		aBenefitDetailOTO.setBenefitId(null);
		aBenefitDetailOTO.setChangeTimestamp(null);
		aBenefitDetailOTO.setBenefitCode(null);
		aBenefitDetailOTO.setBenefitName(null);
		aBenefitDetailOTO.setDefaultDescription(null);

		aBenefitDetailOTO.setCreatedAt(null);
		aBenefitDetailOTO.setCreatedByUserName(null);
		aBenefitDetailOTO.setChangedAt(null);
		aBenefitDetailOTO.setChangedByUserName(null);

		aBenefitDetailOTO.setBenefitModificationPermissionLevel(aBenefitModificationPermissionLevel);
		aBenefitDetailOTO.setBenefitDeletionPermissionLevel(aBenefitDeletionPermissionLevel);

		return aBenefitDetailOTO;
	}
}
