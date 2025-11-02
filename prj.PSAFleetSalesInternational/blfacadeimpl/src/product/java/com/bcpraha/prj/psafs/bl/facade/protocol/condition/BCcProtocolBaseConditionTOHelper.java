package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionOptionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCiProtocolBaseConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCiProtocolBaseConditionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCigdProtocolBaseConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCigdProtocolBaseConditionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.common.BCcProtocolCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.common.BCcgdProtocolBehaviorInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.common.BCiProtocolBehaviorInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionPromoCodeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionPromoCodeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionOptionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionOptionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionPromoCodeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdProtocolBaseConditionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiProtocolBaseConditionHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCigdProtocolBaseConditionHistoryItemOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCcbEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionTcoEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionTOHelper}
 * </p>
 * <p>
 * Description: protocol base condition TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/16/2020 1:50 PM
 */
@Service
public class BCcProtocolBaseConditionTOHelper extends BCcProtocolCommonTOHelper {

	/**
	 * Fills {@link BCiProtocolBaseConditionBrowseViewOTO}
	 *
	 * @param aProtocolBaseConditionBrowseViewOTO protocol base condition browse view OTO
	 * @param aProtocolBaseConditionItemList protocol base condition browse data
	 * @param aTotalCount total count
	 * @param aProtocolBaseConditionCreationPermissionLevel permission level
	 * @param aProtocolBaseConditionListExportPermissionLevel permission level
	 * @return filled protocol base condition OTO
	 */
	public BCigdProtocolBaseConditionBrowseViewOTO fillProtocolBaseConditionBrowseViewOTO(
			BCigdProtocolBaseConditionBrowseViewOTO aProtocolBaseConditionBrowseViewOTO,
			List<BCiProtocolBaseConditionItemOTO> aProtocolBaseConditionItemList,
			Long aTotalCount,
			BCnPermissionLevel aProtocolBaseConditionCreationPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionListExportPermissionLevel) {

		fillBaseDataList(aProtocolBaseConditionBrowseViewOTO, aProtocolBaseConditionItemList, aTotalCount);

		aProtocolBaseConditionBrowseViewOTO.setProtocolBaseConditionCreationPermissionLevel(aProtocolBaseConditionCreationPermissionLevel);
		aProtocolBaseConditionBrowseViewOTO.setProtocolBaseConditionListExportPermissionLevel(aProtocolBaseConditionListExportPermissionLevel);

		return aProtocolBaseConditionBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionDetailOTO}
	 *
	 * @param aProtocolBaseConditionDetailOTO TO to fill
	 * @param aProtocolBaseConditionEO Source data
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aScoringGroupNameFieldPermissionLevel Permission level
	 * @param aScoringLevelFieldPermissionLevel Permission level
	 * @param aViewProtocolBaseConditionBaseDataPermissionLevel Permission level
	 * @param aViewProtocolBaseConditionCarModelListPermissionLevel Permission level
	 * @param aViewProtocolBaseConditionOptionListPermissionLevel Permission level
	 * @param aViewProtocolCreationDescriptorListPermissionLevel Permission level
	 * @param aViewProtocolMassModificationListPermissionLevel Permission level
	 * @param aProtocolBaseConditionDeletionPermissionLevel Permission level
	 * @param aProtocolBaseConditionSplittingPermissionLevel Permission level
	 * @param aProtocolBaseConditionDataUploadPermissionLevel Permission level
	 * @param aProtocolBaseConditionTemplateGenerationPermissionLevel Permission level
	 * @param aProtocolBaseConditionStateModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdProtocolBaseConditionDetailOTO fillProtocolBaseConditionDetailOTO(
			BCigdProtocolBaseConditionDetailOTO aProtocolBaseConditionDetailOTO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aScoringGroupNameFieldPermissionLevel,
			BCnPermissionLevel aScoringLevelFieldPermissionLevel,
			BCnPermissionLevel aViewProtocolBaseConditionBaseDataPermissionLevel,
			BCnPermissionLevel aViewProtocolBaseConditionCarModelListPermissionLevel,
			BCnPermissionLevel aViewProtocolBaseConditionOptionListPermissionLevel,
			BCnPermissionLevel aViewProtocolCreationDescriptorListPermissionLevel,
			BCnPermissionLevel aViewProtocolMassModificationListPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionDeletionPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionSplittingPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionDataUploadPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionTemplateGenerationPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionStateModificationPermissionLevel) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();

		fillProtocolBaseConditionDetailOTO(
				aProtocolBaseConditionDetailOTO,
				protocolTypeEO.getMarket(),
				protocolTypeEO.getMandant(),
				aProtocolBaseConditionEO.getOriginType(),
				aProtocolBaseConditionEO,
				aProtocolBaseConditionEO.getScoringGroupProtocolBaseCondition(),
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel,
				aScoringGroupNameFieldPermissionLevel,
				aScoringLevelFieldPermissionLevel,
				aViewProtocolBaseConditionBaseDataPermissionLevel,
				aViewProtocolBaseConditionCarModelListPermissionLevel,
				aViewProtocolBaseConditionOptionListPermissionLevel,
				aViewProtocolCreationDescriptorListPermissionLevel,
				aViewProtocolMassModificationListPermissionLevel,
				aProtocolBaseConditionDeletionPermissionLevel,
				aProtocolBaseConditionSplittingPermissionLevel,
				aProtocolBaseConditionDataUploadPermissionLevel,
				aProtocolBaseConditionTemplateGenerationPermissionLevel,
				aProtocolBaseConditionStateModificationPermissionLevel);

		return aProtocolBaseConditionDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionDetailOTO}
	 *
	 * @param aProtocolBaseConditionDetailOTO TO to fill
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aOriginType origin type
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aScoringGroupNameFieldPermissionLevel Permission level
	 * @param aScoringLevelFieldPermissionLevel Permission level
	 * @param aViewProtocolBaseConditionBaseDataPermissionLevel Permission level
	 * @param aViewProtocolBaseConditionCarModelListPermissionLevel Permission level
	 * @param aViewProtocolBaseConditionOptionListPermissionLevel Permission level
	 * @param aViewProtocolCreationDescriptorListPermissionLevel permission level
	 * @param aViewProtocolMassModificationListPermissionLevel permission level
	 * @param aProtocolBaseConditionDeletionPermissionLevel Permission level
	 * @param aProtocolBaseConditionSplittingPermissionLevel Permission level
	 * @param aProtocolBaseConditionDataUploadPermissionLevel Permission level
	 * @param aProtocolBaseConditionTemplateGenerationPermissionLevel Permission level
	 * @param aProtocolBaseConditionStateModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdProtocolBaseConditionDetailOTO fillProtocolBaseConditionDetailOTOForNew(
			BCigdProtocolBaseConditionDetailOTO aProtocolBaseConditionDetailOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnDataOriginType aOriginType,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aScoringGroupNameFieldPermissionLevel,
			BCnPermissionLevel aScoringLevelFieldPermissionLevel,
			BCnPermissionLevel aViewProtocolBaseConditionBaseDataPermissionLevel,
			BCnPermissionLevel aViewProtocolBaseConditionCarModelListPermissionLevel,
			BCnPermissionLevel aViewProtocolBaseConditionOptionListPermissionLevel,
			BCnPermissionLevel aViewProtocolCreationDescriptorListPermissionLevel,
			BCnPermissionLevel aViewProtocolMassModificationListPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionDeletionPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionSplittingPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionDataUploadPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionTemplateGenerationPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionStateModificationPermissionLevel) {

		fillProtocolBaseConditionDetailOTO(
				aProtocolBaseConditionDetailOTO,
				aMarketEO,
				aMandantEO,
				aOriginType,
				null,
				null,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel,
				aScoringGroupNameFieldPermissionLevel,
				aScoringLevelFieldPermissionLevel,
				aViewProtocolBaseConditionBaseDataPermissionLevel,
				aViewProtocolBaseConditionCarModelListPermissionLevel,
				aViewProtocolBaseConditionOptionListPermissionLevel,
				aViewProtocolCreationDescriptorListPermissionLevel,
				aViewProtocolMassModificationListPermissionLevel,
				aProtocolBaseConditionDeletionPermissionLevel,
				aProtocolBaseConditionSplittingPermissionLevel,
				aProtocolBaseConditionDataUploadPermissionLevel,
				aProtocolBaseConditionTemplateGenerationPermissionLevel,
				aProtocolBaseConditionStateModificationPermissionLevel
		);

		return aProtocolBaseConditionDetailOTO;
	}

	private BCigdProtocolBaseConditionDetailOTO fillProtocolBaseConditionDetailOTO(
			BCigdProtocolBaseConditionDetailOTO aProtocolBaseConditionDetailOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnDataOriginType aOriginType,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcScoringGroupProtocolBaseConditionEO aScoringGroupProtocolBaseConditionEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aScoringGroupNameFieldPermissionLevel,
			BCnPermissionLevel aScoringLevelFieldPermissionLevel,
			BCnPermissionLevel aViewProtocolBaseConditionBaseDataPermissionLevel,
			BCnPermissionLevel aViewProtocolBaseConditionCarModelListPermissionLevel,
			BCnPermissionLevel aViewProtocolBaseConditionOptionListPermissionLevel,
			BCnPermissionLevel aViewProtocolCreationDescriptorListPermissionLevel,
			BCnPermissionLevel aViewProtocolMassModificationListPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionDeletionPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionSplittingPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionDataUploadPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionTemplateGenerationPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionStateModificationPermissionLevel) {

		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO =
				aScoringGroupProtocolBaseConditionEO == null ? null : aScoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType();
		BCcScoringGroupEO scoringGroupEO = scoringGroupProtocolTypeEO == null ? null : scoringGroupProtocolTypeEO.getScoringGroup();

		fillMarketMandantContextAwareOTO(
				aProtocolBaseConditionDetailOTO,
				aMarketEO,
				aMandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aProtocolBaseConditionDetailOTO, aOriginType);

		aProtocolBaseConditionDetailOTO.setProtocolBaseConditionId(
				aProtocolBaseConditionEO == null ? null : aProtocolBaseConditionEO.getProtocolBaseConditionId());
		aProtocolBaseConditionDetailOTO.setChangeTimestamp(
				aProtocolBaseConditionEO == null ? null : aProtocolBaseConditionEO.getChangeTimestamp());
		aProtocolBaseConditionDetailOTO.setProtocolBaseConditionCode(
				aProtocolBaseConditionEO == null ? null : aProtocolBaseConditionEO.getProtocolBaseConditionCode());
		aProtocolBaseConditionDetailOTO.setProtocolBaseConditionName(
				aProtocolBaseConditionEO == null ? null : aProtocolBaseConditionEO.getProtocolBaseConditionName());
		aProtocolBaseConditionDetailOTO.setState(
				aProtocolBaseConditionEO == null ? null : aProtocolBaseConditionEO.getState());
		aProtocolBaseConditionDetailOTO.setProtocolTypeName(aProtocolBaseConditionEO == null
				? null
				: aProtocolBaseConditionEO.getProtocolType().getProtocolTypeName());
		aProtocolBaseConditionDetailOTO.setScoringGroupName(scoringGroupEO == null ? null : scoringGroupEO.getScoringGroupName());
		aProtocolBaseConditionDetailOTO.setScoringLevel(
				scoringGroupProtocolTypeEO == null ? null : scoringGroupProtocolTypeEO.getScoringLevel());
		aProtocolBaseConditionDetailOTO.setCreatedAt(aProtocolBaseConditionEO == null ? null : aProtocolBaseConditionEO.getCreatedAt());
		aProtocolBaseConditionDetailOTO.setChangedAt(aProtocolBaseConditionEO == null ? null : aProtocolBaseConditionEO.getChangedAt());
		aProtocolBaseConditionDetailOTO.setCreatedByUserName(
				aProtocolBaseConditionEO != null ? resolveDisplayName(aProtocolBaseConditionEO.getCreatedBy()) : null);
		aProtocolBaseConditionDetailOTO.setChangedByUserName(
				aProtocolBaseConditionEO != null ? resolveDisplayName(aProtocolBaseConditionEO.getChangedBy()) : null);

		aProtocolBaseConditionDetailOTO.setViewProtocolBaseConditionBaseDataPermissionLevel(aViewProtocolBaseConditionBaseDataPermissionLevel);
		aProtocolBaseConditionDetailOTO.setScoringGroupNameFieldPermissionLevel(aScoringGroupNameFieldPermissionLevel);
		aProtocolBaseConditionDetailOTO.setScoringLevelFieldPermissionLevel(aScoringLevelFieldPermissionLevel);
		aProtocolBaseConditionDetailOTO.setViewProtocolBaseConditionCarModelListPermissionLevel(
				aViewProtocolBaseConditionCarModelListPermissionLevel);
		aProtocolBaseConditionDetailOTO.setViewProtocolBaseConditionOptionListPermissionLevel(
				aViewProtocolBaseConditionOptionListPermissionLevel);
		aProtocolBaseConditionDetailOTO.setViewProtocolCreationDescriptorListPermissionLevel(aViewProtocolCreationDescriptorListPermissionLevel);
		aProtocolBaseConditionDetailOTO.setViewProtocolMassModificationListPermissionLevel(aViewProtocolMassModificationListPermissionLevel);
		aProtocolBaseConditionDetailOTO.setProtocolBaseConditionDeletionPermissionLevel(aProtocolBaseConditionDeletionPermissionLevel);
		aProtocolBaseConditionDetailOTO.setProtocolBaseConditionSplittingPermissionLevel(aProtocolBaseConditionSplittingPermissionLevel);

		aProtocolBaseConditionDetailOTO.setProtocolBaseConditionDataUploadPermissionLevel(aProtocolBaseConditionDataUploadPermissionLevel);
		aProtocolBaseConditionDetailOTO.setProtocolBaseConditionTemplateGenerationPermissionLevel(
				aProtocolBaseConditionTemplateGenerationPermissionLevel);

		aProtocolBaseConditionDetailOTO.setProtocolBaseConditionStateModificationPermissionLevel(
				aProtocolBaseConditionStateModificationPermissionLevel);

		return aProtocolBaseConditionDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionBaseDataOTO}
	 *
	 * @param aProtocolBaseConditionBaseDataOTO TO to fill
	 * @param aProtocolBaseConditionEO Source data
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aProtocolTypeFieldPermissionLevel Permission level
	 * @param aValidSinceFieldPermissionLevel Permission level
	 * @param aValidUntilFieldPermissionLevel Permission level
	 * @param aCarModelSetFieldPermissionLevel Permission level
	 * @param aDefaultDiscountTypeFieldPermissionLevel Permission level
	 * @param aPromoCodesFieldPermissionLevel Permission level
	 * @param aProtocolBaseConditionLeaserListFieldPermissionLevel Permission level
	 * @param aTcoFieldPermissionLevel Permission level
	 * @param aCcbCodeFieldPermissionLevel Permission level
	 * @param aProtocolBaseConditionBaseDataModificationPermissionLevel Permission level
	 * @param aProtocolBaseConditionDataExportPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdProtocolBaseConditionBaseDataOTO fillProtocolBaseConditionBaseDataOTO(
			BCigdProtocolBaseConditionBaseDataOTO aProtocolBaseConditionBaseDataOTO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolTypeFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aCarModelSetFieldPermissionLevel,
			BCnPermissionLevel aDefaultDiscountTypeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodesFieldPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionLeaserListFieldPermissionLevel,
			BCnPermissionLevel aTcoFieldPermissionLevel,
			BCnPermissionLevel aCcbCodeFieldPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionBaseDataModificationPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionDataExportPermissionLevel) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();

		List<BCiProtocolBaseConditionLeaserItemOTO> protocolBaseConditionLeaserItemList = aProtocolBaseConditionEO.getProtocolBaseConditionLeaserCollection().stream()
				.map(protocolBaseConditionLeaser -> fillProtocolBaseConditionLeaserItemOTO(
						new BCcgdProtocolBaseConditionLeaserItemOTO(),
						protocolBaseConditionLeaser))
				.collect(Collectors.toList());

		fillProtocolBaseConditionBaseDataOTO(
				aProtocolBaseConditionBaseDataOTO,
				protocolTypeEO.getMarket(),
				protocolTypeEO.getMandant(),
				aProtocolBaseConditionEO,
				protocolTypeEO,
				aProtocolBaseConditionEO.getValidSince(),
				aProtocolBaseConditionEO.getValidUntil(),
				aProtocolBaseConditionEO.getState(),
				aProtocolBaseConditionEO.getCarModelSet(),
				aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection(),
				protocolBaseConditionLeaserItemList,
				aProtocolBaseConditionEO.getTcoUsageType(),
				aProtocolBaseConditionEO.getProtocolBaseConditionTcoCollection(),
				aProtocolBaseConditionEO.getCcbUsageType(),
				aProtocolBaseConditionEO.getProtocolBaseConditionCcbCollection(),
				aMinimalValidSince,
				aMaximalValidSince,
				aMinimalValidUntil,
				aMaximalValidUntil,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel,
				aProtocolTypeFieldPermissionLevel,
				aValidSinceFieldPermissionLevel,
				aValidUntilFieldPermissionLevel,
				aCarModelSetFieldPermissionLevel,
				aDefaultDiscountTypeFieldPermissionLevel,
				aPromoCodesFieldPermissionLevel,
				aProtocolBaseConditionLeaserListFieldPermissionLevel,
				aTcoFieldPermissionLevel,
				aCcbCodeFieldPermissionLevel,
				aProtocolBaseConditionBaseDataModificationPermissionLevel, aProtocolBaseConditionDataExportPermissionLevel);

		return aProtocolBaseConditionBaseDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionBaseDataOTO}
	 *
	 * @param aProtocolBaseConditionBaseDataOTO TO to fill
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aSourceProtocolBaseConditionEO protocol base condition EO
	 * @param aValidSince valid since
	 * @param aCarModelSetEO The car model set
	 * @param aProtocolBaseConditionPromoCodeCollection the collection of the protocol base condition promo codes
	 * @param aProtocolBaseConditionLeaserCollection leaser collection
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aProtocolTypeFieldPermissionLevel Permission level
	 * @param aValidSinceFieldPermissionLevel Permission level
	 * @param aValidUntilFieldPermissionLevel Permission level
	 * @param aCarModelSetFieldPermissionLevel Permission level
	 * @param aDefaultDiscountTypeFieldPermissionLevel Permission level
	 * @param aPromoCodesFieldPermissionLevel Permission level
	 * @param aProtocolBaseConditionLeaserListFieldPermissionLevel Permission level
	 * @param aTcoFieldPermissionLevel Permission level
	 * @param aCcbCodeFieldPermissionLevel permission level
	 * @param aProtocolBaseConditionBaseDataModificationPermissionLevel Permission level
	 * @param aProtocolBaseConditionDataExportPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdProtocolBaseConditionBaseDataOTO fillProtocolBaseConditionBaseDataOTOForNew(
			BCigdProtocolBaseConditionBaseDataOTO aProtocolBaseConditionBaseDataOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcProtocolBaseConditionEO aSourceProtocolBaseConditionEO,
			Date aValidSince,
			BCcCarModelSetEO aCarModelSetEO,
			Collection<BCcProtocolBaseConditionPromoCodeEO> aProtocolBaseConditionPromoCodeCollection,
			Collection<BCcProtocolBaseConditionLeaserEO> aProtocolBaseConditionLeaserCollection,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolTypeFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aCarModelSetFieldPermissionLevel,
			BCnPermissionLevel aDefaultDiscountTypeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodesFieldPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionLeaserListFieldPermissionLevel,
			BCnPermissionLevel aTcoFieldPermissionLevel,
			BCnPermissionLevel aCcbCodeFieldPermissionLevel, BCnPermissionLevel aProtocolBaseConditionBaseDataModificationPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionDataExportPermissionLevel) {

		List<BCiProtocolBaseConditionLeaserItemOTO> protocolBaseConditionLeaserList = aProtocolBaseConditionLeaserCollection.stream()
				.map(protocolBaseConditionLeaser -> fillProtocolBaseConditionLeaserItemOTO(
						new BCcgdProtocolBaseConditionLeaserItemOTO(), protocolBaseConditionLeaser))
				.collect(Collectors.toList());

		BCcProtocolTypeEO protocolTypeEO;
		Date validUntil;
		BCnProtocolBaseConditionTcoUsageType tcoUsageType;
		Collection<BCcProtocolBaseConditionTcoEO> tcoCollection;
		BCnProtocolBaseConditionCcbUsageType ccbUsageType;
		Collection<BCcProtocolBaseConditionCcbEO> ccbCollection;
		if (aSourceProtocolBaseConditionEO != null) {
			protocolTypeEO = aSourceProtocolBaseConditionEO.getProtocolType();
			validUntil = aSourceProtocolBaseConditionEO.getValidUntil();
			tcoUsageType = aSourceProtocolBaseConditionEO.getTcoUsageType();
			tcoCollection = aSourceProtocolBaseConditionEO.getProtocolBaseConditionTcoCollection();
			ccbUsageType = aSourceProtocolBaseConditionEO.getCcbUsageType();
			ccbCollection = aSourceProtocolBaseConditionEO.getProtocolBaseConditionCcbCollection();
		}
		else {
			protocolTypeEO = null;
			validUntil = null;
			tcoUsageType = BCnProtocolBaseConditionTcoUsageType.PROTOCOL_BASE_CONDITION;
			tcoCollection = Collections.emptyList();
			ccbUsageType = BCnProtocolBaseConditionCcbUsageType.SHARED;
			ccbCollection = Collections.emptyList();
		}

		fillProtocolBaseConditionBaseDataOTO(
				aProtocolBaseConditionBaseDataOTO,
				aMarketEO,
				aMandantEO,
				null,
				protocolTypeEO,
				aValidSince,
				validUntil,
				BCnProtocolBaseConditionState.IN_PROCESS,
				aCarModelSetEO,
				aProtocolBaseConditionPromoCodeCollection,
				protocolBaseConditionLeaserList,
				tcoUsageType,
				tcoCollection,
				ccbUsageType,
				ccbCollection,
				aMinimalValidSince,
				aMaximalValidSince,
				aMinimalValidUntil,
				aMaximalValidUntil,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel,
				aProtocolTypeFieldPermissionLevel,
				aValidSinceFieldPermissionLevel,
				aValidUntilFieldPermissionLevel,
				aCarModelSetFieldPermissionLevel,
				aDefaultDiscountTypeFieldPermissionLevel,
				aPromoCodesFieldPermissionLevel,
				aProtocolBaseConditionLeaserListFieldPermissionLevel,
				aTcoFieldPermissionLevel,
				aCcbCodeFieldPermissionLevel,
				aProtocolBaseConditionBaseDataModificationPermissionLevel, aProtocolBaseConditionDataExportPermissionLevel);

		return aProtocolBaseConditionBaseDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionLeaserItemOTO}
	 *
	 * @param aProtocolBaseConditionLeaserItemOTO TO to fill
	 * @param aProtocolBaseConditionLeaserEO aProtocolBaseConditionLeaserEO
	 * @return Filled TO
	 */
	public BCigdProtocolBaseConditionLeaserItemOTO fillProtocolBaseConditionLeaserItemOTO(
			BCigdProtocolBaseConditionLeaserItemOTO aProtocolBaseConditionLeaserItemOTO,
			BCcProtocolBaseConditionLeaserEO aProtocolBaseConditionLeaserEO) {

		BCcCustomerEO leaserCustomer = aProtocolBaseConditionLeaserEO.getLeaserCustomer();

		return fillProtocolBaseConditionLeaserItemOTO(aProtocolBaseConditionLeaserItemOTO, leaserCustomer);
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionLeaserItemOTO}
	 *
	 * @param aProtocolBaseConditionLeaserItemOTO TO to fill
	 * @param aCustomerEO aCustomerEO
	 * @return Filled TO
	 */
	public BCigdProtocolBaseConditionLeaserItemOTO fillProtocolBaseConditionLeaserItemOTO(
			BCigdProtocolBaseConditionLeaserItemOTO aProtocolBaseConditionLeaserItemOTO,
			BCcCustomerEO aCustomerEO) {

		aProtocolBaseConditionLeaserItemOTO.setCustomerId(aCustomerEO.getCustomerId());
		aProtocolBaseConditionLeaserItemOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aProtocolBaseConditionLeaserItemOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());

		return aProtocolBaseConditionLeaserItemOTO;
	}

	private BCigdProtocolBaseConditionBaseDataOTO fillProtocolBaseConditionBaseDataOTO(
			BCigdProtocolBaseConditionBaseDataOTO aProtocolBaseConditionBaseDataOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolTypeEO aProtocolTypeEO,
			Date aValidSince,
			Date aValidUntil,
			BCnProtocolBaseConditionState aProtocolBaseConditionState,
			BCcCarModelSetEO aCarModelSetEO,
			Collection<BCcProtocolBaseConditionPromoCodeEO> aProtocolBaseConditionPromoCodeCollection,
			List<BCiProtocolBaseConditionLeaserItemOTO> aProtocolBaseConditionLeaserList,
			BCnProtocolBaseConditionTcoUsageType aTcoUsageType,
			Collection<BCcProtocolBaseConditionTcoEO> aProtocolBaseConditionTcoCollection,
			BCnProtocolBaseConditionCcbUsageType aCcbUsageType,
			Collection<BCcProtocolBaseConditionCcbEO> aProtocolBaseConditionCcbCollection,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolTypeFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aCarModelSetFieldPermissionLevel,
			BCnPermissionLevel aDefaultDiscountTypeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodesFieldPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionLeaserListFieldPermissionLevel,
			BCnPermissionLevel aTcoFieldPermissionLevel,
			BCnPermissionLevel aCcbFieldPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionBaseDataModificationPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionDataExportPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aProtocolBaseConditionBaseDataOTO,
				aMarketEO,
				aMandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		BCiKeyValueOTO<BCcDataId, String> protocolTypeOTO;
		BCnProtocolLevel protocolLevel;
		BCnProtocolSalesType protocolSalesType;
		BCnProtocolBuybackType protocolBuybackType;
		BCiProtocolBehaviorInfoOTO protocolBehaviorInfoOTO;

		if (aProtocolTypeEO != null) {

			protocolTypeOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aProtocolTypeEO.getProtocolTypeId(),
					aProtocolTypeEO.getProtocolTypeName());

			protocolLevel = aProtocolTypeEO.getProtocolLevel();
			protocolSalesType = aProtocolTypeEO.getProtocolSalesType();
			protocolBuybackType = aProtocolTypeEO.getProtocolBuybackType();

			protocolBehaviorInfoOTO = fillProtocolBehaviorInfoOTO(
					new BCcgdProtocolBehaviorInfoOTO(),
					aProtocolTypeEO);

		}
		else {
			protocolTypeOTO = null;
			protocolLevel = null;
			protocolSalesType = null;
			protocolBuybackType = null;
			protocolBehaviorInfoOTO = null;
		}

		BCiKeyValueOTO<BCcDataId, String> carModelSetOTO;
		if (aCarModelSetEO != null) {
			carModelSetOTO = fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aCarModelSetEO.getCarModelSetId(), aCarModelSetEO.getCarModelSetName());
		}
		else {
			carModelSetOTO = null;
		}

		List<BCiProtocolBaseConditionPromoCodeKeyValueOTO> promoCodeList = aProtocolBaseConditionPromoCodeCollection.stream()
				.sorted(Comparator.comparing(BCcProtocolBaseConditionPromoCodeEO::isDefault).thenComparing(BCcProtocolBaseConditionPromoCodeEO::getProtocolBaseConditionPromoCodeId))
				.map(e -> fillProtocolBaseConditionPromoCodeKeyValue(new BCcgdProtocolBaseConditionPromoCodeKeyValueOTO(), e))
				.collect(Collectors.toList());

		Map<Boolean, List<BCiKeyValueOTO<BCcDataId, String>>> promoCodeMap = aProtocolBaseConditionPromoCodeCollection.stream()
				.collect(Collectors.groupingBy(
						BCcProtocolBaseConditionPromoCodeEO::isDefault,
						Collectors.mapping(e -> {
							BCiKeyValueOTO<BCcDataId, String> promoCodeOTO = fillPromoCodeKeyValue(new BCcgdKeyValueOTO<>(), e.getPromoCode());
							return promoCodeOTO;
						}, Collectors.toList())));

		List<BCiKeyValueOTO<BCcDataId, String>> defaultPromoCodeList = promoCodeMap.getOrDefault(true, Collections.emptyList());
		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoCodeList = promoCodeMap.getOrDefault(false, Collections.emptyList());

		BCnDiscountType defaultDiscountType;
		if (aProtocolBaseConditionEO != null) {
			defaultDiscountType = aProtocolBaseConditionEO.getDefaultDiscountType();
		}
		else if (aMarketEO != null) {
			defaultDiscountType = aMarketEO.getDefaultDiscountType();
		}
		else {
			defaultDiscountType = BCsCommonConsts.DEFAULT_DISCOUNT_TYPE;
		}

		List<BCiKeyValueOTO<String, String>> tcoCodeList =
				aProtocolBaseConditionTcoCollection != null
						? aProtocolBaseConditionTcoCollection.stream().map(e -> fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getTcoCode(),
						e.getTcoCode())).collect(
						Collectors.toList())
						: null;

		List<BCiKeyValueOTO<String, String>> cashCcbCodeList = null;
		List<BCiKeyValueOTO<String, String>> leaserCcbCodeList = null;
		if (aProtocolBaseConditionCcbCollection != null) {
			cashCcbCodeList = new ArrayList<>();
			leaserCcbCodeList = new ArrayList<>();

			for (BCcProtocolBaseConditionCcbEO protocolBaseConditionCcbEO : aProtocolBaseConditionCcbCollection) {
				BCigdKeyValueOTO<String, String> keyValueOTO = fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						protocolBaseConditionCcbEO.getCcbCode(),
						protocolBaseConditionCcbEO.getCcbCode());
				if (BCnProtocolBaseConditionCcbType.CASH.equals(protocolBaseConditionCcbEO.getCcbType())) {
					cashCcbCodeList.add(keyValueOTO);
				}
				else if (BCnProtocolBaseConditionCcbType.LEASER.equals(protocolBaseConditionCcbEO.getCcbType())) {
					leaserCcbCodeList.add(keyValueOTO);
				}
			}
		}

		aProtocolBaseConditionBaseDataOTO.setProtocolBaseConditionId(
				aProtocolBaseConditionEO == null ? null : aProtocolBaseConditionEO.getProtocolBaseConditionId());
		aProtocolBaseConditionBaseDataOTO.setProtocolBaseConditionName(
				aProtocolBaseConditionEO == null ? null : aProtocolBaseConditionEO.getProtocolBaseConditionName());
		aProtocolBaseConditionBaseDataOTO.setProtocolType(protocolTypeOTO);
		aProtocolBaseConditionBaseDataOTO.setProtocolLevel(protocolLevel);
		aProtocolBaseConditionBaseDataOTO.setProtocolSalesType(protocolSalesType);
		aProtocolBaseConditionBaseDataOTO.setBuybackType(protocolBuybackType);
		aProtocolBaseConditionBaseDataOTO.setCarModelSet(carModelSetOTO);
		aProtocolBaseConditionBaseDataOTO.setDefaultDiscountType(defaultDiscountType);
		aProtocolBaseConditionBaseDataOTO.setProtocolBaseConditionLeaserList(aProtocolBaseConditionLeaserList);
		aProtocolBaseConditionBaseDataOTO.setTcoUsageType(aTcoUsageType);
		aProtocolBaseConditionBaseDataOTO.setTcoCodeList(tcoCodeList);
		aProtocolBaseConditionBaseDataOTO.setCcbUsageType(aCcbUsageType);
		aProtocolBaseConditionBaseDataOTO.setCashCcbCodeList(cashCcbCodeList);
		aProtocolBaseConditionBaseDataOTO.setLeaserCcbCodeList(leaserCcbCodeList);

		aProtocolBaseConditionBaseDataOTO.setValidSince(aValidSince);
		aProtocolBaseConditionBaseDataOTO.setValidUntil(aValidUntil);
		aProtocolBaseConditionBaseDataOTO.setState(aProtocolBaseConditionState);
		aProtocolBaseConditionBaseDataOTO.setProtocolBehaviorInfo(protocolBehaviorInfoOTO);
		aProtocolBaseConditionBaseDataOTO.setPromoCodeList(promoCodeList);
		aProtocolBaseConditionBaseDataOTO.setDefaultPromoCodeList(defaultPromoCodeList);
		aProtocolBaseConditionBaseDataOTO.setAvailablePromoCodeList(availablePromoCodeList);
		aProtocolBaseConditionBaseDataOTO.setProtocolBaseConditionAvailable(
				aProtocolBaseConditionEO != null && aProtocolBaseConditionEO.getState().isReleased());

		aProtocolBaseConditionBaseDataOTO.setChangeTimestamp(
				aProtocolBaseConditionEO == null ? null : aProtocolBaseConditionEO.getChangeTimestamp());

		aProtocolBaseConditionBaseDataOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolBaseConditionBaseDataOTO.setMaximalValidSince(aMaximalValidSince);
		aProtocolBaseConditionBaseDataOTO.setMinimalValidUntil(aMinimalValidUntil);
		aProtocolBaseConditionBaseDataOTO.setMaximalValidUntil(aMaximalValidUntil);
		aProtocolBaseConditionBaseDataOTO.setTcoCodeMaxLength(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_TCO_ENTITY.TCO_CODE_LENGTH);
		aProtocolBaseConditionBaseDataOTO.setCcbCodeMaxLength(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_CCB_ENTITY.CCB_CODE_LENGTH);

		aProtocolBaseConditionBaseDataOTO.setProtocolTypeFieldPermissionLevel(aProtocolTypeFieldPermissionLevel);
		aProtocolBaseConditionBaseDataOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aProtocolBaseConditionBaseDataOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aProtocolBaseConditionBaseDataOTO.setCarModelSetFieldPermissionLevel(aCarModelSetFieldPermissionLevel);
		aProtocolBaseConditionBaseDataOTO.setDefaultDiscountTypeFieldPermissionLevel(aDefaultDiscountTypeFieldPermissionLevel);
		aProtocolBaseConditionBaseDataOTO.setPromoCodesFieldPermissionLevel(aPromoCodesFieldPermissionLevel);
		aProtocolBaseConditionBaseDataOTO.setProtocolBaseConditionLeaserListFieldPermissionLevel(
				aProtocolBaseConditionLeaserListFieldPermissionLevel);
		aProtocolBaseConditionBaseDataOTO.setTcoFieldPermissionLevel(aTcoFieldPermissionLevel);
		aProtocolBaseConditionBaseDataOTO.setCcbFieldPermissionLevel(aCcbFieldPermissionLevel);

		aProtocolBaseConditionBaseDataOTO.setProtocolBaseConditionBaseDataModificationPermissionLevel(
				aProtocolBaseConditionBaseDataModificationPermissionLevel);
		aProtocolBaseConditionBaseDataOTO.setProtocolBaseConditionDataExportPermissionLevel(aProtocolBaseConditionDataExportPermissionLevel);

		return aProtocolBaseConditionBaseDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionPromoCodeKeyValueOTO}
	 *
	 * @param aPromoCodeKeyValueOTO OTO to fill
	 * @param aProtocolBaseConditionPromoCodeEO Source data
	 * @return Filled OTO
	 */
	public BCigdProtocolBaseConditionPromoCodeKeyValueOTO fillProtocolBaseConditionPromoCodeKeyValue(
			BCigdProtocolBaseConditionPromoCodeKeyValueOTO aPromoCodeKeyValueOTO,
			BCcProtocolBaseConditionPromoCodeEO aProtocolBaseConditionPromoCodeEO) {

		BCcPromoCodeEO promoCodeEO = aProtocolBaseConditionPromoCodeEO.getPromoCode();

		fillPromoCodeKeyValue(aPromoCodeKeyValueOTO, promoCodeEO);

		aPromoCodeKeyValueOTO.setIsDefault(aProtocolBaseConditionPromoCodeEO.isDefault());

		return aPromoCodeKeyValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionValidationResultOTO}
	 *
	 * @param aProtocolBaseConditionValidationResultOTO OTO to fill
	 * @param aSuccess the success flag
	 * @param aMessageList the list of messages
	 * @param aProtocolTypeEO the protocol type
	 * @param aCarModelSetEO the car model set
	 * @param aDefaultPromoCodeList the default promo codes
	 * @param aAvailablePromoCodeList the available promo codes
	 * @param aProtocolBaseConditionLeaserList leasers
	 * @param aTcoUsageType usage type
	 * @param aTcoCodeList tco code list
	 * @param aCcbUsageType ccb usage type
	 * @param aCashCcbCodeList cash ccb code list
	 * @param aLeaserCcbCodeList leaser ccb code list
	 * @param aTcoFieldPermissionLevel permission level
	 * @param aCcbFieldPermissionLevel permission level
	 * @return Filled OTO
	 */
	public BCigdProtocolBaseConditionValidationResultOTO fillProtocolBaseConditionValidationResultOTO(
			BCigdProtocolBaseConditionValidationResultOTO aProtocolBaseConditionValidationResultOTO,
			boolean aSuccess,
			List<String> aMessageList,
			BCcProtocolTypeEO aProtocolTypeEO,
			BCcCarModelSetEO aCarModelSetEO,
			List<BCcPromoCodeEO> aDefaultPromoCodeList,
			List<BCcPromoCodeEO> aAvailablePromoCodeList,
			List<BCiProtocolBaseConditionLeaserItemOTO> aProtocolBaseConditionLeaserList,
			BCnProtocolBaseConditionTcoUsageType aTcoUsageType,
			List<String> aTcoCodeList,
			BCnProtocolBaseConditionCcbUsageType aCcbUsageType,
			List<String> aCashCcbCodeList, List<String> aLeaserCcbCodeList, BCnPermissionLevel aTcoFieldPermissionLevel,
			BCnPermissionLevel aCcbFieldPermissionLevel) {

		String message = (aMessageList == null || aMessageList.isEmpty()) ? null : StringUtils.join(aMessageList, "<br>");

		BCiKeyValueOTO<BCcDataId, String> protocolTypeOTO = aProtocolTypeEO == null ? null : fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				aProtocolTypeEO.getProtocolTypeId(),
				aProtocolTypeEO.getProtocolTypeName());

		BCiKeyValueOTO<BCcDataId, String> carModelSetOTO = aCarModelSetEO == null ? null : fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				aCarModelSetEO.getCarModelSetId(),
				aCarModelSetEO.getCarModelSetName());

		List<BCiKeyValueOTO<BCcDataId, String>> defaultPromoCodeList = aDefaultPromoCodeList.stream()
				.map(e -> fillPromoCodeKeyValue(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoCodeList = aAvailablePromoCodeList.stream()
				.map(e -> fillPromoCodeKeyValue(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		List<BCiKeyValueOTO<String, String>> tcoCodeList =
				aTcoCodeList != null ? aTcoCodeList.stream().map(e -> fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e, e)).collect(
						Collectors.toList()) : Collections.emptyList();
		List<BCiKeyValueOTO<String, String>> cashCcbCodeList =
				aCashCcbCodeList != null ? aCashCcbCodeList.stream().map(e -> fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e, e)).collect(
						Collectors.toList()) : Collections.emptyList();
		List<BCiKeyValueOTO<String, String>> leaserCcbCodeList =
				aLeaserCcbCodeList != null ? aLeaserCcbCodeList.stream().map(e -> fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e, e)).collect(
						Collectors.toList()) : Collections.emptyList();

		aProtocolBaseConditionValidationResultOTO.setSuccess(aSuccess);
		aProtocolBaseConditionValidationResultOTO.setMessage(message);
		aProtocolBaseConditionValidationResultOTO.setProtocolType(protocolTypeOTO);
		aProtocolBaseConditionValidationResultOTO.setCarModelSet(carModelSetOTO);
		aProtocolBaseConditionValidationResultOTO.setDefaultPromoCodeList(defaultPromoCodeList);
		aProtocolBaseConditionValidationResultOTO.setAvailablePromoCodeList(availablePromoCodeList);
		aProtocolBaseConditionValidationResultOTO.setProtocolBaseConditionLeaserList(aProtocolBaseConditionLeaserList);
		aProtocolBaseConditionValidationResultOTO.setTcoUsageType(aTcoUsageType);
		aProtocolBaseConditionValidationResultOTO.setTcoCodeList(tcoCodeList);
		aProtocolBaseConditionValidationResultOTO.setCcbUsageType(aCcbUsageType);
		aProtocolBaseConditionValidationResultOTO.setCashCcbCodeList(cashCcbCodeList);
		aProtocolBaseConditionValidationResultOTO.setLeaserCcbCodeList(leaserCcbCodeList);
		aProtocolBaseConditionValidationResultOTO.setTcoFieldPermissionLevel(aTcoFieldPermissionLevel);
		aProtocolBaseConditionValidationResultOTO.setCcbFieldPermissionLevel(aCcbFieldPermissionLevel);

		return aProtocolBaseConditionValidationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionTemplateReportItemOTO}
	 *
	 * @param aProtocolBaseConditionTemplateReportItemOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @return Filled TO
	 */
	public BCigdProtocolBaseConditionTemplateReportItemOTO fillProtocolBaseConditionTemplateReportItemOTO(
			BCigdProtocolBaseConditionTemplateReportItemOTO aProtocolBaseConditionTemplateReportItemOTO,
			BCcCarModelEO aCarModelEO) {

		aProtocolBaseConditionTemplateReportItemOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aProtocolBaseConditionTemplateReportItemOTO.setCarModelName(aCarModelEO.getCarModelName());
		aProtocolBaseConditionTemplateReportItemOTO.setActionCode(null);

		return aProtocolBaseConditionTemplateReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionTemplateReportItemOTO}
	 *
	 * @param aProtocolBaseConditionTemplateReportItemOTO TO to fill
	 * @param aProtocolBaseConditionCarModelEO protocol base condition car model EO
	 * @param aDefaultBonusOnly default bonus only
	 * @return Filled TO
	 */
	public BCigdProtocolBaseConditionTemplateReportItemOTO fillProtocolBaseConditionTemplateReportItemOTO(
			BCigdProtocolBaseConditionTemplateReportItemOTO aProtocolBaseConditionTemplateReportItemOTO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			boolean aDefaultBonusOnly) {

		BCcCarModelEO carModelEO = aProtocolBaseConditionCarModelEO.getCarModel();

		aProtocolBaseConditionTemplateReportItemOTO.setCarModelCode(carModelEO.getCarModelCode());
		aProtocolBaseConditionTemplateReportItemOTO.setCarModelName(carModelEO.getCarModelName());
		aProtocolBaseConditionTemplateReportItemOTO.setActionCode(null);
		aProtocolBaseConditionTemplateReportItemOTO.setDiscount(aProtocolBaseConditionCarModelEO.getDefaultDiscount());
		aProtocolBaseConditionTemplateReportItemOTO.setDealerRestMargin(aProtocolBaseConditionCarModelEO.getDefaultDealerRestMargin());
		aProtocolBaseConditionTemplateReportItemOTO.setDealerRestMarginAmount(aProtocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount());

		return aProtocolBaseConditionTemplateReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionTemplateReportDataOTO}
	 *
	 * @param aProtocolBaseConditionTemplateReportDataOTO TO to fill
	 * @param aMandantEO mandant EO
	 * @param aTemplateType template type
	 * @param aCarModelSetEO car model set EO
	 * @param aReportItemList report item list
	 * @param aProtocolTypeNameList protocol type name list
	 * @param aDataIncluded Indicates whether the data is included
	 * @return filled TO
	 */
	public BCigdProtocolBaseConditionTemplateReportDataOTO fillProtocolBaseConditionTemplateReportDataOTO(
			BCigdProtocolBaseConditionTemplateReportDataOTO aProtocolBaseConditionTemplateReportDataOTO,
			BCcMandantEO aMandantEO,
			BCnProtocolBaseConditionTemplateType aTemplateType,
			BCcCarModelSetEO aCarModelSetEO,
			List<BCiProtocolBaseConditionTemplateReportItemOTO> aReportItemList,
			List<String> aProtocolTypeNameList,
			boolean aDataIncluded) {

		String currencySymbol = aCarModelSetEO.getMarket().getCurrency().getCurrencySymbol();

		aProtocolBaseConditionTemplateReportDataOTO.setTemplateType(aTemplateType);
		aProtocolBaseConditionTemplateReportDataOTO.setMandant(aMandantEO.getMandant());
		aProtocolBaseConditionTemplateReportDataOTO.setCarModelSetCode(aCarModelSetEO.getCarModelSetCode());
		aProtocolBaseConditionTemplateReportDataOTO.setReportItemList(aReportItemList);
		aProtocolBaseConditionTemplateReportDataOTO.setProtocolTypeNameList(aProtocolTypeNameList);
		aProtocolBaseConditionTemplateReportDataOTO.setDataIncluded(aDataIncluded);
		aProtocolBaseConditionTemplateReportDataOTO.setCurrencySymbol(currencySymbol);

		return aProtocolBaseConditionTemplateReportDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionCarModelOTO}
	 *
	 * @param aProtocolBaseConditionCarModelOTO TO to fill
	 * @param aProtocolBaseConditionCarModelEO the source data
	 * @param aText the KeyValue text
	 * @param aDefaultDiscount the default discount
	 * @param aSelectable Indicates whether the car model car be selected
	 * @return filled TO
	 */
	public BCigdProtocolBaseConditionCarModelOTO fillProtocolBaseConditionCarModelOTO(
			BCigdProtocolBaseConditionCarModelOTO aProtocolBaseConditionCarModelOTO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			String aText,
			BigDecimal aDefaultDiscount,
			boolean aSelectable) {

		BCcCarModelEO carModelEO = aProtocolBaseConditionCarModelEO.getCarModel();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolBaseConditionCarModelEO.getProtocolBaseCondition();

		fillKeyValueOTO(
				aProtocolBaseConditionCarModelOTO,
				aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(),
				aText);

		Collection<BCcCarModelAttributeEO> carModelAttributeCollection = aProtocolBaseConditionCarModelEO.getCarModel().getCarModelAttributeCollection();
		String carLineCode = null;
		String carUtilizationCode = null;
		for (BCcCarModelAttributeEO carModelAttributeEO : carModelAttributeCollection) {
			if (BCnCarModelAttributeType.CAR_LINE.equals(carModelAttributeEO.getAttributeType())) {
				carLineCode = carModelAttributeEO.getValue();
			}
			else if (BCnCarModelAttributeType.UTILIZATION.equals(carModelAttributeEO.getAttributeType())) {
				carUtilizationCode = carModelAttributeEO.getValue();
			}
			if (carLineCode != null && carUtilizationCode != null) {
				break;
			}
		}

		aProtocolBaseConditionCarModelOTO.setProtocolBaseConditionCarModelId(aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());
		aProtocolBaseConditionCarModelOTO.setCarModelCode(carModelEO.getCarModelCode());
		aProtocolBaseConditionCarModelOTO.setCarModelName(carModelEO.getCarModelName());
		aProtocolBaseConditionCarModelOTO.setCarLineCode(carLineCode);
		aProtocolBaseConditionCarModelOTO.setCarUtilizationCode(carUtilizationCode);
		aProtocolBaseConditionCarModelOTO.setCarModelVersionCode(carModelEO.getCarModelVersionCode());
		aProtocolBaseConditionCarModelOTO.setDefaultDiscount(aDefaultDiscount);
		aProtocolBaseConditionCarModelOTO.setValidSince(protocolBaseConditionEO.getValidSince());
		aProtocolBaseConditionCarModelOTO.setValidUntil(protocolBaseConditionEO.getValidUntil());

		aProtocolBaseConditionCarModelOTO.setSelectable(aSelectable);
		aProtocolBaseConditionCarModelOTO.setSelected(false);

		return aProtocolBaseConditionCarModelOTO;
	}

	/**
	 * Fills {@link BCiAvailableProtocolBaseConditionCarModelDetailOTO}
	 *
	 * @param aAvailableProtocolBaseConditionCarModelDetailOTO TO to fill
	 * @param aProtocolBaseConditionCarModelList protocol base condition car model list
	 * @return filled TO
	 */
	public BCigdAvailableProtocolBaseConditionCarModelDetailOTO fillAvailableProtocolBaseConditionCarModelDetailOTO(
			BCigdAvailableProtocolBaseConditionCarModelDetailOTO aAvailableProtocolBaseConditionCarModelDetailOTO,
			List<BCiProtocolBaseConditionCarModelOTO> aProtocolBaseConditionCarModelList) {

		aAvailableProtocolBaseConditionCarModelDetailOTO.setAvailableProtocolBaseConditionCarModelList(aProtocolBaseConditionCarModelList);

		return aAvailableProtocolBaseConditionCarModelDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionHistoryItemOTO}
	 *
	 * @param aProtocolBaseConditionHistoryItemOTO TO to fill
	 * @param aProtocolBaseConditionHistoryEO the source data
	 * @return filled TO
	 */
	public BCigdProtocolBaseConditionHistoryItemOTO fillProtocolBaseConditionHistoryItemOTO(
			BCigdProtocolBaseConditionHistoryItemOTO aProtocolBaseConditionHistoryItemOTO,
			BCcProtocolBaseConditionHistoryEO aProtocolBaseConditionHistoryEO) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionHistoryEO.getProtocolType();
		BCcDocumentEO documentEO = aProtocolBaseConditionHistoryEO.getDocument();

		aProtocolBaseConditionHistoryItemOTO.setProtocolBaseConditionHistoryId(aProtocolBaseConditionHistoryEO.getProtocolBaseConditionHistoryId());
		aProtocolBaseConditionHistoryItemOTO.setProtocolBaseConditionName(aProtocolBaseConditionHistoryEO.getProtocolBaseConditionName());
		aProtocolBaseConditionHistoryItemOTO.setProtocolTypeName(protocolTypeEO.getProtocolTypeName());
		aProtocolBaseConditionHistoryItemOTO.setProtocolLevel(protocolTypeEO.getProtocolLevel());
		aProtocolBaseConditionHistoryItemOTO.setSalesType(protocolTypeEO.getProtocolSalesType());
		aProtocolBaseConditionHistoryItemOTO.setCarModelSetName(
				aProtocolBaseConditionHistoryEO.getCarModelSet() != null
						? aProtocolBaseConditionHistoryEO.getCarModelSet().getCarModelSetName()
						: null);

		Map<Boolean, String> promoCodeMap = aProtocolBaseConditionHistoryEO.getProtocolBaseConditionPromoCodeHistoryCollection().stream()
				.collect(Collectors.groupingBy(
						BCcProtocolBaseConditionPromoCodeHistoryEO::isDefault,
						Collectors.mapping(a -> a.getPromoCode().getPromoCode(), Collectors.joining(","))));

		aProtocolBaseConditionHistoryItemOTO.setDefaultPromoCodes(promoCodeMap.get(true));
		aProtocolBaseConditionHistoryItemOTO.setAvailablePromoCodes(promoCodeMap.get(false));
		aProtocolBaseConditionHistoryItemOTO.setDocumentId(documentEO != null ? documentEO.getDocumentId() : null);
		aProtocolBaseConditionHistoryItemOTO.setDocumentName(documentEO != null ? documentEO.getDocumentName() : null);
		aProtocolBaseConditionHistoryItemOTO.setValidSince(aProtocolBaseConditionHistoryEO.getValidSince());
		aProtocolBaseConditionHistoryItemOTO.setValidUntil(aProtocolBaseConditionHistoryEO.getValidUntil());
		aProtocolBaseConditionHistoryItemOTO.setState(aProtocolBaseConditionHistoryEO.getState());
		aProtocolBaseConditionHistoryItemOTO.setChangedByUserName(resolveDisplayName(aProtocolBaseConditionHistoryEO.getChangedBy()));
		aProtocolBaseConditionHistoryItemOTO.setChangedAt(aProtocolBaseConditionHistoryEO.getChangedAt());

		return aProtocolBaseConditionHistoryItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionCarModelBrowseViewOTO}
	 *
	 * @param aProtocolBaseConditionCarModelBrowseViewOTO protocol browse view OTO
	 * @param aProtocolBaseConditionCarModelItemList protocol browse data
	 * @param aTotalCount total count
	 * @param aCarModelDefinitionType car model definition type
	 * @param aProtocolBaseConditionCarModelDataModificationPermissionLevel permission level
	 * @param aProtocolBaseConditionCarModelAddingPermissionLevel permission level
	 * @param aProtocolBaseConditionCarModelListExportPermissionLevel protocol base condition car model list export permission level
	 * @return filled protocol OTO
	 */
	public BCigdProtocolBaseConditionCarModelBrowseViewOTO fillProtocolBaseConditionCarModelBrowseViewOTO(
			BCigdProtocolBaseConditionCarModelBrowseViewOTO aProtocolBaseConditionCarModelBrowseViewOTO,
			List<BCiProtocolBaseConditionCarModelItemOTO> aProtocolBaseConditionCarModelItemList,
			Long aTotalCount,
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCnPermissionLevel aProtocolBaseConditionCarModelDataModificationPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionCarModelAddingPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionCarModelListExportPermissionLevel) {

		fillBaseDataList(aProtocolBaseConditionCarModelBrowseViewOTO, aProtocolBaseConditionCarModelItemList, aTotalCount);

		aProtocolBaseConditionCarModelBrowseViewOTO.setCarModelDefinitionType(aCarModelDefinitionType);
		aProtocolBaseConditionCarModelBrowseViewOTO.setProtocolBaseConditionCarModelDataModificationPermissionLevel(
				aProtocolBaseConditionCarModelDataModificationPermissionLevel);
		aProtocolBaseConditionCarModelBrowseViewOTO.setProtocolBaseConditionCarModelAddingPermissionLevel(
				aProtocolBaseConditionCarModelAddingPermissionLevel);
		aProtocolBaseConditionCarModelBrowseViewOTO.setProtocolBaseConditionCarModelListExportPermissionLevel(
				aProtocolBaseConditionCarModelListExportPermissionLevel);

		return aProtocolBaseConditionCarModelBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionCarModelItemOTO}
	 *
	 * @param aProtocolBaseConditionCarModelItemOTO TO to fill
	 * @param aProtocolBaseConditionCarModelFlatItemOTO Flat item OTO
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aDefaultDiscountOTO default discount
	 * @param aDefaultDealerRestMarginOTO dealer rest margin
	 * @param aDefaultDealerRestMarginAmountOTO dealer rest margin amount
	 * @param aCurrencySymbol currency symbol
	 * @param aCarModelRemovingPermissionLevel permission
	 * @param aCarModelVersionListViewingPermissionLevel permission
	 * @param aDefaultCarModelVersionModificationPermissionLevel permission
	 * @return Filed TO
	 */
	public BCigdProtocolBaseConditionCarModelItemOTO fillProtocolBaseConditionCarModelItemOTO(
			BCigdProtocolBaseConditionCarModelItemOTO aProtocolBaseConditionCarModelItemOTO,
			BCiProtocolBaseConditionCarModelFlatItemOTO aProtocolBaseConditionCarModelFlatItemOTO,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCiBigDecimalCellValueOTO aDefaultDiscountOTO,
			BCiBigDecimalCellValueOTO aDefaultDealerRestMarginOTO,
			BCiBigDecimalCellValueOTO aDefaultDealerRestMarginAmountOTO,
			String aCurrencySymbol,
			BCnPermissionLevel aCarModelRemovingPermissionLevel,
			BCnPermissionLevel aCarModelVersionListViewingPermissionLevel,
			BCnPermissionLevel aDefaultCarModelVersionModificationPermissionLevel) {

		Date changeDate = aProtocolBaseConditionCarModelFlatItemOTO.getChangeDate();

		aProtocolBaseConditionCarModelItemOTO.setProtocolBaseConditionCarModelId(aProtocolBaseConditionCarModelId);
		aProtocolBaseConditionCarModelItemOTO.setCarModelId(aProtocolBaseConditionCarModelFlatItemOTO.getCarModelId());
		aProtocolBaseConditionCarModelItemOTO.setCarModelCode(aProtocolBaseConditionCarModelFlatItemOTO.getCarModelCode());
		aProtocolBaseConditionCarModelItemOTO.setCarModelName(aProtocolBaseConditionCarModelFlatItemOTO.getCarModelName());
		aProtocolBaseConditionCarModelItemOTO.setDefaultDiscount(aDefaultDiscountOTO);
		aProtocolBaseConditionCarModelItemOTO.setDefaultDealerRestMargin(aDefaultDealerRestMarginOTO);
		aProtocolBaseConditionCarModelItemOTO.setDefaultDealerRestMarginAmount(aDefaultDealerRestMarginAmountOTO);
		aProtocolBaseConditionCarModelItemOTO.setDefaultCarModelVersionId(aProtocolBaseConditionCarModelFlatItemOTO.getDefaultCarModelVersionId());
		aProtocolBaseConditionCarModelItemOTO.setDefaultCarModelVersionCode(aProtocolBaseConditionCarModelFlatItemOTO.getDefaultCarModelVersionCode());
		aProtocolBaseConditionCarModelItemOTO.setDefaultCarModelVersionName(aProtocolBaseConditionCarModelFlatItemOTO.getDefaultCarModelVersionName());
		aProtocolBaseConditionCarModelItemOTO.setCurrencySymbol(aCurrencySymbol);
		aProtocolBaseConditionCarModelItemOTO.setChangeTimestamp(changeDate == null ? null : changeDate.getTime());
		aProtocolBaseConditionCarModelItemOTO.setSortOrder(aProtocolBaseConditionCarModelFlatItemOTO.getSortOrder());

		aProtocolBaseConditionCarModelItemOTO.setProtocolBaseConditionCarModelRemovingPermissionLevel(aCarModelRemovingPermissionLevel);
		aProtocolBaseConditionCarModelItemOTO.setProtocolBaseConditionCarModelVersionListViewingPermissionLevel(
				aCarModelVersionListViewingPermissionLevel);
		aProtocolBaseConditionCarModelItemOTO.setProtocolBaseConditionCarModelDefaultCarModelVersionModificationPermissionLevel(
				aDefaultCarModelVersionModificationPermissionLevel);

		return aProtocolBaseConditionCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionCarModelModificationResultOTO}
	 *
	 * @param aProtocolBaseConditionCarModelModificationResultOTO TO to fill
	 * @param aProtocolBaseConditionCarModelItemOTO current item
	 * @return Filled TO
	 */
	public BCigdProtocolBaseConditionCarModelModificationResultOTO fillProtocolBaseConditionCarModelModificationResultOTO(
			BCigdProtocolBaseConditionCarModelModificationResultOTO aProtocolBaseConditionCarModelModificationResultOTO,
			BCiProtocolBaseConditionCarModelItemOTO aProtocolBaseConditionCarModelItemOTO) {

		aProtocolBaseConditionCarModelModificationResultOTO.setCurrentProtocolBaseConditionCarModelItem(aProtocolBaseConditionCarModelItemOTO);

		return aProtocolBaseConditionCarModelModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionOptionBrowseViewOTO}
	 *
	 * @param aProtocolBaseConditionOptionBrowseViewOTO protocol base condition browse view OTO
	 * @param aProtocolBaseConditionOptionItemList protocol base condition option browse data
	 * @param aTotalCount total count
	 * @param aProtocolBaseConditionOptionListExportPermissionLevel permission level
	 * @return filled protocol base condition option browse view OTO
	 */
	public BCigdProtocolBaseConditionOptionBrowseViewOTO fillProtocolBaseConditionOptionBrowseViewOTO(
			BCigdProtocolBaseConditionOptionBrowseViewOTO aProtocolBaseConditionOptionBrowseViewOTO,
			List<BCiProtocolBaseConditionOptionItemOTO> aProtocolBaseConditionOptionItemList,
			Long aTotalCount,
			BCnPermissionLevel aProtocolBaseConditionOptionListExportPermissionLevel) {

		fillBaseDataList(aProtocolBaseConditionOptionBrowseViewOTO, aProtocolBaseConditionOptionItemList, aTotalCount);

		aProtocolBaseConditionOptionBrowseViewOTO.setProtocolBaseConditionOptionListExportPermissionLevel(
				aProtocolBaseConditionOptionListExportPermissionLevel);

		return aProtocolBaseConditionOptionBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseConditionOptionDetailOTO}
	 *
	 * @param aProtocolBaseConditionOptionDetailOTO TO to fill
	 * @param aProtocolBaseConditionOptionEO Source data
	 * @param aProtocolBaseConditionOptionModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdProtocolBaseConditionOptionDetailOTO fillProtocolBaseConditionOptionDetailOTO(
			BCigdProtocolBaseConditionOptionDetailOTO aProtocolBaseConditionOptionDetailOTO,
			BCcProtocolBaseConditionOptionEO aProtocolBaseConditionOptionEO,
			BCnPermissionLevel aProtocolBaseConditionOptionModificationPermissionLevel) {

		BCcMarketEO marketEO = aProtocolBaseConditionOptionEO.getProtocolBaseCondition().getMarket();
		BCcExternalCarModelOptionEO externalCarModelOptionEO = aProtocolBaseConditionOptionEO.getExternalCarModelOption();
		BCcExternalCarModelOptionCategoryEO externalCarModelOptionCategoryEO = externalCarModelOptionEO.getExternalCarModelOptionCategory();
		String currencySymbol = marketEO.getCurrency().getCurrencySymbol();

		aProtocolBaseConditionOptionDetailOTO.setProtocolBaseConditionOptionId(aProtocolBaseConditionOptionEO.getProtocolBaseConditionOptionId());
		aProtocolBaseConditionOptionDetailOTO.setCarModelOptionCode(externalCarModelOptionEO.getCarModelOptionCode());
		aProtocolBaseConditionOptionDetailOTO.setCarModelOptionName(externalCarModelOptionEO.getCarModelOptionName());
		aProtocolBaseConditionOptionDetailOTO.setCarModelOptionType(externalCarModelOptionEO.getCarModelOptionType());
		aProtocolBaseConditionOptionDetailOTO.setCarModelOptionCategoryName(externalCarModelOptionCategoryEO != null
				? externalCarModelOptionCategoryEO.getCarModelOptionCategoryName() : null);
		aProtocolBaseConditionOptionDetailOTO.setDiscount(aProtocolBaseConditionOptionEO.getDiscount());
		aProtocolBaseConditionOptionDetailOTO.setCurrencySymbol(currencySymbol);

		aProtocolBaseConditionOptionDetailOTO.setChangeTimestamp(aProtocolBaseConditionOptionEO.getChangeTimestamp());

		aProtocolBaseConditionOptionDetailOTO.setProtocolBaseConditionOptionModificationPermissionLevel(
				aProtocolBaseConditionOptionModificationPermissionLevel);

		return aProtocolBaseConditionOptionDetailOTO;
	}
}
