package com.bcpraha.prj.psafs.bl.facade.admin.kamdistrict;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.kamdistrict.BCiKamDistrictItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiKamDistrictBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiKamDistrictDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCigdKamDistrictBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCigdKamDistrictDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcZipKamDistrictEO;

/**
 * <p>
 * Title: {@link BCcKamDistrictTOHelper}
 * </p>
 * <p>
 * Description: KAM District TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 14/12/2020 20:17
 */
@Service
public class BCcKamDistrictTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiKamDistrictBrowseViewOTO}
	 *
	 * @param aKamDistrictBrowseViewOTO KAM district browse view OTO
	 * @param aKamDistrictItemList KAM district browse data
	 * @param aTotalCount total count
	 * @param aKamDistrictCreationPermissionLevel permission level
	 * @param aKamDistrictListExportPermissionLevel permission level
	 * @return filled KAM district OTO
	 */
	public BCigdKamDistrictBrowseViewOTO fillKamDistrictBrowseViewOTO(
			BCigdKamDistrictBrowseViewOTO aKamDistrictBrowseViewOTO,
			List<BCiKamDistrictItemOTO> aKamDistrictItemList,
			Long aTotalCount,
			BCnPermissionLevel aKamDistrictCreationPermissionLevel,
			BCnPermissionLevel aKamDistrictListExportPermissionLevel) {

		fillBaseDataList(aKamDistrictBrowseViewOTO, aKamDistrictItemList, aTotalCount);

		aKamDistrictBrowseViewOTO.setKamDistrictCreationPermissionLevel(aKamDistrictCreationPermissionLevel);
		aKamDistrictBrowseViewOTO.setKamDistrictListExportPermissionLevel(aKamDistrictListExportPermissionLevel);

		return aKamDistrictBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiKamDistrictDetailOTO}
	 *
	 * @param aKamDistrictDetailOTO TO to fill
	 * @param aKamDistrictEO KAM district EO
	 * @param aUserEO responsible user EO
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aKamDistrictModificationPermissionLevel Permission level
	 * @param aKamDistrictDeletionPermissionLevel Permission level
	 * @param aZipRulesPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdKamDistrictDetailOTO fillKamDistrictDetailOTO(
			BCigdKamDistrictDetailOTO aKamDistrictDetailOTO,
			BCcKamDistrictEO aKamDistrictEO,
			BCcUserEO aUserEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aKamDistrictModificationPermissionLevel,
			BCnPermissionLevel aKamDistrictDeletionPermissionLevel,
			BCnPermissionLevel aZipRulesPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> userOTO = createUserOTO(aUserEO);

		Collection<BCcZipKamDistrictEO> zipKamDistrictEOCollection = aKamDistrictEO.getZipKamDistrictCollection();
		List<BCiKeyValueOTO<BCcDataId, String>> includedZipRuleList = new ArrayList<>();
		List<BCiKeyValueOTO<BCcDataId, String>> excludedZipRuleList = new ArrayList<>();
		for (BCcZipKamDistrictEO zipKamDistrictEO : zipKamDistrictEOCollection) {
			BCiKeyValueOTO<BCcDataId, String> zipKamDistrictOTO = fillKeyValueOTO(new BCcgdKeyValueOTO<>(),
					zipKamDistrictEO.getZipKamDistrictId(), zipKamDistrictEO.getZipRule());
			if (zipKamDistrictEO.isIncluded()) {
				includedZipRuleList.add(zipKamDistrictOTO);
			}
			else {
				excludedZipRuleList.add(zipKamDistrictOTO);
			}
		}

		fillMarketContextAwareOTO(aKamDistrictDetailOTO, aKamDistrictEO.getMarket(), aMarketFieldPermissionLevel);

		aKamDistrictDetailOTO.setKamDistrictId(aKamDistrictEO.getKamDistrictId());
		aKamDistrictDetailOTO.setKamDistrictName(aKamDistrictEO.getKamDistrictName());
		aKamDistrictDetailOTO.setResponsibleUser(userOTO);
		aKamDistrictDetailOTO.setIncludedZipRuleList(includedZipRuleList);
		aKamDistrictDetailOTO.setExcludedZipRuleList(excludedZipRuleList);
		aKamDistrictDetailOTO.setChangeTimestamp(aKamDistrictEO.getChangeTimestamp());

		aKamDistrictDetailOTO.setKamDistrictModificationPermissionLevel(aKamDistrictModificationPermissionLevel);
		aKamDistrictDetailOTO.setKamDistrictDeletionPermissionLevel(aKamDistrictDeletionPermissionLevel);
		aKamDistrictDetailOTO.setZipRulesPermissionLevel(aZipRulesPermissionLevel);

		return aKamDistrictDetailOTO;
	}

	/**
	 * Fills {@link BCiKamDistrictDetailOTO}
	 *
	 * @param aKamDistrictDetailOTO TO to fill
	 * @param aMarketEO market
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aKamDistrictModificationPermissionLevel Permission level
	 * @param aKamDistrictDeletionPermissionLevel Permission level
	 * @param aZipRulesPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdKamDistrictDetailOTO fillKamDistrictDetailOTOForNew(
			BCigdKamDistrictDetailOTO aKamDistrictDetailOTO,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aKamDistrictModificationPermissionLevel,
			BCnPermissionLevel aKamDistrictDeletionPermissionLevel,
			BCnPermissionLevel aZipRulesPermissionLevel) {

		fillMarketContextAwareOTO(aKamDistrictDetailOTO, aMarketEO, aMarketFieldPermissionLevel);

		aKamDistrictDetailOTO.setKamDistrictId(null);
		aKamDistrictDetailOTO.setKamDistrictName(null);
		aKamDistrictDetailOTO.setResponsibleUser(null);
		aKamDistrictDetailOTO.setIncludedZipRuleList(null);
		aKamDistrictDetailOTO.setExcludedZipRuleList(null);
		aKamDistrictDetailOTO.setChangeTimestamp(null);

		aKamDistrictDetailOTO.setKamDistrictModificationPermissionLevel(aKamDistrictModificationPermissionLevel);
		aKamDistrictDetailOTO.setKamDistrictDeletionPermissionLevel(aKamDistrictDeletionPermissionLevel);
		aKamDistrictDetailOTO.setZipRulesPermissionLevel(aZipRulesPermissionLevel);

		return aKamDistrictDetailOTO;
	}

}
