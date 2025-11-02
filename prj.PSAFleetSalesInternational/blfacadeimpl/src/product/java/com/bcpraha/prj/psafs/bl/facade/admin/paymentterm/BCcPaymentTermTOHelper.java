package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCigdPaymentTermLeadTimeTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermApprovalTypeAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdPaymentTermApprovalTypeAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdPaymentTermApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdPaymentTermLeadTimeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdPaymentTermLeadTimeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdPaymentTermLeadTimeRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdPaymentTermLeadTimeTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdPaymentTermLeadTimeTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdPaymentTermLeadTimeTypeRestrictionOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeRestrictionEO;

/**
 * <p>
 * Title: {@link BCcPaymentTermTOHelper}
 * </p>
 * <p>
 * Description: payment term TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 10:39
 */
@Service
public class BCcPaymentTermTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiPaymentTermLeadTimeBrowseViewOTO}
	 *
	 * @param aPaymentTermLeadTimeBrowseViewOTO OTO to fill
	 * @param aPaymentTermLeadTimeItemList payment term lead time browse data
	 * @param aTotalCount total count
	 * @param aPaymentTermLeadTimeCreationPermissionLevel permission level
	 * @param aPaymentTermLeadTimeListExportPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPaymentTermLeadTimeBrowseViewOTO fillPaymentTermLeadTimeBrowseViewOTO(
			BCigdPaymentTermLeadTimeBrowseViewOTO aPaymentTermLeadTimeBrowseViewOTO,
			List<BCiPaymentTermLeadTimeItemOTO> aPaymentTermLeadTimeItemList,
			Long aTotalCount,
			BCnPermissionLevel aPaymentTermLeadTimeCreationPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeListExportPermissionLevel) {

		fillBaseDataList(aPaymentTermLeadTimeBrowseViewOTO, aPaymentTermLeadTimeItemList, aTotalCount);

		aPaymentTermLeadTimeBrowseViewOTO.setPaymentTermLeadTimeCreationPermissionLevel(aPaymentTermLeadTimeCreationPermissionLevel);
		aPaymentTermLeadTimeBrowseViewOTO.setPaymentTermLeadTimeListExportPermissionLevel(aPaymentTermLeadTimeListExportPermissionLevel);

		return aPaymentTermLeadTimeBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermLeadTimeDetailOTO}
	 *
	 * @param aPaymentTermLeadTimeDetailOTO OTO to fill
	 * @param aPaymentTermLeadTimeEO payment term lead time EO
	 * @param aRestrictionList restriction list
	 * @param aPaymentTermLeadTimeCodeFieldPermissionLevel permission level
	 * @param aLeadTimeInDaysFieldPermissionLevel permission level
	 * @param aIsActiveFieldPermissionLevel permission level
	 * @param aPaymentTermLeadTimeModificationPermissionLevel permission level
	 * @param aPaymentTermLeadTimeDeletionPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPaymentTermLeadTimeDetailOTO fillPaymentTermLeadTimeDetailOTO(
			BCigdPaymentTermLeadTimeDetailOTO aPaymentTermLeadTimeDetailOTO,
			BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO,
			List<BCiPaymentTermLeadTimeRestrictionOTO> aRestrictionList,
			BCnPermissionLevel aPaymentTermLeadTimeCodeFieldPermissionLevel,
			BCnPermissionLevel aLeadTimeInDaysFieldPermissionLevel,
			BCnPermissionLevel aIsActiveFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeModificationPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeDeletionPermissionLevel) {

		aPaymentTermLeadTimeDetailOTO.setPaymentTermLeadTimeId(aPaymentTermLeadTimeEO.getPaymentTermLeadTimeId());
		aPaymentTermLeadTimeDetailOTO.setPaymentTermLeadTimeCode(aPaymentTermLeadTimeEO.getPaymentTermLeadTimeCode());
		aPaymentTermLeadTimeDetailOTO.setLeadTimeInDays(aPaymentTermLeadTimeEO.getLeadTimeInDays());
		aPaymentTermLeadTimeDetailOTO.setActive(aPaymentTermLeadTimeEO.isActive());
		aPaymentTermLeadTimeDetailOTO.setRestrictionList(aRestrictionList);
		aPaymentTermLeadTimeDetailOTO.setPaymentTermLeadTimeCodeFieldPermissionLevel(aPaymentTermLeadTimeCodeFieldPermissionLevel);
		aPaymentTermLeadTimeDetailOTO.setLeadTimeInDaysFieldPermissionLevel(aLeadTimeInDaysFieldPermissionLevel);
		aPaymentTermLeadTimeDetailOTO.setIsActiveFieldPermissionLevel(aIsActiveFieldPermissionLevel);
		aPaymentTermLeadTimeDetailOTO.setPaymentTermLeadTimeModificationPermissionLevel(aPaymentTermLeadTimeModificationPermissionLevel);
		aPaymentTermLeadTimeDetailOTO.setPaymentTermLeadTimeDeletionPermissionLevel(aPaymentTermLeadTimeDeletionPermissionLevel);

		aPaymentTermLeadTimeDetailOTO.setChangeTimestamp(aPaymentTermLeadTimeEO.getChangeTimestamp());

		return aPaymentTermLeadTimeDetailOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermLeadTimeRestrictionOTO}
	 *
	 * @param aPaymentTermLeadTimeRestrictionOTO OTO to fill
	 * @param aMarketEO market EO
	 * @param aPaymentTermLeadTimeRestrictionEO payment term lead time restriction EO
	 * @param aMarketRestrictionFieldPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPaymentTermLeadTimeRestrictionOTO fillPaymentTermLeadTimeRestrictionOTO(
			BCigdPaymentTermLeadTimeRestrictionOTO aPaymentTermLeadTimeRestrictionOTO,
			BCcMarketEO aMarketEO,
			BCcPaymentTermLeadTimeRestrictionEO aPaymentTermLeadTimeRestrictionEO,
			BCnPermissionLevel aMarketRestrictionFieldPermissionLevel) {

		aPaymentTermLeadTimeRestrictionOTO.setMarketId(aMarketEO.getMarketId());
		aPaymentTermLeadTimeRestrictionOTO.setMarketName(aMarketEO.getMarketName());
		aPaymentTermLeadTimeRestrictionOTO.setActive(aPaymentTermLeadTimeRestrictionEO != null);
		aPaymentTermLeadTimeRestrictionOTO.setMarketRestrictionFieldPermissionLevel(aMarketRestrictionFieldPermissionLevel);

		return aPaymentTermLeadTimeRestrictionOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermLeadTimeDetailOTO}
	 *
	 * @param aPaymentTermLeadTimeDetailOTO OTO to fill
	 * @param aRestrictionList restriction list
	 * @param aPaymentTermLeadTimeCodeFieldPermissionLevel permission level
	 * @param aLeadTimeInDaysFieldPermissionLevel permission level
	 * @param aIsActiveFieldPermissionLevel permission level
	 * @param aPaymentTermLeadTimeModificationPermissionLevel permission level
	 * @param aPaymentTermLeadTimeDeletionPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPaymentTermLeadTimeDetailOTO fillPaymentTermLeadTimeDetailOTOForNew(
			BCigdPaymentTermLeadTimeDetailOTO aPaymentTermLeadTimeDetailOTO,
			List<BCiPaymentTermLeadTimeRestrictionOTO> aRestrictionList,
			BCnPermissionLevel aPaymentTermLeadTimeCodeFieldPermissionLevel,
			BCnPermissionLevel aLeadTimeInDaysFieldPermissionLevel,
			BCnPermissionLevel aIsActiveFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeModificationPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeDeletionPermissionLevel) {

		aPaymentTermLeadTimeDetailOTO.setPaymentTermLeadTimeId(null);
		aPaymentTermLeadTimeDetailOTO.setPaymentTermLeadTimeCode(null);
		aPaymentTermLeadTimeDetailOTO.setLeadTimeInDays(null);
		aPaymentTermLeadTimeDetailOTO.setActive(false);
		aPaymentTermLeadTimeDetailOTO.setRestrictionList(aRestrictionList);
		aPaymentTermLeadTimeDetailOTO.setPaymentTermLeadTimeCodeFieldPermissionLevel(aPaymentTermLeadTimeCodeFieldPermissionLevel);
		aPaymentTermLeadTimeDetailOTO.setLeadTimeInDaysFieldPermissionLevel(aLeadTimeInDaysFieldPermissionLevel);
		aPaymentTermLeadTimeDetailOTO.setIsActiveFieldPermissionLevel(aIsActiveFieldPermissionLevel);
		aPaymentTermLeadTimeDetailOTO.setPaymentTermLeadTimeModificationPermissionLevel(aPaymentTermLeadTimeModificationPermissionLevel);
		aPaymentTermLeadTimeDetailOTO.setPaymentTermLeadTimeDeletionPermissionLevel(aPaymentTermLeadTimeDeletionPermissionLevel);
		aPaymentTermLeadTimeDetailOTO.setChangeTimestamp(null);

		return aPaymentTermLeadTimeDetailOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermLeadTimeTypeBrowseViewOTO}
	 *
	 * @param aPaymentTermLeadTimeTypeBrowseViewOTO OTO to fill
	 * @param aPaymentTermLeadTimeTypeItemList payment term lead time type browse data
	 * @param aTotalCount total count
	 * @param aPaymentTermLeadTimeTypeCreationPermissionLevel permission level
	 * @param aPaymentTermLeadTimeTypeListExportPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPaymentTermLeadTimeTypeBrowseViewOTO fillPaymentTermLeadTimeTypeBrowseViewOTO(
			BCigdPaymentTermLeadTimeTypeBrowseViewOTO aPaymentTermLeadTimeTypeBrowseViewOTO,
			List<BCiPaymentTermLeadTimeTypeItemOTO> aPaymentTermLeadTimeTypeItemList,
			Long aTotalCount,
			BCnPermissionLevel aPaymentTermLeadTimeTypeCreationPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeListExportPermissionLevel) {

		fillBaseDataList(aPaymentTermLeadTimeTypeBrowseViewOTO, aPaymentTermLeadTimeTypeItemList, aTotalCount);

		aPaymentTermLeadTimeTypeBrowseViewOTO.setPaymentTermLeadTimeTypeCreationPermissionLevel(aPaymentTermLeadTimeTypeCreationPermissionLevel);
		aPaymentTermLeadTimeTypeBrowseViewOTO.setPaymentTermLeadTimeTypeListExportPermissionLevel(
				aPaymentTermLeadTimeTypeListExportPermissionLevel);

		return aPaymentTermLeadTimeTypeBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermLeadTimeTypeItemOTO}
	 *
	 * @param aPaymentTermLeadTimeTypeItemOTO To to fill
	 * @param aPaymentTermLeadTimeTypeFlatItemOTO source TO
	 * @param aLocalizationViewingPermissionLevel permission level
	 * @return Filled OT
	 */
	public BCigdPaymentTermLeadTimeTypeItemOTO fillPaymentTermLeadTimeTypeItemOTO(
			BCigdPaymentTermLeadTimeTypeItemOTO aPaymentTermLeadTimeTypeItemOTO,
			BCiPaymentTermLeadTimeTypeFlatItemOTO aPaymentTermLeadTimeTypeFlatItemOTO,
			BCnPermissionLevel aLocalizationViewingPermissionLevel) {

		aPaymentTermLeadTimeTypeItemOTO.setPaymentTermLeadTimeTypeId(aPaymentTermLeadTimeTypeFlatItemOTO.getPaymentTermLeadTimeTypeId());
		aPaymentTermLeadTimeTypeItemOTO.setPaymentTermLeadTimeTypeCode(aPaymentTermLeadTimeTypeFlatItemOTO.getPaymentTermLeadTimeTypeCode());
		aPaymentTermLeadTimeTypeItemOTO.setPaymentTermLeadTimeTypeName(aPaymentTermLeadTimeTypeFlatItemOTO.getPaymentTermLeadTimeTypeName());
		aPaymentTermLeadTimeTypeItemOTO.setLocalizedPaymentTermLeadTimeTypeName(aPaymentTermLeadTimeTypeFlatItemOTO.getLocalizedPaymentTermLeadTimeTypeName());
		aPaymentTermLeadTimeTypeItemOTO.setResourceKeyId(aPaymentTermLeadTimeTypeFlatItemOTO.getResourceKeyId());
		aPaymentTermLeadTimeTypeItemOTO.setActive(aPaymentTermLeadTimeTypeFlatItemOTO.isActive());
		aPaymentTermLeadTimeTypeItemOTO.setMarketCodes(aPaymentTermLeadTimeTypeFlatItemOTO.getMarketCodes());
		aPaymentTermLeadTimeTypeItemOTO.setCreatedByUserName(aPaymentTermLeadTimeTypeFlatItemOTO.getCreatedByUserName());
		aPaymentTermLeadTimeTypeItemOTO.setCreatedAt(aPaymentTermLeadTimeTypeFlatItemOTO.getCreatedAt());
		aPaymentTermLeadTimeTypeItemOTO.setChangedByUserName(aPaymentTermLeadTimeTypeFlatItemOTO.getChangedByUserName());
		aPaymentTermLeadTimeTypeItemOTO.setChangedAt(aPaymentTermLeadTimeTypeFlatItemOTO.getChangedAt());

		aPaymentTermLeadTimeTypeItemOTO.setLocalizationViewingPermissionLevel(aLocalizationViewingPermissionLevel);

		return aPaymentTermLeadTimeTypeItemOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermLeadTimeTypeDetailOTO}
	 *
	 * @param aPaymentTermLeadTimeTypeDetailOTO OTO to fill
	 * @param aPaymentTermLeadTimeTypeEO payment term lead time EO
	 * @param aRestrictionList restriction list
	 * @param aPaymentTermLeadTimeTypeCodeFieldPermissionLevel permission level
	 * @param aPaymentTermLeadTimeTypeNameFieldPermissionLevel permission level
	 * @param aIsActiveFieldPermissionLevel permission level
	 * @param aPaymentTermLeadTimeTypeModificationPermissionLevel permission level
	 * @param aPaymentTermLeadTimeTypeDeletionPermissionLevel permission level
	 * @param aLocalizationViewingPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPaymentTermLeadTimeTypeDetailOTO fillPaymentTermLeadTimeTypeDetailOTO(
			BCigdPaymentTermLeadTimeTypeDetailOTO aPaymentTermLeadTimeTypeDetailOTO,
			BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO,
			List<BCiPaymentTermLeadTimeTypeRestrictionOTO> aRestrictionList,
			BCnPermissionLevel aPaymentTermLeadTimeTypeCodeFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeNameFieldPermissionLevel,
			BCnPermissionLevel aIsActiveFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeModificationPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeDeletionPermissionLevel,
			BCnPermissionLevel aLocalizationViewingPermissionLevel) {

		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeId(aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId());
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeCode(aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeCode());
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeName(aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeName());
		aPaymentTermLeadTimeTypeDetailOTO.setResourceKeyId(
				aPaymentTermLeadTimeTypeEO.getResourceKey() != null ? aPaymentTermLeadTimeTypeEO.getResourceKey().getResourceKeyId() : null);
		aPaymentTermLeadTimeTypeDetailOTO.setActive(aPaymentTermLeadTimeTypeEO.isActive());
		aPaymentTermLeadTimeTypeDetailOTO.setRestrictionList(aRestrictionList);
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeCodeFieldPermissionLevel(aPaymentTermLeadTimeTypeCodeFieldPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeNameFieldPermissionLevel(aPaymentTermLeadTimeTypeNameFieldPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setIsActiveFieldPermissionLevel(aIsActiveFieldPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeModificationPermissionLevel(
				aPaymentTermLeadTimeTypeModificationPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeDeletionPermissionLevel(aPaymentTermLeadTimeTypeDeletionPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setLocalizationViewingPermissionLevel(aLocalizationViewingPermissionLevel);

		aPaymentTermLeadTimeTypeDetailOTO.setChangeTimestamp(aPaymentTermLeadTimeTypeEO.getChangeTimestamp());

		return aPaymentTermLeadTimeTypeDetailOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermLeadTimeTypeRestrictionOTO}
	 *
	 * @param aPaymentTermLeadTimeTypeRestrictionOTO OTO to fill
	 * @param aMarketEO market EO
	 * @param aPaymentTermLeadTimeTypeRestrictionEO payment term lead time type restriction EO
	 * @param aMarketRestrictionFieldPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPaymentTermLeadTimeTypeRestrictionOTO fillPaymentTermLeadTimeTypeRestrictionOTO(
			BCigdPaymentTermLeadTimeTypeRestrictionOTO aPaymentTermLeadTimeTypeRestrictionOTO,
			BCcMarketEO aMarketEO,
			BCcPaymentTermLeadTimeTypeRestrictionEO aPaymentTermLeadTimeTypeRestrictionEO,
			BCnPermissionLevel aMarketRestrictionFieldPermissionLevel) {

		aPaymentTermLeadTimeTypeRestrictionOTO.setMarketId(aMarketEO.getMarketId());
		aPaymentTermLeadTimeTypeRestrictionOTO.setMarketName(aMarketEO.getMarketName());
		aPaymentTermLeadTimeTypeRestrictionOTO.setActive(aPaymentTermLeadTimeTypeRestrictionEO != null);
		aPaymentTermLeadTimeTypeRestrictionOTO.setMarketRestrictionFieldPermissionLevel(aMarketRestrictionFieldPermissionLevel);

		return aPaymentTermLeadTimeTypeRestrictionOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermLeadTimeTypeDetailOTO}
	 *
	 * @param aPaymentTermLeadTimeTypeDetailOTO OTO to fill
	 * @param aRestrictionList restriction list
	 * @param aPaymentTermLeadTimeTypeCodeFieldPermissionLevel permission level
	 * @param aPaymentTermLeadTimeTypeNameFieldPermissionLevel permission level
	 * @param aIsActiveFieldPermissionLevel permission level
	 * @param aLocalizationViewingPermissionLevel permission level
	 * @param aPaymentTermLeadTimeTypeModificationPermissionLevel permission level
	 * @param aPaymentTermLeadTimeTypeDeletionPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPaymentTermLeadTimeTypeDetailOTO fillPaymentTermLeadTimeTypeDetailOTOForNew(
			BCigdPaymentTermLeadTimeTypeDetailOTO aPaymentTermLeadTimeTypeDetailOTO,
			List<BCiPaymentTermLeadTimeTypeRestrictionOTO> aRestrictionList,
			BCnPermissionLevel aPaymentTermLeadTimeTypeCodeFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeNameFieldPermissionLevel,
			BCnPermissionLevel aIsActiveFieldPermissionLevel,
			BCnPermissionLevel aLocalizationViewingPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeModificationPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeDeletionPermissionLevel) {

		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeId(null);
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeCode(null);
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeName(null);
		aPaymentTermLeadTimeTypeDetailOTO.setResourceKeyId(null);
		aPaymentTermLeadTimeTypeDetailOTO.setActive(false);
		aPaymentTermLeadTimeTypeDetailOTO.setRestrictionList(aRestrictionList);
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeCodeFieldPermissionLevel(aPaymentTermLeadTimeTypeCodeFieldPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeNameFieldPermissionLevel(aPaymentTermLeadTimeTypeNameFieldPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setIsActiveFieldPermissionLevel(aIsActiveFieldPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeModificationPermissionLevel(
				aPaymentTermLeadTimeTypeModificationPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setPaymentTermLeadTimeTypeDeletionPermissionLevel(aPaymentTermLeadTimeTypeDeletionPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setLocalizationViewingPermissionLevel(aLocalizationViewingPermissionLevel);
		aPaymentTermLeadTimeTypeDetailOTO.setChangeTimestamp(null);

		return aPaymentTermLeadTimeTypeDetailOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermApprovalTypeDetailOTO}
	 *
	 * @param aPaymentTermApprovalTypeDetailOTO OTO to fill
	 * @param aPaymentTermApprovalTypeEO payment term approval type
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aPaymentTermApprovalTypeModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPaymentTermApprovalTypeDetailOTO fillPaymentTermApprovalTypeDetailOTO(
			BCigdPaymentTermApprovalTypeDetailOTO aPaymentTermApprovalTypeDetailOTO,
			BCcPaymentTermApprovalTypeEO aPaymentTermApprovalTypeEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermApprovalTypeModificationPermissionLevel) {

		BCcPaymentTermApprovalTypeVersionEO currentPaymentTermApprovalTypeVersionEO = aPaymentTermApprovalTypeEO.getCurrentPaymentTermApprovalTypeVersion();

		List<BCiPaymentTermApprovalTypeAuthorizationItemOTO> authorizationList = currentPaymentTermApprovalTypeVersionEO.getPaymentTermApprovalTypeAuthorizationCollection().stream().map(
						e -> fillPaymentTermApprovalTypeAuthorizationItemITO(
								new BCcgdPaymentTermApprovalTypeAuthorizationItemOTO(), e))
				.collect(Collectors.toList());

		fillMarketContextAwareOTO(aPaymentTermApprovalTypeDetailOTO, aPaymentTermApprovalTypeEO.getMarket(), aMarketFieldPermissionLevel);

		aPaymentTermApprovalTypeDetailOTO.setChangeTimestamp(aPaymentTermApprovalTypeEO.getChangeTimestamp());
		aPaymentTermApprovalTypeDetailOTO.setAuthorizationList(authorizationList);

		aPaymentTermApprovalTypeDetailOTO.setPaymentTermApprovalTypeModificationPermissionLevel(
				aPaymentTermApprovalTypeModificationPermissionLevel);

		return aPaymentTermApprovalTypeDetailOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermApprovalTypeDetailOTO}
	 *
	 * @param aPaymentTermApprovalTypeDetailOTO OTO to fill
	 * @param aMarketEO market
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aPaymentTermApprovalTypeModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPaymentTermApprovalTypeDetailOTO fillPaymentTermApprovalTypeDetailOTO(
			BCigdPaymentTermApprovalTypeDetailOTO aPaymentTermApprovalTypeDetailOTO,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermApprovalTypeModificationPermissionLevel) {

		fillMarketContextAwareOTO(aPaymentTermApprovalTypeDetailOTO, aMarketEO, aMarketFieldPermissionLevel);

		aPaymentTermApprovalTypeDetailOTO.setChangeTimestamp(null);
		aPaymentTermApprovalTypeDetailOTO.setAuthorizationList(Collections.emptyList());

		aPaymentTermApprovalTypeDetailOTO.setPaymentTermApprovalTypeModificationPermissionLevel(
				aPaymentTermApprovalTypeModificationPermissionLevel);

		return aPaymentTermApprovalTypeDetailOTO;
	}

	/**
	 * Fills {@link BCiPaymentTermApprovalTypeAuthorizationItemOTO}
	 *
	 * @param aPaymentTermApprovalTypeAuthorizationItemITO OTO to fill
	 * @param aPaymentTermApprovalTypeAuthorizationEO PaymentTermApprovalTypeAuthorization
	 * @return filled OTO
	 */
	public BCigdPaymentTermApprovalTypeAuthorizationItemOTO fillPaymentTermApprovalTypeAuthorizationItemITO(
			BCigdPaymentTermApprovalTypeAuthorizationItemOTO aPaymentTermApprovalTypeAuthorizationItemITO,
			BCcPaymentTermApprovalTypeAuthorizationEO aPaymentTermApprovalTypeAuthorizationEO) {

		BCcPaymentTermApprovalAuthorizationGroupEO paymentTermApprovalAuthorizationGroupEO = aPaymentTermApprovalTypeAuthorizationEO.getPaymentTermApprovalAuthorizationGroup();

		aPaymentTermApprovalTypeAuthorizationItemITO.setRanking(aPaymentTermApprovalTypeAuthorizationEO.getRanking());
		aPaymentTermApprovalTypeAuthorizationItemITO.setPaymentTermApprovalAuthorizationGroup(fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				paymentTermApprovalAuthorizationGroupEO.getPaymentTermApprovalAuthorizationGroupId(),
				paymentTermApprovalAuthorizationGroupEO.getAuthorizationGroupName()));

		return aPaymentTermApprovalTypeAuthorizationItemITO;
	}

}
