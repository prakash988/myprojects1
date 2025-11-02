package com.bcpraha.prj.psafs.bl.facade.contact;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactProtocolItemTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCigdContactProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCiNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactParticipantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdContactPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCigdNewContactForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.contact.BCnContactParticipantType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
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
	 * Fills {@link BCiContactInfoOTO}
	 *
	 * @param aContactInfoOTO TO to fill
	 * @param aContactEO Source data
	 * @param aContactChangedByUserEO contact changed by user EO
	 * @param aOwnerInfo owner info
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @return Filled TO
	 */
	public BCigdContactInfoOTO fillContactInfoOTO(
			BCigdContactInfoOTO aContactInfoOTO,
			BCcContactEO aContactEO,
			BCcUserEO aContactChangedByUserEO,
			String aOwnerInfo,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		Object contactNumber = new BCcEntityDependentDataId(aContactEO.getContactId()).getDataIdValue();
		BCnContactTargetType contactTargetType = aContactEO.getContactTargetType();

		BCcDealerEO dealerEO = aContactEO.getDealer();
		BCcCustomerEO customerEO = aContactEO.getCustomer();

		BCcMarketEO marketEO;
		BCcMandantEO mandantEO;
		String streetAndNumber;
		String zipAndCity;
		String phone;
		String fax;

		BCcUserEO contactResponsibleUserEO = aContactEO.getResponsibleUser();
		BCiKeyValueOTO<BCcDataId, String> contactResponsibleUserOTO = createUserOTO(contactResponsibleUserEO);

		if (BCnContactTargetType.DEALER.equals(contactTargetType)) {
			marketEO = dealerEO.getMarket();
			mandantEO = dealerEO.getMandant();
			streetAndNumber = BCsCommonUtils.resolveStreetAndNumber(dealerEO.getStreet(), dealerEO.getStreetNumber());
			zipAndCity = BCsCommonUtils.resolveZipAndCity(dealerEO.getZip(), dealerEO.getCity());
			phone = dealerEO.getPhone();
			fax = dealerEO.getFax();
		}
		else if (BCnContactTargetType.CUSTOMER.equals(contactTargetType)) {
			marketEO = customerEO.getMarket();
			mandantEO = null;
			streetAndNumber = BCsCommonUtils.resolveStreetAndNumber(customerEO.getStreet(), customerEO.getStreetNumber());
			zipAndCity = BCsCommonUtils.resolveZipAndCity(customerEO.getZip(), customerEO.getCity());
			phone = customerEO.getPhone();
			fax = customerEO.getFax();
		}
		else {
			marketEO = null;
			mandantEO = null;
			streetAndNumber = null;
			zipAndCity = null;
			phone = null;
			fax = null;
		}

		fillMarketMandantContextAwareOTO(
				aContactInfoOTO,
				marketEO,
				mandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		if (mandantEO == null) {
			BCcgdMandantKeyValueOTO mandantKeyValueOTO = new BCcgdMandantKeyValueOTO();
			fillKeyValueOTO(mandantKeyValueOTO, null, null);
			mandantKeyValueOTO.setMandantCode(null);

			aContactInfoOTO.setMandant(mandantKeyValueOTO);
		}

		BCiKeyValueOTO<BCcDataId, String> contactCategoryOTO = createLibraryItemOTO(aContactEO.getContactCategory());

		aContactInfoOTO.setContactId(aContactEO.getContactId());
		aContactInfoOTO.setContactNumber(String.valueOf(contactNumber));
		aContactInfoOTO.setContactTargetType(contactTargetType);

		aContactInfoOTO.setDealerId(dealerEO == null ? null : dealerEO.getDealerId());
		aContactInfoOTO.setDealerName(dealerEO == null ? null : dealerEO.getDealerName());

		aContactInfoOTO.setCustomerId(customerEO == null ? null : customerEO.getCustomerId());
		aContactInfoOTO.setCustomerCode(customerEO == null ? null : customerEO.getCustomerCode());
		aContactInfoOTO.setCustomerNationalIdent(customerEO == null ? null : customerEO.getCustomerNationalIdent());
		aContactInfoOTO.setCustomerLegalName(customerEO == null ? null : customerEO.getCustomerLegalName());
		aContactInfoOTO.setCustomerType(customerEO == null ? null : customerEO.getCustomerType());

		aContactInfoOTO.setOwnerInfo(aOwnerInfo);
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
	 * @param aOwnerInfo owner info
	 * @param aContactParticipantList The list of contact participants
	 * @param aContactProtocolList The list of contact protocols
	 * @param aContactDocumentList The list of contact documents
	 * @param aContactModificationPermissionLevel Permission level
	 * @param aPlannedContactClosingPermissionLevel Permission level
	 * @param aContactDeletionPermissionLevel Permission level
	 * @param aCustomerViewingPermissionLevel Permission level
	 * @param aCustomerOrDealerPersonCreationPermissionLevel Permission level
	 * @param aCustomerOrDealerPersonsModificationPermissionLevel Permission level
	 * @param aContactPersonCreationPermissionLevel Permission level
	 * @param aIsConfidentialShowingPermissionLevel Permission level
	 * @param aContactParticipantListViewingPermissionLevel Permission level
	 * @param aContactProtocolListViewingPermissionLevel Permission level
	 * @param aContactDocumentListViewingPermissionLevel Permission level
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdContactDetailOTO fillContactDetailOTO(
			BCigdContactDetailOTO aContactDetailOTO,
			BCcContactEO aContactEO,
			BCcUserEO aContactChangedByUserEO,
			String aOwnerInfo,
			List<BCiContactParticipantOTO> aContactParticipantList,
			List<BCiContactProtocolItemOTO> aContactProtocolList,
			List<BCiDataDocumentItemOTO> aContactDocumentList,
			BCnPermissionLevel aContactModificationPermissionLevel,
			BCnPermissionLevel aPlannedContactClosingPermissionLevel,
			BCnPermissionLevel aContactDeletionPermissionLevel,
			BCnPermissionLevel aCustomerViewingPermissionLevel,
			BCnPermissionLevel aCustomerOrDealerPersonCreationPermissionLevel,
			BCnPermissionLevel aCustomerOrDealerPersonsModificationPermissionLevel,
			BCnPermissionLevel aContactPersonCreationPermissionLevel,
			BCnPermissionLevel aIsConfidentialShowingPermissionLevel,
			BCnPermissionLevel aContactParticipantListViewingPermissionLevel,
			BCnPermissionLevel aContactProtocolListViewingPermissionLevel,
			BCnPermissionLevel aContactDocumentListViewingPermissionLevel,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		fillContactInfoOTO(
				aContactDetailOTO,
				aContactEO,
				aContactChangedByUserEO,
				aOwnerInfo,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		aContactDetailOTO.setContactParticipantList(aContactParticipantList);
		aContactDetailOTO.setContactProtocolList(aContactProtocolList);
		aContactDetailOTO.setContactDocumentList(aContactDocumentList);

		aContactDetailOTO.setContactModificationPermissionLevel(aContactModificationPermissionLevel);
		aContactDetailOTO.setPlannedContactClosingPermissionLevel(aPlannedContactClosingPermissionLevel);
		aContactDetailOTO.setContactDeletionPermissionLevel(aContactDeletionPermissionLevel);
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
					BCsCommonUtils.resolveCustomerNameAndNumber(aCustomerEO.getCustomerLegalName(), aCustomerEO.getCustomerCode()));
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
					BCsCommonUtils.resolveCustomerNameAndNumber(customerEO.getCustomerLegalName(), customerEO.getCustomerCode()));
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
	 * Fills {@link BCiContactModificationResultOTO}
	 *
	 * @param aContactModificationResultOTO TO to fill
	 * @param aNewContactParticipantIdList new contact participants ids
	 * @param aNewContactProtocolIdList new contact protocols ids
	 * @param aNewContactDocumentIdList new contact document ids
	 * @return Filled TO
	 */
	public BCigdContactModificationResultOTO fillContactModificationResultOTO(
			BCigdContactModificationResultOTO aContactModificationResultOTO,
			List<BCcDataId> aNewContactParticipantIdList,
			List<BCcDataId> aNewContactProtocolIdList,
			List<BCcDataId> aNewContactDocumentIdList) {

		aContactModificationResultOTO.setNewContactParticipantIdList(aNewContactParticipantIdList);
		aContactModificationResultOTO.setNewContactProtocolIdList(aNewContactProtocolIdList);
		aContactModificationResultOTO.setNewContactDocumentIdList(aNewContactDocumentIdList);

		return aContactModificationResultOTO;
	}
}
