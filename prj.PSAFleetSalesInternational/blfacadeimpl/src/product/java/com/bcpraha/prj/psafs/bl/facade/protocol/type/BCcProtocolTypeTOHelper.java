package com.bcpraha.prj.psafs.bl.facade.protocol.type;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.protocol.type.BCiProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.common.BCcProtocolCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCigdProtocolTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCigdProtocolTypeDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcProtocolTypeTOHelper}
 * </p>
 * <p>
 * Description: Protocol type TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/19/2020 12:21 PM
 */
@Service
public class BCcProtocolTypeTOHelper extends BCcProtocolCommonTOHelper {

	/**
	 * Fills {@link BCiProtocolTypeBrowseViewOTO}
	 *
	 * @param aProtocolTypeBrowseViewOTO protocol type browse view OTO
	 * @param aProtocolTypeItemList protocol type browse data
	 * @param aTotalCount total count
	 * @param aProtocolTypeCreationPermissionLevel permission level
	 * @param aProtocolTypeListExportPermissionLevel permission level
	 * @return filled protocol type OTO
	 */
	public BCigdProtocolTypeBrowseViewOTO fillProtocolTypeBrowseViewOTO(
			BCigdProtocolTypeBrowseViewOTO aProtocolTypeBrowseViewOTO,
			List<BCiProtocolTypeItemOTO> aProtocolTypeItemList,
			Long aTotalCount,
			BCnPermissionLevel aProtocolTypeCreationPermissionLevel,
			BCnPermissionLevel aProtocolTypeListExportPermissionLevel) {

		fillBaseDataList(aProtocolTypeBrowseViewOTO, aProtocolTypeItemList, aTotalCount);

		aProtocolTypeBrowseViewOTO.setProtocolTypeCreationPermissionLevel(aProtocolTypeCreationPermissionLevel);
		aProtocolTypeBrowseViewOTO.setProtocolTypeListExportPermissionLevel(aProtocolTypeListExportPermissionLevel);

		return aProtocolTypeBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolTypeDetailOTO}
	 *
	 * @param aProtocolTypeDetailOTO TO to fill
	 * @param aProtocolTypeEO Source data
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aProtocolLevelFieldPermissionLevel Permission level
	 * @param aProtocolSalesTypeFieldPermissionLevel Permission level
	 * @param aProtocolBuybackTypeFieldPermissionLevel Permission level
	 * @param aProtocolBehaviorFieldsPermissionLevel Permission level
	 * @param aProtocolTypeModificationPermissionLevel Permission level
	 * @param aProtocolTypeDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdProtocolTypeDetailOTO fillProtocolTypeDetailOTO(
			BCigdProtocolTypeDetailOTO aProtocolTypeDetailOTO,
			BCcProtocolTypeEO aProtocolTypeEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolLevelFieldPermissionLevel,
			BCnPermissionLevel aProtocolSalesTypeFieldPermissionLevel,
			BCnPermissionLevel aProtocolBuybackTypeFieldPermissionLevel,
			BCnPermissionLevel aProtocolBehaviorFieldsPermissionLevel,
			BCnPermissionLevel aProtocolTypeModificationPermissionLevel,
			BCnPermissionLevel aProtocolTypeDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(aProtocolTypeDetailOTO, aProtocolTypeEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aProtocolTypeDetailOTO, aProtocolTypeEO);
		fillProtocolBehaviorInfoOTO(aProtocolTypeDetailOTO, aProtocolTypeEO);

		aProtocolTypeDetailOTO.setProtocolTypeId(aProtocolTypeEO.getProtocolTypeId());
		aProtocolTypeDetailOTO.setProtocolTypeCode(aProtocolTypeEO.getProtocolTypeCode());
		aProtocolTypeDetailOTO.setProtocolTypeName(aProtocolTypeEO.getProtocolTypeName());
		aProtocolTypeDetailOTO.setProtocolLevel(aProtocolTypeEO.getProtocolLevel());
		aProtocolTypeDetailOTO.setProtocolSalesType(aProtocolTypeEO.getProtocolSalesType());
		aProtocolTypeDetailOTO.setProtocolBuybackType(aProtocolTypeEO.getProtocolBuybackType());
		aProtocolTypeDetailOTO.setActive(aProtocolTypeEO.isActive());
		aProtocolTypeDetailOTO.setState(aProtocolTypeEO.isActive() ? BCnDataLifecycleState.ACTIVE : BCnDataLifecycleState.INACTIVE);
		aProtocolTypeDetailOTO.setChangeTimestamp(aProtocolTypeEO.getChangeTimestamp());

		aProtocolTypeDetailOTO.setProtocolLevelFieldPermissionLevel(aProtocolLevelFieldPermissionLevel);
		aProtocolTypeDetailOTO.setProtocolSalesTypeFieldPermissionLevel(aProtocolSalesTypeFieldPermissionLevel);
		aProtocolTypeDetailOTO.setProtocolBuybackTypeFieldPermissionLevel(aProtocolBuybackTypeFieldPermissionLevel);
		aProtocolTypeDetailOTO.setProtocolBehaviorFieldsPermissionLevel(aProtocolBehaviorFieldsPermissionLevel);
		aProtocolTypeDetailOTO.setProtocolTypeModificationPermissionLevel(aProtocolTypeModificationPermissionLevel);
		aProtocolTypeDetailOTO.setProtocolTypeDeletionPermissionLevel(aProtocolTypeDeletionPermissionLevel);

		return aProtocolTypeDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolTypeDetailOTO}
	 *
	 * @param aProtocolTypeDetailOTO TO to fill
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aProtocolLevelFieldPermissionLevel Permission level
	 * @param aProtocolSalesTypeFieldPermissionLevel Permission level
	 * @param aProtocolBuybackTypeFieldPermissionLevel Permission level
	 * @param aProtocolBehaviorFieldsPermissionLevel Permission level
	 * @param aProtocolTypeModificationPermissionLevel Permission level
	 * @param aProtocolTypeDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdProtocolTypeDetailOTO fillProtocolTypeDetailOTOForNew(
			BCigdProtocolTypeDetailOTO aProtocolTypeDetailOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolLevelFieldPermissionLevel,
			BCnPermissionLevel aProtocolSalesTypeFieldPermissionLevel,
			BCnPermissionLevel aProtocolBuybackTypeFieldPermissionLevel,
			BCnPermissionLevel aProtocolBehaviorFieldsPermissionLevel,
			BCnPermissionLevel aProtocolTypeModificationPermissionLevel,
			BCnPermissionLevel aProtocolTypeDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aProtocolTypeDetailOTO,
				aMarketEO,
				aMandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aProtocolTypeDetailOTO, BCnDataOriginType.APPLICATION);

		fillProtocolBehaviorInfoOTO(
				aProtocolTypeDetailOTO,
				BCnProtocolCarModelSetType.STANDARD,
				BCnProtocolCreationStrategy.CAR_MODELS_ON_REQUEST,
				false,
				false,
				false);

		aProtocolTypeDetailOTO.setProtocolTypeId(null);
		aProtocolTypeDetailOTO.setProtocolTypeCode(null);
		aProtocolTypeDetailOTO.setProtocolTypeName(null);
		aProtocolTypeDetailOTO.setProtocolLevel(null);
		aProtocolTypeDetailOTO.setProtocolSalesType(null);
		aProtocolTypeDetailOTO.setProtocolBuybackType(null);
		aProtocolTypeDetailOTO.setActive(true);
		aProtocolTypeDetailOTO.setState(BCnDataLifecycleState.CREATED);
		aProtocolTypeDetailOTO.setChangeTimestamp(null);

		aProtocolTypeDetailOTO.setProtocolLevelFieldPermissionLevel(aProtocolLevelFieldPermissionLevel);
		aProtocolTypeDetailOTO.setProtocolSalesTypeFieldPermissionLevel(aProtocolSalesTypeFieldPermissionLevel);
		aProtocolTypeDetailOTO.setProtocolBuybackTypeFieldPermissionLevel(aProtocolBuybackTypeFieldPermissionLevel);
		aProtocolTypeDetailOTO.setProtocolBehaviorFieldsPermissionLevel(aProtocolBehaviorFieldsPermissionLevel);

		aProtocolTypeDetailOTO.setProtocolTypeModificationPermissionLevel(aProtocolTypeModificationPermissionLevel);
		aProtocolTypeDetailOTO.setProtocolTypeDeletionPermissionLevel(aProtocolTypeDeletionPermissionLevel);

		return aProtocolTypeDetailOTO;
	}
}
