package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiExternalC1stCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiExternalC1stCustomerPersonDataOTO;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerTrafficLightEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stImportProvider}
 * </p>
 * <p>
 * Description: Customer c1st import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2022 14:24
 */
@Service
public class BCcExternalC1stImportProvider extends BCcExternalCommonImportProvider implements BCiExternalC1stImportProvider {

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Override
	public BCcCustomerEO importCustomerData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiExternalC1stCustomerDataOTO aCustomerDataOTO) {
		updateCustomerData(aSessionUser, aCustomerEO, aCustomerDataOTO);
		return aCustomerEO;
	}

	@Override
	public BCcCustomerEO importNewCustomer(
			BCiSessionUser aSessionUser,
			BCcMarketEO aMarketEO,
			BCiExternalC1stCustomerDataOTO aCustomerDataOTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		String customerCode =  getBusinessCodeGeneratorProvider().generateCustomerCode(aMarketEO.getMarketId());

		BCnCustomerCareType customerCareType = resolveCustomerCareType(aSessionUser, aMarketEO);

		/* Create new customer EO */
		BCcCustomerEO newCustomerEO = new BCcCustomerEO();
		newCustomerEO.setMarket(aMarketEO);
		newCustomerEO.setCustomerCode(customerCode);
		newCustomerEO.setCustomerType(BCnCustomerType.PROSPECTIVE_CUSTOMER);
		newCustomerEO.setCustomerRelationType(BCnCustomerRelationType.NONE);
		newCustomerEO.setCustomerBuyPhaseState(BCnCustomerBuyPhaseState.WARM);
		newCustomerEO.setCustomerCareType(customerCareType);
		newCustomerEO.setLeaser(false);
		newCustomerEO.setLeaserType(null);
		newCustomerEO.setTcoCode(null);
		newCustomerEO.setCcbCode(null);

		updateCustomerData(aSessionUser, newCustomerEO, aCustomerDataOTO);

		BCcCustomerBusinessTypeEO customerBusinessTypeEO;
		BCcCustomerCategoryEO customerCategoryEO;
		BCcCustomerTrafficLightEO customerTrafficLightEO;
		if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			customerBusinessTypeEO = customerDAO.findCustomerBusinessType(
					BCnCustomerCareType.DEALER,
					BCsCommonDaoConsts.DEFAULT_DEALER_CUSTOMER_BUSINESS_TYPE_CODE);
			customerCategoryEO = customerDAO.findCustomerCategory(
					BCsCommonDaoConsts.DEFAULT_DEALER_CUSTOMER_CATEGORY_CODE);
			customerTrafficLightEO = customerDAO.findCustomerTrafficLight(
					aMarketEO.isInternationalMarket(),
					BCsCommonDaoConsts.DEFAULT_DEALER_CUSTOMER_TRAFFIC_LIGHT_CODE);
		}
		else if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			customerBusinessTypeEO = customerDAO.findCustomerBusinessType(
					BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
					BCsCommonDaoConsts.DEFAULT_KEY_ACCOUNT_MANAGER_CUSTOMER_BUSINESS_TYPE_CODE);
			customerCategoryEO = customerDAO.findCustomerCategory(
					BCsCommonDaoConsts.DEFAULT_KEY_ACCOUNT_MANAGER_CUSTOMER_CATEGORY_CODE);
			customerTrafficLightEO = customerDAO.findCustomerTrafficLight(
					aMarketEO.isInternationalMarket(),
					BCsCommonDaoConsts.DEFAULT_KEY_ACCOUNT_MANAGER_CUSTOMER_TRAFFIC_LIGHT_CODE);
		}
		else {
			throw new IllegalArgumentException("Invalid care type!");
		}

		newCustomerEO.setCustomerBusinessType(customerBusinessTypeEO);
		newCustomerEO.setCustomerCategory(customerCategoryEO);
		newCustomerEO.setCustomerTrafficLight(customerTrafficLightEO);

		return newCustomerEO;
	}

	private BCnCustomerCareType resolveCustomerCareType(BCiSessionUser aSessionUser, BCcMarketEO aMarketEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		for (BCcUserRoleEO userRoleEO : userEO.getUserRoleCollection()) {
			if (!BCsObjectUtils.objectsEqual(userRoleEO.getMarket(), aMarketEO)) {
				continue;
			}
			if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentUserRole(), userRoleEO.getUserRoleDefinition().getUserRole())) {
				continue;
			}

			if (userRoleEO.getMandant() != null) {
				return BCnCustomerCareType.DEALER;
			}
			BCnMandant mandant = userRoleEO.getUserRoleMarketRestrictionCollection().stream()
					.flatMap(e -> e.getUserRoleMarketMandantRestrictionCollection().stream())
					.map(e -> e.getMandant().getMandant()).findAny()
					.orElse(null);
			if (mandant != null) {
				return BCnCustomerCareType.DEALER;
			}
		}

		return BCnCustomerCareType.KEY_ACCOUNT_MANAGER;
	}

	private void updateCustomerData(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCiExternalC1stCustomerDataOTO aCustomerDataOTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcMarketEO marketEO = aCustomerEO.getMarket();

		BCcCountryEO countryEO;
		if (StringUtils.isEmpty(aCustomerDataOTO.getCountryIso2Code())) {
			countryEO = null;
		}
		else {
			countryEO = systemDAO.findCountryByIso2Code(aCustomerDataOTO.getCountryIso2Code());
		}

		if (countryEO == null) {
			countryEO = marketEO.getMarketCountryCollection().stream().map(BCcMarketCountryEO::getCountry).findFirst().orElse(null);
		}

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		BCcDataModificationContext modificationContext = createModificationContext(userEO);

		String[] streetAndNumber = BCsCommonUtils.normalizeStreetString(aCustomerDataOTO.getStreetAndNumber());
		String customerNationalIdent = normalizeCustomerNationalIdent(marketEO, aCustomerDataOTO.getCustomerNationalIdent());

		boolean customerNationalIdentChanged = updateValue(
				customerNationalIdent,
				aCustomerEO.getCustomerNationalIdent(),
				aCustomerEO::setCustomerNationalIdent,
				false);
		if (customerNationalIdentChanged && StringUtils.isNotEmpty(customerNationalIdent)) {
			BCcCustomerEO foundCustomerEO = customerDAO.findCustomerByNationalIdent(marketEO.getMarketId(), customerNationalIdent);
			if (foundCustomerEO != null && !BCsObjectUtils.objectsEqual(foundCustomerEO, aCustomerEO)) {

				throw localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.CORE_C1STPROVIDER_CUSTOMERALREADYEXISTS,
								customerNationalIdent),
						BCnMessageType.ERROR);
			}
		}

		String customerCommercialName = StringUtils.isNotEmpty(aCustomerDataOTO.getCustomerCommercialName())
				? aCustomerDataOTO.getCustomerCommercialName()
				: aCustomerDataOTO.getCustomerLegalName();

		boolean customerVatIdentChanged = updateValue(
				aCustomerDataOTO.getCustomerVatIdent(),
				aCustomerEO.getCustomerVatIdent(),
				aCustomerEO::setCustomerVatIdent,
				false);
		boolean customerChanged = updateValue(
				aCustomerDataOTO.getCustomerLegalName(),
				aCustomerEO.getCustomerLegalName(),
				aCustomerEO::setCustomerLegalName,
				customerVatIdentChanged || customerNationalIdentChanged);
		customerChanged = updateValue(
				customerCommercialName,
				aCustomerEO.getCustomerCommercialName(),
				aCustomerEO::setCustomerCommercialName,
				customerChanged);
		customerChanged = updateValue(
				aCustomerDataOTO.getWww(),
				aCustomerEO.getWww(),
				aCustomerEO::setWww,
				customerChanged);
		customerChanged = updateValue(
				aCustomerDataOTO.getEmail(),
				aCustomerEO.getEmail(),
				aCustomerEO::setEmail,
				customerChanged);
		customerChanged = updateValue(
				aCustomerDataOTO.getPhone(),
				aCustomerEO.getPhone(),
				aCustomerEO::setPhone,
				customerChanged);
		customerChanged = updateValue(
				aCustomerDataOTO.getFax(),
				aCustomerEO.getFax(),
				aCustomerEO::setFax,
				customerChanged);

		/* Address */

		customerChanged = updateValue(
				streetAndNumber[0],
				aCustomerEO.getStreet(),
				aCustomerEO::setStreet,
				customerChanged);
		customerChanged = updateValue(
				streetAndNumber.length > 1 ? streetAndNumber[1] : null,
				aCustomerEO.getStreetNumber(),
				aCustomerEO::setStreetNumber,
				customerChanged);
		customerChanged = updateValue(
				aCustomerDataOTO.getCity(),
				aCustomerEO.getCity(),
				aCustomerEO::setCity,
				customerChanged);
		customerChanged = updateValue(
				aCustomerDataOTO.getZip(),
				aCustomerEO.getZip(),
				aCustomerEO::setZip,
				customerChanged);
		customerChanged = updateValue(
				aCustomerDataOTO.getProvince(),
				aCustomerEO.getProvince(),
				aCustomerEO::setProvince,
				customerChanged);
		customerChanged = updateValue(
				countryEO,
				aCustomerEO.getCountry(),
				aCustomerEO::setCountry,
				customerChanged);

		if (aCustomerEO.getCustomerId() == null) {
			customerDAO.insertCustomer(aCustomerEO);
		}

		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(BCnExternalSystemType.C1ST.getItemCode());
		boolean updateCustomerPersons = updateCustomerPersons(
				modificationContext,
				aCustomerEO,
				externalSystemEO,
				aCustomerDataOTO.getCustomerPersonList());

		BCcExternalCustomerEO externalCustomerEO = findOrCreateExternalCustomer(
				aCustomerEO,
				aCustomerDataOTO.getExternalCustomerIdent(),
				externalSystemEO);

		if (customerChanged || updateCustomerPersons) {
			externalCustomerEO.setExternalDataChangedAt(BCsDateTimeUtils.createCurrentDate());

			if (customerVatIdentChanged) {
				customerCoreService.updateCustomerPaymentTerm(aSessionUser, aCustomerEO.getCustomerId());
			}

			externalSystemNotifier.notifyExternalSystem(
					BCnExternalSystemNotificationType.EXTERNAL_CUSTOMER_UPDATE,
					externalCustomerEO.getExternalCustomerId());
		}
	}

	private boolean updateCustomerPersons(
			BCcDataModificationContext aModificationContext,
			BCcCustomerEO aCustomerEO,
			BCcExternalSystemEO aExternalSystemEO,
			List<BCiExternalC1stCustomerPersonDataOTO> aCustomerPersonList) {

		Collection<BCcCustomerPersonEO> customerPersonCollection = aCustomerEO.getCustomerPersonCollection();
		Map<String, BCcExternalCustomerPersonEO> customerPersonMap = new HashMap<>();
		Set<BCcCustomerPersonEO> internalCustomerPersonSet = new HashSet<>();
		for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {
			BCcExternalCustomerPersonEO externalCustomerPersonEO = customerPersonEO.getExternalCustomerPersonCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(
							e.getExternalSystem(),
							aExternalSystemEO))
					.findAny()
					.orElse(null);
			if (externalCustomerPersonEO == null) {
				internalCustomerPersonSet.add(customerPersonEO);
			}
			else {
				customerPersonMap.put(externalCustomerPersonEO.getExternalDataIdent(), externalCustomerPersonEO);
			}
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcSalutationEO> salutationList = systemDAO.getSalutationList();
		Map<String, BCcSalutationEO> salutationMap = salutationList.stream()
				.collect(Collectors.toMap(BCcSalutationEO::getSalutationCode, e -> e));

		boolean customerPersonsDataChanged = false;

		for (BCiExternalC1stCustomerPersonDataOTO customerPersonDataOTO : aCustomerPersonList) {
			BCcExternalCustomerPersonEO externalCustomerPersonEO = customerPersonMap.remove(customerPersonDataOTO.getExternalPersonIdent());
			BCcCustomerPersonEO customerPersonEO =
					externalCustomerPersonEO != null ? externalCustomerPersonEO.getCustomerPerson() : new BCcCustomerPersonEO();
			customerPersonEO.setCustomer(aCustomerEO);

			boolean customerPersonChanged = updateValue(
					customerPersonDataOTO.isActive(),
					customerPersonEO.isActive(),
					customerPersonEO::setActive,
					false);
			customerPersonChanged = updateValue(
					customerPersonDataOTO.getTitle(),
					customerPersonEO.getTitle(),
					customerPersonEO::setTitle,
					customerPersonChanged);
			customerPersonChanged = updateValue(
					customerPersonDataOTO.getFirstName(),
					customerPersonEO.getFirstName(),
					customerPersonEO::setFirstName,
					customerPersonChanged);
			customerPersonChanged = updateValue(
					customerPersonDataOTO.getLastName(),
					customerPersonEO.getLastName(),
					customerPersonEO::setLastName,
					customerPersonChanged);
			customerPersonChanged = updateValue(
					salutationMap.get(customerPersonDataOTO.getSalutation()),
					customerPersonEO.getSalutation(),
					customerPersonEO::setSalutation,
					customerPersonChanged);
			customerPersonChanged = updateValue(
					customerPersonDataOTO.getJobName(),
					customerPersonEO.getJobName(),
					customerPersonEO::setJobName,
					customerPersonChanged);

			boolean emailChanged = updateValue(
					customerPersonDataOTO.getEmail(),
					customerPersonEO.getEmail(),
					customerPersonEO::setEmail,
					false);
			customerPersonChanged = updateValue(
					StringUtils.isEmpty(customerPersonDataOTO.getEmail()) ? BCnNoEmailReason.NO_EMAIL_WAS_GIVEN : null,
					customerPersonEO.getNoEmailReason(),
					customerPersonEO::setNoEmailReason,
					customerPersonChanged || emailChanged);
			customerPersonChanged = updateValue(
					StringUtils.isEmpty(customerPersonDataOTO.getEmail()) ? null : BCnEmailSupportType.NO_CONSENT,
					customerPersonEO.getEmailSupportType(),
					customerPersonEO::setEmailSupportType,
					customerPersonChanged);

			customerPersonChanged = updateValue(
					customerPersonDataOTO.getMobile(),
					customerPersonEO.getMobile(),
					customerPersonEO::setMobile,
					customerPersonChanged);
			customerPersonChanged = updateValue(
					customerPersonDataOTO.getPrivatePhone(),
					customerPersonEO.getPrivatePhone(),
					customerPersonEO::setPrivatePhone,
					customerPersonChanged);

			String[] streetAndNumber = BCsCommonUtils.normalizeStreetString(customerPersonDataOTO.getStreetAndNumber());

			customerPersonChanged = updateValue(
					streetAndNumber[0],
					customerPersonEO.getStreet(),
					customerPersonEO::setStreet,
					customerPersonChanged);
			customerPersonChanged = updateValue(
					streetAndNumber.length > 1 ? streetAndNumber[1] : null,
					customerPersonEO.getStreetNumber(),
					customerPersonEO::setStreetNumber,
					customerPersonChanged);
			customerPersonChanged = updateValue(
					customerPersonDataOTO.getCity(),
					customerPersonEO.getCity(),
					customerPersonEO::setCity,
					customerPersonChanged);
			customerPersonChanged = updateValue(
					customerPersonDataOTO.getZip(),
					customerPersonEO.getZip(),
					customerPersonEO::setZip,
					customerPersonChanged);

			if (emailChanged) {
				customerPersonEO.setEmailChangedBy(aModificationContext.getModificationUser());
				customerPersonEO.setEmailChangedAt(aModificationContext.getModificationDate());
			}

			/* HPTASK simon.kohout 20.09.2022 15:09 province/country? */

			if (customerPersonEO.getCustomerPersonId() == null) {
				BCcConsentToPersonalDataProcessingEO defaultConsentToPersonalDataProcessingEO = createDefaultConsentToPersonalDataProcessing(
						aModificationContext,
						customerPersonEO);
				customerDAO.insertCustomerPerson(customerPersonEO, defaultConsentToPersonalDataProcessingEO, customerPersonDataOTO.isMain());
			}
			else if (!BCsObjectUtils.objectsEqual(customerPersonEO.isMain(), customerPersonDataOTO.isMain())) {
				customerDAO.updateCustomerPerson(customerPersonEO, null, customerPersonDataOTO.isMain());
			}

			if (externalCustomerPersonEO == null) {
				externalCustomerPersonEO = new BCcExternalCustomerPersonEO();
				externalCustomerPersonEO.setCustomerPerson(customerPersonEO);
				externalCustomerPersonEO.setExternalDataIdent(customerPersonDataOTO.getExternalPersonIdent());
				externalCustomerPersonEO.setExternalSystem(aExternalSystemEO);
				externalCustomerPersonEO.setExternalDataChangedAt(aModificationContext.getModificationDate());

				customerDAO.insertExternalCustomerPerson(externalCustomerPersonEO);
			}
			else if (customerPersonChanged) {
				externalCustomerPersonEO.setExternalDataChangedAt(aModificationContext.getModificationDate());
			}
			customerPersonsDataChanged = customerPersonsDataChanged || customerPersonChanged;
		}

		if (!customerPersonMap.isEmpty() || !internalCustomerPersonSet.isEmpty()) {
			customerPersonsDataChanged = true;
		}

		customerPersonMap.values().forEach(e -> customerDAO.deleteCustomerPerson(e.getCustomerPerson()));
		internalCustomerPersonSet.forEach(customerDAO::deleteCustomerPerson);

		return customerPersonsDataChanged;
	}

	private BCcConsentToPersonalDataProcessingEO createDefaultConsentToPersonalDataProcessing(
			BCcDataModificationContext aModificationContext,
			BCcCustomerPersonEO aCustomerPersonEO) {

		BCcConsentToPersonalDataProcessingEO consentToPersonalDataProcessingEO = new BCcConsentToPersonalDataProcessingEO();
		consentToPersonalDataProcessingEO.setCustomerPerson(aCustomerPersonEO);
		consentToPersonalDataProcessingEO.setConsentGiven(true);
		consentToPersonalDataProcessingEO.setConsentChangedBy(aModificationContext.getModificationUser());
		consentToPersonalDataProcessingEO.setConsentChangedAt(aModificationContext.getModificationDate());
		consentToPersonalDataProcessingEO.setPhoneNotAllowed(true);
		consentToPersonalDataProcessingEO.setMobileNotAllowed(true);
		consentToPersonalDataProcessingEO.setEmailNotAllowed(true);
		consentToPersonalDataProcessingEO.setPostNotAllowed(true);
		consentToPersonalDataProcessingEO.setUndeliverableAddress(false);
		consentToPersonalDataProcessingEO.setMarketResearchNotAllowed(false);
		consentToPersonalDataProcessingEO.setIncorrectAddress(false);
		consentToPersonalDataProcessingEO.setCustomerPersonDeceased(false);

		return consentToPersonalDataProcessingEO;
	}

	private BCcExternalCustomerEO findOrCreateExternalCustomer(
			BCcCustomerEO aCustomerEO,
			String aExternalDataIdent,
			BCcExternalSystemEO aExternalSystemEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcExternalCustomerEO externalCustomerEO = customerDAO.findExternalCustomer(
				aCustomerEO.getCustomerId(),
				null,
				aExternalSystemEO.getExternalSystemCode());

		if (externalCustomerEO != null) {
			if (externalCustomerEO.getExternalDataIdent() == null) {
				externalCustomerEO.setExternalDataIdent(aExternalDataIdent);
			}
			else if (!BCsObjectUtils.objectsEqual(externalCustomerEO.getExternalDataIdent(), aExternalDataIdent)) {
				throw localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.CORE_C1STPROVIDER_EXTERNALCUSTOMERALREADYEXISTS,
								aCustomerEO.getCustomerCode(),
								externalCustomerEO.getExternalDataIdent(),
								aExternalDataIdent),
						BCnMessageType.ERROR);
			}

			return externalCustomerEO;
		}

		externalCustomerEO = new BCcExternalCustomerEO();
		externalCustomerEO.setCustomer(aCustomerEO);
		externalCustomerEO.setExternalSystem(aExternalSystemEO);
		externalCustomerEO.setMarketMandant(null);
		externalCustomerEO.setExternalDataIdent(aExternalDataIdent);
		externalCustomerEO.setExternalDataChangedAt(BCsDateTimeUtils.createCurrentDate());

		customerDAO.insertExternalCustomer(externalCustomerEO);
		return externalCustomerEO;
	}

	@Override
	public String normalizeCustomerNationalIdent(BCcMarketEO aMarketEO, String aCustomerNationalIdent) {
		if (StringUtils.isEmpty(aCustomerNationalIdent)) {
			return null;
		}

		if (StringUtils.equals(BCsCommonConsts.FRANCE_MARKET_CODE, aMarketEO.getMarketCode())) {
			return StringUtils.substring(aCustomerNationalIdent, 0, 9);
		}
		else {
			return aCustomerNationalIdent;
		}
	}

}