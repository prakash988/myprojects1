package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiExternalCarBrandDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCigdCarBrandConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCigdCarBrandConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCigdCarBrandDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCigdExternalCarBrandDataOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcCarBrandTOHelper}
 * </p>
 * <p>
 * Description: Car Brand TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 17:40
 */
@Service
public class BCcCarBrandTOHelper extends BCcCommonTOHelper {
	/**
	 * Fills {@link BCiCarBrandConfigurationBrowseViewOTO}
	 *
	 * @param aCarBrandConfigurationBrowseViewOTO Car brand browse view OTO
	 * @param aCarBrandConfigurationItemList Car brand browse data
	 * @param aTotalCount total count
	 * @param aMarketEO market EO
	 * @param aYear year
	 * @param aExternalCarPoolCarBrandCodeLabel external carPool car brand code label
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aCarBrandConfigurationModificationPermissionLevel permission level
	 * @param aCarBrandConfigurationCopyingPermissionLevel permission level
	 * @param aCarBrandConfigurationCreationPermissionLevel permission level
	 * @param aCarBrandCreationPermissionLevel permission level
	 * @param aExternalCarBrandDataViewingPermissionLevel permission level
	 * @return filled Car brand OTO
	 */
	public BCigdCarBrandConfigurationBrowseViewOTO fillCarBrandConfigurationBrowseViewOTO(
			BCigdCarBrandConfigurationBrowseViewOTO aCarBrandConfigurationBrowseViewOTO,
			List<BCiCarBrandConfigurationItemOTO> aCarBrandConfigurationItemList,
			Long aTotalCount,
			BCcMarketEO aMarketEO,
			Integer aYear,
			String aExternalCarPoolCarBrandCodeLabel,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aCarBrandConfigurationModificationPermissionLevel,
			BCnPermissionLevel aCarBrandConfigurationCopyingPermissionLevel,
			BCnPermissionLevel aCarBrandConfigurationCreationPermissionLevel,
			BCnPermissionLevel aCarBrandCreationPermissionLevel,
			BCnPermissionLevel aExternalCarBrandDataViewingPermissionLevel) {

		fillBaseDataList(aCarBrandConfigurationBrowseViewOTO, aCarBrandConfigurationItemList, aTotalCount);
		fillMarketContextAwareOTO(aCarBrandConfigurationBrowseViewOTO, aMarketEO, aMarketFieldPermissionLevel);
		aCarBrandConfigurationBrowseViewOTO.setYear(aYear);
		aCarBrandConfigurationBrowseViewOTO.setExternalCarPoolCarBrandCodeLabel(aExternalCarPoolCarBrandCodeLabel);

		aCarBrandConfigurationBrowseViewOTO.setCarBrandConfigurationModificationPermissionLevel(
				aCarBrandConfigurationModificationPermissionLevel);
		aCarBrandConfigurationBrowseViewOTO.setCarBrandConfigurationCopyingPermissionLevel(aCarBrandConfigurationCopyingPermissionLevel);
		aCarBrandConfigurationBrowseViewOTO.setCarBrandConfigurationCreationPermissionLevel(
				aCarBrandConfigurationCreationPermissionLevel);
		aCarBrandConfigurationBrowseViewOTO.setCarBrandCreationPermissionLevel(aCarBrandCreationPermissionLevel);
		aCarBrandConfigurationBrowseViewOTO.setExternalCarBrandDataViewingPermissionLevel(aExternalCarBrandDataViewingPermissionLevel);

		return aCarBrandConfigurationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCarBrandConfigurationItemOTO}
	 *
	 * @param aCarBrandConfigurationItemOTO TO to fill
	 * @param aCarBrandConfigurationEO Car brand configuration EO
	 * @param aExternalCarPoolCarBrandCode external car pool car brand code
	 * @param aDeletionPermissionLevel Permission level
	 * @param aExternalCarBrandDataViewingPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCarBrandConfigurationItemOTO fillCarBrandConfigurationItemOTO(
			BCigdCarBrandConfigurationItemOTO aCarBrandConfigurationItemOTO,
			BCcCarBrandConfigurationEO aCarBrandConfigurationEO,
			String aExternalCarPoolCarBrandCode,
			BCnPermissionLevel aDeletionPermissionLevel,
			BCnPermissionLevel aExternalCarBrandDataViewingPermissionLevel) {

		BCcCarBrandEO carBrandEO = aCarBrandConfigurationEO.getCarBrand();

		aCarBrandConfigurationItemOTO.setCarBrandConfigurationId(aCarBrandConfigurationEO.getCarBrandConfigurationId());
		aCarBrandConfigurationItemOTO.setChangeTimestamp(aCarBrandConfigurationEO.getChangeTimestamp());
		aCarBrandConfigurationItemOTO.setMarketName(aCarBrandConfigurationEO.getMarket().getMarketName());
		aCarBrandConfigurationItemOTO.setYear(aCarBrandConfigurationEO.getYear());
		aCarBrandConfigurationItemOTO.setSortOrder(aCarBrandConfigurationEO.getSortOrder());

		aCarBrandConfigurationItemOTO.setCarBrandCode(carBrandEO.getCarBrandCode());
		aCarBrandConfigurationItemOTO.setCarBrandName(carBrandEO.getCarBrandName());
		aCarBrandConfigurationItemOTO.setCarBrandId(carBrandEO.getCarBrandId());
		aCarBrandConfigurationItemOTO.setExternalCarPoolCarBrandCode(aExternalCarPoolCarBrandCode);

		aCarBrandConfigurationItemOTO.setCarBrandConfigurationDeletionPermissionLevel(aDeletionPermissionLevel);
		aCarBrandConfigurationItemOTO.setExternalCarBrandDataViewingPermissionLevel(aExternalCarBrandDataViewingPermissionLevel);

		return aCarBrandConfigurationItemOTO;
	}

	/**
	 * Fills {@link BCigdCarBrandDetailOTO}
	 *
	 * @param aCarBrandDetailOTO TO to fill
	 * @param aCarBrandEO Car Brand EO
	 * @param aCarBrandModificationPermissionLevel Permission level
	 * @param aCarBrandDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCarBrandDetailOTO fillCarBrandDetailOTO(
			BCigdCarBrandDetailOTO aCarBrandDetailOTO,
			BCcCarBrandEO aCarBrandEO,
			BCnPermissionLevel aCarBrandModificationPermissionLevel,
			BCnPermissionLevel aCarBrandDeletionPermissionLevel) {

		aCarBrandDetailOTO.setCarBrandId(aCarBrandEO.getCarBrandId());
		aCarBrandDetailOTO.setCarBrandCode(aCarBrandEO.getCarBrandCode());
		aCarBrandDetailOTO.setCarBrandName(aCarBrandEO.getCarBrandName());
		aCarBrandDetailOTO.setChangeTimestamp(aCarBrandEO.getChangeTimestamp());

		aCarBrandDetailOTO.setCarBrandModificationPermissionLevel(aCarBrandModificationPermissionLevel);
		aCarBrandDetailOTO.setCarBrandDeletionPermissionLevel(aCarBrandDeletionPermissionLevel);

		return aCarBrandDetailOTO;
	}

	/**
	 * Fills {@link BCigdCarBrandDetailOTO}
	 *
	 * @param aCarBrandDetailOTO TO to fill
	 * @param aCarBrandModificationPermissionLevel Permission level
	 * @param aCarBrandDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCarBrandDetailOTO fillCarBrandDetailOTOForNew(
			BCigdCarBrandDetailOTO aCarBrandDetailOTO,
			BCnPermissionLevel aCarBrandModificationPermissionLevel,
			BCnPermissionLevel aCarBrandDeletionPermissionLevel) {

		aCarBrandDetailOTO.setCarBrandId(null);
		aCarBrandDetailOTO.setCarBrandCode(null);
		aCarBrandDetailOTO.setCarBrandName(null);
		aCarBrandDetailOTO.setChangeTimestamp(null);

		aCarBrandDetailOTO.setCarBrandModificationPermissionLevel(aCarBrandModificationPermissionLevel);
		aCarBrandDetailOTO.setCarBrandDeletionPermissionLevel(aCarBrandDeletionPermissionLevel);

		return aCarBrandDetailOTO;
	}

	/**
	 * Fills {@link BCiExternalCarBrandDataOTO}
	 *
	 * @param aExternalCarBrandDataOTO TO to fill
	 * @param aMarketEO market EO
	 * @param aCarBrandEO car brand EO
	 * @param aExternalCarPoolCarBrandCode ExternalCarPoolCarBrandCode
	 * @param aExternalCarPoolCarBrandCodeLabel ExternalCarPoolCarBrandCodeLabel
	 * @param aCarBrandMarketFieldPermissionLevel CarBrandMarketFieldPermissionLevel
	 * @param aExternalCarBrandDataModificationPermissionLevel ExternalCarBrandDataModificationPermissionLevel
	 * @return Filled TO
	 */
	public BCigdExternalCarBrandDataOTO fillExternalCarBrandDataOTO(
			BCigdExternalCarBrandDataOTO aExternalCarBrandDataOTO,
			BCcMarketEO aMarketEO,
			BCcCarBrandEO aCarBrandEO, String aExternalCarPoolCarBrandCode,
			String aExternalCarPoolCarBrandCodeLabel,
			BCnPermissionLevel aCarBrandMarketFieldPermissionLevel,
			BCnPermissionLevel aExternalCarBrandDataModificationPermissionLevel) {

		fillMarketContextAwareOTO(aExternalCarBrandDataOTO, aMarketEO, aCarBrandMarketFieldPermissionLevel);

		aExternalCarBrandDataOTO.setCarBrandId(aCarBrandEO.getCarBrandId());
		aExternalCarBrandDataOTO.setCarBrandName(aCarBrandEO.getCarBrandName());
		aExternalCarBrandDataOTO.setExternalCarPoolCarBrandCodeLabel(aExternalCarPoolCarBrandCodeLabel);
		aExternalCarBrandDataOTO.setExternalCarPoolCarBrandCode(aExternalCarPoolCarBrandCode);
		aExternalCarBrandDataOTO.setExternalCarBrandDataModificationPermissionLevel(aExternalCarBrandDataModificationPermissionLevel);

		return aExternalCarBrandDataOTO;
	}
}
