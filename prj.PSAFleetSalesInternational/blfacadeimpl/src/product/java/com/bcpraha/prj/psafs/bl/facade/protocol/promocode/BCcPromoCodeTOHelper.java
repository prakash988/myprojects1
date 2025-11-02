package com.bcpraha.prj.psafs.bl.facade.protocol.promocode;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeGroupItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeSubSubChannelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCigdPromoCodeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCigdPromoCodeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCigdPromoCodeGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCigdPromoCodeGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCigdPromoCodeHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCigdPromoCodeSubSubChannelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCigdPromoCodeValidationResultOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcPromoCodeTOHelper}
 * </p>
 * <p>
 * Description: promo code TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 8:35 AM
 */
@Service
public class BCcPromoCodeTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiPromoCodeGroupBrowseViewOTO}
	 *
	 * @param aPromoCodeGroupBrowseViewOTO promo code group browse view OTO
	 * @param aPromoCodeGroupItemList promo code group browse data
	 * @param aTotalCount total count
	 * @param aPromoCodeGroupCreationPermissionLevel permission level
	 * @param aPromoCodeGroupListExportPermissionLevel permission level
	 * @return filled promo code group OTO
	 */
	public BCigdPromoCodeGroupBrowseViewOTO fillPromoCodeGroupBrowseViewOTO(
			BCigdPromoCodeGroupBrowseViewOTO aPromoCodeGroupBrowseViewOTO,
			List<BCiPromoCodeGroupItemOTO> aPromoCodeGroupItemList,
			Long aTotalCount,
			BCnPermissionLevel aPromoCodeGroupCreationPermissionLevel,
			BCnPermissionLevel aPromoCodeGroupListExportPermissionLevel) {

		fillBaseDataList(aPromoCodeGroupBrowseViewOTO, aPromoCodeGroupItemList, aTotalCount);

		aPromoCodeGroupBrowseViewOTO.setPromoCodeGroupCreationPermissionLevel(aPromoCodeGroupCreationPermissionLevel);
		aPromoCodeGroupBrowseViewOTO.setPromoCodeGroupListExportPermissionLevel(aPromoCodeGroupListExportPermissionLevel);

		return aPromoCodeGroupBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiPromoCodeGroupDetailOTO}
	 *
	 * @param aPromoCodeGroupDetailOTO TO to fill
	 * @param aPromoCodeGroupEO Source data
	 * @param aPromoCodeGroupModificationPermissionLevel Permission level
	 * @param aPromoCodeGroupDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdPromoCodeGroupDetailOTO fillPromoCodeGroupDetailOTO(
			BCigdPromoCodeGroupDetailOTO aPromoCodeGroupDetailOTO,
			BCcPromoCodeGroupEO aPromoCodeGroupEO,
			BCnPermissionLevel aPromoCodeGroupModificationPermissionLevel,
			BCnPermissionLevel aPromoCodeGroupDeletionPermissionLevel) {

		aPromoCodeGroupDetailOTO.setPromoCodeGroupId(aPromoCodeGroupEO.getPromoCodeGroupId());
		aPromoCodeGroupDetailOTO.setPromoCodeGroupName(aPromoCodeGroupEO.getPromoCodeGroupName());

		aPromoCodeGroupDetailOTO.setActive(aPromoCodeGroupEO.isActive());
		aPromoCodeGroupDetailOTO.setChangeTimestamp(aPromoCodeGroupEO.getChangeTimestamp());

		aPromoCodeGroupDetailOTO.setPromoCodeGroupModificationPermissionLevel(aPromoCodeGroupModificationPermissionLevel);
		aPromoCodeGroupDetailOTO.setPromoCodeGroupDeletionPermissionLevel(aPromoCodeGroupDeletionPermissionLevel);

		return aPromoCodeGroupDetailOTO;
	}

	/**
	 * Fills {@link BCiPromoCodeBrowseViewOTO}
	 *
	 * @param aPromoCodeBrowseViewOTO promo code browse view OTO
	 * @param aPromoCodeItemList promo code browse data
	 * @param aTotalCount total count
	 * @param aPromoCodeCreationPermissionLevel permission level
	 * @param aPromoCodeListExportPermissionLevel permission level
	 * @return filled promo code OTO
	 */
	public BCigdPromoCodeBrowseViewOTO fillPromoCodeBrowseViewOTO(
			BCigdPromoCodeBrowseViewOTO aPromoCodeBrowseViewOTO,
			List<BCiPromoCodeItemOTO> aPromoCodeItemList,
			Long aTotalCount,
			BCnPermissionLevel aPromoCodeCreationPermissionLevel,
			BCnPermissionLevel aPromoCodeListExportPermissionLevel) {

		fillBaseDataList(aPromoCodeBrowseViewOTO, aPromoCodeItemList, aTotalCount);

		aPromoCodeBrowseViewOTO.setPromoCodeCreationPermissionLevel(aPromoCodeCreationPermissionLevel);
		aPromoCodeBrowseViewOTO.setPromoCodeListExportPermissionLevel(aPromoCodeListExportPermissionLevel);

		return aPromoCodeBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiPromoCodeDetailOTO}
	 *
	 * @param aPromoCodeDetailOTO TO to fill
	 * @param aPromoCodeEO Source data
	 * @param aSubSubChannelList sub sub channel list
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aPromoCodeFieldPermissionLevel Permission level
	 * @param aValidSinceFieldPermissionLevel Permission level
	 * @param aValidUntilFieldPermissionLevel Permission level
	 * @param aSubSubChannelListFieldPermissionLevel Permission level
	 * @param aPromoCodeModificationPermissionLevel Permission level
	 * @param aPromoCodeDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdPromoCodeDetailOTO fillPromoCodeDetailOTO(
			BCigdPromoCodeDetailOTO aPromoCodeDetailOTO,
			BCcPromoCodeEO aPromoCodeEO,
			List<BCiPromoCodeSubSubChannelOTO> aSubSubChannelList,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aSubSubChannelListFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeModificationPermissionLevel,
			BCnPermissionLevel aPromoCodeDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(aPromoCodeDetailOTO, aPromoCodeEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aPromoCodeDetailOTO, aPromoCodeEO);

		BCcPromoCodeGroupEO promoCodeGroupEO = aPromoCodeEO.getPromoCodeGroup();
		BCiKeyValueOTO<BCcDataId, String> promoCodeGroupOTO = promoCodeGroupEO == null
				? null
				: fillKeyValueOTO(new BCcgdKeyValueOTO<>(), promoCodeGroupEO.getPromoCodeGroupId(), promoCodeGroupEO.getPromoCodeGroupName());

		aPromoCodeDetailOTO.setPromoCodeId(aPromoCodeEO.getPromoCodeId());
		aPromoCodeDetailOTO.setPromoCodeGroup(promoCodeGroupOTO);
		aPromoCodeDetailOTO.setPromoCode(aPromoCodeEO.getPromoCode());
		aPromoCodeDetailOTO.setPromoCodeName(aPromoCodeEO.getPromoCodeName());
		aPromoCodeDetailOTO.setValidSince(aPromoCodeEO.getValidSince());
		aPromoCodeDetailOTO.setValidUntil(aPromoCodeEO.getValidUntil());
		aPromoCodeDetailOTO.setState(aPromoCodeEO.getState());
		aPromoCodeDetailOTO.setSubSubChannelList(aSubSubChannelList);

		aPromoCodeDetailOTO.setMinimalValidSince(aMinimalValidSince);
		aPromoCodeDetailOTO.setMaximalValidSince(aMaximalValidSince);
		aPromoCodeDetailOTO.setMinimalValidUntil(aMinimalValidUntil);
		aPromoCodeDetailOTO.setMaximalValidUntil(aMaximalValidUntil);

		aPromoCodeDetailOTO.setChangeTimestamp(aPromoCodeEO.getChangeTimestamp());

		aPromoCodeDetailOTO.setPromoCodeFieldPermissionLevel(aPromoCodeFieldPermissionLevel);
		aPromoCodeDetailOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aPromoCodeDetailOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aPromoCodeDetailOTO.setSubSubChannelListFieldPermissionLevel(aSubSubChannelListFieldPermissionLevel);
		aPromoCodeDetailOTO.setPromoCodeModificationPermissionLevel(aPromoCodeModificationPermissionLevel);
		aPromoCodeDetailOTO.setPromoCodeDeletionPermissionLevel(aPromoCodeDeletionPermissionLevel);

		return aPromoCodeDetailOTO;
	}

	/**
	 * Fills {@link BCiPromoCodeDetailOTO}
	 *
	 * @param aPromoCodeDetailOTO TO to fill
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aPromoCodeFieldPermissionLevel Permission level
	 * @param aValidSinceFieldPermissionLevel Permission level
	 * @param aValidUntilFieldPermissionLevel Permission level
	 * @param aSubSubChannelListFieldPermissionLevel Permission level
	 * @param aPromoCodeModificationPermissionLevel Permission level
	 * @param aPromoCodeDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdPromoCodeDetailOTO fillPromoCodeDetailOTOForNew(
			BCigdPromoCodeDetailOTO aPromoCodeDetailOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aSubSubChannelListFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeModificationPermissionLevel,
			BCnPermissionLevel aPromoCodeDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(aPromoCodeDetailOTO, aMarketEO, aMandantEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aPromoCodeDetailOTO, BCnDataOriginType.APPLICATION);

		aPromoCodeDetailOTO.setPromoCodeId(null);
		aPromoCodeDetailOTO.setPromoCodeGroup(null);
		aPromoCodeDetailOTO.setPromoCode(null);
		aPromoCodeDetailOTO.setPromoCodeName(null);
		aPromoCodeDetailOTO.setValidSince(null);
		aPromoCodeDetailOTO.setValidUntil(null);
		aPromoCodeDetailOTO.setState(BCnDataLifecycleState.CREATED);
		aPromoCodeDetailOTO.setSubSubChannelList(Collections.emptyList());

		aPromoCodeDetailOTO.setMinimalValidSince(aMinimalValidSince);
		aPromoCodeDetailOTO.setMaximalValidSince(aMaximalValidSince);
		aPromoCodeDetailOTO.setMinimalValidUntil(aMinimalValidUntil);
		aPromoCodeDetailOTO.setMaximalValidUntil(aMaximalValidUntil);

		aPromoCodeDetailOTO.setChangeTimestamp(null);

		aPromoCodeDetailOTO.setPromoCodeFieldPermissionLevel(aPromoCodeFieldPermissionLevel);
		aPromoCodeDetailOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aPromoCodeDetailOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aPromoCodeDetailOTO.setSubSubChannelListFieldPermissionLevel(aSubSubChannelListFieldPermissionLevel);
		aPromoCodeDetailOTO.setPromoCodeModificationPermissionLevel(aPromoCodeModificationPermissionLevel);
		aPromoCodeDetailOTO.setPromoCodeDeletionPermissionLevel(aPromoCodeDeletionPermissionLevel);

		return aPromoCodeDetailOTO;
	}

	/**
	 * Fills {@link BCiPromoCodeHistoryItemOTO}
	 *
	 * @param aPromoCodeHistoryItemOTO TO to fill
	 * @param aPromoCodeHistoryEO promo code history
	 * @return filled OTO
	 */
	public BCigdPromoCodeHistoryItemOTO fillPromoCodeHistoryItemOTO(
			BCigdPromoCodeHistoryItemOTO aPromoCodeHistoryItemOTO,
			BCcPromoCodeHistoryEO aPromoCodeHistoryEO) {

		aPromoCodeHistoryItemOTO.setPromoCodeHistoryId(aPromoCodeHistoryEO.getPromoCodeHistoryId());
		aPromoCodeHistoryItemOTO.setPromoCode(aPromoCodeHistoryEO.getPromoCode());
		aPromoCodeHistoryItemOTO.setPromoCodeName(aPromoCodeHistoryEO.getPromoCodeName());
		aPromoCodeHistoryItemOTO.setPromoCodeGroupName(
				aPromoCodeHistoryEO.getPromoCodeGroup() != null ? aPromoCodeHistoryEO.getPromoCodeGroup().getPromoCodeGroupName() : null);
		aPromoCodeHistoryItemOTO.setValidSince(aPromoCodeHistoryEO.getValidSince());
		aPromoCodeHistoryItemOTO.setValidUntil(aPromoCodeHistoryEO.getValidUntil());
		aPromoCodeHistoryItemOTO.setChangedByUserName(resolveDisplayName(aPromoCodeHistoryEO.getChangedBy()));
		aPromoCodeHistoryItemOTO.setChangedAt(aPromoCodeHistoryEO.getChangedAt());

		return aPromoCodeHistoryItemOTO;
	}

	/**
	 * Fills {@link BCiPromoCodeValidationResultOTO}
	 *
	 * @param aPromoCodeValidationResultOTO TO to fill
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aSubSubChannelList sub sub channel list
	 * @param aSubSubChannelsFieldPermissionLevel sub sub channels field permission level
	 * @return filled OTO
	 */
	public BCigdPromoCodeValidationResultOTO fillPromoCodeValidationResultOTO(
			BCigdPromoCodeValidationResultOTO aPromoCodeValidationResultOTO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			List<BCiPromoCodeSubSubChannelOTO> aSubSubChannelList, BCnPermissionLevel aSubSubChannelsFieldPermissionLevel) {

		aPromoCodeValidationResultOTO.setMinimalValidSince(aMinimalValidSince);
		aPromoCodeValidationResultOTO.setMaximalValidSince(aMaximalValidSince);
		aPromoCodeValidationResultOTO.setMinimalValidUntil(aMinimalValidUntil);
		aPromoCodeValidationResultOTO.setMaximalValidUntil(aMaximalValidUntil);
		aPromoCodeValidationResultOTO.setSubSubChannelList(aSubSubChannelList);

		aPromoCodeValidationResultOTO.setSubSubChannelListFieldPermissionLevel(aSubSubChannelsFieldPermissionLevel);

		return aPromoCodeValidationResultOTO;
	}

	/**
	 * Fills {@link BCiPromoCodeSubSubChannelOTO} as sub sub channel
	 *
	 * @param aPromoCodeSubSubChannelOTO OTO to fill
	 * @param aSubSubChannelEO the sub sub channel
	 * @return Filled OTO
	 */
	public BCigdPromoCodeSubSubChannelOTO fillPromoCodeSubSubChannelOTO(
			BCigdPromoCodeSubSubChannelOTO aPromoCodeSubSubChannelOTO,
			BCcSubSubChannelEO aSubSubChannelEO) {

		fillKeyValueOTO(
				aPromoCodeSubSubChannelOTO,
				aSubSubChannelEO.getSubSubChannelId(),
				resolveSubSubChannelNameAndValidRange(aSubSubChannelEO));
		aPromoCodeSubSubChannelOTO.setActive(aSubSubChannelEO.isActive());

		return aPromoCodeSubSubChannelOTO;
	}

	private String resolveSubSubChannelNameAndValidRange(BCcSubSubChannelEO aSubSubChannelEO) {

		String formattedValidSince = BCsCommonUtils.formatShortDate(
				aSubSubChannelEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getFormattingLocale());
		String formattedValidUntil = BCsCommonUtils.formatShortDate(
				aSubSubChannelEO.getValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getFormattingLocale());

		return String.format("%s (%s - %s)", aSubSubChannelEO.getSubSubChannelName(), formattedValidSince, formattedValidUntil);
	}
}
