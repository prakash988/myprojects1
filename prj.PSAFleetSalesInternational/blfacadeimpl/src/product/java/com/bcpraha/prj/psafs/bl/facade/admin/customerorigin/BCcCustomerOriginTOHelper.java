package com.bcpraha.prj.psafs.bl.facade.admin.customerorigin;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerorigin.BCiCustomerOriginItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiCustomerOriginBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiCustomerOriginDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCigdCustomerOriginBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCigdCustomerOriginDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcCustomerOriginTOHelper}
 * </p>
 * <p>
 * Description: Customer Origin TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30/04/2021 21:20
 */
@Service
public class BCcCustomerOriginTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCustomerOriginBrowseViewOTO}
	 *
	 * @param aCustomerOriginBrowseViewOTO customer origin browse view OTO
	 * @param aCustomerOriginItemList customer origin browse data
	 * @param aTotalCount total count
	 * @param aCustomerOriginCreationPermissionLevel permission level
	 * @param aCustomerOriginListExportPermissionLevel permission level
	 * @return filled customer origin OTO
	 */
	public BCigdCustomerOriginBrowseViewOTO fillCustomerOriginBrowseViewOTO(
			BCigdCustomerOriginBrowseViewOTO aCustomerOriginBrowseViewOTO,
			List<BCiCustomerOriginItemOTO> aCustomerOriginItemList,
			Long aTotalCount,
			BCnPermissionLevel aCustomerOriginCreationPermissionLevel,
			BCnPermissionLevel aCustomerOriginListExportPermissionLevel) {

		fillBaseDataList(aCustomerOriginBrowseViewOTO, aCustomerOriginItemList, aTotalCount);

		aCustomerOriginBrowseViewOTO.setCustomerOriginCreationPermissionLevel(aCustomerOriginCreationPermissionLevel);
		aCustomerOriginBrowseViewOTO.setCustomerOriginListExportPermissionLevel(aCustomerOriginListExportPermissionLevel);

		return aCustomerOriginBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerOriginDetailOTO}
	 *
	 * @param aCustomerOriginDetailOTO TO to fill
	 * @param aCustomerOriginEO customer origin EO
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aCustomerOriginModificationPermissionLevel Permission level
	 * @param aCustomerOriginDeletionPermissionLevel Permission level
	 * @param aActiveFieldPermissionLevel Permission level
	 * @param aCustomerCareFieldPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerOriginDetailOTO fillCustomerOriginDetailOTO(
			BCigdCustomerOriginDetailOTO aCustomerOriginDetailOTO,
			BCcCustomerOriginEO aCustomerOriginEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aCustomerOriginModificationPermissionLevel,
			BCnPermissionLevel aCustomerOriginDeletionPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCustomerCareFieldPermissionLevel) {

		fillMarketContextAwareOTO(
				aCustomerOriginDetailOTO,
				aCustomerOriginEO.getCustomerOriginGroup().getMarket(),
				aMarketFieldPermissionLevel);

		aCustomerOriginDetailOTO.setCustomerOriginId(aCustomerOriginEO.getCustomerOriginId());
		aCustomerOriginDetailOTO.setCustomerOriginName(aCustomerOriginEO.getCustomerOriginName());
		aCustomerOriginDetailOTO.setCustomerOriginCode(aCustomerOriginEO.getCustomerOriginCode());
		aCustomerOriginDetailOTO.setExternalCustomerOriginCode(aCustomerOriginEO.getExternalCustomerOriginCode());
		aCustomerOriginDetailOTO.setCustomerCareType(aCustomerOriginEO.getCustomerOriginGroup().getCustomerCareType());
		aCustomerOriginDetailOTO.setActive(aCustomerOriginEO.isActive());
		aCustomerOriginDetailOTO.setChangeTimestamp(aCustomerOriginEO.getChangeTimestamp());

		aCustomerOriginDetailOTO.setCustomerOriginModificationPermissionLevel(aCustomerOriginModificationPermissionLevel);
		aCustomerOriginDetailOTO.setCustomerOriginDeletionPermissionLevel(aCustomerOriginDeletionPermissionLevel);
		aCustomerOriginDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);
		aCustomerOriginDetailOTO.setCustomerCareFieldPermissionLevel(aCustomerCareFieldPermissionLevel);

		return aCustomerOriginDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerOriginDetailOTO}
	 *
	 * @param aCustomerOriginDetailOTO TO to fill
	 * @param aMarketEO market
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aCustomerOriginModificationPermissionLevel Permission level
	 * @param aCustomerOriginDeletionPermissionLevel Permission level
	 * @param aActiveFieldPermissionLevel Permission level
	 * @param aCustomerCareFieldPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerOriginDetailOTO fillCustomerOriginDetailOTOForNew(
			BCigdCustomerOriginDetailOTO aCustomerOriginDetailOTO,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aCustomerOriginModificationPermissionLevel,
			BCnPermissionLevel aCustomerOriginDeletionPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCustomerCareFieldPermissionLevel) {

		fillMarketContextAwareOTO(aCustomerOriginDetailOTO, aMarketEO, aMarketFieldPermissionLevel);

		aCustomerOriginDetailOTO.setCustomerOriginId(null);
		aCustomerOriginDetailOTO.setCustomerOriginName(null);
		aCustomerOriginDetailOTO.setCustomerOriginCode(null);
		aCustomerOriginDetailOTO.setExternalCustomerOriginCode(null);
		aCustomerOriginDetailOTO.setCustomerCareType(null);
		aCustomerOriginDetailOTO.setActive(true);
		aCustomerOriginDetailOTO.setChangeTimestamp(null);

		aCustomerOriginDetailOTO.setCustomerOriginModificationPermissionLevel(aCustomerOriginModificationPermissionLevel);
		aCustomerOriginDetailOTO.setCustomerOriginDeletionPermissionLevel(aCustomerOriginDeletionPermissionLevel);
		aCustomerOriginDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);
		aCustomerOriginDetailOTO.setCustomerCareFieldPermissionLevel(aCustomerCareFieldPermissionLevel);

		return aCustomerOriginDetailOTO;
	}
}
