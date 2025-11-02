package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportLinkDataType;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiEmailSupportEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdEmailSupportEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.resource.BCcDocumentTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiConsentToPersonalDataProcessingOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerClassificationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserManagementDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiExternalCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdConsentToPersonalDataProcessingOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerClassificationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSubsidiaryInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerUserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerUserManagementDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdExternalCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnConsentToPersonalDataProcessingType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCigdVehicleSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCigdVehicleSegmentValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcUsedCarDealerTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerTOHelper}
 * </p>
 * <p>
 * Description: Customer TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.stepan
 * @version $Rev$
 * @date 13.9.2013 9:28:58
 */
@Service
public class BCcCustomerTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcDocumentTOHelper documentTOHelper;

	/**
	 * Fills {@link BCiCustomerBrowseViewOTO}
	 *
	 * @param aCustomerBrowseViewOTO customer browse view OTO
	 * @param aCustomerList customer list
	 * @param aTotalCount total list
	 * @param aCustomerCreationPermissionLevel customer creation permission level
	 * @param aCustomerIncludingCustomerContractCreationPermissionLevel customer creation permission
	 * 		level
	 * @param aCustomerExportListPermissionLevel customer list export permission level
	 * @return filled customer OTO
	 */
	public BCigdCustomerBrowseViewOTO fillCustomerBrowseViewOTO(
			BCigdCustomerBrowseViewOTO aCustomerBrowseViewOTO,
			List<BCiCustomerItemOTO> aCustomerList,
			Long aTotalCount,
			BCnPermissionLevel aCustomerCreationPermissionLevel,
			BCnPermissionLevel aCustomerIncludingCustomerContractCreationPermissionLevel,
			BCnPermissionLevel aCustomerExportListPermissionLevel) {

		fillBaseDataList(aCustomerBrowseViewOTO, aCustomerList, aTotalCount);

		aCustomerBrowseViewOTO.setCustomerCreationPermissionLevel(aCustomerCreationPermissionLevel);
		aCustomerBrowseViewOTO.setCustomerIncludingCustomerContractCreationPermissionLevel(
				aCustomerIncludingCustomerContractCreationPermissionLevel);
		aCustomerBrowseViewOTO.setCustomerExportListPermissionLevel(aCustomerExportListPermissionLevel);

		return aCustomerBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerOverviewItemOTO}
	 *
	 * @param aCustomerOverviewItemOTO TO to fill
	 * @param aCustomerCount Number of customers
	 * @param aCustomerGridViewType Customer grid view type
	 * @param aViewCustomerOverviewItemPermissionLevel the item visibility - permission level
	 * @return Filled TO
	 */
	public BCigdCustomerOverviewItemOTO fillCustomerOverviewItemOTO(
			BCigdCustomerOverviewItemOTO aCustomerOverviewItemOTO,
			Integer aCustomerCount,
			BCnCustomerGridViewType aCustomerGridViewType,
			BCnPermissionLevel aViewCustomerOverviewItemPermissionLevel) {

		aCustomerOverviewItemOTO.setCustomerCount(aCustomerCount == null ? 0 : aCustomerCount);
		aCustomerOverviewItemOTO.setCustomerGridViewType(aCustomerGridViewType);

		aCustomerOverviewItemOTO.setViewCustomerOverviewItemPermissionLevel(aViewCustomerOverviewItemPermissionLevel);

		return aCustomerOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerClassificationOverviewItemOTO}
	 *
	 * @param aCustomerClassificationOverviewItemOTO TO to fill
	 * @param aCustomerClassificationId Identifier of the customer classification
	 * @param aCustomerClassificationName Name of the customer classification
	 * @param aCustomerCount Number of customers
	 * @param aCustomerGridViewType Customer grid view type
	 * @param aViewCustomerOverviewItemPermissionLevel the item visibility - permission level
	 * @return Filled TO
	 */
	public BCigdCustomerClassificationOverviewItemOTO fillCustomerClassificationOverviewItemOTO(
			BCigdCustomerClassificationOverviewItemOTO aCustomerClassificationOverviewItemOTO,
			BCcDataId aCustomerClassificationId,
			String aCustomerClassificationName,
			Integer aCustomerCount,
			BCnCustomerGridViewType aCustomerGridViewType,
			BCnPermissionLevel aViewCustomerOverviewItemPermissionLevel) {

		fillCustomerOverviewItemOTO(
				aCustomerClassificationOverviewItemOTO,
				aCustomerCount,
				aCustomerGridViewType,
				aViewCustomerOverviewItemPermissionLevel);

		aCustomerClassificationOverviewItemOTO.setCustomerClassificationId(aCustomerClassificationId);
		aCustomerClassificationOverviewItemOTO.setCustomerClassificationName(aCustomerClassificationName);

		return aCustomerClassificationOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerOverviewOTO}
	 *
	 * @param aCustomerOverviewOTO TO to fill
	 * @param aIsDealerUserContext indicates whether the customer overview is for the "dealer" user or
	 * 		"non-dealer" user
	 * @param aIsOnlyDirectCustomerCare Indicates whether there are shown only the customers with
	 * 		direct customer care
	 * @param aSalesAreaResponsibleUserOTO Selected sales area responsible user
	 * @param aCustomers Number customers
	 * @param aProspectiveCustomers Number of prospective customers
	 * @param aFormerCustomers Number of former customers
	 * @param aCustomerClassificationOverviewList List of
	 * @param aCustomerOverviewForOtherUsersPermissionLevel Customer overview for other users -
	 * 		permission level
	 * @return Filled TO
	 */
	public BCigdCustomerOverviewOTO fillCustomerOverviewOTO(
			BCigdCustomerOverviewOTO aCustomerOverviewOTO,
			boolean aIsDealerUserContext,
			boolean aIsOnlyDirectCustomerCare,
			BCiKeyValueOTO<BCcDataId, String> aSalesAreaResponsibleUserOTO,
			BCiCustomerOverviewItemOTO aCustomers,
			BCiCustomerOverviewItemOTO aProspectiveCustomers,
			BCiCustomerOverviewItemOTO aFormerCustomers,
			List<BCiCustomerClassificationOverviewItemOTO> aCustomerClassificationOverviewList,
			BCnPermissionLevel aCustomerOverviewForOtherUsersPermissionLevel) {

		aCustomerOverviewOTO.setDealerUserContext(aIsDealerUserContext);
		aCustomerOverviewOTO.setOnlyDirectCustomerCare(aIsOnlyDirectCustomerCare);
		aCustomerOverviewOTO.setSalesAreaResponsibleUser(aSalesAreaResponsibleUserOTO);

		aCustomerOverviewOTO.setCustomers(aCustomers);
		aCustomerOverviewOTO.setProspectiveCustomers(aProspectiveCustomers);
		aCustomerOverviewOTO.setFormerCustomers(aFormerCustomers);

		aCustomerOverviewOTO.setCustomerClassificationOverviewList(aCustomerClassificationOverviewList);

		aCustomerOverviewOTO.setCustomerOverviewForOtherUsersPermissionLevel(aCustomerOverviewForOtherUsersPermissionLevel);

		return aCustomerOverviewOTO;
	}

	/**
	 * Fills {@link BCiCustomerKeyValueOTO}
	 *
	 * @param aCustomerKeyValueOTO TO to fill
	 * @param aCustomerEO the name of the customer
	 * @return Filled TO
	 */
	public BCigdCustomerKeyValueOTO fillCustomerKeyValueOTO(BCigdCustomerKeyValueOTO aCustomerKeyValueOTO, BCcCustomerEO aCustomerEO) {

		BCcDataId customerId = aCustomerEO.getCustomerId();
		String customerName = aCustomerEO.getCustomerName();
		String businessCustomerNumber = aCustomerEO.getBusinessCustomerNumber();

		String customerValue = BCsCommonUtils.resolveCustomerNameAndNumber(customerName, businessCustomerNumber);

		customerValue = StringUtils.isEmpty(aCustomerEO.getCity()) ? customerValue : customerValue + ", " + aCustomerEO.getCity();

		this.fillKeyValueOTO(aCustomerKeyValueOTO, customerId, customerValue);
		aCustomerKeyValueOTO.setCustomerName(customerName);
		aCustomerKeyValueOTO.setBusinessCustomerNumber(businessCustomerNumber);

		return aCustomerKeyValueOTO;
	}

	/**
	 * Fills {@link BCiCustomerInfoOTO}
	 *
	 * @param aCustomerInfoOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aSalesAreaResponsibleKamUserEO Source data
	 * @param aSalesAreaResponsibleB2bUserEO Source data
	 * @return Filled TO
	 */
	public BCigdCustomerInfoOTO fillCustomerInfoOTO(
			BCigdCustomerInfoOTO aCustomerInfoOTO,
			BCcCustomerEO aCustomerEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			BCcUserEO aSalesAreaResponsibleB2bUserEO) {

		BCcDealerEO dealerEO = aCustomerEO.getDealer();
		BCcDealerPersonEO responsibleDealerPersonEO = aCustomerEO.getResponsibleDealerPerson();

		String streetAndNumber = BCsCommonUtils.resolveStreetAndNumber(aCustomerEO.getStreet(), aCustomerEO.getStreetNumber());
		String zipAndCity = BCsCommonUtils.resolveZipAndCity(aCustomerEO.getZip(), aCustomerEO.getCity());

		String dealerNameAndNumber = BCsCommonUtils.resolveDealerNameAndNumber(dealerEO.getDealerName(), dealerEO.getDealerNumber());
		BCiKeyValueOTO<BCcDataId, String> dealerOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				dealerEO.getDealerId(),
				dealerNameAndNumber);

		BCiKeyValueOTO<BCcDataId, String> responsibleDealerPersonOTO = resolveResponsibleDealerPerson(
				dealerEO,
				responsibleDealerPersonEO,
				aSalesAreaResponsibleKamUserEO);

		aCustomerInfoOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerInfoOTO.setDealer(dealerOTO);
		aCustomerInfoOTO.setDealerNameAndNumber(dealerNameAndNumber);
		aCustomerInfoOTO.setDealerNumber(dealerEO.getDealerNumber());
		aCustomerInfoOTO.setResponsibleSalesAreaKamUserName(resolveDisplayName(aSalesAreaResponsibleKamUserEO));
		aCustomerInfoOTO.setResponsibleSalesAreaB2bUserName(resolveDisplayName(aSalesAreaResponsibleB2bUserEO));
		aCustomerInfoOTO.setResponsibleDealerPerson(responsibleDealerPersonOTO);
		aCustomerInfoOTO.setBusinessCustomerNumber(aCustomerEO.getBusinessCustomerNumber());
		aCustomerInfoOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aCustomerInfoOTO.setCustomerName(aCustomerEO.getCustomerName());
		aCustomerInfoOTO.setStreet(aCustomerEO.getStreet());
		aCustomerInfoOTO.setStreetNumber(aCustomerEO.getStreetNumber());
		aCustomerInfoOTO.setStreetAndNumber(streetAndNumber);
		aCustomerInfoOTO.setCity(aCustomerEO.getCity());
		aCustomerInfoOTO.setZip(aCustomerEO.getZip());
		aCustomerInfoOTO.setZipAndCity(zipAndCity);
		aCustomerInfoOTO.setCustomerType(aCustomerEO.getCustomerType());
		aCustomerInfoOTO.setCustomerCareType(aCustomerEO.getCustomerCareType());

		return aCustomerInfoOTO;
	}

	/**
	 * Resolves the responsible dealer person
	 *
	 * @param aDealerEO the dealer
	 * @param aResponsibleDealerPersonEO the responsible dealer person
	 * @param aSalesAreaResponsibleKamUserEO the sales are responsible KAM user
	 * @return the responsible dealer person
	 */
	private BCiKeyValueOTO<BCcDataId, String> resolveResponsibleDealerPerson(
			BCcDealerEO aDealerEO,
			BCcDealerPersonEO aResponsibleDealerPersonEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO) {

		BCiKeyValueOTO<BCcDataId, String> responsibleDealerPersonOTO;
		if (aResponsibleDealerPersonEO != null) {
			responsibleDealerPersonOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aResponsibleDealerPersonEO.getDealerPersonId(),
					BCsCommonUtils.resolveDisplayName(aResponsibleDealerPersonEO.getFirstName(), aResponsibleDealerPersonEO.getLastName()));
		}
		else {
			if (aDealerEO.isMandantDealer() && (aSalesAreaResponsibleKamUserEO != null)) {
				responsibleDealerPersonOTO = fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						null,
						resolveDisplayName(aSalesAreaResponsibleKamUserEO));
			}
			else {
				responsibleDealerPersonOTO = null;
			}
		}
		return responsibleDealerPersonOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryInfoOTO}
	 *
	 * @param aCustomerSubsidiaryInfoOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aCustomerViewingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryInfoOTO fillCustomerSubsidiaryInfoOTO(
			BCigdCustomerSubsidiaryInfoOTO aCustomerSubsidiaryInfoOTO,
			BCcCustomerEO aCustomerEO,
			BCnPermissionLevel aCustomerViewingPermissionLevel) {

		boolean visible = BCnPermissionLevel.ENABLED.equals(aCustomerViewingPermissionLevel);

		BCcDealerEO dealerEO = aCustomerEO.getDealer();

		aCustomerSubsidiaryInfoOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerSubsidiaryInfoOTO.setBusinessCustomerNumber(visible ? aCustomerEO.getBusinessCustomerNumber() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setCustomerName(visible ? aCustomerEO.getCustomerName() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setCity(visible ? aCustomerEO.getCity() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setZip(visible ? aCustomerEO.getZip() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setDealerNumber(visible ? dealerEO.getDealerNumber() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setDealerName(visible ? dealerEO.getDealerName() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setIsLocalDealer(!dealerEO.isMandantDealer());

		return aCustomerSubsidiaryInfoOTO;
	}

	/**
	 * Resolves sales area and its responsible user
	 *
	 * @param aSalesAreaResponsibleKamUserEO Sales area responsible KAM user EO
	 * @param aSalesAreaResponsibleB2bUserEO Sales area responsible B2B user EO
	 * @param aKamSalesAreaEO KAM sales area EO
	 * @param aIsPreferred Indicates whether the sales area is preferred by customer or it comes from
	 * 		the dealer
	 * @param aIncludeB2bResponsibleUserToSaleArea indicates whether B2B user is included
	 * @return sales area and its responsible user
	 */
	private String resolveSalesAreaNameAndResponsibleUsers(
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			BCcUserEO aSalesAreaResponsibleB2bUserEO,
			BCcSalesAreaEO aKamSalesAreaEO,
			boolean aIsPreferred,
			boolean aIncludeB2bResponsibleUserToSaleArea) {

		if (aSalesAreaResponsibleKamUserEO == null
				&& (!aIncludeB2bResponsibleUserToSaleArea || aSalesAreaResponsibleB2bUserEO == null)) {
			return null;
		}

		String emptyResponsibleUserNameSubstitute = "-";

		String salesAreaNameAndResponsibleUsers;
		String salesAreaNameAndResponsibleKamUser = resolveDisplayName(aSalesAreaResponsibleKamUserEO);

		if (salesAreaNameAndResponsibleKamUser == null) {
			salesAreaNameAndResponsibleKamUser = emptyResponsibleUserNameSubstitute;
		}

		salesAreaNameAndResponsibleUsers = salesAreaNameAndResponsibleKamUser;

		if (aIncludeB2bResponsibleUserToSaleArea) {
			String salesAreaNameAndResponsibleB2bUser = resolveDisplayName(aSalesAreaResponsibleB2bUserEO);

			if (salesAreaNameAndResponsibleB2bUser == null) {
				salesAreaNameAndResponsibleB2bUser = emptyResponsibleUserNameSubstitute;
			}

			salesAreaNameAndResponsibleUsers += " / " + salesAreaNameAndResponsibleB2bUser;
		}

		salesAreaNameAndResponsibleUsers += ", ";
		if (aIsPreferred) {
			salesAreaNameAndResponsibleUsers += "nach manuellem KAM-Distrikt ";
		}
		else {
			salesAreaNameAndResponsibleUsers += "nach KAM-Distrikt ";
		}
		if (aKamSalesAreaEO != null) {
			salesAreaNameAndResponsibleUsers += aKamSalesAreaEO.getSalesAreaName();
		}

		return salesAreaNameAndResponsibleUsers;
	}

	/**
	 * Fills {@link BCiCustomerDetailOTO}
	 *
	 * @param aCustomerDetailOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aMainCustomerPersonEO Main customer person EO
	 * @param aSalesAreaResponsibleKamUserEO Source data
	 * @param aSalesAreaResponsibleB2bUserEO Source data
	 * @param aOtherMandantCustomerLinksOTO Other mandant customer link data
	 * @param aCustomerDeletionPermissionLevel Permission level
	 * @param aCustomerOtherMandantLinkingPermissionLevel Permission level
	 * @param aCustomerOtherMandantUnlinkingPermissionLevel Permission level
	 * @param aCarBonusApplicationCreationPermissionLevel Permission level
	 * @param aViewCustomerContactListPermissionLevel Permission level
	 * @param aViewCustomerPersonListPermissionLevel Permission level
	 * @param aViewCustomerDocumentListPermissionLevel Permission level
	 * @param aViewCustomerAddressDataPermissionLevel Permission level
	 * @param aViewCustomerCareDataPermissionLevel Permission level
	 * @param aViewCustomerProfileDataPermissionLevel Permission level
	 * @param aViewCustomerInterestDataPermissionLevel Permission level
	 * @param aViewCustomerContractDataPermissionLevel Permission level
	 * @param aViewCarBonusApplicationListPermissionLevel Permission level
	 * @param aViewCarBonusApplicationAdvertisingSubsidyListPermissionLevel Permission level
	 * @param aViewCustomerDealerAccessDataPermissionLevel Permission level
	 * @param aViewCustomerSubsidiaryDataPermissionLevel Permission level
	 * @param aViewCustomerUserManagementDataPermissionLevel Permission level
	 * @param aViewCustomerMainCustomerPersonPermissionLevel Permission level
	 * @param aViewCustomerPhonePermissionLevel Permission level
	 * @param aViewResponsibleSalesAreaB2bUserPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerDetailOTO fillCustomerDetailOTO(
			BCigdCustomerDetailOTO aCustomerDetailOTO,
			BCcCustomerEO aCustomerEO,
			BCcCustomerPersonEO aMainCustomerPersonEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			BCcUserEO aSalesAreaResponsibleB2bUserEO,
			BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> aOtherMandantCustomerLinksOTO,
			BCnPermissionLevel aCustomerDeletionPermissionLevel,
			BCnPermissionLevel aCustomerOtherMandantLinkingPermissionLevel,
			BCnPermissionLevel aCustomerOtherMandantUnlinkingPermissionLevel,
			BCnPermissionLevel aCarBonusApplicationCreationPermissionLevel,
			BCnPermissionLevel aViewCustomerContactListPermissionLevel,
			BCnPermissionLevel aViewCustomerPersonListPermissionLevel,
			BCnPermissionLevel aViewCustomerDocumentListPermissionLevel,
			BCnPermissionLevel aViewCustomerAddressDataPermissionLevel,
			BCnPermissionLevel aViewCustomerCareDataPermissionLevel,
			BCnPermissionLevel aViewCustomerProfileDataPermissionLevel,
			BCnPermissionLevel aViewCustomerInterestDataPermissionLevel,
			BCnPermissionLevel aViewCustomerContractDataPermissionLevel,
			BCnPermissionLevel aViewCarBonusApplicationListPermissionLevel,
			BCnPermissionLevel aViewCarBonusApplicationAdvertisingSubsidyListPermissionLevel,
			BCnPermissionLevel aViewCustomerDealerAccessDataPermissionLevel,
			BCnPermissionLevel aViewCustomerSubsidiaryDataPermissionLevel,
			BCnPermissionLevel aViewCustomerUserManagementDataPermissionLevel,
			BCnPermissionLevel aViewCustomerMainCustomerPersonPermissionLevel,
			BCnPermissionLevel aViewCustomerPhonePermissionLevel,
			BCnPermissionLevel aViewResponsibleSalesAreaB2bUserPermissionLevel) {

		fillCustomerInfoOTO(aCustomerDetailOTO, aCustomerEO, aSalesAreaResponsibleKamUserEO, aSalesAreaResponsibleB2bUserEO);

		BCnCustomerRelationType customerRelationType = aCustomerEO.getCustomerRelationType();
		BCiKeyValueOTO<BCcDataId, String> masterCustomerOTO;

		BCcCustomerEO masterCustomerEO = aCustomerEO.getMasterCustomer();
		if (masterCustomerEO != null) {
			masterCustomerOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					masterCustomerEO.getCustomerId(),
					BCsCommonUtils.resolveCustomerNameAndNumber(masterCustomerEO.getCustomerName(), masterCustomerEO.getBusinessCustomerNumber()));
		}
		else {
			masterCustomerOTO = null;
		}

		BCcCustomerClassificationEO customerClassificationEO = aCustomerEO.getCustomerClassification();
		BCiKeyValueOTO<BCcDataId, String> customerClassificationOTO = createLibraryItemOTO(customerClassificationEO);

		BCcCustomerOriginEO customerOriginEO = aCustomerEO.getCustomerOrigin();
		BCiKeyValueOTO<BCcDataId, String> customerOriginOTO;
		if (customerOriginEO == null) {
			customerOriginOTO = null;
		}
		else {
			customerOriginOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					customerOriginEO.getCustomerOriginId(),
					customerOriginEO.getCustomerOriginGroup().getCustomerOriginGroupName() + " - " + customerOriginEO.getCustomerOriginName());
		}

		String mainCustomerPersonName;
		if (aMainCustomerPersonEO == null) {
			mainCustomerPersonName = null;
		}
		else {
			mainCustomerPersonName = BCsCommonUtils.resolveDisplayName(aMainCustomerPersonEO.getFirstName(), aMainCustomerPersonEO.getLastName());
			if (aMainCustomerPersonEO.getBusinessPhone() != null) {
				mainCustomerPersonName = mainCustomerPersonName + " (" + aMainCustomerPersonEO.getBusinessPhone() + ")";
			}
		}

		boolean includeB2bResponsibleUserToSaleArea = BCnPermissionLevel.ENABLED.equals(aViewResponsibleSalesAreaB2bUserPermissionLevel);

		BCcSalesAreaEO kamSalesAreaEO = aCustomerEO.getKamSalesArea();
		BCcSalesAreaEO preferredKamSalesAreaEO = aCustomerEO.getPreferredKamSalesArea();

		String salesAreaNameAndResponsibleUsers = resolveSalesAreaNameAndResponsibleUsers(
				aSalesAreaResponsibleKamUserEO,
				aSalesAreaResponsibleB2bUserEO,
				kamSalesAreaEO,
				preferredKamSalesAreaEO != null,
				includeB2bResponsibleUserToSaleArea);

		aCustomerDetailOTO.setPhone(aCustomerEO.getPhone());
		aCustomerDetailOTO.setFax(aCustomerEO.getFax());
		aCustomerDetailOTO.setEmail(aCustomerEO.getEmail());
		aCustomerDetailOTO.setWww(aCustomerEO.getWww());
		aCustomerDetailOTO.setCustomerBrokerIdent(aCustomerEO.getCustomerBrokerIdent());
		aCustomerDetailOTO.setSalesAreaNameAndResponsibleUsers(salesAreaNameAndResponsibleUsers);
		aCustomerDetailOTO.setCustomerClassification(customerClassificationOTO);
		aCustomerDetailOTO.setCustomerOrigin(customerOriginOTO);
		aCustomerDetailOTO.setCustomerRelationType(customerRelationType);
		aCustomerDetailOTO.setMasterCustomer(masterCustomerOTO);
		aCustomerDetailOTO.setMainCustomerPersonName(mainCustomerPersonName);
		aCustomerDetailOTO.setOtherMandantCustomerLinks(aOtherMandantCustomerLinksOTO);

		aCustomerDetailOTO.setCustomerDeletionPermissionLevel(aCustomerDeletionPermissionLevel);
		aCustomerDetailOTO.setCustomerOtherMandantLinkingPermissionLevel(aCustomerOtherMandantLinkingPermissionLevel);
		aCustomerDetailOTO.setCustomerOtherMandantUnlinkingPermissionLevel(aCustomerOtherMandantUnlinkingPermissionLevel);
		aCustomerDetailOTO.setCarBonusApplicationCreationPermissionLevel(aCarBonusApplicationCreationPermissionLevel);

		aCustomerDetailOTO.setViewCustomerContactListPermissionLevel(aViewCustomerContactListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerPersonListPermissionLevel(aViewCustomerPersonListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerDocumentListPermissionLevel(aViewCustomerDocumentListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerAddressDataPermissionLevel(aViewCustomerAddressDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerCareDataPermissionLevel(aViewCustomerCareDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerProfileDataPermissionLevel(aViewCustomerProfileDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerInterestDataPermissionLevel(aViewCustomerInterestDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerContractDataPermissionLevel(aViewCustomerContractDataPermissionLevel);
		aCustomerDetailOTO.setViewCarBonusApplicationListPermissionLevel(aViewCarBonusApplicationListPermissionLevel);
		aCustomerDetailOTO.setViewCarBonusApplicationAdvertisingSubsidyListPermissionLevel(
				aViewCarBonusApplicationAdvertisingSubsidyListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerDealerAccessDataPermissionLevel(aViewCustomerDealerAccessDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerSubsidiaryDataPermissionLevel(aViewCustomerSubsidiaryDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerUserManagementDataPermissionLevel(aViewCustomerUserManagementDataPermissionLevel);

		aCustomerDetailOTO.setViewCustomerMainCustomerPersonPermissionLevel(aViewCustomerMainCustomerPersonPermissionLevel);
		aCustomerDetailOTO.setViewCustomerPhonePermissionLevel(aViewCustomerPhonePermissionLevel);
		aCustomerDetailOTO.setViewResponsibleSalesAreaB2bUserPermissionLevel(aViewResponsibleSalesAreaB2bUserPermissionLevel);

		return aCustomerDetailOTO;

	}

	/**
	 * Fills {@link BCiExternalCustomerInfoOTO}
	 *
	 * @param aExternalCustomerInfoOTO TO to fill
	 * @param aExternalSystemId Identifier of the external system
	 * @param aExternalCustomerIdent Identifier of the customer in the external system
	 * @return Filled TO
	 */
	public BCigdExternalCustomerInfoOTO fillExternalCustomerInfoOTO(
			final BCigdExternalCustomerInfoOTO aExternalCustomerInfoOTO,
			final BCcDataId aExternalSystemId,
			final String aExternalCustomerIdent) {

		aExternalCustomerInfoOTO.setExternalSystemId(aExternalSystemId);
		aExternalCustomerInfoOTO.setExternalCustomerIdent(aExternalCustomerIdent);

		return aExternalCustomerInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerWizardOTO}
	 *
	 * @param aCustomerWizardOTO TO to fill
	 * @param aCustomerAddressDataOTO Customer address data
	 * @param aCustomerCareDataOTO Customer care data
	 * @param aCustomerProfileDataOTO Customer profile
	 * @param aMainCustomerPersonDetailOTO Main customer person detail
	 * @param aCustomerContractDetailOTO Customer contract detail
	 * @param aExternalCustomerInfoOTO Information about the customer from external system
	 * @param aCustomerContractCreationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerWizardOTO fillCustomerWizard(
			BCigdCustomerWizardOTO aCustomerWizardOTO,
			BCiCustomerAddressDataOTO aCustomerAddressDataOTO,
			BCiCustomerCareDataOTO aCustomerCareDataOTO,
			BCiCustomerProfileDataOTO aCustomerProfileDataOTO,
			BCiCustomerPersonDetailOTO aMainCustomerPersonDetailOTO,
			BCiCustomerContractDetailOTO aCustomerContractDetailOTO,
			BCiExternalCustomerInfoOTO aExternalCustomerInfoOTO,
			BCnPermissionLevel aCustomerContractCreationPermissionLevel) {

		aCustomerWizardOTO.setCustomerAddress(aCustomerAddressDataOTO);
		aCustomerWizardOTO.setCustomerCare(aCustomerCareDataOTO);
		aCustomerWizardOTO.setCustomerProfile(aCustomerProfileDataOTO);
		aCustomerWizardOTO.setMainCustomerPerson(aMainCustomerPersonDetailOTO);
		aCustomerWizardOTO.setCustomerContract(aCustomerContractDetailOTO);
		aCustomerWizardOTO.setExternalCustomerInfo(aExternalCustomerInfoOTO);

		aCustomerWizardOTO.setCustomerContractCreationPermissionLevel(aCustomerContractCreationPermissionLevel);

		return aCustomerWizardOTO;
	}

	/**
	 * Fills {@link BCiCustomerAddressDataOTO}
	 *
	 * @param aCustomerAddressDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aCustomerAddressCreatedByUserEO customer address created by user EO
	 * @param aCustomerAddressDataModificationPermissionLevel Permission level
	 * @param aViewCustomerPhonePermissionLevel Permission level
	 * @param aViewCustomerFaxPermissionLevel Permission level
	 * @param aViewCustomerEmailPermissionLevel Permission level
	 * @param aCustomerTypeModificationPermissionLevel Permission level
	 * @param aCustomerOriginGroupModificationPermissionLevel Permission level
	 * @param aCustomerOriginModificationPermissionLevel Permission level
	 * @param aAvailableCustomerTypes Array of available customer types
	 * @param aAvailableEmailSupportTypeList The list of available email support types
	 * @param aFieldDescriptorList The list of field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerAddressDataOTO fillCustomerAddressDataOTO(
			BCigdCustomerAddressDataOTO aCustomerAddressDataOTO,
			BCcCustomerEO aCustomerEO,
			BCcUserEO aCustomerAddressCreatedByUserEO,
			BCnPermissionLevel aCustomerAddressDataModificationPermissionLevel,
			BCnPermissionLevel aViewCustomerPhonePermissionLevel,
			BCnPermissionLevel aViewCustomerFaxPermissionLevel,
			BCnPermissionLevel aViewCustomerEmailPermissionLevel,
			BCnPermissionLevel aCustomerTypeModificationPermissionLevel,
			BCnPermissionLevel aCustomerOriginGroupModificationPermissionLevel,
			BCnPermissionLevel aCustomerOriginModificationPermissionLevel,
			BCnCustomerType[] aAvailableCustomerTypes,
			List<BCnEmailSupportType> aAvailableEmailSupportTypeList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		String streetAndNumber = BCsCommonUtils.resolveStreetAndNumber(aCustomerEO.getStreet(), aCustomerEO.getStreetNumber());
		String zipAndCity = BCsCommonUtils.resolveZipAndCity(aCustomerEO.getZip(), aCustomerEO.getCity());

		BCcCustomerOriginEO customerOriginEO = aCustomerEO.getCustomerOrigin();
		BCcCustomerOriginGroupEO customerOriginGroupEO = customerOriginEO == null ? null : customerOriginEO.getCustomerOriginGroup();

		aCustomerAddressDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerAddressDataOTO.setBusinessCustomerNumber(aCustomerEO.getBusinessCustomerNumber());
		aCustomerAddressDataOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aCustomerAddressDataOTO.setCustomerName(aCustomerEO.getCustomerName());
		aCustomerAddressDataOTO.setCustomerType(aCustomerEO.getCustomerType());
		aCustomerAddressDataOTO.setStreet(aCustomerEO.getStreet());
		aCustomerAddressDataOTO.setStreetNumber(aCustomerEO.getStreetNumber());
		aCustomerAddressDataOTO.setStreetAndNumber(streetAndNumber);
		aCustomerAddressDataOTO.setCity(aCustomerEO.getCity());
		aCustomerAddressDataOTO.setZip(aCustomerEO.getZip());
		aCustomerAddressDataOTO.setZipAndCity(zipAndCity);
		aCustomerAddressDataOTO.setPhone(aCustomerEO.getPhone());
		aCustomerAddressDataOTO.setFax(aCustomerEO.getFax());
		aCustomerAddressDataOTO.setEmail(aCustomerEO.getEmail());
		aCustomerAddressDataOTO.setNoEmailReason(aCustomerEO.getNoEmailReason());
		aCustomerAddressDataOTO.setEmailSupportType(aCustomerEO.getEmailSupportType());
		aCustomerAddressDataOTO.setWww(aCustomerEO.getWww());
		aCustomerAddressDataOTO.setCustomerOriginGroup(createLibraryItemOTO(customerOriginGroupEO));
		aCustomerAddressDataOTO.setCustomerOrigin(createLibraryItemOTO(customerOriginEO));
		aCustomerAddressDataOTO.setCustomerAddressCreatedByUserName(resolveDisplayName(aCustomerAddressCreatedByUserEO));
		aCustomerAddressDataOTO.setCustomerAddressCreatedAt(aCustomerEO.getCreateDate());
		aCustomerAddressDataOTO.setCustomerAddressChangedByUserName(resolveDisplayName(aCustomerEO.getCustomerAddressChangedBy()));
		aCustomerAddressDataOTO.setCustomerAddressChangedAt(aCustomerEO.getCustomerAddressChangedAt());
		aCustomerAddressDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());

		aCustomerAddressDataOTO.setCustomerAddressDataModificationPermissionLevel(aCustomerAddressDataModificationPermissionLevel);
		aCustomerAddressDataOTO.setViewCustomerPhonePermissionLevel(aViewCustomerPhonePermissionLevel);
		aCustomerAddressDataOTO.setViewCustomerFaxPermissionLevel(aViewCustomerFaxPermissionLevel);
		aCustomerAddressDataOTO.setViewCustomerEmailPermissionLevel(aViewCustomerEmailPermissionLevel);
		aCustomerAddressDataOTO.setCustomerTypeModificationPermissionLevel(aCustomerTypeModificationPermissionLevel);
		aCustomerAddressDataOTO.setCustomerOriginGroupModificationPermissionLevel(aCustomerOriginGroupModificationPermissionLevel);
		aCustomerAddressDataOTO.setCustomerOriginModificationPermissionLevel(aCustomerOriginModificationPermissionLevel);

		aCustomerAddressDataOTO.setAvailableCustomerTypes(aAvailableCustomerTypes);
		aCustomerAddressDataOTO.setAvailableEmailSupportTypeList(aAvailableEmailSupportTypeList);
		aCustomerAddressDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		return aCustomerAddressDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerAddressDataOTO}
	 *
	 * @param aCustomerAddressDataOTO TO to fill
	 * @param aCustomerName Default name of the customer
	 * @param aStreet Default street
	 * @param aStreetNumber Default street number
	 * @param aCity Default city
	 * @param aZip Default zip code
	 * @param aCustomerOriginGroupEO Customer origin group EO
	 * @param aCustomerAddressDataModificationPermissionLevel Permission level
	 * @param aViewCustomerPhonePermissionLevel Permission level
	 * @param aViewCustomerFaxPermissionLevel Permission level
	 * @param aViewCustomerEmailPermissionLevel Permission level
	 * @param aCustomerTypeModificationPermissionLevel Permission level
	 * @param aCustomerOriginGroupModificationPermissionLevel Permission level
	 * @param aCustomerOriginModificationPermissionLevel Permission level
	 * @param aAvailableCustomerTypes Array of available customer types
	 * @param aAvailableEmailSupportTypeList The list of available email support types
	 * @param aFieldDescriptorList The list of field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerAddressDataOTO fillCustomerAddressDataOTOForNewCustomer(
			BCigdCustomerAddressDataOTO aCustomerAddressDataOTO,
			String aCustomerName,
			String aStreet,
			String aStreetNumber,
			String aCity,
			String aZip,
			BCcCustomerOriginGroupEO aCustomerOriginGroupEO,
			BCnPermissionLevel aCustomerAddressDataModificationPermissionLevel,
			BCnPermissionLevel aViewCustomerPhonePermissionLevel,
			BCnPermissionLevel aViewCustomerFaxPermissionLevel,
			BCnPermissionLevel aViewCustomerEmailPermissionLevel,
			BCnPermissionLevel aCustomerTypeModificationPermissionLevel,
			BCnPermissionLevel aCustomerOriginGroupModificationPermissionLevel,
			BCnPermissionLevel aCustomerOriginModificationPermissionLevel,
			BCnCustomerType[] aAvailableCustomerTypes,
			List<BCnEmailSupportType> aAvailableEmailSupportTypeList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		BCiKeyValueOTO<BCcDataId, String> customerOriginGroupOTO = createLibraryItemOTO(aCustomerOriginGroupEO);

		aCustomerAddressDataOTO.setCustomerId(null);
		aCustomerAddressDataOTO.setBusinessCustomerNumber(null);
		aCustomerAddressDataOTO.setCustomerNationalIdent(null);
		aCustomerAddressDataOTO.setCustomerName(aCustomerName);
		aCustomerAddressDataOTO.setCustomerType(BCnCustomerType.PROSPECTIVE_CUSTOMER);
		aCustomerAddressDataOTO.setStreet(aStreet);
		aCustomerAddressDataOTO.setStreetNumber(aStreetNumber);
		aCustomerAddressDataOTO.setStreetAndNumber(BCsCommonUtils.resolveStreetAndNumber(aStreet, aStreetNumber));
		aCustomerAddressDataOTO.setCity(aCity);
		aCustomerAddressDataOTO.setZip(aZip);
		aCustomerAddressDataOTO.setZipAndCity(BCsCommonUtils.resolveZipAndCity(aZip, aCity));
		aCustomerAddressDataOTO.setPhone(null);
		aCustomerAddressDataOTO.setFax(null);
		aCustomerAddressDataOTO.setEmail(null);
		aCustomerAddressDataOTO.setNoEmailReason(BCnNoEmailReason.NO_EMAIL_EXISTS);
		aCustomerAddressDataOTO.setEmailSupportType(null);
		aCustomerAddressDataOTO.setWww(null);
		aCustomerAddressDataOTO.setCustomerOriginGroup(customerOriginGroupOTO);
		aCustomerAddressDataOTO.setCustomerOrigin(null);
		aCustomerAddressDataOTO.setCustomerAddressCreatedByUserName(null);
		aCustomerAddressDataOTO.setCustomerAddressCreatedAt(null);
		aCustomerAddressDataOTO.setCustomerAddressChangedByUserName(null);
		aCustomerAddressDataOTO.setCustomerAddressChangedAt(null);
		aCustomerAddressDataOTO.setChangeTimestamp(null);

		aCustomerAddressDataOTO.setCustomerAddressDataModificationPermissionLevel(aCustomerAddressDataModificationPermissionLevel);
		aCustomerAddressDataOTO.setViewCustomerPhonePermissionLevel(aViewCustomerPhonePermissionLevel);
		aCustomerAddressDataOTO.setViewCustomerFaxPermissionLevel(aViewCustomerFaxPermissionLevel);
		aCustomerAddressDataOTO.setViewCustomerEmailPermissionLevel(aViewCustomerEmailPermissionLevel);
		aCustomerAddressDataOTO.setCustomerTypeModificationPermissionLevel(aCustomerTypeModificationPermissionLevel);
		aCustomerAddressDataOTO.setCustomerOriginGroupModificationPermissionLevel(aCustomerOriginGroupModificationPermissionLevel);
		aCustomerAddressDataOTO.setCustomerOriginModificationPermissionLevel(aCustomerOriginModificationPermissionLevel);

		aCustomerAddressDataOTO.setAvailableCustomerTypes(aAvailableCustomerTypes);
		aCustomerAddressDataOTO.setAvailableEmailSupportTypeList(aAvailableEmailSupportTypeList);
		aCustomerAddressDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		return aCustomerAddressDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerCareDataOTO}
	 *
	 * @param aCustomerCareDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aSalesAreaResponsibleKamUserEO Source data
	 * @param aSalesAreaResponsibleB2bUserEO Source data
	 * @param aCustomerCareDataModificationPermissionLevel Permission level
	 * @param aViewCustomerCareB2bDataPermissionLevel Permission level
	 * @param aViewUsedCarDealerTypeNamePermissionLevel Permission level
	 * @param aKamSalesAreaGenerationReportPermissionLevel Permission level
	 * @param aMainDealerModificationPermissionLevel Permission level
	 * @param aPreferredKamSalesAreaModificationPermissionLevel Permission level
	 * @param aCustomerCareTypeModificationPermissionLevel Permission level
	 * @param aCustomerClassificationModificationPermissionLevel Permission level
	 * @param aFieldDescriptorList The list of field descriptors
	 * @param aAvailableCustomerCareTypeList The list of available customer care types
	 * @return Filled TO
	 */
	public BCigdCustomerCareDataOTO fillCustomerCareDataOTO(
			BCigdCustomerCareDataOTO aCustomerCareDataOTO,
			BCcCustomerEO aCustomerEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			BCcUserEO aSalesAreaResponsibleB2bUserEO,
			BCnPermissionLevel aCustomerCareDataModificationPermissionLevel,
			BCnPermissionLevel aViewCustomerCareB2bDataPermissionLevel,
			BCnPermissionLevel aViewUsedCarDealerTypeNamePermissionLevel,
			BCnPermissionLevel aKamSalesAreaGenerationReportPermissionLevel,
			BCnPermissionLevel aMainDealerModificationPermissionLevel,
			BCnPermissionLevel aPreferredKamSalesAreaModificationPermissionLevel,
			BCnPermissionLevel aCustomerCareTypeModificationPermissionLevel,
			BCnPermissionLevel aCustomerClassificationModificationPermissionLevel,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			List<BCnCustomerCareType> aAvailableCustomerCareTypeList) {

		BCcDealerEO dealerEO = aCustomerEO.getDealer();
		BCcDealerEO mainDealerEO = dealerEO.getMainDealer();
		if (mainDealerEO == null) {
			mainDealerEO = dealerEO;
		}
		BCcUsedCarDealerTypeEO usedCarDealerTypeEO = dealerEO.getUsedCarDealerType();
		BCcSalesAreaEO kamSalesAreaEO = aCustomerEO.getKamSalesArea();
		BCcSalesAreaEO preferredKamSalesAreaEO = aCustomerEO.getPreferredKamSalesArea();
		BCcDealerPersonEO responsibleDealerPersonEO = aCustomerEO.getResponsibleDealerPerson();

		String dealerNameAndNumber = BCsCommonUtils.resolveDealerNameAndNumber(dealerEO.getDealerName(), dealerEO.getDealerNumber());
		BCiKeyValueOTO<BCcDataId, String> dealerOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				dealerEO.getDealerId(),
				dealerNameAndNumber);
		String dealerStreetAndNumber = BCsCommonUtils.resolveStreetAndNumber(dealerEO.getStreet(), dealerEO.getStreetNumber());
		String dealerZipAndCity = BCsCommonUtils.resolveZipAndCity(dealerEO.getZip(), dealerEO.getCity());

		String mainDealerNameAndNumber = BCsCommonUtils.resolveDealerNameAndNumber(
				mainDealerEO.getDealerName(),
				mainDealerEO.getDealerNumber());
		BCiKeyValueOTO<BCcDataId, String> mainDealerOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				mainDealerEO.getDealerId(),
				mainDealerNameAndNumber);

		BCiKeyValueOTO<BCcDataId, String> responsibleDealerPersonOTO = resolveResponsibleDealerPerson(
				dealerEO,
				responsibleDealerPersonEO,
				aSalesAreaResponsibleKamUserEO);

		BCiKeyValueOTO<BCcDataId, String> dealerSalesAreaOTO = createLibraryItemOTO(dealerEO.getFinalSalesArea());
		BCiKeyValueOTO<BCcDataId, String> kamSalesAreaOTO = createLibraryItemOTO(kamSalesAreaEO);
		BCiKeyValueOTO<BCcDataId, String> preferredKamSalesAreaOTO = createLibraryItemOTO(preferredKamSalesAreaEO);

		BCnSalesAreaType kamSalesAreaType = preferredKamSalesAreaEO == null ? BCnSalesAreaType.DEFAULT : BCnSalesAreaType.MANUALLY;

		BCcCustomerClassificationEO customerClassificationEO = aCustomerEO.getCustomerClassification();
		BCiKeyValueOTO<BCcDataId, String> customerClassificationOTO = createLibraryItemOTO(customerClassificationEO);

		aCustomerCareDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerCareDataOTO.setMainDealer(mainDealerOTO);
		aCustomerCareDataOTO.setDealer(dealerOTO);
		aCustomerCareDataOTO.setDealerStreetAndNumber(dealerStreetAndNumber);
		aCustomerCareDataOTO.setDealerZipAndCity(dealerZipAndCity);
		aCustomerCareDataOTO.setDealerActive(dealerEO.isActive());
		aCustomerCareDataOTO.setMandantDealer(dealerEO.isMandantDealer());
		aCustomerCareDataOTO.setUsedCarDealerTypeName(usedCarDealerTypeEO == null ? null : usedCarDealerTypeEO.getUsedCarDealerTypeName());
		aCustomerCareDataOTO.setResponsibleDealerPerson(responsibleDealerPersonOTO);
		aCustomerCareDataOTO.setDealerSalesArea(dealerSalesAreaOTO);
		aCustomerCareDataOTO.setKamSalesArea(kamSalesAreaOTO);
		aCustomerCareDataOTO.setPreferredKamSalesArea(preferredKamSalesAreaOTO);
		aCustomerCareDataOTO.setKamSalesAreaType(kamSalesAreaType);
		aCustomerCareDataOTO.setResponsibleSalesAreaKamUserId(aSalesAreaResponsibleKamUserEO == null ? null
				: aSalesAreaResponsibleKamUserEO.getUserId());
		aCustomerCareDataOTO.setResponsibleSalesAreaKamUserName(resolveDisplayName(aSalesAreaResponsibleKamUserEO));
		aCustomerCareDataOTO.setResponsibleSalesAreaB2bUserId(aSalesAreaResponsibleB2bUserEO == null ? null
				: aSalesAreaResponsibleB2bUserEO.getUserId());
		aCustomerCareDataOTO.setResponsibleSalesAreaB2bUserName(resolveDisplayName(aSalesAreaResponsibleB2bUserEO));
		aCustomerCareDataOTO.setCustomerCareType(aCustomerEO.getCustomerCareType());
		aCustomerCareDataOTO.setCustomerClassification(customerClassificationOTO);
		aCustomerCareDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());

		aCustomerCareDataOTO.setCustomerCareDataModificationPermissionLevel(aCustomerCareDataModificationPermissionLevel);
		aCustomerCareDataOTO.setViewCustomerCareB2bDataPermissionLevel(aViewCustomerCareB2bDataPermissionLevel);
		aCustomerCareDataOTO.setViewUsedCarDealerTypeNamePermissionLevel(aViewUsedCarDealerTypeNamePermissionLevel);
		aCustomerCareDataOTO.setKamSalesAreaGenerationReportPermissionLevel(aKamSalesAreaGenerationReportPermissionLevel);

		aCustomerCareDataOTO.setMainDealerModificationPermissionLevel(aMainDealerModificationPermissionLevel);
		aCustomerCareDataOTO.setPreferredKamSalesAreaModificationPermissionLevel(aPreferredKamSalesAreaModificationPermissionLevel);
		aCustomerCareDataOTO.setCustomerCareTypeModificationPermissionLevel(aCustomerCareTypeModificationPermissionLevel);
		aCustomerCareDataOTO.setCustomerClassificationModificationPermissionLevel(aCustomerClassificationModificationPermissionLevel);

		aCustomerCareDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		aCustomerCareDataOTO.setAvailableCustomerCareTypeList(aAvailableCustomerCareTypeList);

		return aCustomerCareDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerCareDataOTO}
	 *
	 * @param aCustomerCareDataOTO TO to fill
	 * @param aMainDealerEO Source data
	 * @param aDealerEO Source data
	 * @param aSalesAreaResponsibleKamUserEO Source data
	 * @param aSalesAreaResponsibleB2bUserEO Source data
	 * @param aCustomerCareType Source data
	 * @param aCustomerCareDataModificationPermissionLevel Permission level
	 * @param aViewCustomerCareB2bDataPermissionLevel Permission level
	 * @param aViewUsedCarDealerTypeNamePermissionLevel Permission level
	 * @param aKamSalesAreaGenerationReportPermissionLevel Permission level
	 * @param aMainDealerModificationPermissionLevel Permission level
	 * @param aPreferredKamSalesAreaModificationPermissionLevel Permission level
	 * @param aCustomerCareTypeModificationPermissionLevel Permission level
	 * @param aCustomerClassificationModificationPermissionLevel Permission level
	 * @param aFieldDescriptorList The list of field descriptors
	 * @param aAvailableCustomerCareTypeList The list of available customer care types
	 * @return Filled TO
	 */
	public BCigdCustomerCareDataOTO fillCustomerCareDataOTOForNewCustomer(
			BCigdCustomerCareDataOTO aCustomerCareDataOTO,
			BCcDealerEO aMainDealerEO,
			BCcDealerEO aDealerEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			BCcUserEO aSalesAreaResponsibleB2bUserEO,
			BCnCustomerCareType aCustomerCareType,
			BCnPermissionLevel aCustomerCareDataModificationPermissionLevel,
			BCnPermissionLevel aViewCustomerCareB2bDataPermissionLevel,
			BCnPermissionLevel aViewUsedCarDealerTypeNamePermissionLevel,
			BCnPermissionLevel aKamSalesAreaGenerationReportPermissionLevel,
			BCnPermissionLevel aMainDealerModificationPermissionLevel,
			BCnPermissionLevel aPreferredKamSalesAreaModificationPermissionLevel,
			BCnPermissionLevel aCustomerCareTypeModificationPermissionLevel,
			BCnPermissionLevel aCustomerClassificationModificationPermissionLevel,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			List<BCnCustomerCareType> aAvailableCustomerCareTypeList) {

		BCiKeyValueOTO<BCcDataId, String> mainDealerOTO;
		BCiKeyValueOTO<BCcDataId, String> dealerOTO;
		String dealerStreetAndNumber;
		String dealerZipAndCity;
		BCcUsedCarDealerTypeEO usedCarDealerTypeEO;
		BCiKeyValueOTO<BCcDataId, String> dealerSalesAreaOTO;

		if ((aMainDealerEO != null) && (aDealerEO != null)) {
			usedCarDealerTypeEO = aDealerEO.getUsedCarDealerType();

			String dealerNameAndNumber = BCsCommonUtils.resolveDealerNameAndNumber(aDealerEO.getDealerName(), aDealerEO.getDealerNumber());
			dealerOTO = fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aDealerEO.getDealerId(), dealerNameAndNumber);
			dealerStreetAndNumber = BCsCommonUtils.resolveStreetAndNumber(aDealerEO.getStreet(), aDealerEO.getStreetNumber());
			dealerZipAndCity = BCsCommonUtils.resolveZipAndCity(aDealerEO.getZip(), aDealerEO.getCity());

			dealerSalesAreaOTO = createLibraryItemOTO(aDealerEO.getFinalSalesArea());

			String mainDealerNameAndNumber = BCsCommonUtils.resolveDealerNameAndNumber(
					aMainDealerEO.getDealerName(),
					aMainDealerEO.getDealerNumber());
			mainDealerOTO = fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aMainDealerEO.getDealerId(), mainDealerNameAndNumber);
		}
		else {
			if ((aMainDealerEO != null) || (aDealerEO != null)) {
				throw new IllegalArgumentException("Invalid dealer data!");
			}

			mainDealerOTO = null;
			dealerOTO = null;
			dealerStreetAndNumber = null;
			dealerZipAndCity = null;
			usedCarDealerTypeEO = null;
			dealerSalesAreaOTO = null;
		}

		aCustomerCareDataOTO.setCustomerId(null);
		aCustomerCareDataOTO.setMainDealer(mainDealerOTO);
		aCustomerCareDataOTO.setDealer(dealerOTO);
		aCustomerCareDataOTO.setDealerStreetAndNumber(dealerStreetAndNumber);
		aCustomerCareDataOTO.setDealerZipAndCity(dealerZipAndCity);
		aCustomerCareDataOTO.setDealerActive(aDealerEO != null && aDealerEO.isActive());
		aCustomerCareDataOTO.setMandantDealer(aDealerEO != null && aDealerEO.isMandantDealer());
		aCustomerCareDataOTO.setUsedCarDealerTypeName(usedCarDealerTypeEO == null ? null : usedCarDealerTypeEO.getUsedCarDealerTypeName());
		aCustomerCareDataOTO.setResponsibleDealerPerson(null);
		aCustomerCareDataOTO.setDealerSalesArea(dealerSalesAreaOTO);
		aCustomerCareDataOTO.setKamSalesArea(null);
		aCustomerCareDataOTO.setPreferredKamSalesArea(null);
		aCustomerCareDataOTO.setKamSalesAreaType(BCnSalesAreaType.DEFAULT);
		aCustomerCareDataOTO.setResponsibleSalesAreaKamUserId(aSalesAreaResponsibleKamUserEO == null ? null
				: aSalesAreaResponsibleKamUserEO.getUserId());
		aCustomerCareDataOTO.setResponsibleSalesAreaKamUserName(resolveDisplayName(aSalesAreaResponsibleKamUserEO));
		aCustomerCareDataOTO.setResponsibleSalesAreaB2bUserId(aSalesAreaResponsibleB2bUserEO == null ? null
				: aSalesAreaResponsibleB2bUserEO.getUserId());
		aCustomerCareDataOTO.setResponsibleSalesAreaB2bUserName(resolveDisplayName(aSalesAreaResponsibleB2bUserEO));
		aCustomerCareDataOTO.setCustomerCareType(aCustomerCareType);
		aCustomerCareDataOTO.setCustomerClassification(null);
		aCustomerCareDataOTO.setChangeTimestamp(null);

		aCustomerCareDataOTO.setCustomerCareDataModificationPermissionLevel(aCustomerCareDataModificationPermissionLevel);
		aCustomerCareDataOTO.setViewCustomerCareB2bDataPermissionLevel(aViewCustomerCareB2bDataPermissionLevel);
		aCustomerCareDataOTO.setViewUsedCarDealerTypeNamePermissionLevel(aViewUsedCarDealerTypeNamePermissionLevel);
		aCustomerCareDataOTO.setKamSalesAreaGenerationReportPermissionLevel(aKamSalesAreaGenerationReportPermissionLevel);

		aCustomerCareDataOTO.setMainDealerModificationPermissionLevel(aMainDealerModificationPermissionLevel);
		aCustomerCareDataOTO.setPreferredKamSalesAreaModificationPermissionLevel(aPreferredKamSalesAreaModificationPermissionLevel);
		aCustomerCareDataOTO.setCustomerCareTypeModificationPermissionLevel(aCustomerCareTypeModificationPermissionLevel);
		aCustomerCareDataOTO.setCustomerClassificationModificationPermissionLevel(aCustomerClassificationModificationPermissionLevel);

		aCustomerCareDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		aCustomerCareDataOTO.setAvailableCustomerCareTypeList(aAvailableCustomerCareTypeList);

		return aCustomerCareDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerProfileDataOTO}
	 *
	 * @param aCustomerProfileDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aVehicleSegmentList List of vehicle segments
	 * @param aTotalVehicleCountOTO Total vehicle count
	 * @param aEstimatedVehicleCountOTO Estimated vehicle count
	 * @param aCustomerProfileDataModificationPermissionLevel Permission level
	 * @param aVehicleSegmentMandatory Indicates whether vehicle segment is mandatory or not
	 * @param aDetailedVehicleSegmentMandatory Indicates whether detailed vehicle segment is mandatory or not
	 * @param aFieldDescriptorList The list of field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerProfileDataOTO fillCustomerProfileDataOTO(
			BCigdCustomerProfileDataOTO aCustomerProfileDataOTO,
			BCcCustomerEO aCustomerEO,
			List<BCiVehicleSegmentItemOTO> aVehicleSegmentList,
			BCiVehicleSegmentValueOTO aTotalVehicleCountOTO,
			BCiVehicleSegmentValueOTO aEstimatedVehicleCountOTO,
			BCnPermissionLevel aCustomerProfileDataModificationPermissionLevel,
			boolean aVehicleSegmentMandatory,
			boolean aDetailedVehicleSegmentMandatory, List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		BCcCustomerBranchEO customerBranchEO = aCustomerEO.getCustomerBranch();
		BCcFinancingTypeEO financingTypeEO = aCustomerEO.getFinancingType();
		BCcFinancingProviderEO financingProviderEO = aCustomerEO.getFinancingProvider();
		BCcCustomerContractEO lastCustomerContractEO = aCustomerEO.getLastCustomerContract();

		BCiKeyValueOTO<BCcDataId, String> financingProviderOTO;
		if (financingProviderEO == null) {
			financingProviderOTO = null;
		}
		else {
			financingProviderOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					financingProviderEO.getFinancingProviderId(),
					financingProviderEO.getFinancingProviderName());
		}

		BCcCustomerContractTypeEO contractTypeEO;
		if (lastCustomerContractEO == null) {
			contractTypeEO = null;
		}
		else {
			BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = lastCustomerContractEO.getLastCustomerContractHistory();
			contractTypeEO = lastCustomerContractHistoryEO.getContractType();
		}

		aCustomerProfileDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerProfileDataOTO.setCustomerContractTypeName(contractTypeEO == null ? null : contractTypeEO.getCustomerContractTypeName());
		aCustomerProfileDataOTO.setCustomerBranch(createLibraryItemOTO(customerBranchEO));
		aCustomerProfileDataOTO.setEmployeeCount(aCustomerEO.getEmployeeCount());
		aCustomerProfileDataOTO.setPrivateVehicleLifetime(aCustomerEO.getPrivateVehicleLifetime());
		aCustomerProfileDataOTO.setAnnualPrivateVehicleMileage(aCustomerEO.getAnnualPrivateVehicleMileage());
		aCustomerProfileDataOTO.setCommercialVehicleLifetime(aCustomerEO.getCommercialVehicleLifetime());
		aCustomerProfileDataOTO.setAnnualCommercialVehicleMileage(aCustomerEO.getAnnualCommercialVehicleMileage());
		aCustomerProfileDataOTO.setVehicleAnnualDemand(aCustomerEO.getVehicleAnnualDemand());
		aCustomerProfileDataOTO.setVehicleAnnualDemandForMandant(aCustomerEO.getVehicleAnnualDemandForMandant());
		aCustomerProfileDataOTO.setFinancingType(createLibraryItemOTO(financingTypeEO));
		aCustomerProfileDataOTO.setFinancingProvider(financingProviderOTO);
		aCustomerProfileDataOTO.setOtherFinancingProviderName(aCustomerEO.getFinancingProviderName());
		aCustomerProfileDataOTO.setCustomerProfileChangedByUserName(resolveDisplayName(aCustomerEO.getCustomerProfileChangedBy()));
		aCustomerProfileDataOTO.setCustomerProfileChangedAt(aCustomerEO.getCustomerProfileChangedAt());

		aCustomerProfileDataOTO.setVehicleSegmentList(aVehicleSegmentList);
		aCustomerProfileDataOTO.setTotalVehicleCount(aTotalVehicleCountOTO);
		aCustomerProfileDataOTO.setEstimatedVehicleCount(aEstimatedVehicleCountOTO);
		aCustomerProfileDataOTO.setVehicleSegmentChangedByUserName(resolveDisplayName(aCustomerEO.getVehicleProfileChangedBy()));
		aCustomerProfileDataOTO.setVehicleSegmentChangedAt(aCustomerEO.getVehicleProfileChangedAt());

		aCustomerProfileDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());

		aCustomerProfileDataOTO.setCustomerProfileDataModificationPermissionLevel(aCustomerProfileDataModificationPermissionLevel);
		aCustomerProfileDataOTO.setVehicleSegmentMandatory(aVehicleSegmentMandatory);
		aCustomerProfileDataOTO.setDetailedVehicleSegmentMandatory(aDetailedVehicleSegmentMandatory);

		aCustomerProfileDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		return aCustomerProfileDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerProfileDataOTO}
	 *
	 * @param aCustomerProfileDataOTO TO to fill
	 * @param aVehicleSegmentList List of vehicle segments
	 * @param aTotalVehicleCountOTO Total vehicle count
	 * @param aEstimatedVehicleCountOTO Estimated vehicle count
	 * @param aCustomerProfileDataModificationPermissionLevel Permission level
	 * @param aVehicleSegmentMandatory Indicates whether vehicle segment is mandatory or not
	 * @param aDetailedVehicleSegmentMandatory Indicates whether detailed vehicle segment is mandatory or not
	 * @param aFieldDescriptorList The list of the field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerProfileDataOTO fillCustomerProfileDataOTOForNewCustomer(
			BCigdCustomerProfileDataOTO aCustomerProfileDataOTO,
			List<BCiVehicleSegmentItemOTO> aVehicleSegmentList,
			BCiVehicleSegmentValueOTO aTotalVehicleCountOTO,
			BCiVehicleSegmentValueOTO aEstimatedVehicleCountOTO,
			BCnPermissionLevel aCustomerProfileDataModificationPermissionLevel,
			boolean aVehicleSegmentMandatory,
			boolean aDetailedVehicleSegmentMandatory,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		aCustomerProfileDataOTO.setCustomerId(null);

		aCustomerProfileDataOTO.setCustomerContractTypeName(null);
		aCustomerProfileDataOTO.setCustomerBranch(null);
		aCustomerProfileDataOTO.setEmployeeCount(null);
		aCustomerProfileDataOTO.setPrivateVehicleLifetime(null);
		aCustomerProfileDataOTO.setAnnualPrivateVehicleMileage(null);
		aCustomerProfileDataOTO.setCommercialVehicleLifetime(null);
		aCustomerProfileDataOTO.setAnnualCommercialVehicleMileage(null);
		aCustomerProfileDataOTO.setVehicleAnnualDemand(null);
		aCustomerProfileDataOTO.setVehicleAnnualDemandForMandant(null);
		aCustomerProfileDataOTO.setFinancingType(null);
		aCustomerProfileDataOTO.setFinancingProvider(null);
		aCustomerProfileDataOTO.setOtherFinancingProviderName(null);
		aCustomerProfileDataOTO.setCustomerProfileChangedByUserName(null);
		aCustomerProfileDataOTO.setCustomerProfileChangedAt(null);

		aCustomerProfileDataOTO.setVehicleSegmentList(aVehicleSegmentList);
		aCustomerProfileDataOTO.setTotalVehicleCount(aTotalVehicleCountOTO);
		aCustomerProfileDataOTO.setEstimatedVehicleCount(aEstimatedVehicleCountOTO);
		aCustomerProfileDataOTO.setVehicleSegmentChangedByUserName(null);
		aCustomerProfileDataOTO.setVehicleSegmentChangedAt(null);

		aCustomerProfileDataOTO.setChangeTimestamp(null);

		aCustomerProfileDataOTO.setCustomerProfileDataModificationPermissionLevel(aCustomerProfileDataModificationPermissionLevel);
		aCustomerProfileDataOTO.setVehicleSegmentMandatory(aVehicleSegmentMandatory);
		aCustomerProfileDataOTO.setDetailedVehicleSegmentMandatory(aDetailedVehicleSegmentMandatory);

		aCustomerProfileDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		return aCustomerProfileDataOTO;
	}

	/**
	 * Fills {@link BCiVehicleSegmentValueOTO}
	 *
	 * @param aVehicleSegmentValueOTO TO to fill
	 * @param aTotalVehicleCount Total number of vehicles
	 * @param aMandantVehicleCount Total number of vehicles for the mandant
	 * @return Filled TO
	 */
	public BCigdVehicleSegmentValueOTO fillVehicleSegmentValueOTO(
			BCigdVehicleSegmentValueOTO aVehicleSegmentValueOTO,
			Integer aTotalVehicleCount,
			Integer aMandantVehicleCount) {

		aVehicleSegmentValueOTO.setTotalVehicleCount(aTotalVehicleCount);
		aVehicleSegmentValueOTO.setMandantVehicleCount(aMandantVehicleCount);

		return aVehicleSegmentValueOTO;
	}

	/**
	 * Fills {@link BCiVehicleSegmentValueOTO}
	 *
	 * @param aVehicleSegmentValueOTO TO to fill
	 * @param aCustomerVehicleSegmentEO Source data
	 * @return Filled TO
	 */
	public BCigdVehicleSegmentValueOTO fillVehicleSegmentValueOTO(
			BCigdVehicleSegmentValueOTO aVehicleSegmentValueOTO,
			BCcCustomerVehicleSegmentEO aCustomerVehicleSegmentEO) {

		fillVehicleSegmentValueOTO(
				aVehicleSegmentValueOTO,
				aCustomerVehicleSegmentEO == null ? null : aCustomerVehicleSegmentEO.getTotalVehicleCount(),
				aCustomerVehicleSegmentEO == null ? null : aCustomerVehicleSegmentEO.getMandantVehicleCount());

		return aVehicleSegmentValueOTO;
	}

	/**
	 * Fills {@link BCiVehicleSegmentItemOTO}
	 *
	 * @param aVehicleSegmentItemOTO TO to fill
	 * @param aVehicleSegmentEO Source data
	 * @param aCustomerVehicleSegmentEO Source data
	 * @return Filled TO
	 */
	public BCigdVehicleSegmentItemOTO fillVehicleSegmentItemOTO(
			BCigdVehicleSegmentItemOTO aVehicleSegmentItemOTO,
			BCcVehicleSegmentEO aVehicleSegmentEO,
			BCcCustomerVehicleSegmentEO aCustomerVehicleSegmentEO) {

		fillVehicleSegmentValueOTO(aVehicleSegmentItemOTO, aCustomerVehicleSegmentEO);

		String vehicleSegmentName = aVehicleSegmentEO.getVehicleSegmentName();
		if (aVehicleSegmentEO.getVehicleSegmentDescription() != null) {
			vehicleSegmentName = vehicleSegmentName + " (" + aVehicleSegmentEO.getVehicleSegmentDescription() + ")";
		}

		aVehicleSegmentItemOTO.setVehicleSegmentId(aVehicleSegmentEO.getVehicleSegmentId());
		aVehicleSegmentItemOTO.setVehicleSegmentName(vehicleSegmentName);

		return aVehicleSegmentItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerInterestDataOTO}
	 *
	 * @param aCustomerInterestDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aCustomerInterestGroupList the list of customer interest groups
	 * @param aCustomerInterestDataModificationPermissionLevel The permission level
	 * @return Filled TO
	 */
	public BCigdCustomerInterestDataOTO fillCustomerInterestDataOTO(
			BCigdCustomerInterestDataOTO aCustomerInterestDataOTO,
			BCcCustomerEO aCustomerEO,
			List<BCiCustomerInterestGroupOTO> aCustomerInterestGroupList,
			BCnPermissionLevel aCustomerInterestDataModificationPermissionLevel) {

		aCustomerInterestDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerInterestDataOTO.setCustomerInterestGroupList(aCustomerInterestGroupList);
		aCustomerInterestDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());

		aCustomerInterestDataOTO.setCustomerInterestDataModificationPermissionLevel(aCustomerInterestDataModificationPermissionLevel);
		return aCustomerInterestDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerInterestGroupOTO}
	 *
	 * @param aCustomerInterestGroupOTO TO to fill
	 * @param aCustomerInterestGroupEO Source data
	 * @param aCustomerInterestList List of customer interests
	 * @return Filled TO
	 */
	public BCigdCustomerInterestGroupOTO fillCustomerInterestGroupOTO(
			BCigdCustomerInterestGroupOTO aCustomerInterestGroupOTO,
			BCcCustomerInterestGroupEO aCustomerInterestGroupEO,
			List<BCiCustomerInterestOTO> aCustomerInterestList) {

		aCustomerInterestGroupOTO.setGroupName(aCustomerInterestGroupEO.getCustomerInterestGroupName());
		aCustomerInterestGroupOTO.setCustomerInterestList(aCustomerInterestList);

		return aCustomerInterestGroupOTO;
	}

	/**
	 * Fills {@link BCiCustomerInterestOTO}
	 *
	 * @param aCustomerInterestOTO TO to fill
	 * @param aCustomerInterestEO Source data
	 * @param aSelected Indicates whether the option is selected for the customer
	 * @return Filled TO
	 */
	public BCigdCustomerInterestOTO fillCustomerInterestOTO(
			BCigdCustomerInterestOTO aCustomerInterestOTO,
			BCcCustomerInterestEO aCustomerInterestEO,
			boolean aSelected) {

		aCustomerInterestOTO.setCustomerInterestId(aCustomerInterestEO.getCustomerInterestId());
		aCustomerInterestOTO.setInterestName(aCustomerInterestEO.getCustomerInterestName());
		aCustomerInterestOTO.setSelected(aSelected);

		return aCustomerInterestOTO;
	}

	/**
	 * Fills {@link BCiCustomerDealerAccessDataOTO}
	 *
	 * @param aCustomerDealerAccessDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aDealerList List of selected dealers
	 * @param aCustomerDealerAccessDataModificationPermissionLevel The permission level
	 * @return Filled TO
	 */
	public BCigdCustomerDealerAccessDataOTO fillCustomerDealerAccessDataOTO(
			BCigdCustomerDealerAccessDataOTO aCustomerDealerAccessDataOTO,
			BCcCustomerEO aCustomerEO,
			List<BCiDealerInfoOTO> aDealerList,
			BCnPermissionLevel aCustomerDealerAccessDataModificationPermissionLevel) {

		BCnCustomerDealerAccessType customerDealerAccessType = aCustomerEO.getCustomerDealerAccessType();

		aCustomerDealerAccessDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerDealerAccessDataOTO.setCustomerDealerAccessType(
				customerDealerAccessType == null ? BCnCustomerDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS
						: customerDealerAccessType);
		aCustomerDealerAccessDataOTO.setDealerList(aDealerList);
		aCustomerDealerAccessDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());

		aCustomerDealerAccessDataOTO.setCustomerDealerAccessDataModificationPermissionLevel(aCustomerDealerAccessDataModificationPermissionLevel);
		return aCustomerDealerAccessDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryDataOTO}
	 *
	 * @param aCustomerSubsidiaryDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aCustomerSubsidiaryList List of customer subsidiaries
	 * @param aMessageOTO Message OTO
	 * @param aCustomerSubsidiaryDataModificationPermissionLevel The permission level
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryDataOTO fillCustomerSubsidiaryDataOTO(
			BCigdCustomerSubsidiaryDataOTO aCustomerSubsidiaryDataOTO,
			BCcCustomerEO aCustomerEO,
			List<BCiCustomerSubsidiaryInfoOTO> aCustomerSubsidiaryList,
			BCiMessageOTO aMessageOTO,
			BCnPermissionLevel aCustomerSubsidiaryDataModificationPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> externalCustomerSubsidiaryDocumentDescriptionOTO = createDocumentDescriptionOTO(
				aCustomerEO.getExternalSlaveCustomerDocument(),
				false);

		aCustomerSubsidiaryDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerSubsidiaryDataOTO.setCustomerSubsidiaryList(aCustomerSubsidiaryList);
		aCustomerSubsidiaryDataOTO.setExternalCustomerSubsidiaryDocument(externalCustomerSubsidiaryDocumentDescriptionOTO);
		aCustomerSubsidiaryDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());
		aCustomerSubsidiaryDataOTO.setMessage(aMessageOTO);

		aCustomerSubsidiaryDataOTO.setCustomerSubsidiaryDataModificationPermissionLevel(aCustomerSubsidiaryDataModificationPermissionLevel);
		return aCustomerSubsidiaryDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerUserManagementDataOTO}
	 *
	 * @param aCustomerUserManagementDataOTO TO to fill
	 * @param aViewCustomerUserListPermissionLevel Permission level
	 * @param aViewCustomerUserDataPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerUserManagementDataOTO fillCustomerUserManagementDataOTO(
			BCigdCustomerUserManagementDataOTO aCustomerUserManagementDataOTO,
			BCnPermissionLevel aViewCustomerUserListPermissionLevel,
			BCnPermissionLevel aViewCustomerUserDataPermissionLevel) {

		aCustomerUserManagementDataOTO.setViewCustomerUserListPermissionLevel(aViewCustomerUserListPermissionLevel);
		aCustomerUserManagementDataOTO.setViewCustomerUserDataPermissionLevel(aViewCustomerUserDataPermissionLevel);

		return aCustomerUserManagementDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerUserDataOTO}
	 *
	 * @param aCustomerUserDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aCurrentCustomerUserCount the number of current customer users
	 * @param aCustomerUserDataModificationPermissionLevel The permission level
	 * @return Filled TO
	 */
	public BCigdCustomerUserDataOTO fillCustomerUserDataOTO(
			BCigdCustomerUserDataOTO aCustomerUserDataOTO,
			BCcCustomerEO aCustomerEO,
			Integer aCurrentCustomerUserCount,
			BCnPermissionLevel aCustomerUserDataModificationPermissionLevel) {

		aCustomerUserDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerUserDataOTO.setMaximalCustomerUserCount(aCustomerEO.getMaxCustomerUsers());
		aCustomerUserDataOTO.setCurrentCustomerUserCount(aCurrentCustomerUserCount);
		aCustomerUserDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());

		aCustomerUserDataOTO.setCustomerUserDataModificationPermissionLevel(aCustomerUserDataModificationPermissionLevel);
		return aCustomerUserDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerCreationResultOTO}
	 *
	 * @param aCustomerCreationResultOTO TO to fill
	 * @param aCustomerEO Customer EO
	 * @param aCopyAndLinkCustomerWithOtherMandantPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerCreationResultOTO fillCustomerCreationResultOTO(
			BCigdCustomerCreationResultOTO aCustomerCreationResultOTO,
			BCcCustomerEO aCustomerEO,
			BCnPermissionLevel aCopyAndLinkCustomerWithOtherMandantPermissionLevel) {

		aCustomerCreationResultOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerCreationResultOTO.setCopyAndLinkCustomerWithOtherMandantPermissionLevel(aCopyAndLinkCustomerWithOtherMandantPermissionLevel);

		return aCustomerCreationResultOTO;
	}

	/**
	 * Fills {@link BCiCustomerCopyingAndLinkingResultOTO}
	 *
	 * @param aCustomerCopyingAndLinkingResultOTO TO to fill
	 * @param aOtherMandantCustomerLinksOTO The other mandant customer links
	 * @return Filled TO
	 */
	public BCigdCustomerCopyingAndLinkingResultOTO fillCustomerCopyingAndLinkingResultOTO(
			BCigdCustomerCopyingAndLinkingResultOTO aCustomerCopyingAndLinkingResultOTO,
			BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> aOtherMandantCustomerLinksOTO) {

		aCustomerCopyingAndLinkingResultOTO.setOtherMandantCustomerLinks(aOtherMandantCustomerLinksOTO);

		return aCustomerCopyingAndLinkingResultOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonBrowseViewOTO}
	 *
	 * @param aCustomerPersonBrowseViewOTO TO to fill
	 * @param aCustomerPersonItemList List of customer's person items
	 * @param aCustomerPersonCount total count
	 * @param aCustomerPersonCreationPermissionLevel Permission level
	 * @param aCustomerPersonsModificationPermissionLevel Permission level
	 * @param aCustomerPersonListExportPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerPersonBrowseViewOTO fillCustomerPersonBrowseViewOTO(
			BCigdCustomerPersonBrowseViewOTO aCustomerPersonBrowseViewOTO,
			List<BCiCustomerPersonItemOTO> aCustomerPersonItemList,
			Long aCustomerPersonCount, BCnPermissionLevel aCustomerPersonCreationPermissionLevel,
			BCnPermissionLevel aCustomerPersonsModificationPermissionLevel,
			BCnPermissionLevel aCustomerPersonListExportPermissionLevel) {

		fillBaseDataList(aCustomerPersonBrowseViewOTO, aCustomerPersonItemList, aCustomerPersonCount);

		aCustomerPersonBrowseViewOTO.setCustomerPersonCreationPermissionLevel(aCustomerPersonCreationPermissionLevel);
		aCustomerPersonBrowseViewOTO.setCustomerPersonsModificationPermissionLevel(aCustomerPersonsModificationPermissionLevel);
		aCustomerPersonBrowseViewOTO.setCustomerPersonListExportPermissionLevel(aCustomerPersonListExportPermissionLevel);

		return aCustomerPersonBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonInfoOTO}
	 *
	 * @param aCustomerPersonInfoOTO TO to fill
	 * @param aCustomerPersonEO Source data
	 * @return Filled TO
	 */
	public BCigdCustomerPersonInfoOTO fillCustomerPersonInfoOTO(
			BCigdCustomerPersonInfoOTO aCustomerPersonInfoOTO,
			BCcCustomerPersonEO aCustomerPersonEO) {

		BCcSalutationEO salutationEO = aCustomerPersonEO.getSalutation();

		BCiKeyValueOTO<BCcDataId, String> salutationOTO = createLibraryItemOTO(salutationEO);

		aCustomerPersonInfoOTO.setCustomerPersonId(aCustomerPersonEO.getCustomerPersonId());
		aCustomerPersonInfoOTO.setSalutation(salutationOTO);
		aCustomerPersonInfoOTO.setTitle(aCustomerPersonEO.getTitle());
		aCustomerPersonInfoOTO.setFirstName(aCustomerPersonEO.getFirstName());
		aCustomerPersonInfoOTO.setLastName(aCustomerPersonEO.getLastName());
		aCustomerPersonInfoOTO.setStreet(aCustomerPersonEO.getStreet());
		aCustomerPersonInfoOTO.setStreetNumber(aCustomerPersonEO.getStreetNumber());
		aCustomerPersonInfoOTO.setCity(aCustomerPersonEO.getCity());
		aCustomerPersonInfoOTO.setZip(aCustomerPersonEO.getZip());
		aCustomerPersonInfoOTO.setBusinessPhone(aCustomerPersonEO.getBusinessPhone());
		aCustomerPersonInfoOTO.setPrivatePhone(aCustomerPersonEO.getPrivatePhone());
		aCustomerPersonInfoOTO.setMobile(aCustomerPersonEO.getMobile());
		aCustomerPersonInfoOTO.setFax(aCustomerPersonEO.getFax());
		aCustomerPersonInfoOTO.setEmail(aCustomerPersonEO.getEmail());
		aCustomerPersonInfoOTO.setNoEmailReason(aCustomerPersonEO.getNoEmailReason());
		aCustomerPersonInfoOTO.setEmailSupportType(aCustomerPersonEO.getEmailSupportType());
		aCustomerPersonInfoOTO.setBirthday(aCustomerPersonEO.getBirthday());
		aCustomerPersonInfoOTO.setJobName(aCustomerPersonEO.getJobName());
		aCustomerPersonInfoOTO.setIsMain(aCustomerPersonEO.isMain());
		aCustomerPersonInfoOTO.setIsDriver(aCustomerPersonEO.isDriver());
		aCustomerPersonInfoOTO.setIsActive(aCustomerPersonEO.isActive());

		return aCustomerPersonInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonInfoOTO}
	 *
	 * @param aCustomerPersonInfoOTO TO to fill
	 * @param aCustomerEO Customer EO
	 * @param aIsMain Indicates whether the customer person is the main one
	 * @return Filled TO
	 */
	public BCigdCustomerPersonInfoOTO fillCustomerPersonInfoOTOForNewCustomerPerson(
			BCigdCustomerPersonInfoOTO aCustomerPersonInfoOTO,
			BCcCustomerEO aCustomerEO,
			boolean aIsMain) {

		aCustomerPersonInfoOTO.setCustomerPersonId(null);
		aCustomerPersonInfoOTO.setSalutation(null);
		aCustomerPersonInfoOTO.setTitle(null);
		aCustomerPersonInfoOTO.setFirstName(null);
		aCustomerPersonInfoOTO.setLastName(null);
		aCustomerPersonInfoOTO.setStreet(aCustomerEO == null ? null : aCustomerEO.getStreet());
		aCustomerPersonInfoOTO.setStreetNumber(aCustomerEO == null ? null : aCustomerEO.getStreetNumber());
		aCustomerPersonInfoOTO.setCity(aCustomerEO == null ? null : aCustomerEO.getCity());
		aCustomerPersonInfoOTO.setZip(aCustomerEO == null ? null : aCustomerEO.getZip());
		aCustomerPersonInfoOTO.setBusinessPhone(null);
		aCustomerPersonInfoOTO.setPrivatePhone(null);
		aCustomerPersonInfoOTO.setMobile(null);
		aCustomerPersonInfoOTO.setFax(null);
		aCustomerPersonInfoOTO.setEmail(null);
		aCustomerPersonInfoOTO.setNoEmailReason(BCnNoEmailReason.NO_EMAIL_EXISTS);
		aCustomerPersonInfoOTO.setEmailSupportType(null);
		aCustomerPersonInfoOTO.setBirthday(null);
		aCustomerPersonInfoOTO.setJobName(null);
		aCustomerPersonInfoOTO.setIsMain(aIsMain);
		aCustomerPersonInfoOTO.setIsDriver(false);
		aCustomerPersonInfoOTO.setIsActive(true);

		return aCustomerPersonInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonDetailOTO}
	 *
	 * @param aCustomerPersonDetailOTO TO to fill
	 * @param aCustomerPersonEO Source data
	 * @param aConsentToPersonalDataProcessingOTO Consent to personal data processing
	 * @param aCustomerPersonInterestGroupList List of groups with customer person interests
	 * @param aResponsibleSalesAreaKamUserOTO The associated KAM user
	 * @param aResponsibleSalesAreaB2bUserOTO The associated B2B user
	 * @param aResponsiblePersonList List of responsible persons
	 * @param aIsCustomerPersonReferenced Indicates whether there is a reference to the customer
	 * 		person
	 * @param aIsWizard Indicates whether the data is for wizard or not
	 * @param aCustomerPersonModificationPermissionLevel Permission level
	 * @param aCustomerPersonDeletionPermissionLevel Permission level
	 * @param aIsActiveModificationPermissionLevel Permission level
	 * @param aIsMainModificationPermissionLevel Permission level
	 * @param aConsentModificationPermissionLevel Permission level
	 * @param aCustomerPersonBaseDataViewingPermissionLevel permission level
	 * @param aCustomerPersonInterestDataViewingPermissionLevel permission level
	 * @param aCustomerPersonCareDataViewingPermissionLevel permission level
	 * @param aCustomerPersonContactConsentDataViewingPermissionLevel permission level
	 * @param aAvailableEmailSupportTypeList The list of available email support types
	 * @param aAvailableConsentToPersonalDataProcessingTypeList The list of available types of consent
	 * 		to personal data processing
	 * @param aFieldDescriptorList The list of the field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerPersonDetailOTO fillCustomerPersonDetailOTO(
			BCigdCustomerPersonDetailOTO aCustomerPersonDetailOTO,
			BCcCustomerPersonEO aCustomerPersonEO,
			BCiConsentToPersonalDataProcessingOTO aConsentToPersonalDataProcessingOTO,
			List<BCiCustomerPersonInterestGroupOTO> aCustomerPersonInterestGroupList,
			BCiKeyValueOTO<BCcDataId, String> aResponsibleSalesAreaKamUserOTO,
			BCiKeyValueOTO<BCcDataId, String> aResponsibleSalesAreaB2bUserOTO,
			List<BCiUserKeyValueOTO> aResponsiblePersonList,
			boolean aIsCustomerPersonReferenced,
			boolean aIsWizard,
			BCnPermissionLevel aCustomerPersonModificationPermissionLevel,
			BCnPermissionLevel aCustomerPersonDeletionPermissionLevel,
			BCnPermissionLevel aIsActiveModificationPermissionLevel,
			BCnPermissionLevel aIsMainModificationPermissionLevel,
			BCnPermissionLevel aConsentModificationPermissionLevel,
			BCnPermissionLevel aCustomerPersonBaseDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonInterestDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonCareDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonContactConsentDataViewingPermissionLevel,
			List<BCnEmailSupportType> aAvailableEmailSupportTypeList,
			List<BCnConsentToPersonalDataProcessingType> aAvailableConsentToPersonalDataProcessingTypeList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		fillCustomerPersonInfoOTO(aCustomerPersonDetailOTO, aCustomerPersonEO);

		BCcConsentToPersonalDataProcessingEO consentToPersonalDataProcessingEO = aCustomerPersonEO.getLastConsentToPersonalDataProcessing();

		Boolean consentGiven = consentToPersonalDataProcessingEO == null ? null : consentToPersonalDataProcessingEO.getConsentGiven();
		BCnConsentToPersonalDataProcessingType consentToPersonalDataProcessingType;

		if (consentGiven == null) {
			consentToPersonalDataProcessingType = BCnConsentToPersonalDataProcessingType.UNKNOWN;
		}
		else if (Boolean.TRUE.equals(consentGiven)) {
			consentToPersonalDataProcessingType = BCnConsentToPersonalDataProcessingType.GIVEN;
		}
		else {
			consentToPersonalDataProcessingType = BCnConsentToPersonalDataProcessingType.WITHDRAWN;
		}

		aCustomerPersonDetailOTO.setComment(aCustomerPersonEO.getComment());

		aCustomerPersonDetailOTO.setConsentToPersonalDataProcessingType(consentToPersonalDataProcessingType);
		aCustomerPersonDetailOTO.setConsentToPersonalDataProcessing(aConsentToPersonalDataProcessingOTO);
		aCustomerPersonDetailOTO.setCustomerPersonInterestGroupList(aCustomerPersonInterestGroupList);

		aCustomerPersonDetailOTO.setResponsibleSalesAreaKamUser(aResponsibleSalesAreaKamUserOTO);
		aCustomerPersonDetailOTO.setResponsibleSalesAreaB2bUser(aResponsibleSalesAreaB2bUserOTO);
		aCustomerPersonDetailOTO.setResponsiblePersonList(aResponsiblePersonList);

		aCustomerPersonDetailOTO.setIsCustomerPersonReferenced(aIsCustomerPersonReferenced);
		aCustomerPersonDetailOTO.setWizard(aIsWizard);

		aCustomerPersonDetailOTO.setChangeTimestamp(aCustomerPersonEO.getChangeTimestamp());

		aCustomerPersonDetailOTO.setCustomerPersonModificationPermissionLevel(aCustomerPersonModificationPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonDeletionPermissionLevel(aCustomerPersonDeletionPermissionLevel);
		aCustomerPersonDetailOTO.setIsActiveModificationPermissionLevel(aIsActiveModificationPermissionLevel);
		aCustomerPersonDetailOTO.setIsMainModificationPermissionLevel(aIsMainModificationPermissionLevel);
		aCustomerPersonDetailOTO.setConsentModificationPermissionLevel(aConsentModificationPermissionLevel);

		aCustomerPersonDetailOTO.setCustomerPersonBaseDataViewingPermissionLevel(aCustomerPersonBaseDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonInterestDataViewingPermissionLevel(aCustomerPersonInterestDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonCareDataViewingPermissionLevel(aCustomerPersonCareDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonContactConsentDataViewingPermissionLevel(
				aCustomerPersonContactConsentDataViewingPermissionLevel);

		aCustomerPersonDetailOTO.setNewCustomerPerson(false);
		aCustomerPersonDetailOTO.setAvailableEmailSupportTypeList(aAvailableEmailSupportTypeList);
		aCustomerPersonDetailOTO.setAvailableConsentToPersonalDataProcessingTypeList(aAvailableConsentToPersonalDataProcessingTypeList);
		aCustomerPersonDetailOTO.setFieldDescriptorList(aFieldDescriptorList);

		return aCustomerPersonDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonDetailOTO}
	 *
	 * @param aCustomerPersonDetailOTO TO to fill
	 * @param aCustomerEO Customer EO
	 * @param aIsMain Indicates whether the customer person is the main one
	 * @param aIsWizard Indicates whether the data is for wizard or not
	 * @param aConsentToPersonalDataProcessingOTO Consent to personal data processing
	 * @param aCustomerPersonInterestGroupList List of groups with customer person interests
	 * @param aResponsibleSalesAreaKamUserOTO The associated KAM user
	 * @param aResponsibleSalesAreaB2bUserOTO The associated B2B user
	 * @param aResponsiblePersonList List of responsible persons
	 * @param aCustomerPersonModificationPermissionLevel Permission level
	 * @param aCustomerPersonDeletionPermissionLevel Permission level
	 * @param aIsActiveModificationPermissionLevel Permission level
	 * @param aIsMainModificationPermissionLevel Permission level
	 * @param aConsentModificationPermissionLevel Permission level
	 * @param aCustomerPersonBaseDataViewingPermissionLevel permission level
	 * @param aCustomerPersonInterestDataViewingPermissionLevel permission level
	 * @param aCustomerPersonCareDataViewingPermissionLevel permission level
	 * @param aCustomerPersonContactConsentDataViewingPermissionLevel permission level
	 * @param aAvailableEmailSupportTypeList The list of available email support types
	 * @param aAvailableConsentToPersonalDataProcessingTypeList The list of available types of consent
	 * 		to personal data processing
	 * @param aFieldDescriptorList The list of field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerPersonDetailOTO fillCustomerPersonDetailOTOForNewCustomerPerson(
			BCigdCustomerPersonDetailOTO aCustomerPersonDetailOTO,
			BCcCustomerEO aCustomerEO,
			boolean aIsMain,
			boolean aIsWizard,
			BCiConsentToPersonalDataProcessingOTO aConsentToPersonalDataProcessingOTO,
			List<BCiCustomerPersonInterestGroupOTO> aCustomerPersonInterestGroupList,
			BCiKeyValueOTO<BCcDataId, String> aResponsibleSalesAreaKamUserOTO,
			BCiKeyValueOTO<BCcDataId, String> aResponsibleSalesAreaB2bUserOTO,
			List<BCiUserKeyValueOTO> aResponsiblePersonList,
			BCnPermissionLevel aCustomerPersonModificationPermissionLevel,
			BCnPermissionLevel aCustomerPersonDeletionPermissionLevel,
			BCnPermissionLevel aIsActiveModificationPermissionLevel,
			BCnPermissionLevel aIsMainModificationPermissionLevel,
			BCnPermissionLevel aConsentModificationPermissionLevel,
			BCnPermissionLevel aCustomerPersonBaseDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonInterestDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonCareDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonContactConsentDataViewingPermissionLevel,
			List<BCnEmailSupportType> aAvailableEmailSupportTypeList,
			List<BCnConsentToPersonalDataProcessingType> aAvailableConsentToPersonalDataProcessingTypeList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		fillCustomerPersonInfoOTOForNewCustomerPerson(aCustomerPersonDetailOTO, aCustomerEO, aIsMain);

		aCustomerPersonDetailOTO.setComment(null);
		aCustomerPersonDetailOTO.setConsentToPersonalDataProcessingType(BCnConsentToPersonalDataProcessingType.UNKNOWN);
		aCustomerPersonDetailOTO.setConsentToPersonalDataProcessing(aConsentToPersonalDataProcessingOTO);
		aCustomerPersonDetailOTO.setCustomerPersonInterestGroupList(aCustomerPersonInterestGroupList);

		aCustomerPersonDetailOTO.setResponsibleSalesAreaKamUser(aResponsibleSalesAreaKamUserOTO);
		aCustomerPersonDetailOTO.setResponsibleSalesAreaB2bUser(aResponsibleSalesAreaB2bUserOTO);
		aCustomerPersonDetailOTO.setResponsiblePersonList(aResponsiblePersonList);

		aCustomerPersonDetailOTO.setIsCustomerPersonReferenced(false);

		aCustomerPersonDetailOTO.setChangeTimestamp(null);

		aCustomerPersonDetailOTO.setCustomerPersonModificationPermissionLevel(aCustomerPersonModificationPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonDeletionPermissionLevel(aCustomerPersonDeletionPermissionLevel);
		aCustomerPersonDetailOTO.setIsActiveModificationPermissionLevel(aIsActiveModificationPermissionLevel);
		aCustomerPersonDetailOTO.setIsMainModificationPermissionLevel(aIsMainModificationPermissionLevel);
		aCustomerPersonDetailOTO.setConsentModificationPermissionLevel(aConsentModificationPermissionLevel);

		aCustomerPersonDetailOTO.setCustomerPersonBaseDataViewingPermissionLevel(aCustomerPersonBaseDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonInterestDataViewingPermissionLevel(aCustomerPersonInterestDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonCareDataViewingPermissionLevel(aCustomerPersonCareDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonContactConsentDataViewingPermissionLevel(
				aCustomerPersonContactConsentDataViewingPermissionLevel);

		aCustomerPersonDetailOTO.setNewCustomerPerson(true);
		aCustomerPersonDetailOTO.setAvailableEmailSupportTypeList(aAvailableEmailSupportTypeList);
		aCustomerPersonDetailOTO.setAvailableConsentToPersonalDataProcessingTypeList(aAvailableConsentToPersonalDataProcessingTypeList);
		aCustomerPersonDetailOTO.setFieldDescriptorList(aFieldDescriptorList);

		aCustomerPersonDetailOTO.setWizard(aIsWizard);

		return aCustomerPersonDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonCopyingAndLinkingResultOTO}
	 *
	 * @param aCustomerPersonCreationOTO TO to fill
	 * @param aCustomerPersonId customer person id
	 * @param aCopyAndLinkCustomerPersonWithOtherMandantPermissionLevel Permission level
	 * @return Filled TO
	 */

	public BCigdCustomerPersonCreationResultOTO fillCustomerPersonCreationResultOTO(
			BCigdCustomerPersonCreationResultOTO aCustomerPersonCreationOTO,
			BCcDataId aCustomerPersonId,
			BCnPermissionLevel aCopyAndLinkCustomerPersonWithOtherMandantPermissionLevel) {

		aCustomerPersonCreationOTO.setCustomerPersonId(aCustomerPersonId);
		aCustomerPersonCreationOTO.setCopyAndLinkCustomerPersonWithOtherMandantPermissionLevel(
				aCopyAndLinkCustomerPersonWithOtherMandantPermissionLevel);

		return aCustomerPersonCreationOTO;

	}

	/**
	 * Fills {@link BCiCustomerPersonCopyingAndLinkingResultOTO}
	 *
	 * @param aCustomerPersonCopyingAndLinkingResultOTO TO to fill
	 * @param aOtherMandantCustomerLinksOTO other mandant customer links
	 * @return Filled TO
	 */
	public BCigdCustomerPersonCopyingAndLinkingResultOTO fillCustomerPersonCopyingAndLinkingResultOTO(
			BCigdCustomerPersonCopyingAndLinkingResultOTO aCustomerPersonCopyingAndLinkingResultOTO,
			BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> aOtherMandantCustomerLinksOTO) {

		aCustomerPersonCopyingAndLinkingResultOTO.setOtherMandantCustomerLinks(aOtherMandantCustomerLinksOTO);

		return aCustomerPersonCopyingAndLinkingResultOTO;

	}

	/**
	 * Fills {@link BCiConsentToPersonalDataProcessingOTO}
	 *
	 * @param aConsentToPersonalDataProcessingOTO TO to fill
	 * @param aConsentToPersonalDataProcessingEO Source data
	 * @return Filled TO
	 */
	public BCigdConsentToPersonalDataProcessingOTO fillConsentToPersonalDataProcessingOTO(
			BCigdConsentToPersonalDataProcessingOTO aConsentToPersonalDataProcessingOTO,
			BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO) {

		aConsentToPersonalDataProcessingOTO.setIsPhoneNotAllowed(
				aConsentToPersonalDataProcessingEO == null || aConsentToPersonalDataProcessingEO.isPhoneNotAllowed());
		aConsentToPersonalDataProcessingOTO.setIsMobileNotAllowed(
				aConsentToPersonalDataProcessingEO == null || aConsentToPersonalDataProcessingEO.isMobileNotAllowed());
		aConsentToPersonalDataProcessingOTO.setIsEmailNotAllowed(
				aConsentToPersonalDataProcessingEO == null || aConsentToPersonalDataProcessingEO.isEmailNotAllowed());
		aConsentToPersonalDataProcessingOTO.setIsPostNotAllowed(
				aConsentToPersonalDataProcessingEO == null || aConsentToPersonalDataProcessingEO.isPostNotAllowed());
		aConsentToPersonalDataProcessingOTO.setIsUndeliverableAddress(
				aConsentToPersonalDataProcessingEO != null && aConsentToPersonalDataProcessingEO.isUndeliverableAddress());
		aConsentToPersonalDataProcessingOTO.setIsMarketResearchNotAllowed(
				aConsentToPersonalDataProcessingEO != null && aConsentToPersonalDataProcessingEO.isMarketResearchNotAllowed());
		aConsentToPersonalDataProcessingOTO.setIsIncorrectAddress(
				aConsentToPersonalDataProcessingEO != null && aConsentToPersonalDataProcessingEO.isIncorrectAddress());
		aConsentToPersonalDataProcessingOTO.setIsCustomerPersonDeceased(
				aConsentToPersonalDataProcessingEO != null && aConsentToPersonalDataProcessingEO.isCustomerPersonDeceased());

		return aConsentToPersonalDataProcessingOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonInterestGroupOTO}
	 *
	 * @param aCustomerPersonInterestGroupOTO TO to fill
	 * @param aCustomerInterestGroupEO Source data
	 * @param aCustomerPersonInterestList List of customer person interests
	 * @return Filled TO
	 */
	public BCigdCustomerPersonInterestGroupOTO fillCustomerPersonInterestGroupOTO(
			BCigdCustomerPersonInterestGroupOTO aCustomerPersonInterestGroupOTO,
			BCcCustomerInterestGroupEO aCustomerInterestGroupEO,
			List<BCiCustomerPersonInterestOTO> aCustomerPersonInterestList) {

		aCustomerPersonInterestGroupOTO.setGroupName(aCustomerInterestGroupEO.getCustomerInterestGroupName());
		aCustomerPersonInterestGroupOTO.setCustomerPersonInterestList(aCustomerPersonInterestList);

		return aCustomerPersonInterestGroupOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonInterestOTO}
	 *
	 * @param aCustomerPersonInterestOTO TO to fill
	 * @param aCustomerInterestEO Source data
	 * @param aSelected Indicates whether the option is selected for the customer person
	 * @return Filled TO
	 */
	public BCigdCustomerPersonInterestOTO fillCustomerPersonInterestOTO(
			BCigdCustomerPersonInterestOTO aCustomerPersonInterestOTO,
			BCcCustomerInterestEO aCustomerInterestEO,
			boolean aSelected) {

		aCustomerPersonInterestOTO.setCustomerPersonInterestId(aCustomerInterestEO.getCustomerInterestId());
		aCustomerPersonInterestOTO.setInterestName(aCustomerInterestEO.getCustomerInterestName());
		aCustomerPersonInterestOTO.setSelected(aSelected);

		return aCustomerPersonInterestOTO;
	}

	/**
	 * Fills {@link BCigdCustomerPersonInvalidationOTO}
	 *
	 * @param aCustomerPersonInvalidationOTO OTO to fill
	 * @param aDeleted id deleted?
	 * @param aMessageOTO message OTO
	 * @return filled OTO
	 */
	public BCiCustomerPersonInvalidationOTO fillCustomerPersonInvalidationOTO(
			BCigdCustomerPersonInvalidationOTO aCustomerPersonInvalidationOTO,
			boolean aDeleted,
			BCiMessageOTO aMessageOTO) {

		aCustomerPersonInvalidationOTO.setDeleted(aDeleted);
		aCustomerPersonInvalidationOTO.setMessageOTO(aMessageOTO);
		return aCustomerPersonInvalidationOTO;
	}

	/**
	 * Fills {@link BCiEmailSupportEmailDataOTO}
	 *
	 * @param aEmailDataOTO OTO to fill
	 * @param aCustomerEO customer EO
	 * @param aSessionUser session user
	 * @param aCurrentTimeMillis [optional] current time milliseconds
	 * @return filled OTTO
	 */
	public BCigdEmailSupportEmailDataOTO fillEmailSupportEmailDataOTO(
			BCigdEmailSupportEmailDataOTO aEmailDataOTO,
			BCcCustomerEO aCustomerEO,
			BCiSessionUser aSessionUser,
			Long aCurrentTimeMillis) {

		return fillEmailSupportEmailDataOTO(
				aEmailDataOTO,
				aCustomerEO.getMandant().getMandant(),
				aSessionUser.getUserId(),
				aSessionUser.getCurrentUserRole(),
				BCnEmailSupportLinkDataType.CUSTOMER,
				aCustomerEO.getCustomerId(),
				aCustomerEO.getEmail(),
				aCustomerEO.getCustomerName(),
				BCsCommonUtils.resolveStreetAndNumber(aCustomerEO.getStreet(), aCustomerEO.getStreetNumber()),
				BCsCommonUtils.resolveZipAndCity(aCustomerEO.getZip(), aCustomerEO.getCity()),
				aCurrentTimeMillis);
	}

	/**
	 * Fills {@link BCiEmailSupportEmailDataOTO}
	 *
	 * @param aEmailDataOTO OTO to fill
	 * @param aCustomerPersonEO customer person EO
	 * @param aSessionUser session user
	 * @param aCurrentTimeMillis [optional] current time milliseconds
	 * @return filled OTTO
	 */
	public BCigdEmailSupportEmailDataOTO fillEmailSupportEmailDataOTO(
			BCigdEmailSupportEmailDataOTO aEmailDataOTO,
			BCcCustomerPersonEO aCustomerPersonEO,
			BCiSessionUser aSessionUser,
			Long aCurrentTimeMillis) {

		return fillEmailSupportEmailDataOTO(
				aEmailDataOTO,
				aCustomerPersonEO.getCustomer().getMandant().getMandant(),
				aSessionUser.getUserId(),
				aSessionUser.getCurrentUserRole(),
				BCnEmailSupportLinkDataType.CUSTOMER_PERSON,
				aCustomerPersonEO.getCustomerPersonId(),
				aCustomerPersonEO.getEmail(),
				BCsCommonUtils.resolveDisplayName(aCustomerPersonEO.getFirstName(), aCustomerPersonEO.getLastName()),
				BCsCommonUtils.resolveStreetAndNumber(aCustomerPersonEO.getStreet(), aCustomerPersonEO.getStreetNumber()),
				BCsCommonUtils.resolveZipAndCity(aCustomerPersonEO.getZip(), aCustomerPersonEO.getCity()),
				aCurrentTimeMillis);
	}

	/**
	 * Fills {@link BCiEmailSupportEmailDataOTO}
	 *
	 * @param aEmailDataOTO OTO to fill
	 * @param aCustomerOptInEmailEO customer opt-in EO
	 * @param aSessionUser session user
	 * @return filled OTTO
	 */
	public BCigdEmailSupportEmailDataOTO fillEmailSupportEmailDataOTO(
			BCigdEmailSupportEmailDataOTO aEmailDataOTO,
			BCcCustomerOptInEmailEO aCustomerOptInEmailEO,
			BCiSessionUser aSessionUser) {

		BCcCustomerEO customerEO = aCustomerOptInEmailEO.getCustomer();
		return fillEmailSupportEmailDataOTO(
				aEmailDataOTO,
				customerEO.getMandant().getMandant(),
				aSessionUser.getUserId(),
				aSessionUser.getCurrentUserRole(),
				BCnEmailSupportLinkDataType.CUSTOMER,
				customerEO.getCustomerId(),
				customerEO.getEmail(),
				customerEO.getCustomerName(),
				BCsCommonUtils.resolveStreetAndNumber(customerEO.getStreet(), customerEO.getStreetNumber()),
				BCsCommonUtils.resolveZipAndCity(customerEO.getZip(), customerEO.getCity()),
				aCustomerOptInEmailEO.getSentAt().getTime());
	}

	/**
	 * Fills {@link BCiEmailSupportEmailDataOTO}
	 *
	 * @param aEmailDataOTO OTO to fill
	 * @param aCustomerPersonOptInEmailEO customer person opt-in EO
	 * @param aSessionUser session user
	 * @return filled OTTO
	 */
	public BCigdEmailSupportEmailDataOTO fillEmailSupportEmailDataOTO(
			BCigdEmailSupportEmailDataOTO aEmailDataOTO,
			BCcCustomerPersonOptInEmailEO aCustomerPersonOptInEmailEO,
			BCiSessionUser aSessionUser) {

		BCcCustomerPersonEO customerPersonEO = aCustomerPersonOptInEmailEO.getCustomerPerson();
		return fillEmailSupportEmailDataOTO(
				aEmailDataOTO,
				customerPersonEO.getCustomer().getMandant().getMandant(),
				aSessionUser.getUserId(),
				aSessionUser.getCurrentUserRole(),
				BCnEmailSupportLinkDataType.CUSTOMER_PERSON,
				customerPersonEO.getCustomerPersonId(),
				customerPersonEO.getEmail(),
				BCsCommonUtils.resolveDisplayName(customerPersonEO.getFirstName(), customerPersonEO.getLastName()),
				BCsCommonUtils.resolveStreetAndNumber(customerPersonEO.getStreet(), customerPersonEO.getStreetNumber()),
				BCsCommonUtils.resolveZipAndCity(customerPersonEO.getZip(), customerPersonEO.getCity()),
				aCustomerPersonOptInEmailEO.getSentAt().getTime());
	}

	private BCigdEmailSupportEmailDataOTO fillEmailSupportEmailDataOTO(
			BCigdEmailSupportEmailDataOTO aEmailDataOTO,
			BCnMandant aMandant,
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnEmailSupportLinkDataType aLinkDataType,
			BCcDataId aDataId,
			String aEmail,
			String aRecipientName,
			String aStreetAndNumber,
			String aZipAndCity,
			Long aMillis) {

		long millis = aMillis == null ? System.currentTimeMillis() : aMillis;

		aEmailDataOTO.setTo(aEmail);
		aEmailDataOTO.setCc(null);
		aEmailDataOTO.setFrom(null);
		aEmailDataOTO.setSentAt(new Date(millis));
		aEmailDataOTO.setMandant(aMandant);
		aEmailDataOTO.setUserId(aUserId);
		aEmailDataOTO.setUserRole(aUserRole);
		aEmailDataOTO.setLinkDataType(aLinkDataType);
		aEmailDataOTO.setEntityDataId(aDataId);
		aEmailDataOTO.setSentByUserId(aUserId);
		aEmailDataOTO.setRecipientName(aRecipientName);
		aEmailDataOTO.setStreetAndNumber(aStreetAndNumber);
		aEmailDataOTO.setZipAndCity(aZipAndCity);

		return aEmailDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerDocumentItemOTO}
	 *
	 * @param aCustomerDocumentBrowseViewOTO TO to fill
	 * @param aCustomerDocumentItemList Browse data for the "data" document
	 * @param aCustomerDocumentCount total count
	 * @param aCustomerDocumentCreationPermissionLevel Document creation permission level
	 * @param aCustomerDocumentListExportPermissionLevel Document list export permission level
	 * @return Filled TO
	 */
	public BCigdCustomerDocumentBrowseViewOTO fillCustomerDocumentBrowseViewOTO(
			BCigdCustomerDocumentBrowseViewOTO aCustomerDocumentBrowseViewOTO,
			List<BCiCustomerDocumentItemOTO> aCustomerDocumentItemList,
			Long aCustomerDocumentCount, BCnPermissionLevel aCustomerDocumentCreationPermissionLevel,
			BCnPermissionLevel aCustomerDocumentListExportPermissionLevel) {

		documentTOHelper.fillDataDocumentBrowseViewOTO(
				aCustomerDocumentBrowseViewOTO,
				aCustomerDocumentItemList,
				aCustomerDocumentCount,
				aCustomerDocumentCreationPermissionLevel,
				aCustomerDocumentListExportPermissionLevel);

		return aCustomerDocumentBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerDocumentDetailOTO}
	 *
	 * @param aCustomerDocumentDetailOTO TO to fill
	 * @param aCustomerDocumentEO Data document EO
	 * @param aCustomerDocumentModificationPermissionLevel Permission level
	 * @param aCustomerDocumentDeletionPermissionLevel Permission level
	 * @param aCustomerDocumentInternalityModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerDocumentDetailOTO fillCustomerDocumentDetailOTO(
			BCigdCustomerDocumentDetailOTO aCustomerDocumentDetailOTO,
			BCcCustomerDocumentEO aCustomerDocumentEO,
			BCnPermissionLevel aCustomerDocumentModificationPermissionLevel,
			BCnPermissionLevel aCustomerDocumentDeletionPermissionLevel,
			BCnPermissionLevel aCustomerDocumentInternalityModificationPermissionLevel) {

		documentTOHelper.fillDataDocumentDetailOTO(
				aCustomerDocumentDetailOTO,
				aCustomerDocumentEO,
				aCustomerDocumentModificationPermissionLevel,
				aCustomerDocumentDeletionPermissionLevel);

		aCustomerDocumentDetailOTO.setIsInternal(aCustomerDocumentEO.isInternal());
		aCustomerDocumentDetailOTO.setCustomerDocumentInternalityModificationPermissionLevel(
				aCustomerDocumentInternalityModificationPermissionLevel);

		return aCustomerDocumentDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerDocumentDetailOTO}
	 *
	 * @param aCustomerDocumentDetailOTO TO to fill
	 * @param aCustomerDocumentModificationPermissionLevel Permission level
	 * @param aCustomerDocumentDeletionPermissionLevel Permission level
	 * @param aCustomerDocumentInternalityModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerDocumentDetailOTO fillCustomerDocumentDetailOTOForNewCustomerDocument(
			BCigdCustomerDocumentDetailOTO aCustomerDocumentDetailOTO,
			BCnPermissionLevel aCustomerDocumentModificationPermissionLevel,
			BCnPermissionLevel aCustomerDocumentDeletionPermissionLevel,
			BCnPermissionLevel aCustomerDocumentInternalityModificationPermissionLevel) {

		documentTOHelper.fillDataDocumentDetailOTOForNewDataDocument(
				aCustomerDocumentDetailOTO,
				aCustomerDocumentModificationPermissionLevel,
				aCustomerDocumentDeletionPermissionLevel);

		aCustomerDocumentDetailOTO.setIsInternal(false);
		aCustomerDocumentDetailOTO.setCustomerDocumentInternalityModificationPermissionLevel(
				aCustomerDocumentInternalityModificationPermissionLevel);

		return aCustomerDocumentDetailOTO;
	}
}
