package com.bcpraha.prj.psafs.bl.facade.contact;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnContactGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCcgdContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCigdContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactDataCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCnContactParticipantType;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyPerCustomerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactFrequencyReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactReportCommonItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactReportContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactReportContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiContactReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCiCustomerContactReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdCommonContactReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactFrequencyPerCustomerReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactFrequencyPerCustomerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactFrequencyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactFrequencyReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactReportCommonItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactReportContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactReportContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdContactReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdCustomerContactReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.report.BCigdCustomerContactReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactParticipantEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcContactTOHelper}
 * </p>
 * <p>
 * Description: Contact TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcContactTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiContactBrowseViewOTO}
	 *
	 * @param aContactBrowseViewOTO TO to fill
	 * @param aContactItemList List of contact items
	 * @param aCountCount count count
	 * @param aPage page
	 * @param aContactCreationPermissionLevel Permission level
	 * @param aContactsModificationPermissionLevel Permission level
	 * @param aContactListExportPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdContactBrowseViewOTO fillContactBrowseViewOTO(
			BCigdContactBrowseViewOTO aContactBrowseViewOTO,
			List<BCiContactItemOTO> aContactItemList,
			Long aCountCount,
			Integer aPage,
			BCnPermissionLevel aContactCreationPermissionLevel,
			BCnPermissionLevel aContactsModificationPermissionLevel,
			BCnPermissionLevel aContactListExportPermissionLevel) {

		fillBaseDataList(aContactBrowseViewOTO, aContactItemList, aCountCount);
		aContactBrowseViewOTO.setPage(aPage);

		aContactBrowseViewOTO.setContactCreationPermissionLevel(aContactCreationPermissionLevel);
		aContactBrowseViewOTO.setContactsModificationPermissionLevel(aContactsModificationPermissionLevel);
		aContactBrowseViewOTO.setContactListExportPermissionLevel(aContactListExportPermissionLevel);

		return aContactBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiContactOverviewOTO}
	 *
	 * @param aContactOverviewItemOTO TO to fill
	 * @param aContactTrafficLight Contact traffic light
	 * @param aContactCount Number of contacts
	 * @param aContactGridViewType Contact grid view type
	 * @return Filled TO
	 */
	public BCigdContactOverviewItemOTO fillContactOverviewItemOTO(
			BCigdContactOverviewItemOTO aContactOverviewItemOTO,
			BCnContactTrafficLight aContactTrafficLight,
			Integer aContactCount,
			BCnContactGridViewType aContactGridViewType) {

		aContactOverviewItemOTO.setContactTrafficLight(aContactTrafficLight);
		aContactOverviewItemOTO.setContactCount(aContactCount == null ? 0 : aContactCount);
		aContactOverviewItemOTO.setContactGridViewType(aContactGridViewType);

		return aContactOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiContactOverviewOTO}
	 *
	 * @param aContactOverviewOTO TO to fill
	 * @param aTotalContacts Total contacts
	 * @param aGreenContacts Green contacts
	 * @param aYellowContacts Yellow contacts
	 * @param aRedContacts Red contacts
	 * @param aContactOverviewForOtherUsersPermissionLevel Contact overview for other users -
	 * 		permission level
	 * @return Filled TO
	 */
	public BCigdContactOverviewOTO fillContactOverviewOTO(
			BCigdContactOverviewOTO aContactOverviewOTO,
			BCiContactOverviewItemOTO aTotalContacts,
			BCiContactOverviewItemOTO aGreenContacts,
			BCiContactOverviewItemOTO aYellowContacts,
			BCiContactOverviewItemOTO aRedContacts,
			BCnPermissionLevel aContactOverviewForOtherUsersPermissionLevel) {

		aContactOverviewOTO.setTotalContacts(aTotalContacts);
		aContactOverviewOTO.setGreenContacts(aGreenContacts);
		aContactOverviewOTO.setYellowContacts(aYellowContacts);
		aContactOverviewOTO.setRedContacts(aRedContacts);
		aContactOverviewOTO.setContactOverviewForOtherUsersPermissionLevel(aContactOverviewForOtherUsersPermissionLevel);

		return aContactOverviewOTO;
	}

	/**
	 * Fills {@link BCiContactInfoOTO}
	 *
	 * @param aContactInfoOTO TO to fill
	 * @param aContactEO Source data
	 * @param aContactChangedByUserEO contact changed by user EO
	 * @param aSalesAreaResponsibleKamUserEO Source data
	 * @return Filled TO
	 */
	public BCigdContactInfoOTO fillContactInfoOTO(
			BCigdContactInfoOTO aContactInfoOTO,
			BCcContactEO aContactEO,
			BCcUserEO aContactChangedByUserEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO) {

		Object contactNumber = new BCcEntityDependentDataId(aContactEO.getContactId()).getDataIdValue();
		BCnContactTargetType contactTargetType = aContactEO.getContactTargetType();

		BCcDealerEO dealerEO = aContactEO.getDealer();
		BCcCustomerEO customerEO = aContactEO.getCustomer();

		String salesAreaName;
		String streetAndNumber;
		String zipAndCity;
		String phone;
		String fax;

		String responsibleSalesAreaKamUserName = resolveDisplayName(aSalesAreaResponsibleKamUserEO);

		BCcUserEO contactResponsibleUserEO = aContactEO.getResponsibleUser();
		BCiKeyValueOTO<BCcDataId, String> contactResponsibleUserOTO = createUserOTO(contactResponsibleUserEO);

		if (BCnContactTargetType.DEALER.equals(contactTargetType)) {
			BCcSalesAreaEO kamSalesAreaEO = dealerEO.getFinalKamSalesArea();
			salesAreaName = kamSalesAreaEO == null ? null : kamSalesAreaEO.getSalesAreaName();
			streetAndNumber = BCsCommonUtils.resolveStreetAndNumber(dealerEO.getStreet(), dealerEO.getStreetNumber());
			zipAndCity = BCsCommonUtils.resolveZipAndCity(dealerEO.getZip(), dealerEO.getCity());
			phone = dealerEO.getPhone();
			fax = dealerEO.getFax();
		}
		else if (BCnContactTargetType.CUSTOMER.equals(contactTargetType)) {
			BCcSalesAreaEO kamSalesAreaEO = customerEO.getFinalKamSalesArea();
			salesAreaName = kamSalesAreaEO == null ? null : kamSalesAreaEO.getSalesAreaName();
			streetAndNumber = BCsCommonUtils.resolveStreetAndNumber(customerEO.getStreet(), customerEO.getStreetNumber());
			zipAndCity = BCsCommonUtils.resolveZipAndCity(customerEO.getZip(), customerEO.getCity());
			phone = customerEO.getPhone();
			fax = customerEO.getFax();
		}
		else {
			salesAreaName = null;
			streetAndNumber = null;
			zipAndCity = null;
			phone = null;
			fax = null;
		}

		String salesAreaNameAndResponsibleUserName = BCsCommonUtils.resolveSalesAreaNameAndResponsibleUserName(
				salesAreaName,
				responsibleSalesAreaKamUserName);

		BCiKeyValueOTO<BCcDataId, String> contactCategoryOTO = createLibraryItemOTO(aContactEO.getContactCategory());

		aContactInfoOTO.setContactId(aContactEO.getContactId());
		aContactInfoOTO.setContactNumber(String.valueOf(contactNumber));
		aContactInfoOTO.setContactTargetType(contactTargetType);

		aContactInfoOTO.setDealerId(dealerEO == null ? null : dealerEO.getDealerId());
		aContactInfoOTO.setDealerName(dealerEO == null ? null : dealerEO.getDealerName());

		aContactInfoOTO.setCustomerId(customerEO == null ? null : customerEO.getCustomerId());
		aContactInfoOTO.setBusinessCustomerNumber(customerEO == null ? null : customerEO.getBusinessCustomerNumber());
		aContactInfoOTO.setCustomerName(customerEO == null ? null : customerEO.getCustomerName());
		aContactInfoOTO.setCustomerType(customerEO == null ? null : customerEO.getCustomerType());

		aContactInfoOTO.setSalesAreaNameAndResponsibleKamUserName(salesAreaNameAndResponsibleUserName);
		aContactInfoOTO.setStreetAndNumber(streetAndNumber);
		aContactInfoOTO.setZipAndCity(zipAndCity);
		aContactInfoOTO.setPhone(phone);
		aContactInfoOTO.setFax(fax);

		aContactInfoOTO.setContactType(aContactEO.getContactType());
		aContactInfoOTO.setContactState(aContactEO.getContactState());
		aContactInfoOTO.setContactCategory(contactCategoryOTO);
		aContactInfoOTO.setContactStartDate(aContactEO.getContactStartDate());
		aContactInfoOTO.setContactEndDate(aContactEO.getContactEndDate());
		aContactInfoOTO.setResponsibleUser(contactResponsibleUserOTO);
		aContactInfoOTO.setContactCreatedByUserName(resolveDisplayName(aContactEO.getContactCreatedBy()));
		aContactInfoOTO.setContactCreatedAt(aContactEO.getContactCreatedAt());
		aContactInfoOTO.setContactChangedByUserName(resolveDisplayName(aContactChangedByUserEO));
		aContactInfoOTO.setContactChangedAt(aContactEO.getChangeDate());
		aContactInfoOTO.setIsConfidential(aContactEO.isConfidential());
		aContactInfoOTO.setTrafficLight(aContactEO.getContactTrafficLight());

		return aContactInfoOTO;
	}

	/**
	 * Fills {@link BCiContactParticipantOTO}
	 *
	 * @param aContactParticipantOTO TO to fill
	 * @param aDealerPersonEO Dealer person EO
	 * @param aParticipating Indicates whether the dealer person is participating or not
	 * @return Filled TO
	 */
	public BCigdContactParticipantOTO fillContactParticipantOTO(
			BCigdContactParticipantOTO aContactParticipantOTO,
			BCcDealerPersonEO aDealerPersonEO,
			boolean aParticipating) {

		aContactParticipantOTO.setContactPersonId(aDealerPersonEO.getDealerPersonId());
		aContactParticipantOTO.setContactParticipantType(BCnContactParticipantType.DEALER_PERSON);
		aContactParticipantOTO.setFirstName(aDealerPersonEO.getFirstName());
		aContactParticipantOTO.setLastName(aDealerPersonEO.getLastName());
		aContactParticipantOTO.setPhone(aDealerPersonEO.getPhone());
		aContactParticipantOTO.setEmail(aDealerPersonEO.getEmail());
		aContactParticipantOTO.setParticipating(aParticipating);

		return aContactParticipantOTO;
	}

	/**
	 * Fills {@link BCiContactParticipantOTO}
	 *
	 * @param aContactParticipantOTO TO to fill
	 * @param aCustomerPersonEO Customer person EO
	 * @param aParticipating Indicates whether the customer person is participating or not
	 * @return Filled TO
	 */
	public BCigdContactParticipantOTO fillContactParticipantOTO(
			BCigdContactParticipantOTO aContactParticipantOTO,
			BCcCustomerPersonEO aCustomerPersonEO,
			boolean aParticipating) {

		aContactParticipantOTO.setContactPersonId(aCustomerPersonEO.getCustomerPersonId());
		aContactParticipantOTO.setContactParticipantType(BCnContactParticipantType.CUSTOMER_PERSON);
		aContactParticipantOTO.setFirstName(aCustomerPersonEO.getFirstName());
		aContactParticipantOTO.setLastName(aCustomerPersonEO.getLastName());
		aContactParticipantOTO.setPhone(aCustomerPersonEO.getBusinessPhone());
		aContactParticipantOTO.setEmail(aCustomerPersonEO.getEmail());
		aContactParticipantOTO.setParticipating(aParticipating);

		return aContactParticipantOTO;
	}

	/**
	 * Fills {@link BCiContactParticipantOTO}
	 *
	 * @param aContactParticipantOTO TO to fill
	 * @param aContactPersonEO Contact person EO
	 * @return Filled TO
	 */
	public BCigdContactParticipantOTO fillContactParticipantOTO(
			BCigdContactParticipantOTO aContactParticipantOTO,
			BCcContactPersonEO aContactPersonEO) {

		aContactParticipantOTO.setContactPersonId(aContactPersonEO.getContactPersonId());
		aContactParticipantOTO.setContactParticipantType(BCnContactParticipantType.CONTACT_PERSON);
		aContactParticipantOTO.setFirstName(aContactPersonEO.getFirstName());
		aContactParticipantOTO.setLastName(aContactPersonEO.getLastName());
		aContactParticipantOTO.setPhone(aContactPersonEO.getPhone());
		aContactParticipantOTO.setEmail(aContactPersonEO.getEmail());
		aContactParticipantOTO.setParticipating(true);

		return aContactParticipantOTO;
	}

	/**
	 * Fills {@link BCiContactProtocolItemTO}
	 *
	 * @param aContactProtocolItemOTO TO to fill
	 * @param aContactProtocolEO Contact protocol EO
	 * @return Filled TO
	 */
	public BCigdContactProtocolItemOTO fillContactProtocolItemOTO(
			BCigdContactProtocolItemOTO aContactProtocolItemOTO,
			BCcContactProtocolEO aContactProtocolEO) {

		aContactProtocolItemOTO.setContactProtocolId(aContactProtocolEO.getContactProtocolId());
		aContactProtocolItemOTO.setKeyword(aContactProtocolEO.getKeyword());
		aContactProtocolItemOTO.setDescription(aContactProtocolEO.getDescription());
		aContactProtocolItemOTO.setDecision(aContactProtocolEO.getDecision());
		aContactProtocolItemOTO.setResponsibility(aContactProtocolEO.getResponsibility());
		aContactProtocolItemOTO.setDeadline(aContactProtocolEO.getDeadline());

		return aContactProtocolItemOTO;
	}

	/**
	 * Fills {@link BCiContactDetailOTO}
	 *
	 * @param aContactDetailOTO TO to fill
	 * @param aContactEO Contact data
	 * @param aContactChangedByUserEO contact changed by user EO
	 * @param aSalesAreaResponsibleKamUserEO Sales area responsible user
	 * @param aContactParticipantList The list of contact participants
	 * @param aContactProtocolList The list of contact protocols
	 * @param aContactDocumentList The list of contact documents
	 * @param aOtherMandantCustomerLinksOTO Other mandant customer links
	 * @param aContactModificationPermissionLevel Permission level
	 * @param aPlannedContactClosingPermissionLevel Permission level
	 * @param aContactDeletionPermissionLevel Permission level
	 * @param aContactReportGenerationPermissionLevel Permission level
	 * @param aContactOtherMandantLinkingPermissionLevel Permission level
	 * @param aCustomerViewingPermissionLevel Permission level
	 * @param aCustomerOrDealerPersonCreationPermissionLevel Permission level
	 * @param aCustomerOrDealerPersonsModificationPermissionLevel Permission level
	 * @param aContactPersonCreationPermissionLevel Permission level
	 * @param aIsConfidentialShowingPermissionLevel Permission level
	 * @param aContactParticipantListViewingPermissionLevel Permission level
	 * @param aContactProtocolListViewingPermissionLevel Permission level
	 * @param aContactDocumentListViewingPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdContactDetailOTO fillContactDetailOTO(
			BCigdContactDetailOTO aContactDetailOTO,
			BCcContactEO aContactEO,
			BCcUserEO aContactChangedByUserEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			List<BCiContactParticipantOTO> aContactParticipantList,
			List<BCiContactProtocolItemOTO> aContactProtocolList,
			List<BCiDataDocumentItemOTO> aContactDocumentList,
			BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> aOtherMandantCustomerLinksOTO,
			BCnPermissionLevel aContactModificationPermissionLevel,
			BCnPermissionLevel aPlannedContactClosingPermissionLevel,
			BCnPermissionLevel aContactDeletionPermissionLevel,
			BCnPermissionLevel aContactReportGenerationPermissionLevel,
			BCnPermissionLevel aContactOtherMandantLinkingPermissionLevel,
			BCnPermissionLevel aCustomerViewingPermissionLevel,
			BCnPermissionLevel aCustomerOrDealerPersonCreationPermissionLevel,
			BCnPermissionLevel aCustomerOrDealerPersonsModificationPermissionLevel,
			BCnPermissionLevel aContactPersonCreationPermissionLevel,
			BCnPermissionLevel aIsConfidentialShowingPermissionLevel,
			BCnPermissionLevel aContactParticipantListViewingPermissionLevel,
			BCnPermissionLevel aContactProtocolListViewingPermissionLevel,
			BCnPermissionLevel aContactDocumentListViewingPermissionLevel) {

		fillContactInfoOTO(aContactDetailOTO, aContactEO, aContactChangedByUserEO, aSalesAreaResponsibleKamUserEO);

		aContactDetailOTO.setContactParticipantList(aContactParticipantList);
		aContactDetailOTO.setContactProtocolList(aContactProtocolList);
		aContactDetailOTO.setContactDocumentList(aContactDocumentList);
		aContactDetailOTO.setOtherMandantCustomerLinks(aOtherMandantCustomerLinksOTO);

		aContactDetailOTO.setContactModificationPermissionLevel(aContactModificationPermissionLevel);
		aContactDetailOTO.setPlannedContactClosingPermissionLevel(aPlannedContactClosingPermissionLevel);
		aContactDetailOTO.setContactDeletionPermissionLevel(aContactDeletionPermissionLevel);
		aContactDetailOTO.setContactReportGenerationPermissionLevel(aContactReportGenerationPermissionLevel);
		aContactDetailOTO.setContactOtherMandantLinkingPermissionLevel(aContactOtherMandantLinkingPermissionLevel);
		aContactDetailOTO.setCustomerVieiwingPermissionLevel(aCustomerViewingPermissionLevel);
		aContactDetailOTO.setCustomerOrDealerPersonCreationPermissionLevel(aCustomerOrDealerPersonCreationPermissionLevel);
		aContactDetailOTO.setCustomerOrDealerPersonsModificationPermissionLevel(aCustomerOrDealerPersonsModificationPermissionLevel);
		aContactDetailOTO.setContactPersonCreationPermissionLevel(aContactPersonCreationPermissionLevel);
		aContactDetailOTO.setIsConfidentialShowingPermissionLevel(aIsConfidentialShowingPermissionLevel);

		aContactDetailOTO.setViewContactParticipantListPermissionLevel(aContactParticipantListViewingPermissionLevel);
		aContactDetailOTO.setViewContactProtocolListPermissionLevel(aContactProtocolListViewingPermissionLevel);
		aContactDetailOTO.setViewContactDocumentListPermissionLevel(aContactDocumentListViewingPermissionLevel);

		aContactDetailOTO.setChangeTimestamp(aContactEO.getChangeTimestamp());

		return aContactDetailOTO;
	}

	/**
	 * Fills {@link BCiNewContactForModificationOTO}
	 *
	 * @param aNewContactForModificationOTO TO to fill
	 * @param aDealerEO Dealer data
	 * @param aCustomerEO Customer data
	 * @param aContactResponsibleUserEO Contact responsible user
	 * @param aContactType Contact type
	 * @param aContactState Contact state
	 * @param aContactStartDate Contact start date
	 * @param aContactEndDate Contact end date
	 * @param aContactStateModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdNewContactForModificationOTO fillNewContactForModificationOTO(
			BCigdNewContactForModificationOTO aNewContactForModificationOTO,
			BCcDealerEO aDealerEO,
			BCcCustomerEO aCustomerEO,
			BCcUserEO aContactResponsibleUserEO,
			BCnContactType aContactType,
			BCnContactState aContactState,
			Date aContactStartDate,
			Date aContactEndDate,
			BCnPermissionLevel aContactStateModificationPermissionLevel) {

		BCnContactTargetType contactTargetType;
		BCiKeyValueOTO<BCcDataId, String> dealerOTO;
		BCiKeyValueOTO<BCcDataId, String> customerOTO;

		BCnPermissionLevel contactTargetTypeModificationPermissionLevel;
		BCnPermissionLevel contactTargetModificationPermissionLevel;

		if ((aDealerEO == null) && (aCustomerEO == null)) {
			dealerOTO = null;
			customerOTO = null;
			contactTargetType = BCnContactTargetType.CUSTOMER;

			contactTargetTypeModificationPermissionLevel = BCnPermissionLevel.ENABLED;
			contactTargetModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		}
		else if ((aDealerEO != null) && (aCustomerEO == null)) {
			dealerOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aDealerEO.getDealerId(),
					BCsCommonUtils.resolveDealerNameAndNumber(aDealerEO.getDealerName(), aDealerEO.getDealerNumber()));
			customerOTO = null;
			contactTargetType = BCnContactTargetType.DEALER;

			contactTargetTypeModificationPermissionLevel = BCnPermissionLevel.DISABLED;
			contactTargetModificationPermissionLevel = BCnPermissionLevel.DISABLED;
		}
		else if ((aDealerEO == null) /*&& (aCustomerEO != null)*/) {
			dealerOTO = null;
			customerOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aCustomerEO.getCustomerId(),
					BCsCommonUtils.resolveCustomerNameAndNumber(aCustomerEO.getCustomerName(), aCustomerEO.getBusinessCustomerNumber()));
			contactTargetType = BCnContactTargetType.CUSTOMER;

			contactTargetTypeModificationPermissionLevel = BCnPermissionLevel.DISABLED;
			contactTargetModificationPermissionLevel = BCnPermissionLevel.DISABLED;
		}
		else {
			throw new IllegalArgumentException("Invalid contact target type!");
		}

		BCiKeyValueOTO<BCcDataId, String> contactResponsibleUserOTO = createUserOTO(aContactResponsibleUserEO);

		aNewContactForModificationOTO.setContactTargetType(contactTargetType);
		aNewContactForModificationOTO.setDealer(dealerOTO);
		aNewContactForModificationOTO.setCustomer(customerOTO);
		aNewContactForModificationOTO.setContactType(aContactType);
		aNewContactForModificationOTO.setContactState(aContactState);
		aNewContactForModificationOTO.setContactCategory(null);
		aNewContactForModificationOTO.setContactStartDate(aContactStartDate);
		aNewContactForModificationOTO.setContactEndDate(aContactEndDate);
		aNewContactForModificationOTO.setResponsibleUser(contactResponsibleUserOTO);

		aNewContactForModificationOTO.setContactTargetTypeModificationPermissionLevel(contactTargetTypeModificationPermissionLevel);
		aNewContactForModificationOTO.setContactTargetModificationPermissionLevel(contactTargetModificationPermissionLevel);
		aNewContactForModificationOTO.setContactStateModificationPermissionLevel(aContactStateModificationPermissionLevel);

		return aNewContactForModificationOTO;
	}

	/**
	 * Fills {@link BCiNewContactForModificationOTO}
	 *
	 * @param aNewContactForModificationOTO TO to fill
	 * @param aContactEO Dealer data
	 * @return Filled TO
	 */
	public BCigdNewContactForModificationOTO fillNewContactForModificationOTO(
			BCigdNewContactForModificationOTO aNewContactForModificationOTO,
			BCcContactEO aContactEO) {

		BCnContactTargetType contactTargetType;
		BCiKeyValueOTO<BCcDataId, String> dealerOTO;
		BCiKeyValueOTO<BCcDataId, String> customerOTO;

		BCcDealerEO dealerEO = aContactEO.getDealer();
		BCcCustomerEO customerEO = aContactEO.getCustomer();

		if ((dealerEO != null) && (customerEO == null)) {
			dealerOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					dealerEO.getDealerId(),
					BCsCommonUtils.resolveDealerNameAndNumber(dealerEO.getDealerName(), dealerEO.getDealerNumber()));
			customerOTO = null;
			contactTargetType = BCnContactTargetType.DEALER;
		}
		else if ((dealerEO == null) && (customerEO != null)) {
			dealerOTO = null;
			customerOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					customerEO.getCustomerId(),
					BCsCommonUtils.resolveCustomerNameAndNumber(customerEO.getCustomerName(), customerEO.getBusinessCustomerNumber()));
			contactTargetType = BCnContactTargetType.CUSTOMER;
		}
		else {
			throw new IllegalArgumentException("Invalid contact target type!");
		}

		Date contactStartDate = aContactEO.getContactStartDate();
		contactStartDate = BCsDateTimeUtils.add(contactStartDate, BCsDateTimeUtils.MILLISECONDS_PER_DAY);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		if (contactStartDate.before(currentDate)) {
			contactStartDate = BCsDateTimeUtils.add(currentDate, BCsDateTimeUtils.MILLISECONDS_PER_DAY);
		}

		BCcUserEO contactResponsibleUserEO = aContactEO.getResponsibleUser();

		BCiKeyValueOTO<BCcDataId, String> contactResponsibleUserOTO = createUserOTO(contactResponsibleUserEO);

		BCiKeyValueOTO<BCcDataId, String> contactCategoryOTO = createLibraryItemOTO(aContactEO.getContactCategory());

		aNewContactForModificationOTO.setContactTargetType(contactTargetType);
		aNewContactForModificationOTO.setDealer(dealerOTO);
		aNewContactForModificationOTO.setCustomer(customerOTO);
		aNewContactForModificationOTO.setContactType(aContactEO.getContactType());
		aNewContactForModificationOTO.setContactState(BCnContactState.PLANNED);
		aNewContactForModificationOTO.setContactCategory(contactCategoryOTO);
		aNewContactForModificationOTO.setContactStartDate(contactStartDate);
		aNewContactForModificationOTO.setContactEndDate(null);
		aNewContactForModificationOTO.setResponsibleUser(contactResponsibleUserOTO);

		aNewContactForModificationOTO.setContactTargetTypeModificationPermissionLevel(BCnPermissionLevel.DISABLED);
		aNewContactForModificationOTO.setContactTargetModificationPermissionLevel(BCnPermissionLevel.DISABLED);
		aNewContactForModificationOTO.setContactStateModificationPermissionLevel(BCnPermissionLevel.DISABLED);

		return aNewContactForModificationOTO;
	}

	/**
	 * Fills {@link BCiContactPersonDetailOTO}
	 *
	 * @param aContactPersonDetailOTO TO to fill
	 * @param aContactPersonEO Source data
	 * @param aContactPersonModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdContactPersonDetailOTO fillContactPersonDetailOTO(
			BCigdContactPersonDetailOTO aContactPersonDetailOTO,
			BCcContactPersonEO aContactPersonEO,
			BCnPermissionLevel aContactPersonModificationPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> salutationOTO = createLibraryItemOTO(aContactPersonEO.getSalutation());

		aContactPersonDetailOTO.setContactPersonId(aContactPersonEO.getContactPersonId());
		aContactPersonDetailOTO.setSalutation(salutationOTO);
		aContactPersonDetailOTO.setFirstName(aContactPersonEO.getFirstName());
		aContactPersonDetailOTO.setLastName(aContactPersonEO.getLastName());
		aContactPersonDetailOTO.setPhone(aContactPersonEO.getPhone());
		aContactPersonDetailOTO.setEmail(aContactPersonEO.getEmail());

		aContactPersonDetailOTO.setChangeTimestamp(aContactPersonEO.getChangeTimestamp());

		aContactPersonDetailOTO.setContactPersonModificationPermissionLevel(aContactPersonModificationPermissionLevel);

		return aContactPersonDetailOTO;
	}

	/**
	 * Fills {@link BCiContactPersonDetailOTO}
	 *
	 * @param aContactPersonDetailOTO TO to fill
	 * @return Filled TO
	 */
	public BCigdContactPersonDetailOTO fillContactPersonDetailOTOForNewContactPerson(BCigdContactPersonDetailOTO aContactPersonDetailOTO) {

		aContactPersonDetailOTO.setContactPersonId(null);
		aContactPersonDetailOTO.setSalutation(null);
		aContactPersonDetailOTO.setFirstName(null);
		aContactPersonDetailOTO.setLastName(null);
		aContactPersonDetailOTO.setPhone(null);
		aContactPersonDetailOTO.setEmail(null);

		aContactPersonDetailOTO.setChangeTimestamp(null);

		aContactPersonDetailOTO.setContactPersonModificationPermissionLevel(BCnPermissionLevel.HIDDEN);

		return aContactPersonDetailOTO;
	}

	/**
	 * Fills {@link BCiContactCopyingAndLinkingResultOTO}
	 *
	 * @param aContactCopyingAndLinkingResultOTO TO to fill
	 * @param aOtherMandantContactLinksOTO The other mandant contact links
	 * @return Filled TO
	 */
	public BCigdContactCopyingAndLinkingResultOTO fillContactCopyingAndLinkingResultOTO(
			BCigdContactCopyingAndLinkingResultOTO aContactCopyingAndLinkingResultOTO,
			BCiOtherMandantDataLinksOTO<BCiContactInfoOTO> aOtherMandantContactLinksOTO) {

		aContactCopyingAndLinkingResultOTO.setOtherMandantContactLinks(aOtherMandantContactLinksOTO);

		return aContactCopyingAndLinkingResultOTO;
	}

	/**
	 * Fills {@link BCiContactCopyingAndLinkingResultOTO}
	 *
	 * @param aContactDataCopyingAndLinkingResultOTO TO to fill
	 * @param aOtherMandantContactLinksOTO The other mandant contact links
	 * @return Filled TO
	 */
	public BCigdContactDataCopyingAndLinkingResultOTO fillContactDataCopyingAndLinkingResultOTO(
			BCigdContactDataCopyingAndLinkingResultOTO aContactDataCopyingAndLinkingResultOTO,
			BCiOtherMandantDataLinksOTO<BCiContactInfoOTO> aOtherMandantContactLinksOTO) {

		aContactDataCopyingAndLinkingResultOTO.setOtherMandantContactLinks(aOtherMandantContactLinksOTO);

		return aContactDataCopyingAndLinkingResultOTO;
	}

	/**
	 * Fills {@link BCiContactModificationResultOTO}
	 *
	 * @param aContactModificationResultOTO TO to fill
	 * @param aNewContactParticipantIdList new contact participants ids
	 * @param aNewContactProtocolIdList new contact protocols ids
	 * @param aNewContactDocumentIdList new contact document ids
	 * @param aCopyAndLinkContactDataWithOtherMandantPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdContactModificationResultOTO fillContactModificationResultOTO(
			BCigdContactModificationResultOTO aContactModificationResultOTO,
			List<BCcDataId> aNewContactParticipantIdList,
			List<BCcDataId> aNewContactProtocolIdList,
			List<BCcDataId> aNewContactDocumentIdList,
			BCnPermissionLevel aCopyAndLinkContactDataWithOtherMandantPermissionLevel) {

		aContactModificationResultOTO.setNewContactParticipantIdList(aNewContactParticipantIdList);
		aContactModificationResultOTO.setNewContactProtocolIdList(aNewContactProtocolIdList);
		aContactModificationResultOTO.setNewContactDocumentIdList(aNewContactDocumentIdList);
		aContactModificationResultOTO.setCopyAndLinkContactDataWithOtherMandantPermissionLevel(
				aCopyAndLinkContactDataWithOtherMandantPermissionLevel);

		return aContactModificationResultOTO;
	}

	/**
	 * Fills {@link BCiContactReportCommonItemOTO}
	 *
	 * @param aContactReportCommonItemOTO TO to fill
	 * @param aItemName The name of the item
	 * @param aSelected Indicates whether the item is selected or not
	 * @return Filled TO
	 */
	public BCigdContactReportCommonItemOTO fillContactReportCommonItemOTO(
			BCigdContactReportCommonItemOTO aContactReportCommonItemOTO,
			String aItemName,
			boolean aSelected) {

		aContactReportCommonItemOTO.setItemName(aItemName);
		aContactReportCommonItemOTO.setSelected(aSelected);

		return aContactReportCommonItemOTO;
	}

	/**
	 * Fills {@link BCiContactReportContactParticipantOTO}
	 *
	 * @param aContactReportContactParticipantOTO TO to fill
	 * @param aContactParticipantEO Source data
	 * @return Filled TO
	 */
	public BCigdContactReportContactParticipantOTO fillContactReportContactParticipantOTO(
			BCigdContactReportContactParticipantOTO aContactReportContactParticipantOTO,
			BCcContactParticipantEO aContactParticipantEO) {

		BCcCustomerPersonEO customerPersonEO = aContactParticipantEO.getCustomerPerson();
		BCcDealerPersonEO dealerPersonEO = aContactParticipantEO.getDealerPerson();

		if (customerPersonEO != null) {
			fillContactReportContactParticipantOTO(aContactReportContactParticipantOTO, customerPersonEO, true);
		}
		else if (dealerPersonEO != null) {
			fillContactReportContactParticipantOTO(aContactReportContactParticipantOTO, dealerPersonEO, true);
		}
		else {
			throw new IllegalStateException("Unknown contact participant!");
		}

		return aContactReportContactParticipantOTO;
	}

	/**
	 * Fills {@link BCiContactReportContactParticipantOTO}
	 *
	 * @param aContactReportContactParticipantOTO TO to fill
	 * @param aCustomerPersonEO Customer person EO
	 * @param aParticipating Indicates whether the customer person was participating or not
	 * @return Filled TO
	 */
	public BCigdContactReportContactParticipantOTO fillContactReportContactParticipantOTO(
			BCigdContactReportContactParticipantOTO aContactReportContactParticipantOTO,
			BCcCustomerPersonEO aCustomerPersonEO,
			boolean aParticipating) {

		fillContactParticipantOTO(aContactReportContactParticipantOTO, aCustomerPersonEO, aParticipating);

		BCcSalutationEO salutationEO = aCustomerPersonEO.getSalutation();

		String customerPersonName = BCsCommonUtils.resolveDisplayName(aCustomerPersonEO.getFirstName(), aCustomerPersonEO.getLastName());
		String salutationName = salutationEO == null ? null : salutationEO.getSalutationName();

		aContactReportContactParticipantOTO.setName(customerPersonName);
		aContactReportContactParticipantOTO.setSalutationName(salutationName);
		aContactReportContactParticipantOTO.setJobName(aCustomerPersonEO.getJobName());
		aContactReportContactParticipantOTO.setIsMain(aCustomerPersonEO.isMain());

		return aContactReportContactParticipantOTO;
	}

	/**
	 * Fills {@link BCiContactReportContactParticipantOTO}
	 *
	 * @param aContactReportContactParticipantOTO TO to fill
	 * @param aDealerPersonEO Dealer person EO
	 * @param aParticipating Indicates whether the dealer person was participating or not
	 * @return Filled TO
	 */
	public BCigdContactReportContactParticipantOTO fillContactReportContactParticipantOTO(
			BCigdContactReportContactParticipantOTO aContactReportContactParticipantOTO,
			BCcDealerPersonEO aDealerPersonEO,
			boolean aParticipating) {

		fillContactParticipantOTO(aContactReportContactParticipantOTO, aDealerPersonEO, aParticipating);

		BCcSalutationEO salutationEO = aDealerPersonEO.getSalutation();
		BCcJobEO jobEO = aDealerPersonEO.getJob();

		String dealerPersonName = BCsCommonUtils.resolveDisplayName(aDealerPersonEO.getFirstName(), aDealerPersonEO.getLastName());
		String salutationName = salutationEO == null ? null : salutationEO.getSalutationName();
		String jobName = jobEO == null ? null : jobEO.getJobName();

		aContactReportContactParticipantOTO.setName(dealerPersonName);
		aContactReportContactParticipantOTO.setSalutationName(salutationName);
		aContactReportContactParticipantOTO.setJobName(jobName);
		aContactReportContactParticipantOTO.setIsMain(false);

		return aContactReportContactParticipantOTO;
	}

	/**
	 * Fills {@link BCiContactReportContactProtocolItemOTO}
	 *
	 * @param aContactReportContactProtocolItemOTO TO to fill
	 * @param aContactProtocolEO Source data
	 * @return Filled TO
	 */
	public BCigdContactReportContactProtocolItemOTO fillContactReportContactProtocolItemOTO(
			BCigdContactReportContactProtocolItemOTO aContactReportContactProtocolItemOTO,
			BCcContactProtocolEO aContactProtocolEO) {

		fillContactProtocolItemOTO(aContactReportContactProtocolItemOTO, aContactProtocolEO);

		return aContactReportContactProtocolItemOTO;
	}

	/**
	 * Fills {@link BCiContactReportDataOTO}
	 *
	 * @param aContactReportDataOTO TO to fill
	 * @param aSessionUser Session user
	 * @param aContactEO Contact data
	 * @param aContactTypeList List of contact types
	 * @param aContactCategoryList List of contact categories
	 * @param aContactParticipantList List of contact participants
	 * @param aContactProtocolList List of contact protocols
	 * @return Filled TO
	 */
	public BCigdContactReportDataOTO fillContactReportDataOTO(
			BCigdContactReportDataOTO aContactReportDataOTO,
			BCiSessionUser aSessionUser,
			BCcContactEO aContactEO,
			List<BCiContactReportCommonItemOTO> aContactTypeList,
			List<BCiContactReportCommonItemOTO> aContactCategoryList,
			List<BCiContactReportContactParticipantOTO> aContactParticipantList,
			List<BCiContactReportContactProtocolItemOTO> aContactProtocolList) {

		BCcMandantEO mandantEO = aContactEO.getMandant();
		BCcCustomerEO customerEO = aContactEO.getCustomer();

		String currentUserName = aSessionUser.getUserDisplayName() + " ("
				+ BCsLocalizator.getText(aSessionUser.getCurrentUserRole().getLocalizationKey()) + ")";

		/* Basic data */

		aContactReportDataOTO.setMandantCode(mandantEO.getMandant().getItemCode());
		aContactReportDataOTO.setUserName(currentUserName);
		aContactReportDataOTO.setCustomerNameAndNumber(BCsCommonUtils.resolveCustomerNameAndNumber(
				customerEO.getCustomerName(),
				customerEO.getBusinessCustomerNumber()));

		/* Customer basic data */

		aContactReportDataOTO.setCustomerName(customerEO.getCustomerName());
		aContactReportDataOTO.setStreetAndNumber(BCsCommonUtils.resolveStreetAndNumber(customerEO.getStreet(), customerEO.getStreetNumber()));
		aContactReportDataOTO.setZipAndCity(BCsCommonUtils.resolveZipAndCity(customerEO.getZip(), customerEO.getCity()));
		aContactReportDataOTO.setPhone(customerEO.getPhone());

		/* Contact data */

		aContactReportDataOTO.setContactStartDate(aContactEO.getContactStartDate());
		aContactReportDataOTO.setContactEndDate(aContactEO.getContactEndDate());
		aContactReportDataOTO.setContactTypeList(aContactTypeList);
		aContactReportDataOTO.setContactCategoryList(aContactCategoryList);
		aContactReportDataOTO.setContactParticipantList(aContactParticipantList);
		aContactReportDataOTO.setContactProtocolList(aContactProtocolList);

		return aContactReportDataOTO;
	}

	/**
	 * Fills an offspring of {@link BCigdCommonContactReportDataOTO}.
	 *
	 * @param aCommonContactReportDataOTO common contact report data OTO
	 * @param aResponsibleUserEO responsible user EO
	 * @param aCustomerClassificationEO customer classification EO
	 * @param aIsDirectCustomerCare is direct customer care?
	 * @param aContactTypeList contact type list
	 * @param <R> type of the filled TO
	 * @return filled OTO
	 */
	public <R extends BCigdCommonContactReportDataOTO> R fillCommonContactReportDataOTO(
			R aCommonContactReportDataOTO,
			BCcUserEO aResponsibleUserEO,
			BCcCustomerClassificationEO aCustomerClassificationEO,
			Boolean aIsDirectCustomerCare,
			List<BCnContactType> aContactTypeList) {

		final String emptyText = BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL);

		String responsibleUserName = emptyText;
		if (aResponsibleUserEO != null) {
			responsibleUserName = BCsCommonUtils.resolveDisplayName(aResponsibleUserEO.getFirstName(), aResponsibleUserEO.getLastName());
		}

		String classificationName = emptyText;
		if (aCustomerClassificationEO != null) {
			classificationName = aCustomerClassificationEO.getCustomerClassificationName();
		}

		String contactTypeNamesString = StringUtils.EMPTY;
		if (aContactTypeList != null && aContactTypeList.size() > 0) {
			StringBuilder sb = new StringBuilder();
			for (BCnContactType contactType : aContactTypeList) {
				if (sb.length() > 0) {
					sb.append(", ");
				}
				sb.append(BCsLocalizator.getText(contactType.getLocalizationKey()));
			}
			contactTypeNamesString = sb.toString();
		}

		aCommonContactReportDataOTO.setCustomerClassificationName(classificationName);
		aCommonContactReportDataOTO.setContactTypeNamesString(contactTypeNamesString);
		aCommonContactReportDataOTO.setExportDate(BCsDateTimeUtils.createCurrentDate());
		aCommonContactReportDataOTO.setIsDirectCustomerCare(aIsDirectCustomerCare);
		aCommonContactReportDataOTO.setResponsibleUserName(responsibleUserName);

		return aCommonContactReportDataOTO;
	}

	/**
	 * Fills {@link BCigdCustomerContactReportItemOTO}.
	 *
	 * @param aCustomerContactReportItemOTO OTO to be filled
	 * @param aContactEO contact EO
	 * @return filled OTO
	 */
	public BCigdCustomerContactReportItemOTO fillCustomerContactReportItemOTO(
			BCigdCustomerContactReportItemOTO aCustomerContactReportItemOTO,
			BCcContactEO aContactEO) {

		BCcCustomerEO contactCustomer = aContactEO.getCustomer();
		StringBuilder sb = new StringBuilder();

		Collection<BCcContactParticipantEO> contactParticipantCollection = aContactEO.getContactParticipantCollection();
		for (BCcContactParticipantEO contactParticipantEO : contactParticipantCollection) {
			if (sb.length() > 0) {
				sb.append(", ");
			}
			if (contactParticipantEO.getDealerPerson() != null) {
				BCcDealerPersonEO dealerPerson = contactParticipantEO.getDealerPerson();
				sb.append(BCsCommonUtils.resolveDisplayName(dealerPerson.getFirstName(), dealerPerson.getLastName()));
			}
			if (contactParticipantEO.getCustomerPerson() != null) {
				BCcCustomerPersonEO customerPerson = contactParticipantEO.getCustomerPerson();
				sb.append(BCsCommonUtils.resolveDisplayName(customerPerson.getFirstName(), customerPerson.getLastName()));
			}
			if (contactParticipantEO.getContactPerson() != null) {
				BCcContactPersonEO contactPerson = contactParticipantEO.getContactPerson();
				sb.append(BCsCommonUtils.resolveDisplayName(contactPerson.getFirstName(), contactPerson.getLastName()));
			}
		}

		String contactParticipantString = sb.toString();

		Collection<BCcContactProtocolEO> contactProtocolCollection = aContactEO.getContactProtocolCollection();
		List<BCiContactProtocolItemOTO> contactProtocolList = new ArrayList<>(contactProtocolCollection.size());

		for (BCcContactProtocolEO contactProtocolEO : contactProtocolCollection) {
			BCigdContactProtocolItemOTO cpiOTO = new BCcgdContactProtocolItemOTO();
			cpiOTO.setContactProtocolId(contactProtocolEO.getContactProtocolId());
			cpiOTO.setDeadline(StringEscapeUtils.escapeHtml(contactProtocolEO.getDeadline()));
			cpiOTO.setDecision(StringEscapeUtils.escapeHtml(contactProtocolEO.getDecision()));
			cpiOTO.setDescription(StringEscapeUtils.escapeHtml(contactProtocolEO.getDescription()));
			cpiOTO.setKeyword(StringEscapeUtils.escapeHtml(contactProtocolEO.getKeyword()));
			cpiOTO.setResponsibility(StringEscapeUtils.escapeHtml(contactProtocolEO.getResponsibility()));
			contactProtocolList.add(cpiOTO);
		}

		aCustomerContactReportItemOTO.setContactId(aContactEO.getContactId());
		aCustomerContactReportItemOTO.setContactTypeName(BCsLocalizator.getText(aContactEO.getContactType().getLocalizationKey()));
		aCustomerContactReportItemOTO.setContactStateName(BCsLocalizator.getText(aContactEO.getContactState().getLocalizationKey()));
		aCustomerContactReportItemOTO.setContactCategoryName(aContactEO.getContactCategory().getContactCategoryName());
		aCustomerContactReportItemOTO.setContactStartDate(aContactEO.getContactStartDate());
		aCustomerContactReportItemOTO.setContactEndDate(aContactEO.getContactEndDate());
		aCustomerContactReportItemOTO.setResponsibleUserName(BCsCommonUtils.resolveDisplayName(
				aContactEO.getResponsibleUser().getFirstName(),
				aContactEO.getResponsibleUser().getLastName()));
		aCustomerContactReportItemOTO.setContactCreatedByUserName(BCsCommonUtils.resolveDisplayName(
				aContactEO.getContactCreatedBy().getFirstName(),
				aContactEO.getContactCreatedBy().getLastName()));
		aCustomerContactReportItemOTO.setContactCreatedAt(aContactEO.getContactCreatedAt());
		aCustomerContactReportItemOTO.setContactChangedAt(aContactEO.getChangeDate());
		aCustomerContactReportItemOTO.setContactParticipants(contactParticipantString);
		aCustomerContactReportItemOTO.setCustomerId(contactCustomer.getCustomerId());
		aCustomerContactReportItemOTO.setCustomerName(contactCustomer.getCustomerName());
		aCustomerContactReportItemOTO.setZip(contactCustomer.getZip());
		aCustomerContactReportItemOTO.setCity(contactCustomer.getCity());
		aCustomerContactReportItemOTO.setIsDirectCustomerCare(BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(contactCustomer.getCustomerCareType()));
		aCustomerContactReportItemOTO.setCustomerClassificationName(contactCustomer.getCustomerClassification() == null ? StringUtils.EMPTY
				: contactCustomer.getCustomerClassification().getCustomerClassificationName());
		aCustomerContactReportItemOTO.setCustomerTypeName(BCsLocalizator.getText(contactCustomer.getCustomerType().getLocalizationKey()));
		aCustomerContactReportItemOTO.setContactProtocolList(contactProtocolList);

		return aCustomerContactReportItemOTO;
	}

	/**
	 * Fills {@link BCigdCustomerContactReportDataOTO}
	 *
	 * @param aCustomerContactReportDataOTO OTO to fill
	 * @param aResponsibleUserEO responsible user EO
	 * @param aCustomerClassificationEO customer classification EO
	 * @param aIsDirectCustomerCare is direct customer care ?
	 * @param aContactTypeList contact type list
	 * @param aDateFrom start date
	 * @param aDateTo end date
	 * @param aCustomerContactReportItemList customer contact report item list
	 * @return filled OTO
	 */
	public BCigdCustomerContactReportDataOTO fillCustomerContactReportDataOTO(
			BCigdCustomerContactReportDataOTO aCustomerContactReportDataOTO,
			BCcUserEO aResponsibleUserEO,
			BCcCustomerClassificationEO aCustomerClassificationEO,
			Boolean aIsDirectCustomerCare,
			List<BCnContactType> aContactTypeList,
			Date aDateFrom,
			Date aDateTo,
			List<BCiCustomerContactReportItemOTO> aCustomerContactReportItemList) {

		BCigdCustomerContactReportDataOTO customerContactReportDataOTO = fillCommonContactReportDataOTO(
				aCustomerContactReportDataOTO,
				aResponsibleUserEO,
				aCustomerClassificationEO,
				aIsDirectCustomerCare,
				aContactTypeList);

		customerContactReportDataOTO.setDateFrom(aDateFrom);
		customerContactReportDataOTO.setDateTo(aDateTo);
		customerContactReportDataOTO.setTotal(aCustomerContactReportItemList.size());
		customerContactReportDataOTO.setReportItemList(aCustomerContactReportItemList);

		return customerContactReportDataOTO;
	}

	/**
	 * Fills {@link BCigdContactFrequencyReportItemOTO}
	 *
	 * @param aContactFrequencyReportItemOTO contact frequency report item OTO
	 * @param aUserName user name
	 * @param aMonthCountMap month count map (month property name -> contact count in said month)
	 * @param aMonthPropertyNameSet month property name set
	 * @return filled OTO
	 */
	public BCigdContactFrequencyReportItemOTO fillContactFrequencyReportItemOTO(
			BCigdContactFrequencyReportItemOTO aContactFrequencyReportItemOTO,
			String aUserName,
			Map<String, Integer> aMonthCountMap,
			Set<String> aMonthPropertyNameSet) {

		try {

			aContactFrequencyReportItemOTO.setResponsibleUserName(aUserName);

			int total = 0;
			for (String month : aMonthPropertyNameSet) {

				Integer count = aMonthCountMap.get(month);
				count = count == null ? 0 : count;

				PropertyUtils.setSimpleProperty(aContactFrequencyReportItemOTO, month, count);

				total += count;
			}

			aContactFrequencyReportItemOTO.setTotal(total);

		}
		catch (Exception e) {
			throw new BCxInvalidDataException(e);
		}

		return aContactFrequencyReportItemOTO;
	}

	/**
	 * Fills {@link BCigdContactFrequencyReportDataOTO}
	 *
	 * @param aContactFrequencyReportDataOTO OTO to fill
	 * @param aResponsibleUserEO responsible user EO
	 * @param aCustomerClassificationEO customer classification EO
	 * @param aIsDirectCustomerCare is direct customer care ?
	 * @param aContactTypeList contact type list
	 * @param aContactTargetType contact target type
	 * @param aYear year
	 * @param aContactFrequencyReportItemList contact frequency report item list
	 * @return filled OTO
	 */
	public BCigdContactFrequencyReportDataOTO fillContactFrequencyReportDataOTO(
			BCigdContactFrequencyReportDataOTO aContactFrequencyReportDataOTO,
			BCcUserEO aResponsibleUserEO,
			BCcCustomerClassificationEO aCustomerClassificationEO,
			Boolean aIsDirectCustomerCare,
			List<BCnContactType> aContactTypeList,
			BCnContactTargetType aContactTargetType,
			Integer aYear,
			List<BCiContactFrequencyReportItemOTO> aContactFrequencyReportItemList) {

		BCigdContactFrequencyReportDataOTO contactFrequencyReportDataOTO = fillCommonContactReportDataOTO(
				aContactFrequencyReportDataOTO,
				aResponsibleUserEO,
				aCustomerClassificationEO,
				aIsDirectCustomerCare,
				aContactTypeList);

		contactFrequencyReportDataOTO.setContactTargetTypeName(BCsLocalizator.getText(
				aContactTargetType == null ? BCrgPSAFSBundle.COMMON_ITEM_ALL
						: aContactTargetType.getLocalizationKey()));
		contactFrequencyReportDataOTO.setYear(aYear);
		contactFrequencyReportDataOTO.setReportItemList(aContactFrequencyReportItemList);

		return contactFrequencyReportDataOTO;
	}

	/**
	 * Fills {@link BCigdContactFrequencyReportItemOTO}
	 *
	 * @param aContactFrequencyPerCustomerReportItemOTO contact frequency report item OTO
	 * @param aCustomerEO customer EO
	 * @param aCustomerVehicleCount customer vehicle count
	 * @param aUserName responsible user name
	 * @param aQuarterContactCountMap quarter contact count map (quarter contact count property name
	 * 		-> contact count for said quarter)
	 * @param aQuarterCarBonusApplicationCountMap quarter car bonus application count map (quarter
	 * 		contact count property name -> car bonus application count for said quarter)
	 * @param aQuarterPropertyNameSet quarter contact count property name set
	 * @param aQuarterNameTranslateMap quarter name translate map (quarter contact count property name
	 * 		-> quarter car bonus application property name)
	 * @return filled OTO
	 */
	public BCigdContactFrequencyPerCustomerReportItemOTO fillContactFrequencyPerCustomerReportItemOTO(
			BCigdContactFrequencyPerCustomerReportItemOTO aContactFrequencyPerCustomerReportItemOTO,
			BCcCustomerEO aCustomerEO,
			Integer aCustomerVehicleCount,
			String aUserName,
			Map<String, Integer> aQuarterContactCountMap,
			Map<String, Integer> aQuarterCarBonusApplicationCountMap,
			Set<String> aQuarterPropertyNameSet,
			Map<String, String> aQuarterNameTranslateMap) {

		try {

			int totalContactCount = 0;
			int totalCbaCount = 0;

			for (String quarter : aQuarterPropertyNameSet) {

				Integer contactCount = aQuarterContactCountMap.get(quarter);
				contactCount = contactCount == null ? 0 : contactCount;
				PropertyUtils.setSimpleProperty(aContactFrequencyPerCustomerReportItemOTO, quarter, contactCount);

				Integer cbaCount = aQuarterCarBonusApplicationCountMap.get(quarter);
				cbaCount = cbaCount == null ? 0 : cbaCount;
				String quarterCbaName = aQuarterNameTranslateMap.get(quarter);
				PropertyUtils.setSimpleProperty(aContactFrequencyPerCustomerReportItemOTO, quarterCbaName, cbaCount);

				totalContactCount += contactCount;
				totalCbaCount += cbaCount;
			}

			BCcDealerEO dealerEO = aCustomerEO.getDealer();

			String customerClassificationName = StringUtils.EMPTY;
			BCcCustomerClassificationEO customerClassification = aCustomerEO.getCustomerClassification();
			if (customerClassification != null) {
				customerClassificationName = customerClassification.getCustomerClassificationName();
			}

			aContactFrequencyPerCustomerReportItemOTO.setBusinessCustomerNumber(aCustomerEO.getBusinessCustomerNumber());
			aContactFrequencyPerCustomerReportItemOTO.setCarBonusApplicationTotal(totalCbaCount);
			aContactFrequencyPerCustomerReportItemOTO.setCustomerClassificationName(customerClassificationName);
			aContactFrequencyPerCustomerReportItemOTO.setCustomerName(aCustomerEO.getCustomerName());
			aContactFrequencyPerCustomerReportItemOTO.setCustomerTypeName(BCsLocalizator.getText(aCustomerEO.getCustomerType().getLocalizationKey()));
			aContactFrequencyPerCustomerReportItemOTO.setDealerName(dealerEO.getDealerName());
			aContactFrequencyPerCustomerReportItemOTO.setDealerNumber(dealerEO.getDealerNumber());
			aContactFrequencyPerCustomerReportItemOTO.setIsDirectCustomerCare(BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(aCustomerEO.getCustomerCareType()));
			aContactFrequencyPerCustomerReportItemOTO.setDealerNumber(dealerEO.getDealerNumber());
			aContactFrequencyPerCustomerReportItemOTO.setResponsibleUserName(aUserName);
			aContactFrequencyPerCustomerReportItemOTO.setTotal(totalContactCount);
			aContactFrequencyPerCustomerReportItemOTO.setTotalVehicleCount(aCustomerVehicleCount);

		}
		catch (Exception e) {
			throw new BCxInvalidDataException(e);
		}

		return aContactFrequencyPerCustomerReportItemOTO;
	}

	/**
	 * Fills {@link BCigdContactFrequencyPerCustomerReportDataOTO}
	 *
	 * @param aContactFrequencyPerCustomerReportDataOTO OTO to fill
	 * @param aResponsibleUserEO responsible user EO
	 * @param aCustomerClassificationEO customer classification EO
	 * @param aIsDirectCustomerCare is direct customer care ?
	 * @param aContactTypeList contact type list
	 * @param aVehicleCount vehicle count
	 * @param aVehicleComparisonOperator vehicle count comparison operator
	 * @param aCarBonusApplicationCount car bonus application count
	 * @param aCarBonusApplicationComparisonOperator car bonus application count comparison operator
	 * @param aYear year
	 * @param aContactFrequencyPerCustomerReportItemList data list
	 * @return filled OTO
	 */
	public BCigdContactFrequencyPerCustomerReportDataOTO fillContactFrequencyPerCustomerReportDataOTO(
			BCigdContactFrequencyPerCustomerReportDataOTO aContactFrequencyPerCustomerReportDataOTO,
			BCcUserEO aResponsibleUserEO,
			BCcCustomerClassificationEO aCustomerClassificationEO,
			Boolean aIsDirectCustomerCare,
			List<BCnContactType> aContactTypeList,
			Integer aVehicleCount,
			BCnComparisonOperator aVehicleComparisonOperator,
			Integer aCarBonusApplicationCount,
			BCnComparisonOperator aCarBonusApplicationComparisonOperator,
			Integer aYear,
			List<BCiContactFrequencyPerCustomerReportItemOTO> aContactFrequencyPerCustomerReportItemList) {

		BCigdContactFrequencyPerCustomerReportDataOTO contactFrequencyPerCustomerReportDataOTO = fillCommonContactReportDataOTO(
				aContactFrequencyPerCustomerReportDataOTO,
				aResponsibleUserEO,
				aCustomerClassificationEO,
				aIsDirectCustomerCare,
				aContactTypeList);

		String emptyText = BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_ITEM_ALL);

		String vehicleCount;
		if (aVehicleCount == null) {
			vehicleCount = emptyText;
		}
		else {
			vehicleCount = BCsLocalizator.getText(aVehicleComparisonOperator.getLocalizationKey()) + " " + aVehicleCount.toString();
		}

		String cbaCount;
		if (aCarBonusApplicationCount == null) {
			cbaCount = emptyText;
		}
		else {
			cbaCount = BCsLocalizator.getText(aCarBonusApplicationComparisonOperator.getLocalizationKey()) + " "
					+ aCarBonusApplicationCount.toString();
		}

		contactFrequencyPerCustomerReportDataOTO.setVehicleCount(vehicleCount);
		contactFrequencyPerCustomerReportDataOTO.setCarBonusApplicationCount(cbaCount);
		contactFrequencyPerCustomerReportDataOTO.setYear(aYear);
		contactFrequencyPerCustomerReportDataOTO.setReportItemList(aContactFrequencyPerCustomerReportItemList);

		return contactFrequencyPerCustomerReportDataOTO;
	}
}
