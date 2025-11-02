package com.bcpraha.prj.psafs.bl.facade.protocol.common;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.common.BCigdProtocolBehaviorInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCigdProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;

/**
 * <p>
 * Title: {@link BCcProtocolCommonTOHelper}
 * </p>
 * <p>
 * Description: protocol common TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/23/2020 12:45 PM
 */
@Service
public abstract class BCcProtocolCommonTOHelper extends BCcCommonTOHelper {

	/**
	 * @param aProtocolBehaviorInfoOTO OTO to fill
	 * @param aCarModelSetType car model set type
	 * @param aProtocolCreationStrategy protocol creation strategy
	 * @param aIsImportedCarModelSupported is imported car model supported
	 * @param aIsCustomCarModelSupported is customer car model supported
	 * @param aIsCarCountRequired is car count required
	 * @return filled OTO
	 */
	public BCigdProtocolBehaviorInfoOTO fillProtocolBehaviorInfoOTO(
			BCigdProtocolBehaviorInfoOTO aProtocolBehaviorInfoOTO,
			BCnProtocolCarModelSetType aCarModelSetType,
			BCnProtocolCreationStrategy aProtocolCreationStrategy,
			boolean aIsImportedCarModelSupported,
			boolean aIsCustomCarModelSupported,
			boolean aIsCarCountRequired) {

		aProtocolBehaviorInfoOTO.setCarModelSetType(aCarModelSetType);
		aProtocolBehaviorInfoOTO.setProtocolCreationStrategy(aProtocolCreationStrategy);
		aProtocolBehaviorInfoOTO.setImportedCarModelSupported(aIsImportedCarModelSupported);
		aProtocolBehaviorInfoOTO.setCustomCarModelSupported(aIsCustomCarModelSupported);
		aProtocolBehaviorInfoOTO.setCarCountRequired(aIsCarCountRequired);

		return aProtocolBehaviorInfoOTO;
	}

	/**
	 * @param aProtocolBehaviorInfoOTO OTO to fill
	 * @param aProtocolTypeEO Source data
	 * @return filled OTO
	 */
	public BCigdProtocolBehaviorInfoOTO fillProtocolBehaviorInfoOTO(
			BCigdProtocolBehaviorInfoOTO aProtocolBehaviorInfoOTO,
			BCcProtocolTypeEO aProtocolTypeEO) {

		BCnProtocolCarModelSetType carModelSetType = aProtocolTypeEO.getCarModelSetType();
		BCnProtocolCreationStrategy protocolCreationStrategy = BCnProtocolCarModelSetType.STANDARD.equals(carModelSetType)
				? aProtocolTypeEO.getProtocolCreationStrategy()
				: null;

		aProtocolBehaviorInfoOTO.setCarModelSetType(carModelSetType);
		aProtocolBehaviorInfoOTO.setProtocolCreationStrategy(protocolCreationStrategy);
		aProtocolBehaviorInfoOTO.setImportedCarModelSupported(aProtocolTypeEO.isImportedCarModelSupported());
		aProtocolBehaviorInfoOTO.setCustomCarModelSupported(aProtocolTypeEO.isCustomCarModelSupported());
		aProtocolBehaviorInfoOTO.setCarCountRequired(aProtocolTypeEO.isCarCountRequired());

		return aProtocolBehaviorInfoOTO;
	}

	/**
	 * Fills {@link BCiProtocolTypeKeyValueOTO}
	 *
	 * @param aProtocolTypeKeyValueOTO TO to fill
	 * @param aProtocolTypeEO Source data
	 * @return Filled OTO
	 */
	public BCigdProtocolTypeKeyValueOTO fillProtocolTypeKeyValueOTO(
			BCigdProtocolTypeKeyValueOTO aProtocolTypeKeyValueOTO,
			BCcProtocolTypeEO aProtocolTypeEO) {

		fillKeyValueOTO(aProtocolTypeKeyValueOTO, aProtocolTypeEO.getProtocolTypeId(), aProtocolTypeEO.getProtocolTypeName());

		aProtocolTypeKeyValueOTO.setProtocolLevel(aProtocolTypeEO.getProtocolLevel());
		aProtocolTypeKeyValueOTO.setProtocolSalesType(aProtocolTypeEO.getProtocolSalesType());
		aProtocolTypeKeyValueOTO.setProtocolBuybackType(aProtocolTypeEO.getProtocolBuybackType());

		return aProtocolTypeKeyValueOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO} as promo code
	 *
	 * @param aKeyValueOTO OTO to fill
	 * @param aPromoCodeEO the promo code
	 * @return Filled OTO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillPromoCodeKeyValue(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcPromoCodeEO aPromoCodeEO) {
		return fillKeyValueOTO(
				aKeyValueOTO,
				aPromoCodeEO.getPromoCodeId(),
				aPromoCodeEO.getPromoCode() + " (" + aPromoCodeEO.getPromoCodeName() + ")");
	}

}
