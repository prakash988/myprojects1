package com.bcpraha.prj.psafs.bl.facade.admin.customerbranch;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerbranch.BCiCustomerBranchItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiCustomerBranchBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiCustomerBranchDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCigdCustomerBranchBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCigdCustomerBranchDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcCustomerBranchTOHelper}
 * </p>
 * <p>
 * Description: Customer Branch TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 11/04/2021 22:47
 */
@Service
public class BCcCustomerBranchTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCustomerBranchBrowseViewOTO}
	 *
	 * @param aCustomerBranchBrowseViewOTO customer branch browse view OTO
	 * @param aCustomerBranchItemList customer branch browse data
	 * @param aTotalCount total count
	 * @param aCustomerBranchCreationPermissionLevel permission level
	 * @param aCustomerBranchListExportPermissionLevel permission level
	 * @return filled customer branch OTO
	 */
	public BCigdCustomerBranchBrowseViewOTO fillCustomerBranchBrowseViewOTO(
			BCigdCustomerBranchBrowseViewOTO aCustomerBranchBrowseViewOTO,
			List<BCiCustomerBranchItemOTO> aCustomerBranchItemList,
			Long aTotalCount,
			BCnPermissionLevel aCustomerBranchCreationPermissionLevel,
			BCnPermissionLevel aCustomerBranchListExportPermissionLevel) {

		fillBaseDataList(aCustomerBranchBrowseViewOTO, aCustomerBranchItemList, aTotalCount);

		aCustomerBranchBrowseViewOTO.setCustomerBranchCreationPermissionLevel(aCustomerBranchCreationPermissionLevel);
		aCustomerBranchBrowseViewOTO.setCustomerBranchListExportPermissionLevel(aCustomerBranchListExportPermissionLevel);

		return aCustomerBranchBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerBranchDetailOTO}
	 *
	 * @param aCustomerBranchDetailOTO TO to fill
	 * @param aCustomerBranchEO customer branch EO
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aCustomerBranchModificationPermissionLevel Permission level
	 * @param aCustomerBranchDeletionPermissionLevel Permission level
	 * @param aActiveFieldPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerBranchDetailOTO fillCustomerBranchDetailOTO(
			BCigdCustomerBranchDetailOTO aCustomerBranchDetailOTO,
			BCcCustomerBranchEO aCustomerBranchEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aCustomerBranchModificationPermissionLevel,
			BCnPermissionLevel aCustomerBranchDeletionPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel) {

		fillMarketContextAwareOTO(
				aCustomerBranchDetailOTO,
				aCustomerBranchEO.getCustomerBranchGroup().getMarket(),
				aMarketFieldPermissionLevel);

		aCustomerBranchDetailOTO.setCustomerBranchId(aCustomerBranchEO.getCustomerBranchId());
		aCustomerBranchDetailOTO.setCustomerBranchName(aCustomerBranchEO.getCustomerBranchName());
		aCustomerBranchDetailOTO.setCustomerBranchCode(aCustomerBranchEO.getCustomerBranchCode());
		aCustomerBranchDetailOTO.setExternalCustomerBranchCode(aCustomerBranchEO.getExternalCustomerBranchCode());
		aCustomerBranchDetailOTO.setActive(aCustomerBranchEO.isActive());
		aCustomerBranchDetailOTO.setChangeTimestamp(aCustomerBranchEO.getChangeTimestamp());

		aCustomerBranchDetailOTO.setCustomerBranchModificationPermissionLevel(aCustomerBranchModificationPermissionLevel);
		aCustomerBranchDetailOTO.setCustomerBranchDeletionPermissionLevel(aCustomerBranchDeletionPermissionLevel);
		aCustomerBranchDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);

		return aCustomerBranchDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerBranchDetailOTO}
	 *
	 * @param aCustomerBranchDetailOTO TO to fill
	 * @param aMarketEO market
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aCustomerBranchModificationPermissionLevel Permission level
	 * @param aCustomerBranchDeletionPermissionLevel Permission level
	 * @param aActiveFieldPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerBranchDetailOTO fillCustomerBranchDetailOTOForNew(
			BCigdCustomerBranchDetailOTO aCustomerBranchDetailOTO,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aCustomerBranchModificationPermissionLevel,
			BCnPermissionLevel aCustomerBranchDeletionPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel) {

		fillMarketContextAwareOTO(aCustomerBranchDetailOTO, aMarketEO, aMarketFieldPermissionLevel);

		aCustomerBranchDetailOTO.setCustomerBranchId(null);
		aCustomerBranchDetailOTO.setCustomerBranchName(null);
		aCustomerBranchDetailOTO.setCustomerBranchCode(null);
		aCustomerBranchDetailOTO.setExternalCustomerBranchCode(null);
		aCustomerBranchDetailOTO.setActive(true);
		aCustomerBranchDetailOTO.setChangeTimestamp(null);

		aCustomerBranchDetailOTO.setCustomerBranchModificationPermissionLevel(aCustomerBranchModificationPermissionLevel);
		aCustomerBranchDetailOTO.setCustomerBranchDeletionPermissionLevel(aCustomerBranchDeletionPermissionLevel);
		aCustomerBranchDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);

		return aCustomerBranchDetailOTO;
	}
}
