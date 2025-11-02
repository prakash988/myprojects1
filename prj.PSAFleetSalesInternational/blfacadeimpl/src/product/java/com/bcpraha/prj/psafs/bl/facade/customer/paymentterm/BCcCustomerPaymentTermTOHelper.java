package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationFieldType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermApprovalFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermFlatItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationDateCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationStateCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalAuthorizationCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalAuthorizationDateCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalAuthorizationStateCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalAuthorizationStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdCustomerPaymentTermItemOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermTOHelper}
 * </p>
 * <p>
 * Description: Customer payment TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.03.2023 14:11
 */
@Service
public class BCcCustomerPaymentTermTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCustomerPaymentTermItemOTO}
	 *
	 * @param aCustomerPaymentTermItemOTO TO to fill
	 * @param aCustomerPaymentTermFlatItemOTO source TO
	 * @param aMinimalTerminationDate minimal termination date
	 * @param aIsCustomerVatIdentWarning is customer vat ident warning
	 * @param aCustomerPaymentTermViewingPermissionLevel permission
	 * @param aCustomerPaymentTermReleasingPermissionLevel permission
	 * @param aCustomerPaymentTermCancellationPermissionLevel permission
	 * @param aCustomerPaymentTermTerminationPermissionLevel permission
	 * @param aCustomerPaymentTermApprovalListViewingPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdCustomerPaymentTermItemOTO fillCustomerPaymentTermItemOTO(
			BCigdCustomerPaymentTermItemOTO aCustomerPaymentTermItemOTO,
			BCiCustomerPaymentTermFlatItemOTO aCustomerPaymentTermFlatItemOTO,
			Date aMinimalTerminationDate,
			boolean aIsCustomerVatIdentWarning,
			BCnPermissionLevel aCustomerPaymentTermViewingPermissionLevel,
			BCnPermissionLevel aCustomerPaymentTermReleasingPermissionLevel,
			BCnPermissionLevel aCustomerPaymentTermCancellationPermissionLevel,
			BCnPermissionLevel aCustomerPaymentTermTerminationPermissionLevel,
			BCnPermissionLevel aCustomerPaymentTermApprovalListViewingPermissionLevel) {

		aCustomerPaymentTermItemOTO.setCustomerPaymentTermId(aCustomerPaymentTermFlatItemOTO.getCustomerPaymentTermId());
		aCustomerPaymentTermItemOTO.setCustomerId(aCustomerPaymentTermFlatItemOTO.getCustomerId());
		aCustomerPaymentTermItemOTO.setPaymentTermLeadTypeName(aCustomerPaymentTermFlatItemOTO.getPaymentTermLeadTypeName());
		aCustomerPaymentTermItemOTO.setLeadTimeInDays(aCustomerPaymentTermFlatItemOTO.getLeadTimeInDays());
		aCustomerPaymentTermItemOTO.setValidSince(aCustomerPaymentTermFlatItemOTO.getValidSince());
		aCustomerPaymentTermItemOTO.setValidUntil(aCustomerPaymentTermFlatItemOTO.getValidUntil());
		aCustomerPaymentTermItemOTO.setState(aCustomerPaymentTermFlatItemOTO.getState());
		aCustomerPaymentTermItemOTO.setCreatedAt(aCustomerPaymentTermFlatItemOTO.getCreatedAt());
		aCustomerPaymentTermItemOTO.setCreatedByUserName(aCustomerPaymentTermFlatItemOTO.getCreatedByUserName());
		aCustomerPaymentTermItemOTO.setChangedByUserName(aCustomerPaymentTermFlatItemOTO.getChangedByUserName());
		aCustomerPaymentTermItemOTO.setChangedAt(aCustomerPaymentTermFlatItemOTO.getChangedAt());
		aCustomerPaymentTermItemOTO.setChangeTimestamp(
				aCustomerPaymentTermFlatItemOTO.getChangeDate() != null ? aCustomerPaymentTermFlatItemOTO.getChangeDate().getTime() : null);
		aCustomerPaymentTermItemOTO.setCustomerPaymentTermApprovalId(aCustomerPaymentTermFlatItemOTO.getCustomerPaymentTermApprovalId());

		aCustomerPaymentTermItemOTO.setMinimalTerminationDate(aMinimalTerminationDate);
		aCustomerPaymentTermItemOTO.setCustomerVatIdentWarning(aIsCustomerVatIdentWarning);

		aCustomerPaymentTermItemOTO.setCustomerPaymentTermViewingPermissionLevel(aCustomerPaymentTermViewingPermissionLevel);
		aCustomerPaymentTermItemOTO.setCustomerPaymentTermReleasingPermissionLevel(aCustomerPaymentTermReleasingPermissionLevel);
		aCustomerPaymentTermItemOTO.setCustomerPaymentTermCancellationPermissionLevel(aCustomerPaymentTermCancellationPermissionLevel);
		aCustomerPaymentTermItemOTO.setCustomerPaymentTermTerminationPermissionLevel(aCustomerPaymentTermTerminationPermissionLevel);
		aCustomerPaymentTermItemOTO.setCustomerPaymentTermApprovalListViewingPermissionLevel(
				aCustomerPaymentTermApprovalListViewingPermissionLevel);

		return aCustomerPaymentTermItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermBrowseViewOTO}
	 *
	 * @param aCustomerPaymentTermBrowseViewOTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aItemList item list
	 * @param aItemCount item count
	 * @param aCustomerPaymentTermCreationProblemList permission level
	 * @param aWarningMessage warning message
	 * @param aCustomerPaymentTermCreationPermissionLevel permission level
	 * @param aCustomerPaymentTermListExportPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCustomerPaymentTermBrowseViewOTO fillCustomerPaymentTermBrowseViewOTO(
			BCigdCustomerPaymentTermBrowseViewOTO aCustomerPaymentTermBrowseViewOTO,
			BCcCustomerEO aCustomerEO,
			List<BCiCustomerPaymentTermItemOTO> aItemList,
			Long aItemCount,
			List<String> aCustomerPaymentTermCreationProblemList,
			String aWarningMessage,
			BCnPermissionLevel aCustomerPaymentTermCreationPermissionLevel,
			BCnPermissionLevel aCustomerPaymentTermListExportPermissionLevel) {

		fillBaseDataList(aCustomerPaymentTermBrowseViewOTO, aItemList, aItemCount);
		aCustomerPaymentTermBrowseViewOTO.setCustomerVatIdent(aCustomerEO.getCustomerVatIdent());
		aCustomerPaymentTermBrowseViewOTO.setCustomerVatIdentWarning(StringUtils.isNotEmpty(aWarningMessage));
		aCustomerPaymentTermBrowseViewOTO.setWarningMessage(aWarningMessage);
		aCustomerPaymentTermBrowseViewOTO.setCustomerPaymentTermCreationProblemList(aCustomerPaymentTermCreationProblemList);

		aCustomerPaymentTermBrowseViewOTO.setCustomerPaymentTermCreationPermissionLevel(aCustomerPaymentTermCreationPermissionLevel);
		aCustomerPaymentTermBrowseViewOTO.setCustomerPaymentTermListExportPermissionLevel(aCustomerPaymentTermListExportPermissionLevel);

		return aCustomerPaymentTermBrowseViewOTO;

	}

	/**
	 * Fills {@link BCiCustomerPaymentTermDetailOTO}
	 *
	 * @param aCustomerPaymentTermDetailOTO TO to fill
	 * @param aCustomerPaymentTermEO customer payment term EO
	 * @param aMinimalValidSince min valid since
	 * @param aMaximalValidSince max valid since
	 * @param aCustomerPaymentTermModificationPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdCustomerPaymentTermDetailOTO fillCustomerPaymentTermDetailOTO(
			BCigdCustomerPaymentTermDetailOTO aCustomerPaymentTermDetailOTO,
			BCcCustomerPaymentTermEO aCustomerPaymentTermEO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			BCnPermissionLevel aCustomerPaymentTermModificationPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, Integer> paymentTermLeadTimeOTO = null;
		if (aCustomerPaymentTermEO.getPaymentTermLeadTime() != null) {
			paymentTermLeadTimeOTO = fillPaymentTermLeadTimeKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aCustomerPaymentTermEO.getPaymentTermLeadTime());
		}

		BCcCustomerEO customerEO = aCustomerPaymentTermEO.getCustomer();
		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = aCustomerPaymentTermEO.getPaymentTermLeadTimeType();

		aCustomerPaymentTermDetailOTO.setCustomerPaymentTermId(aCustomerPaymentTermEO.getCustomerPaymentTermId());
		aCustomerPaymentTermDetailOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aCustomerPaymentTermDetailOTO.setCustomerNationalIdent(aCustomerPaymentTermEO.getCustomerNationalIdent());
		aCustomerPaymentTermDetailOTO.setCustomerVatIdent(aCustomerPaymentTermEO.getCustomerVatIdent());
		aCustomerPaymentTermDetailOTO.setPaymentTermLeadTimeType(fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				paymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId(),
				BCsLocalizator.getText(paymentTermLeadTimeTypeEO.getDatabaseResourceKey())));
		aCustomerPaymentTermDetailOTO.setPaymentTermLeadTime(paymentTermLeadTimeOTO);
		aCustomerPaymentTermDetailOTO.setValidSince(aCustomerPaymentTermEO.getValidSince());
		aCustomerPaymentTermDetailOTO.setValidUntil(aCustomerPaymentTermEO.getValidUntil());
		aCustomerPaymentTermDetailOTO.setMinimalValidSince(aMinimalValidSince);
		aCustomerPaymentTermDetailOTO.setMaximalValidSince(aMaximalValidSince);
		aCustomerPaymentTermDetailOTO.setChangeTimestamp(aCustomerPaymentTermEO.getChangeTimestamp());
		aCustomerPaymentTermDetailOTO.setCustomerPaymentTermModificationPermissionLevel(aCustomerPaymentTermModificationPermissionLevel);

		return aCustomerPaymentTermDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermDetailOTO}
	 *
	 * @param aCustomerPaymentTermDetailOTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aValidUntil valid until
	 * @param aMinimalValidSince min valid since
	 * @param aMaximalValidSince max valid since
	 * @param aCustomerPaymentTermModificationPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdCustomerPaymentTermDetailOTO fillCustomerPaymentTermDetailOTOForNew(
			BCigdCustomerPaymentTermDetailOTO aCustomerPaymentTermDetailOTO,
			BCcCustomerEO aCustomerEO,
			Date aValidUntil,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			BCnPermissionLevel aCustomerPaymentTermModificationPermissionLevel) {

		aCustomerPaymentTermDetailOTO.setCustomerPaymentTermId(null);
		aCustomerPaymentTermDetailOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aCustomerPaymentTermDetailOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aCustomerPaymentTermDetailOTO.setCustomerVatIdent(aCustomerEO.getCustomerVatIdent());
		aCustomerPaymentTermDetailOTO.setPaymentTermLeadTimeType(null);
		aCustomerPaymentTermDetailOTO.setPaymentTermLeadTime(null);
		aCustomerPaymentTermDetailOTO.setValidSince(aMinimalValidSince);
		aCustomerPaymentTermDetailOTO.setValidUntil(aValidUntil);
		aCustomerPaymentTermDetailOTO.setMinimalValidSince(aMinimalValidSince);
		aCustomerPaymentTermDetailOTO.setMaximalValidSince(aMaximalValidSince);
		aCustomerPaymentTermDetailOTO.setChangeTimestamp(null);
		aCustomerPaymentTermDetailOTO.setCustomerPaymentTermModificationPermissionLevel(aCustomerPaymentTermModificationPermissionLevel);

		return aCustomerPaymentTermDetailOTO;
	}

	/**
	 * @param aKeyValueOTO TO to fill
	 * @param aPaymentTermLeadTimeEO payment term lead time EO
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, Integer> fillPaymentTermLeadTimeKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, Integer> aKeyValueOTO,
			BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO) {

		fillKeyValueOTO(aKeyValueOTO, aPaymentTermLeadTimeEO.getPaymentTermLeadTimeId(), aPaymentTermLeadTimeEO.getLeadTimeInDays());

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiGridFieldDefinitionOTO}
	 *
	 * @param aGridFieldDefinitionOTO TO to fill
	 * @param aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition Source data
	 * @return Filled TO
	 */
	public BCigdCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO fillCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO(
			BCigdCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO aGridFieldDefinitionOTO,
			BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition) {

		String displayName;
		Class<?> dataClass;
		int width;
		switch (aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition.getFieldType()) {
		case AUTHORIZATION_STATE:
			displayName = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERPAYMENTTERM_FACADE_AUTHORIZATIONSTATE);
			dataClass = BCnCustomerPaymentTermApprovalAuthorizationState.class;
			width = 100;
			break;
		case AUTHORIZATION_COMMENT:
			displayName = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERPAYMENTTERM_FACADE_AUTHORIZATIONCOMMENT);
			dataClass = String.class;
			width = 150;
			break;
		case AUTHORIZATION_CHANGED_BY_USER_NAME:
			displayName = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERPAYMENTTERM_FACADE_AUTHORIZATIONCHANGEDBY);
			dataClass = String.class;
			width = 150;
			break;
		case AUTHORIZATION_CHANGED_AT:
			displayName = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERPAYMENTTERM_FACADE_AUTHORIZATIONCHANGEDAT);
			dataClass = Date.class;
			width = 100;
			break;
		default:
			throw new IllegalArgumentException("Unsupported field type");
		}

		aGridFieldDefinitionOTO.setSystemName(aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition.getFieldIdent());
		aGridFieldDefinitionOTO.setDisplayName(displayName);
		aGridFieldDefinitionOTO.setDataType(dataClass.getSimpleName());
		aGridFieldDefinitionOTO.setTooltip(null);
		aGridFieldDefinitionOTO.setWidth(width);
		aGridFieldDefinitionOTO.setFilterable(true);
		aGridFieldDefinitionOTO.setHideable(true);
		aGridFieldDefinitionOTO.setSortable(false);
		aGridFieldDefinitionOTO.setFieldType(aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition.getFieldType());

		return aGridFieldDefinitionOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermApprovalGridConfigurationOTO}
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO TO to fill
	 * @param aPaymentTermApprovalAuthorizationGroupEO payment term approval authorization group
	 * @param aFieldDefinitionList field defintion list
	 * @return filled TO
	 */
	public BCigdCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO fillCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO(
			BCigdCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO,
			BCcPaymentTermApprovalAuthorizationGroupEO aPaymentTermApprovalAuthorizationGroupEO,
			List<BCiCustomerPaymentTermApprovalAuthorizationGridFieldDefinitionOTO> aFieldDefinitionList) {

		aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO.setAuthorizationGroupName(aPaymentTermApprovalAuthorizationGroupEO.getAuthorizationGroupName());
		aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO.setAuthorizationGroupId(aPaymentTermApprovalAuthorizationGroupEO.getPaymentTermApprovalAuthorizationGroupId());
		aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO.setFieldDefinitionList(aFieldDefinitionList);

		return aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermApprovalGridConfigurationOTO}
	 *
	 * @param aCustomerPaymentTermApprovalGridConfigurationOTO OTO to fill
	 * @param aGridConfigurationOTO the original grid configuration
	 * @param aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionList the list of field definitions
	 * @return Filled OTO
	 */
	public BCigdCustomerPaymentTermApprovalGridConfigurationOTO fillCustomerPaymentTermApprovalGridConfigurationOTO(
			BCigdCustomerPaymentTermApprovalGridConfigurationOTO aCustomerPaymentTermApprovalGridConfigurationOTO,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionOTO> aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionList) {

		BCsBeanUtils.copyObjectProperties(aCustomerPaymentTermApprovalGridConfigurationOTO, aGridConfigurationOTO);
		aCustomerPaymentTermApprovalGridConfigurationOTO.setAuthorizationGroupFieldDefinitionList(
				aCustomerPaymentTermApprovalAuthorizationGroupFieldDefinitionList);

		return aCustomerPaymentTermApprovalGridConfigurationOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO}
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationCellValueOTO TO to fill
	 * @param aValue value
	 * @param aCustomerPaymentTermApprovalAuthorizationId authorization id
	 * @param aFieldType field type
	 * @param aViewingPermissionLevel viewing permission
	 * @param aModificationPermissionLevel modification permission
	 * @return filled TO
	 */
	public BCigdCustomerPaymentTermApprovalAuthorizationStringCellValueOTO fillCustomerPaymentTermApprovalAuthorizationStringCellValueOTO(
			BCigdCustomerPaymentTermApprovalAuthorizationStringCellValueOTO aCustomerPaymentTermApprovalAuthorizationCellValueOTO,
			String aValue,
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId,
			BCnCustomerPaymentTermApprovalAuthorizationFieldType aFieldType,
			BCnPermissionLevel aViewingPermissionLevel,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCustomerPaymentTermApprovalAuthorizationCellValueOTO(
				aCustomerPaymentTermApprovalAuthorizationCellValueOTO,
				aValue,
				aCustomerPaymentTermApprovalAuthorizationId,
				aFieldType,
				aViewingPermissionLevel,
				aModificationPermissionLevel);
		return aCustomerPaymentTermApprovalAuthorizationCellValueOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermApprovalAuthorizationDateCellValueOTO}
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationCellValueOTO TO to fill
	 * @param aValue value
	 * @param aCustomerPaymentTermApprovalAuthorizationId authorization id
	 * @param aFieldType field type
	 * @param aViewingPermissionLevel viewing permission
	 * @param aModificationPermissionLevel modification permission
	 * @return filled TO
	 */
	public BCigdCustomerPaymentTermApprovalAuthorizationDateCellValueOTO fillCustomerPaymentTermApprovalAuthorizationDateCellValueOTO(
			BCigdCustomerPaymentTermApprovalAuthorizationDateCellValueOTO aCustomerPaymentTermApprovalAuthorizationCellValueOTO,
			Date aValue,
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId,
			BCnCustomerPaymentTermApprovalAuthorizationFieldType aFieldType,
			BCnPermissionLevel aViewingPermissionLevel,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCustomerPaymentTermApprovalAuthorizationCellValueOTO(
				aCustomerPaymentTermApprovalAuthorizationCellValueOTO,
				aValue,
				aCustomerPaymentTermApprovalAuthorizationId,
				aFieldType,
				aViewingPermissionLevel,
				aModificationPermissionLevel);
		return aCustomerPaymentTermApprovalAuthorizationCellValueOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermApprovalAuthorizationStateCellValueOTO}
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationCellValueOTO TO to fill
	 * @param aValue value
	 * @param aCustomerPaymentTermApprovalAuthorizationId authorization id
	 * @param aViewingPermissionLevel viewing permission
	 * @param aModificationPermissionLevel modification permission
	 * @return filled TO
	 */
	public BCigdCustomerPaymentTermApprovalAuthorizationStateCellValueOTO fillCustomerPaymentTermApprovalAuthorizationStateCellValueOTO(
			BCigdCustomerPaymentTermApprovalAuthorizationStateCellValueOTO aCustomerPaymentTermApprovalAuthorizationCellValueOTO,
			BCnCustomerPaymentTermApprovalAuthorizationState aValue,
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId,
			BCnPermissionLevel aViewingPermissionLevel,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCustomerPaymentTermApprovalAuthorizationCellValueOTO(
				aCustomerPaymentTermApprovalAuthorizationCellValueOTO,
				aValue,
				aCustomerPaymentTermApprovalAuthorizationId,
				BCnCustomerPaymentTermApprovalAuthorizationFieldType.AUTHORIZATION_STATE,
				aViewingPermissionLevel, aModificationPermissionLevel);
		return aCustomerPaymentTermApprovalAuthorizationCellValueOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermApprovalAuthorizationCellValueOTO}
	 *
	 * @param <T> type
	 * @param aCustomerPaymentTermApprovalAuthorizationCellValueOTO TO to fill
	 * @param aValue value
	 * @param aCustomerPaymentTermApprovalAuthorizationId authorization id
	 * @param aFieldType field type
	 * @param aViewingPermissionLevel viewing permission
	 * @param aModificationPermissionLevel modification permission
	 * @return filled TO
	 */
	private <T> BCigdCustomerPaymentTermApprovalAuthorizationCellValueOTO<T> fillCustomerPaymentTermApprovalAuthorizationCellValueOTO(
			BCigdCustomerPaymentTermApprovalAuthorizationCellValueOTO<T> aCustomerPaymentTermApprovalAuthorizationCellValueOTO,
			T aValue,
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId,
			BCnCustomerPaymentTermApprovalAuthorizationFieldType aFieldType,
			BCnPermissionLevel aViewingPermissionLevel,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCellValueOTO(
				aCustomerPaymentTermApprovalAuthorizationCellValueOTO,
				aValue,
				null,
				false,
				null,
				aModificationPermissionLevel);

		aCustomerPaymentTermApprovalAuthorizationCellValueOTO.setCustomerPaymentTermApprovalAuthorizationId(
				aCustomerPaymentTermApprovalAuthorizationId);
		aCustomerPaymentTermApprovalAuthorizationCellValueOTO.setFieldType(aFieldType);
		aCustomerPaymentTermApprovalAuthorizationCellValueOTO.setCustomerPaymentTermApprovalAuthorizationViewingPermissionLevel(
				aViewingPermissionLevel);
		return aCustomerPaymentTermApprovalAuthorizationCellValueOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermApprovalItemOTO}
	 *
	 * @param aCustomerPaymentTermApprovalItemOTO TO to fill
	 * @param aCustomerPaymentTermApprovalFlatItemOTO customer payment term approval flat item OTO
	 * @param aIsCustomerVatIdentWarning is customer vat ident warning
	 * @param aAuthorizationCommentCellMap cell map
	 * @param aAuthorizationStateCellMap cell map
	 * @param aAuthorizationChangedAtCellMap cell map
	 * @param aAuthorizationChangedByUserNameCellMap cell map
	 * @return filled OTO
	 */
	public BCigdCustomerPaymentTermApprovalItemOTO fillCustomerPaymentTermApprovalItemOTO(
			BCigdCustomerPaymentTermApprovalItemOTO aCustomerPaymentTermApprovalItemOTO,
			BCiCustomerPaymentTermApprovalFlatItemOTO aCustomerPaymentTermApprovalFlatItemOTO,
			boolean aIsCustomerVatIdentWarning,
			Map<String, BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO> aAuthorizationCommentCellMap,
			Map<String, BCiCustomerPaymentTermApprovalAuthorizationStateCellValueOTO> aAuthorizationStateCellMap,
			Map<String, BCiCustomerPaymentTermApprovalAuthorizationDateCellValueOTO> aAuthorizationChangedAtCellMap,
			Map<String, BCiCustomerPaymentTermApprovalAuthorizationStringCellValueOTO> aAuthorizationChangedByUserNameCellMap) {

		aCustomerPaymentTermApprovalItemOTO.setCustomerPaymentTermApprovalItemId(aCustomerPaymentTermApprovalFlatItemOTO.getCustomerPaymentTermApprovalItemId());
		aCustomerPaymentTermApprovalItemOTO.setCustomerPaymentTermApprovalId(aCustomerPaymentTermApprovalFlatItemOTO.getCustomerPaymentTermApprovalId());
		aCustomerPaymentTermApprovalItemOTO.setCustomerId(aCustomerPaymentTermApprovalFlatItemOTO.getCustomerId());
		aCustomerPaymentTermApprovalItemOTO.setMarketName(aCustomerPaymentTermApprovalFlatItemOTO.getMarketName());
		aCustomerPaymentTermApprovalItemOTO.setCustomerPaymentTermApprovalCode(aCustomerPaymentTermApprovalFlatItemOTO.getCustomerPaymentTermApprovalCode());
		aCustomerPaymentTermApprovalItemOTO.setCustomerCode(aCustomerPaymentTermApprovalFlatItemOTO.getCustomerCode());
		aCustomerPaymentTermApprovalItemOTO.setCustomerNationalIdent(aCustomerPaymentTermApprovalFlatItemOTO.getCustomerNationalIdent());
		aCustomerPaymentTermApprovalItemOTO.setCustomerVatIdent(aCustomerPaymentTermApprovalFlatItemOTO.getCustomerVatIdent());
		aCustomerPaymentTermApprovalItemOTO.setCustomerLegalName(aCustomerPaymentTermApprovalFlatItemOTO.getCustomerLegalName());
		aCustomerPaymentTermApprovalItemOTO.setCity(aCustomerPaymentTermApprovalFlatItemOTO.getCity());
		aCustomerPaymentTermApprovalItemOTO.setZip(aCustomerPaymentTermApprovalFlatItemOTO.getZip());
		aCustomerPaymentTermApprovalItemOTO.setCustomerRelationType(aCustomerPaymentTermApprovalFlatItemOTO.getCustomerRelationType());
		aCustomerPaymentTermApprovalItemOTO.setMasterCustomerId(aCustomerPaymentTermApprovalFlatItemOTO.getMasterCustomerId());
		aCustomerPaymentTermApprovalItemOTO.setMasterCustomerNationalIdent(aCustomerPaymentTermApprovalFlatItemOTO.getMasterCustomerNationalIdent());
		aCustomerPaymentTermApprovalItemOTO.setMasterCustomerLegalName(aCustomerPaymentTermApprovalFlatItemOTO.getMasterCustomerLegalName());
		aCustomerPaymentTermApprovalItemOTO.setPaymentTermLeadTimeTypeName(aCustomerPaymentTermApprovalFlatItemOTO.getPaymentTermLeadTimeTypeName());
		aCustomerPaymentTermApprovalItemOTO.setLeadTimeInDays(aCustomerPaymentTermApprovalFlatItemOTO.getLeadTimeInDays());
		aCustomerPaymentTermApprovalItemOTO.setValidSince(aCustomerPaymentTermApprovalFlatItemOTO.getValidSince());
		aCustomerPaymentTermApprovalItemOTO.setValidUntil(aCustomerPaymentTermApprovalFlatItemOTO.getValidUntil());
		aCustomerPaymentTermApprovalItemOTO.setCustomerPaymentTermApprovalState(aCustomerPaymentTermApprovalFlatItemOTO.getCustomerPaymentTermApprovalState());

		aCustomerPaymentTermApprovalItemOTO.setCustomerVatIdentWarning(aIsCustomerVatIdentWarning);

		aCustomerPaymentTermApprovalItemOTO.setAuthorizationCommentFieldMap(aAuthorizationCommentCellMap);
		aCustomerPaymentTermApprovalItemOTO.setAuthorizationStateFieldMap(aAuthorizationStateCellMap);
		aCustomerPaymentTermApprovalItemOTO.setAuthorizationChangedAtFieldMap(aAuthorizationChangedAtCellMap);
		aCustomerPaymentTermApprovalItemOTO.setAuthorizationChangedByUserNameFieldMap(aAuthorizationChangedByUserNameCellMap);

		return aCustomerPaymentTermApprovalItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermApprovalBrowseViewOTO}
	 *
	 * @param aCustomerPaymentTermApprovalBrowseViewOTO TO to fill
	 * @param aItemList items
	 * @param aItemCount count
	 * @param aCustomerPaymentTermApprovalItemEO item EO
	 * @param aCustomerPaymentTermApprovalExportListPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdCustomerPaymentTermApprovalBrowseViewOTO fillCustomerPaymentTermApprovalBrowseViewOTO(
			BCigdCustomerPaymentTermApprovalBrowseViewOTO aCustomerPaymentTermApprovalBrowseViewOTO,
			List<BCiCustomerPaymentTermApprovalItemOTO> aItemList,
			Long aItemCount,
			BCcCustomerPaymentTermApprovalItemEO aCustomerPaymentTermApprovalItemEO,
			BCnPermissionLevel aCustomerPaymentTermApprovalExportListPermissionLevel) {

		fillBaseDataList(aCustomerPaymentTermApprovalBrowseViewOTO, aItemList, aItemCount);
		aCustomerPaymentTermApprovalBrowseViewOTO.setCustomerPaymentTermApprovalCode(getValueOrNull(
				aCustomerPaymentTermApprovalItemEO,
				aItem -> aItem.getCustomerPaymentTermApproval().getCustomerPaymentTermApprovalCode()));
		aCustomerPaymentTermApprovalBrowseViewOTO.setMasterCustomerLegalName(getValueOrNull(
				aCustomerPaymentTermApprovalItemEO,
				aItem -> aItem.getCustomerPaymentTerm().getCustomer().getCustomerLegalName()));
		aCustomerPaymentTermApprovalBrowseViewOTO.setCustomerPaymentTermApprovalExportListPermissionLevel(
				aCustomerPaymentTermApprovalExportListPermissionLevel);

		return aCustomerPaymentTermApprovalBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerPaymentTermApprovalAuthorizationDetailOTO}
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationDetailOTO TO to fill
	 * @param aCustomerPaymentTermApprovalAuthorizationEO customer payment term approval authorization EO
	 * @return filled TO
	 */
	public BCigdCustomerPaymentTermApprovalAuthorizationDetailOTO fillCustomerPaymentTermApprovalAuthorizationDetailOTO(
			BCigdCustomerPaymentTermApprovalAuthorizationDetailOTO aCustomerPaymentTermApprovalAuthorizationDetailOTO,
			BCcCustomerPaymentTermApprovalAuthorizationEO aCustomerPaymentTermApprovalAuthorizationEO) {

		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = aCustomerPaymentTermApprovalAuthorizationEO.getCustomerPaymentTermApprovalAuthorizationRankingGroup().getCustomerPaymentTermApprovalItem();
		BCcCustomerPaymentTermEO customerPaymentTermEO = customerPaymentTermApprovalItemEO.getCustomerPaymentTerm();
		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = customerPaymentTermEO.getPaymentTermLeadTimeType();
		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = customerPaymentTermEO.getPaymentTermLeadTime();
		BCcPaymentTermApprovalAuthorizationGroupEO paymentTermApprovalAuthorizationGroupEO = aCustomerPaymentTermApprovalAuthorizationEO.getPaymentTermApprovalAuthorizationGroup();

		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setCustomerPaymentTermApprovalAuthorizationId(
				aCustomerPaymentTermApprovalAuthorizationEO.getCustomerPaymentTermApprovalAuthorizationId());
		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setCustomerLegalName(customerPaymentTermEO.getCustomer().getCustomerLegalName());
		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setCustomerRelationType(customerPaymentTermApprovalItemEO.getCustomerRelationType());
		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setAuthorizationGroupName(paymentTermApprovalAuthorizationGroupEO.getAuthorizationGroupName());
		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setPaymentTermLeadTimeTypeName(getValueOrNull(
				paymentTermLeadTimeTypeEO,
				aPaymentTermLeadTimeTypeEO -> BCsLocalizator.getText(aPaymentTermLeadTimeTypeEO.getDatabaseResourceKey())));
		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setPaymentTermLeadTimeDays(getValueOrNull(
				paymentTermLeadTimeEO,
				BCcPaymentTermLeadTimeEO::getLeadTimeInDays));
		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setAuthorizationState(aCustomerPaymentTermApprovalAuthorizationEO.getAuthorizationState());
		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setChangedByUserName(resolveDisplayName(aCustomerPaymentTermApprovalAuthorizationEO.getChangedBy()));
		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setChangedAt(aCustomerPaymentTermApprovalAuthorizationEO.getChangedAt());
		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setComment(aCustomerPaymentTermApprovalAuthorizationEO.getComment());
		aCustomerPaymentTermApprovalAuthorizationDetailOTO.setChangeTimestamp(aCustomerPaymentTermApprovalAuthorizationEO.getChangeTimestamp());

		return aCustomerPaymentTermApprovalAuthorizationDetailOTO;

	}

}