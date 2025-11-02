package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.protocol.accounting.BCiProtocolAccountingDefinitionFlatItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingValidityKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingDefinitionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingDefinitionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingDefinitionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingDefinitionImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingDefinitionImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingDefinitionImportReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingDefinitionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdProtocolAccountingValidityKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAccountingDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionTOHelper}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.05.2023 12:40
 */
@Service
public class BCcProtocolAccountingDefinitionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiProtocolAccountingDefinitionItemOTO}
	 *
	 * @param aProtocolAccountingDefinitionItemOTO TO to fill
	 * @param aProtocolAccountingDefinitionFlatItemOTO source TO
	 * @param aProtocolAccountingDefinitionViewingPermissionLevel permission level
	 * @param aProtocolAccountingDefinitionCreationPermissionLevel permission level
	 * @param aProtocolAccountingDefinitionSplittingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolAccountingDefinitionItemOTO fillProtocolAccountingDefinitionItemOTO(
			BCigdProtocolAccountingDefinitionItemOTO aProtocolAccountingDefinitionItemOTO,
			BCiProtocolAccountingDefinitionFlatItemOTO aProtocolAccountingDefinitionFlatItemOTO,
			BCnPermissionLevel aProtocolAccountingDefinitionViewingPermissionLevel,
			BCnPermissionLevel aProtocolAccountingDefinitionCreationPermissionLevel,
			BCnPermissionLevel aProtocolAccountingDefinitionSplittingPermissionLevel) {

		aProtocolAccountingDefinitionItemOTO.setProtocolAccountingDefinitionIdent(aProtocolAccountingDefinitionFlatItemOTO.getProtocolAccountingDefinitionIdent());
		aProtocolAccountingDefinitionItemOTO.setProtocolAccountingDefinitionId(aProtocolAccountingDefinitionFlatItemOTO.getProtocolAccountingDefinitionId());
		aProtocolAccountingDefinitionItemOTO.setMarketName(aProtocolAccountingDefinitionFlatItemOTO.getMarketName());
		aProtocolAccountingDefinitionItemOTO.setMandant(aProtocolAccountingDefinitionFlatItemOTO.getMandant());
		aProtocolAccountingDefinitionItemOTO.setPromoCodeId(aProtocolAccountingDefinitionFlatItemOTO.getPromoCodeId());
		aProtocolAccountingDefinitionItemOTO.setPromoCode(aProtocolAccountingDefinitionFlatItemOTO.getPromoCode());
		aProtocolAccountingDefinitionItemOTO.setSubSubChannelId(aProtocolAccountingDefinitionFlatItemOTO.getSubSubChannelId());
		aProtocolAccountingDefinitionItemOTO.setSubSubChannelName(aProtocolAccountingDefinitionFlatItemOTO.getSubSubChannelName());
		aProtocolAccountingDefinitionItemOTO.setOpeCode(aProtocolAccountingDefinitionFlatItemOTO.getOpeCode());
		aProtocolAccountingDefinitionItemOTO.setEotpCode(aProtocolAccountingDefinitionFlatItemOTO.getEotpCode());
		aProtocolAccountingDefinitionItemOTO.setValidSince(aProtocolAccountingDefinitionFlatItemOTO.getValidSince());
		aProtocolAccountingDefinitionItemOTO.setValidUntil(aProtocolAccountingDefinitionFlatItemOTO.getValidUntil());
		aProtocolAccountingDefinitionItemOTO.setState(aProtocolAccountingDefinitionFlatItemOTO.getState());
		aProtocolAccountingDefinitionItemOTO.setInconsistent(aProtocolAccountingDefinitionFlatItemOTO.isInconsistent());

		aProtocolAccountingDefinitionItemOTO.setProtocolAccountingDefinitionViewingPermissionLevel(
				aProtocolAccountingDefinitionViewingPermissionLevel);
		aProtocolAccountingDefinitionItemOTO.setProtocolAccountingDefinitionCreationPermissionLevel(
				aProtocolAccountingDefinitionCreationPermissionLevel);
		aProtocolAccountingDefinitionItemOTO.setProtocolAccountingDefinitionSplittingPermissionLevel(
				aProtocolAccountingDefinitionSplittingPermissionLevel);

		return aProtocolAccountingDefinitionItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolAccountingDefinitionBrowseViewOTO}
	 *
	 * @param aProtocolAccountingDefinitionBrowseViewOTO TO to fill
	 * @param aItemList item list
	 * @param aItemCount item count
	 * @param aProtocolAccountingDefinitionListExportPermissionLevel permission
	 * @param aProtocolAccountingDefinitionDataImportTemplateGenPermissionLevel permission
	 * @param aProtocolAccountingDefinitionDataImportPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdProtocolAccountingDefinitionBrowseViewOTO fillProtocolAccountingDefinitionBrowseViewOTO(
			BCigdProtocolAccountingDefinitionBrowseViewOTO aProtocolAccountingDefinitionBrowseViewOTO,
			List<BCiProtocolAccountingDefinitionItemOTO> aItemList,
			Long aItemCount,
			BCnPermissionLevel aProtocolAccountingDefinitionListExportPermissionLevel,
			BCnPermissionLevel aProtocolAccountingDefinitionDataImportTemplateGenPermissionLevel,
			BCnPermissionLevel aProtocolAccountingDefinitionDataImportPermissionLevel) {

		fillBaseDataList(aProtocolAccountingDefinitionBrowseViewOTO, aItemList, aItemCount);

		aProtocolAccountingDefinitionBrowseViewOTO.setProtocolAccountingDefinitionListExportPermissionLevel(
				aProtocolAccountingDefinitionListExportPermissionLevel);
		aProtocolAccountingDefinitionBrowseViewOTO.setProtocolAccountingDefinitionDataImportTemplateGenerationPermissionLevel(
				aProtocolAccountingDefinitionDataImportTemplateGenPermissionLevel);
		aProtocolAccountingDefinitionBrowseViewOTO.setProtocolAccountingDefinitionDataImportPermissionLevel(
				aProtocolAccountingDefinitionDataImportPermissionLevel);

		return aProtocolAccountingDefinitionBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolAccountingDefinitionImportReportItemOTO}
	 *
	 * @param aProtocolAccountingDefinitionImportReportItemTO TO to fill
	 * @param aPromoCodeSubSubChannelEO promo code sub sub channel
	 * @param aProtocolAccountingDefinitionEO protocol accounting definition EO
	 * @param aValidSince valid since
	 * @return filled TO
	 */
	public BCigdProtocolAccountingDefinitionImportReportItemOTO fillProtocolAccountingDefinitionImportReportItemTO(
			BCigdProtocolAccountingDefinitionImportReportItemOTO aProtocolAccountingDefinitionImportReportItemTO,
			BCcPromoCodeSubSubChannelEO aPromoCodeSubSubChannelEO,
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			Date aValidSince) {

		BCcPromoCodeEO promoCodeEO = aPromoCodeSubSubChannelEO.getPromoCode();
		BCcSubSubChannelEO subSubChannelEO = aPromoCodeSubSubChannelEO.getSubSubChannel();

		aProtocolAccountingDefinitionImportReportItemTO.setProtocolAccountingDefinitionId(
				aProtocolAccountingDefinitionEO != null ? aProtocolAccountingDefinitionEO.getProtocolAccountingDefinitionId() : null);
		aProtocolAccountingDefinitionImportReportItemTO.setMandant(promoCodeEO.getMandant().getMandant());
		aProtocolAccountingDefinitionImportReportItemTO.setPromoCodeId(promoCodeEO.getPromoCodeId());
		aProtocolAccountingDefinitionImportReportItemTO.setPromoCode(promoCodeEO.getPromoCode());
		aProtocolAccountingDefinitionImportReportItemTO.setSubSubChannelId(subSubChannelEO.getSubSubChannelId());
		aProtocolAccountingDefinitionImportReportItemTO.setSubSubChannelName(subSubChannelEO.getSubSubChannelName());
		aProtocolAccountingDefinitionImportReportItemTO.setOpeCode(
				aProtocolAccountingDefinitionEO != null ? aProtocolAccountingDefinitionEO.getOpeCode() : null);
		aProtocolAccountingDefinitionImportReportItemTO.setEotpCode(
				aProtocolAccountingDefinitionEO != null ? aProtocolAccountingDefinitionEO.getEotpCode() : null);
		aProtocolAccountingDefinitionImportReportItemTO.setValidSince(aValidSince);
		aProtocolAccountingDefinitionImportReportItemTO.setValidUntil(
				aProtocolAccountingDefinitionEO != null ? aProtocolAccountingDefinitionEO.getValidUntil() : null);

		return aProtocolAccountingDefinitionImportReportItemTO;
	}

	/**
	 * Fills {@link BCiProtocolAccountingDefinitionImportReportDataOTO}
	 *
	 * @param aProtocolAccountingDefinitionImportReportDataOTO TO to fill
	 * @param aMarketEO market
	 * @param aUserEO user EO
	 * @param aReportItemList report item list
	 * @return filled TO
	 */
	public BCigdProtocolAccountingDefinitionImportReportDataOTO fillProtocolAccountingDefinitionImportReportDataOTO(
			BCigdProtocolAccountingDefinitionImportReportDataOTO aProtocolAccountingDefinitionImportReportDataOTO,
			BCcMarketEO aMarketEO,
			BCcUserEO aUserEO,
			List<BCiProtocolAccountingDefinitionImportReportItemOTO> aReportItemList) {

		aProtocolAccountingDefinitionImportReportDataOTO.setMarketId(aMarketEO.getMarketId());
		aProtocolAccountingDefinitionImportReportDataOTO.setMarketName(aMarketEO.getMarketName());
		aProtocolAccountingDefinitionImportReportDataOTO.setUserId(aUserEO.getUserId());
		aProtocolAccountingDefinitionImportReportDataOTO.setUserIdent(aUserEO.getUserIdent());
		aProtocolAccountingDefinitionImportReportDataOTO.setUserName(resolveDisplayName(aUserEO));
		aProtocolAccountingDefinitionImportReportDataOTO.setCurrentDate(BCsDateTimeUtils.createCurrentDate());
		aProtocolAccountingDefinitionImportReportDataOTO.setReportItemList(aReportItemList);

		return aProtocolAccountingDefinitionImportReportDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolAccountingDefinitionImportItemITO}
	 *
	 * @param aProtocolAccountingDefinitionImportItemITO TO to fill
	 * @param aProtocolAccountingDefinitionId the protocol accounting definition id
	 * @param aPromoCodeId the promo code id
	 * @param aSubSubChannelId the sub sub channel id
	 * @param aOpeCode the ope code
	 * @param aEotpCode the eotp code
	 * @param aValidSince the valid since
	 * @param aValidUntil the valid until
	 * @return filled TO
	 */
	public BCigdProtocolAccountingDefinitionImportItemITO fillProtocolAccountingDefinitionImportItemITO(
			BCigdProtocolAccountingDefinitionImportItemITO aProtocolAccountingDefinitionImportItemITO,
			BCcDataId aProtocolAccountingDefinitionId,
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId,
			String aOpeCode,
			String aEotpCode,
			Date aValidSince,
			Date aValidUntil) {

		aProtocolAccountingDefinitionImportItemITO.setProtocolAccountingDefinitionId(aProtocolAccountingDefinitionId);
		aProtocolAccountingDefinitionImportItemITO.setPromoCodeId(aPromoCodeId);
		aProtocolAccountingDefinitionImportItemITO.setSubSubChannelId(aSubSubChannelId);
		aProtocolAccountingDefinitionImportItemITO.setOpeCode(aOpeCode);
		aProtocolAccountingDefinitionImportItemITO.setEotpCode(aEotpCode);
		aProtocolAccountingDefinitionImportItemITO.setValidSince(aValidSince);
		aProtocolAccountingDefinitionImportItemITO.setValidUntil(aValidUntil);

		return aProtocolAccountingDefinitionImportItemITO;
	}

	/**
	 * Fills {@link BCiProtocolAccountingDefinitionImportDataITO}
	 *
	 * @param aProtocolAccountingDefinitionImportDataITO TO to fill
	 * @param aMarketId market id
	 * @param aUserId user id
	 * @param aImportItemList import item list
	 * @return filled TO
	 */
	public BCigdProtocolAccountingDefinitionImportDataITO fillProtocolAccountingDefinitionImportDataITO(
			BCigdProtocolAccountingDefinitionImportDataITO aProtocolAccountingDefinitionImportDataITO,
			BCcDataId aMarketId,
			BCcDataId aUserId,
			List<BCiProtocolAccountingDefinitionImportItemITO> aImportItemList) {

		aProtocolAccountingDefinitionImportDataITO.setMarketId(aMarketId);
		aProtocolAccountingDefinitionImportDataITO.setUserId(aUserId);
		aProtocolAccountingDefinitionImportDataITO.setImportItemList(aImportItemList);

		return aProtocolAccountingDefinitionImportDataITO;
	}

	/**
	 * Fills {@link BCiProtocolAccountingDefinitionDetailOTO}
	 *
	 * @param aProtocolAccountingDefinitionDetailOTO TO to fill
	 * @param aProtocolAccountingDefinitionEO protocol accounting definition detail OTO
	 * @param aPromoCode promo code
	 * @param aSubSubChannel sub sub channel
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aProtocolAccountingDefinitionModificationPermissionLevel permission level
	 * @param aProtocolAccountingDefinitionDeletionPermissionLevel permission level
	 * @param aProtocolAccountingDefinitionTerminationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolAccountingDefinitionDetailOTO fillProtocolAccountingDefinitionDetailOTO(
			BCigdProtocolAccountingDefinitionDetailOTO aProtocolAccountingDefinitionDetailOTO,
			BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO,
			BCiProtocolAccountingValidityKeyValueOTO aPromoCode,
			BCiProtocolAccountingValidityKeyValueOTO aSubSubChannel,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolAccountingDefinitionModificationPermissionLevel,
			BCnPermissionLevel aProtocolAccountingDefinitionDeletionPermissionLevel,
			BCnPermissionLevel aProtocolAccountingDefinitionTerminationPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aProtocolAccountingDefinitionDetailOTO, aProtocolAccountingDefinitionEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		aProtocolAccountingDefinitionDetailOTO.setProtocolAccountingDefinitionId(aProtocolAccountingDefinitionEO.getProtocolAccountingDefinitionId());
		aProtocolAccountingDefinitionDetailOTO.setPromoCode(aPromoCode);
		aProtocolAccountingDefinitionDetailOTO.setSubSubChannel(aSubSubChannel);
		aProtocolAccountingDefinitionDetailOTO.setOpeCode(aProtocolAccountingDefinitionEO.getOpeCode());
		aProtocolAccountingDefinitionDetailOTO.setEotpCode(aProtocolAccountingDefinitionEO.getEotpCode());
		aProtocolAccountingDefinitionDetailOTO.setValidSince(aProtocolAccountingDefinitionEO.getValidSince());
		aProtocolAccountingDefinitionDetailOTO.setValidUntil(aProtocolAccountingDefinitionEO.getValidUntil());
		aProtocolAccountingDefinitionDetailOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolAccountingDefinitionDetailOTO.setMaximalValidSince(aMaximalValidSince);
		aProtocolAccountingDefinitionDetailOTO.setMinimalValidUntil(aMinimalValidUntil);
		aProtocolAccountingDefinitionDetailOTO.setMaximalValidUntil(aMaximalValidUntil);
		aProtocolAccountingDefinitionDetailOTO.setEotpCodeRegularExpression(BCsCommonConsts.PROTOCOL_ACCOUNTING_EOTP_CODE_REGULAR_EXPRESSION);
		aProtocolAccountingDefinitionDetailOTO.setEotpCodeInvalidMessage(BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLACCOUNTINGDEFINITION_FASADE_INVALIDEOTPCODEPROMPT));
		aProtocolAccountingDefinitionDetailOTO.setProtocolAccountingDefinitionModificationPermissionLevel(
				aProtocolAccountingDefinitionModificationPermissionLevel);
		aProtocolAccountingDefinitionDetailOTO.setProtocolAccountingDefinitionDeletionPermissionLevel(
				aProtocolAccountingDefinitionDeletionPermissionLevel);
		aProtocolAccountingDefinitionDetailOTO.setProtocolAccountingDefinitionTerminationPermissionLevel(
				aProtocolAccountingDefinitionTerminationPermissionLevel);

		aProtocolAccountingDefinitionDetailOTO.setChangeTimestamp(aProtocolAccountingDefinitionEO.getChangeTimestamp());

		return aProtocolAccountingDefinitionDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolAccountingDefinitionDetailOTO}
	 *
	 * @param aProtocolAccountingDefinitionDetailOTO TO to fill
	 * @param aMarketEO market EO
	 * @param aMandantEO mandant EO
	 * @param aSourceProtocolAccountingDefinitionEO source protocol accounting definition detail OTO
	 * @param aPromoCode promo code
	 * @param aSubSubChannel sub sub channel
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aProtocolAccountingDefinitionModificationPermissionLevel permission level
	 * @param aProtocolAccountingDefinitionDeletionPermissionLevel permission level
	 * @param aProtocolAccountingDefinitionTerminationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolAccountingDefinitionDetailOTO fillProtocolAccountingDefinitionDetailOTOForNew(
			BCigdProtocolAccountingDefinitionDetailOTO aProtocolAccountingDefinitionDetailOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcProtocolAccountingDefinitionEO aSourceProtocolAccountingDefinitionEO,
			BCiProtocolAccountingValidityKeyValueOTO aPromoCode,
			BCiProtocolAccountingValidityKeyValueOTO aSubSubChannel,
			Date aValidSince,
			Date aValidUntil,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolAccountingDefinitionModificationPermissionLevel,
			BCnPermissionLevel aProtocolAccountingDefinitionDeletionPermissionLevel,
			BCnPermissionLevel aProtocolAccountingDefinitionTerminationPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aProtocolAccountingDefinitionDetailOTO, aMarketEO, aMandantEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		aProtocolAccountingDefinitionDetailOTO.setProtocolAccountingDefinitionId(null);
		aProtocolAccountingDefinitionDetailOTO.setPromoCode(aPromoCode);
		aProtocolAccountingDefinitionDetailOTO.setSubSubChannel(aSubSubChannel);
		aProtocolAccountingDefinitionDetailOTO.setOpeCode(
				aSourceProtocolAccountingDefinitionEO != null ? aSourceProtocolAccountingDefinitionEO.getOpeCode() : null);
		aProtocolAccountingDefinitionDetailOTO.setEotpCode(
				aSourceProtocolAccountingDefinitionEO != null ? aSourceProtocolAccountingDefinitionEO.getEotpCode() : null);
		aProtocolAccountingDefinitionDetailOTO.setValidSince(aValidSince);
		aProtocolAccountingDefinitionDetailOTO.setValidUntil(aValidUntil);
		aProtocolAccountingDefinitionDetailOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolAccountingDefinitionDetailOTO.setMaximalValidSince(aMaximalValidSince);
		aProtocolAccountingDefinitionDetailOTO.setMinimalValidUntil(aMinimalValidUntil);
		aProtocolAccountingDefinitionDetailOTO.setMaximalValidUntil(aMaximalValidUntil);
		aProtocolAccountingDefinitionDetailOTO.setEotpCodeRegularExpression(BCsCommonConsts.PROTOCOL_ACCOUNTING_EOTP_CODE_REGULAR_EXPRESSION);
		aProtocolAccountingDefinitionDetailOTO.setEotpCodeInvalidMessage(BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLACCOUNTINGDEFINITION_FASADE_INVALIDEOTPCODEPROMPT));
		aProtocolAccountingDefinitionDetailOTO.setProtocolAccountingDefinitionModificationPermissionLevel(
				aProtocolAccountingDefinitionModificationPermissionLevel);
		aProtocolAccountingDefinitionDetailOTO.setProtocolAccountingDefinitionDeletionPermissionLevel(
				aProtocolAccountingDefinitionDeletionPermissionLevel);
		aProtocolAccountingDefinitionDetailOTO.setProtocolAccountingDefinitionTerminationPermissionLevel(
				aProtocolAccountingDefinitionTerminationPermissionLevel);

		aProtocolAccountingDefinitionDetailOTO.setChangeTimestamp(null);

		return aProtocolAccountingDefinitionDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolAccountingValidityKeyValueOTO}
	 *
	 * @param aProtocolAccountingValidityKeyValueOTO TO to fill
	 * @param aDataId data id
	 * @param aText text
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return filled TO
	 */
	public BCigdProtocolAccountingValidityKeyValueOTO fillProtocolAccountingValidityKeyValueOTO(
			BCigdProtocolAccountingValidityKeyValueOTO aProtocolAccountingValidityKeyValueOTO,
			BCcDataId aDataId,
			String aText,
			Date aValidSince,
			Date aValidUntil) {

		fillKeyValueOTO(aProtocolAccountingValidityKeyValueOTO, aDataId, aText);
		aProtocolAccountingValidityKeyValueOTO.setValidSince(aValidSince);
		aProtocolAccountingValidityKeyValueOTO.setValidUntil(aValidUntil);

		return aProtocolAccountingValidityKeyValueOTO;
	}

}