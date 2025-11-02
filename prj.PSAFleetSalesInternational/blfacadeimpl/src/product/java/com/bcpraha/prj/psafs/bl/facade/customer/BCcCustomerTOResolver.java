package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdGroupedKeyValueOTO;
import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCcgdCustomerPersonReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCcgdCustomerProtocolReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCcgdCustomerReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCcgdCustomerSubsidiaryReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCcgdCustomerSubsidiaryReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerPersonReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerProtocolReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerSubsidiaryReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerSubsidiaryReportItemOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDvlaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerTOResolver}
 * </p>
 * <p>
 * Description: Customer TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 163 $
 * @date 19.3.2013 22:07:30
 */
@Service
public class BCcCustomerTOResolver extends BCcCommonTOResolver implements BCiCustomerTOResolver {

	@Autowired
	private BCcCustomerTOHelper customerTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Override
	public List<BCiCustomerKeyValueOTO> findCustomers(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCiMarketCondition aMarketCondition,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerCareType aCustomerCareType,
			Collection<BCcDataId> aMasterCustomerRelationIdCollection,
			Collection<BCcDataId> aCustomerLeaserIdCollection,
			Collection<BCcDataId> aLeaserCustomerIdCollection,
			Boolean aIsLeaser,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aExcludedCustomerIds,
			String aSearchPattern,
			boolean aWriteableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				aSessionUser,
				aWriteableAccess);

		BCnCustomerCareType customerCareType;
		if (customerSecurityCondition.getCustomerCareType() != null && aCustomerCareType != null) {
			if (!BCsObjectUtils.objectsEqual(customerSecurityCondition.getCustomerCareType(), aCustomerCareType)) {
				return Collections.emptyList();
			}
			customerCareType = aCustomerCareType;
		}
		else if (aCustomerCareType != null) {
			customerCareType = aCustomerCareType;
		}
		else {
			customerCareType = customerSecurityCondition.getCustomerCareType();
		}

		List<BCcCustomerEO> recordList = customerDAO.getCustomerList(
				aMarketCondition != null ? aMarketCondition : customerSecurityCondition.getMarketCondition(),
				aMarketId,
				customerSecurityCondition.getCustomerProtocolCondition(),
				aExcludedCustomerIds,
				customerCareType,
				aCustomerTypes,
				aMasterCustomerRelationIdCollection,
				aCustomerLeaserIdCollection,
				aLeaserCustomerIdCollection,
				aIsLeaser,
				aCustomerRelationTypes,
				null,
				null,
				null,
				null,
				null,
				aSearchPattern,
				1000);

		List<BCiCustomerKeyValueOTO> customerList = new ArrayList<>();
		for (BCcCustomerEO customerEO : recordList) {

			BCiCustomerKeyValueOTO keyValueOTO = customerTOHelper.fillCustomerKeyValueOTO(new BCcgdCustomerKeyValueOTO(), customerEO);

			customerList.add(keyValueOTO);
		}

		return customerList;
	}

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> findCustomerPersons(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			String aSearchPattern,
			boolean aWriteableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCiGeneralMarketSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				aSessionUser,
				aWriteableAccess);

		List<BCcCustomerPersonEO> recordList = customerDAO.resolveCustomerPersonList(
				customerSecurityCondition.getMarketCondition(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> customerPersonList = new ArrayList<>();
		for (BCcCustomerPersonEO customerPersonEO : recordList) {

			BCcCustomerEO customerEO = customerPersonEO.getCustomer();

			String customerPersonValue = customerEO.getCustomerLegalName() + ", "
					+ BCsCommonUtils.resolveDisplayName(customerPersonEO.getFirstName(), customerPersonEO.getLastName());

			BCiKeyValueOTO<BCcDataId, String> keyValueOTO = customerTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					customerPersonEO.getCustomerPersonId(),
					customerPersonValue);

			customerPersonList.add(keyValueOTO);
		}

		return customerPersonList;
	}

	@Override
	public BCcConsentToPersonalDataProcessingEO createDefaultConsentToPersonalDataProcessing(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcUserEO aUserEO,
			Date aCurrentDate) {

		BCcConsentToPersonalDataProcessingEO consentToPersonalDataProcessingEO = new BCcConsentToPersonalDataProcessingEO();
		consentToPersonalDataProcessingEO.setCustomerPerson(aCustomerPersonEO);
		consentToPersonalDataProcessingEO.setConsentGiven(true);
		consentToPersonalDataProcessingEO.setConsentChangedBy(aUserEO);
		consentToPersonalDataProcessingEO.setConsentChangedAt(aCurrentDate);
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

	@Override
	public List<BCiGroupedKeyValueOTO<BCcDataId, String>> getCustomerBranchList(BCcDataId aMarketId, Boolean aActive) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerBranchEO> customerBranchList = customerDAO.getCustomerBranchList(aMarketId, aActive, null, null, null);
		List<BCiGroupedKeyValueOTO<BCcDataId, String>> keyValueList = new ArrayList<>();
		for (BCcCustomerBranchEO customerBranchEO : customerBranchList) {
			BCiGroupedKeyValueOTO<BCcDataId, String> keyValueOTO = customerTOHelper.fillGroupedKeyValueOTO(
					new BCcgdGroupedKeyValueOTO<>(),
					customerBranchEO.getCustomerBranchGroup().getCustomerBranchGroupName(),
					customerBranchEO.getCustomerBranchId(),
					customerBranchEO.getCustomerBranchName());
			keyValueList.add(keyValueOTO);
		}

		return keyValueList;
	}

	@Override
	public BCcUserEO findResponsibleKamUser(BCcCustomerEO aCustomerEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcDataId userId = customerCoreService.findResponsibleKamUser(aCustomerEO.getCustomerId());
		if (userId == null) {
			return null;
		}

		BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);
		return userEO;
	}

	@Override
	public BCcUserEO findResponsibleZoneManagerUser(BCcDataId aMandantId, BCcCustomerEO aCustomerEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcDataId userId = customerCoreService.findResponsibleZoneManagerUser(aCustomerEO.getCustomerId(), aMandantId);
		if (userId == null) {
			return null;
		}

		BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);
		return userEO;
	}

	@Override
	public BCcUserEO resolveCustomerOwner(BCcDataId aMandantId, BCcCustomerEO aCustomerEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcDataId userId = customerCoreService.resolveCustomerOwner(aCustomerEO.getCustomerId(), aMandantId);

		if (userId == null) {
			return null;
		}

		BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);
		return userEO;
	}

	@Override
	public String resolveOwnerInfo(BCcCustomerEO aCustomerEO, boolean aIncludeAreaInfo, boolean aIncludeUserRole) {

		String ownerInfo;
		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			BCcUserEO userEO = findResponsibleKamUser(aCustomerEO);
			BCcMarketEO marketEO = aCustomerEO.getMarket();
			String displayName = null;
			if (userEO != null) {
				BCnUserRole userRole;
				if (aIncludeUserRole) {
					userRole = systemTOResolver.getKamDistrictResponsibleUserRelevantUserRole(userEO.getUserRoleCollection(), marketEO);
				}
				else {
					userRole = null;
				}
				displayName = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName(), userRole);
			}
			ownerInfo = displayName;
		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			ownerInfo = aCustomerEO.getCustomerSalesAreaCollection().stream().map(e -> {
				BCcMarketMandantEO marketMandantEO = e.getMarketMandant();

				BCcUserEO userEO = findResponsibleZoneManagerUser(marketMandantEO.getMandantId(), aCustomerEO);
				if (userEO != null) {
					BCnUserRole userRole;
					if (aIncludeUserRole) {
						userRole = systemTOResolver.getSalesAreaResponsibleUserRelevantUserRole(
								userEO.getUserRoleCollection(),
								marketMandantEO.getMarket());
					}
					else {
						userRole = null;
					}
					String displayName = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName(), userRole);
					String info = marketMandantEO.getMandant().getMandantCode() + ": " + displayName;
					return aIncludeAreaInfo ? info + "(" + e.getFinalSalesArea().getSalesAreaName() + ")" : info;
				}
				return null;

			}).filter(Objects::nonNull).collect(Collectors.joining(","));

		}
		else {
			throw new IllegalArgumentException("Unsuported care type!");
		}

		return ownerInfo;
	}

	@Override
	public String resolveOwnerAreaInfo(BCcCustomerEO aCustomerEO) {

		String ownerAreaInfo;
		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			ownerAreaInfo = aCustomerEO.getFinalKamDistrict() != null ? aCustomerEO.getFinalKamDistrict().getKamDistrictName() : null;
		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			ownerAreaInfo = aCustomerEO.getCustomerSalesAreaCollection().stream()
					.filter(e -> e.getFinalSalesArea() != null)
					.map(e -> {
						BCcMandantEO mandantEO = e.getMarketMandant().getMandant();
						return mandantEO.getMandantCode() + ": " + e.getFinalSalesArea().getSalesAreaName();

					}).collect(Collectors.joining(","));

		}
		else {
			throw new IllegalArgumentException("Unsuported care type!");
		}

		return ownerAreaInfo;
	}

	@Override
	public boolean updateCustomerCareType(
			BCcCustomerEO aCustomerEO,
			BCnCustomerCareType aCustomerCareType,
			Date aProtocolValidUntil,
			BCcCustomerOriginEO aCustomerOriginEO,
			BCcCustomerBusinessTypeEO aCustomerBusinessTypeEO,
			Consumer<BCcCustomerEO> aCustomerAreaAssignmentUpdater,
			BiConsumer<BCcProtocolEO, Date> aProtocolTerminator) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCnCustomerCareType originalCustomerCategory = aCustomerEO.getCustomerCareType();
		if (BCsObjectUtils.objectsEqual(aCustomerCareType, originalCustomerCategory)) {
			return false;
		}

		boolean isLeaser = aCustomerEO.isLeaser();
		BCnCustomerLeaserType leaserType = aCustomerEO.getLeaserType();
		String tcoCode = aCustomerEO.getTcoCode();
		if (aCustomerBusinessTypeEO == null) {
			isLeaser = false;
			leaserType = null;
			tcoCode = null;
		}
		else if (aCustomerBusinessTypeEO.isLeaser() && !isLeaser) {
			isLeaser = true;
			leaserType = BCnCustomerLeaserType.EXTERNAL;
		}

		Date validUntil = normalizeValidUntil(aProtocolValidUntil);
		Date minimalValidUntil = resolveMinimalProtocolValidUntilForCustomerCareTypeModification();
		if (validUntil.before(minimalValidUntil)) {
			throw new IllegalArgumentException("Invalid valid until!");
		}

		validateCustomerBusinessType(aCustomerBusinessTypeEO, aCustomerEO.getMarket(), aCustomerCareType);
		validateCustomerOrigin(aCustomerOriginEO, aCustomerEO.getMarket(), aCustomerCareType);
		validateCustomerLeaser(aCustomerBusinessTypeEO, isLeaser, leaserType, tcoCode);

		/* Data update */
		aCustomerEO.setCustomerCareType(aCustomerCareType);
		aCustomerEO.setCustomerBusinessType(aCustomerBusinessTypeEO);
		aCustomerEO.setCustomerOrigin(aCustomerOriginEO);
		aCustomerEO.setLeaser(isLeaser);
		aCustomerEO.setLeaserType(leaserType);
		aCustomerEO.setTcoCode(tcoCode);

		aCustomerAreaAssignmentUpdater.accept(aCustomerEO);

		if (!BCnCustomerCareType.DEALER.equals(aCustomerCareType)) {
			List<BCcCustomerSalesAreaEO> customerSalesAreaList = new ArrayList<>(aCustomerEO.getCustomerSalesAreaCollection());
			customerSalesAreaList.forEach(customerDAO::deleteCustomerSalesArea);
		}
		if (!BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(aCustomerCareType)) {
			aCustomerEO.setKamDistrict(null);
			aCustomerEO.setPreferredKamDistrict(null);
			aCustomerEO.setCustomerClassification(null);
		}

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				null,
				null,
				aCustomerEO.getCustomerId(),
				null,
				false,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCcDateRange.of(validUntil, null),
				null,
				null,
				originalCustomerCategory.getProtocolLevel(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCnProtocolState.getOpenStates());

		for (BCcProtocolEO protocolEO : protocolList) {
			aProtocolTerminator.accept(protocolEO, validUntil);
		}

		customerCoreService.updateCustomerType(aCustomerEO.getCustomerId(), false, true);
		customerCoreService.updateCustomerResponsibleUsers(aCustomerEO.getCustomerId());

		externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.CUSTOMER_UPDATE, aCustomerEO.getCustomerId());

		return true;
	}

	@Override
	public Date resolveMinimalProtocolValidUntilForCustomerCareTypeModification() {
		return normalizeValidUntil(BCsDateTimeUtils.createCurrentDate());
	}

	@Override
	public void validateCustomerBusinessType(
			BCcCustomerBusinessTypeEO aCustomerBusinessTypeEO,
			BCcMarketEO aMarketEO,
			BCnCustomerCareType aCustomerCareType) {

		if (aCustomerBusinessTypeEO == null) {
			return;
		}

		if (aCustomerBusinessTypeEO.isInternational() != aMarketEO.isInternationalMarket()) {
			throw new BCxInvalidDataException(
					"Invalid customer business type [" + aCustomerBusinessTypeEO.getCustomerBusinessTypeName()
							+ "], it must be " + (aMarketEO.isInternationalMarket() ? "international" : "national") + "!");
		}

		if (!BCsObjectUtils.objectsEqual(aCustomerBusinessTypeEO.getCustomerCareType(), aCustomerCareType)) {
			throw new BCxInvalidDataException(
					"Invalid customer business type [" + aCustomerBusinessTypeEO.getCustomerBusinessTypeName()
							+ "]. It doesn't belong to the market [" + aCustomerCareType.getName() + "]!");
		}
	}

	@Override
	public void validateCustomerOrigin(
			BCcCustomerOriginEO aNewCustomerOriginEO,
			BCcMarketEO aMarketEO,
			BCnCustomerCareType aCustomerCareType) {
		if (aNewCustomerOriginEO == null) {
			return;
		}

		BCcCustomerOriginGroupEO customerOriginGroupEO = aNewCustomerOriginEO.getCustomerOriginGroup();
		if (!BCsObjectUtils.objectsEqual(customerOriginGroupEO.getMarket(), aMarketEO)) {
			throw new BCxInvalidDataException("Invalid customer origin [" + aNewCustomerOriginEO.getCustomerOriginName()
					+ "]. It doesn't belong to the market [" + aMarketEO.getMarketName() + "]!");
		}

		if (!BCsObjectUtils.objectsEqual(
				customerOriginGroupEO.getCustomerCareType(),
				aCustomerCareType)) {
			throw new BCxInvalidDataException("Invalid customer care type [" + aNewCustomerOriginEO.getCustomerOriginName()
					+ "]. It doesn't have required care type [" + aCustomerCareType + "]!");
		}
	}

	@Override
	public void validateCustomerLeaser(
			BCcCustomerBusinessTypeEO aCustomerBusinessTypeEO,
			boolean aLeaser,
			BCnCustomerLeaserType aLeaserType,
			String aTcoCode) {

		if (aTcoCode != null && !aLeaser) {
			throw new IllegalArgumentException("TCO code can be defined only for leasers!");
		}

		if (aCustomerBusinessTypeEO != null) {
			if (!aCustomerBusinessTypeEO.isLeaser()) {
				return;
			}

			if (aCustomerBusinessTypeEO.isLeaser() != aLeaser) {
				throw new IllegalArgumentException(
						"The leaser flag can't be modified and has to be the same as it is defined in the selected customer business type ["
								+ aCustomerBusinessTypeEO.getCustomerBusinessTypeName() + "]!");
			}
		}

		if (aLeaser == (aLeaserType == null)) {
			throw new IllegalArgumentException("Leaser type must be defined only for leasers!");
		}

	}

	@Override
	public String resolveMainCustomerPersonName(BCcDataId aCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcCustomerPersonEO mainCustomerPersonEO = customerEO.getMainCustomerPerson();
		if (mainCustomerPersonEO == null) {
			return null;
		}
		else {
			String mainCustomerPersonName = BCsCommonUtils.resolveDisplayName(
					mainCustomerPersonEO.getFirstName(),
					mainCustomerPersonEO.getLastName());
			if (mainCustomerPersonEO.getBusinessPhone() != null) {
				mainCustomerPersonName = mainCustomerPersonName + " (" + mainCustomerPersonEO.getBusinessPhone() + ")";
			}
			return mainCustomerPersonName;
		}
	}

	@Override
	public BCcCustomerPaymentTermEO resolveCurrentCustomerPaymentTerm(BCcCustomerEO aCustomerEO) {
		BCcCustomerPaymentTermEO customerPaymentTermEO = aCustomerEO.getCurrentCustomerPaymentTerm();

		if (customerPaymentTermEO != null) {
			return customerPaymentTermEO;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = systemDAO.getDefaultPaymentTermLeadTimeType();

		BCcUserEO createUserEO = systemDAO.getCreateEntityUser(aCustomerEO);
		BCcUserEO changeUserEO = systemDAO.getChangeEntityUser(aCustomerEO);

		Date validSince = BCsCommonUtils.coalesce(
				aCustomerEO.getCreateDate(),
				aCustomerEO.getCustomerAddressChangedAt(),
				BCsDateTimeUtils.createCurrentDate());

		BCcCustomerPaymentTermEO newCustomerPaymentTermEO = new BCcCustomerPaymentTermEO();
		newCustomerPaymentTermEO.setCustomer(aCustomerEO);
		newCustomerPaymentTermEO.setPaymentTermLeadTimeType(paymentTermLeadTimeTypeEO);
		newCustomerPaymentTermEO.setPaymentTermLeadTime(null);
		newCustomerPaymentTermEO.setValidSince(validSince);
		newCustomerPaymentTermEO.setValidUntil(null);
		newCustomerPaymentTermEO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		newCustomerPaymentTermEO.setCustomerVatIdent(aCustomerEO.getCustomerVatIdent());
		newCustomerPaymentTermEO.setState(BCnCustomerPaymentTermState.ACTIVE);
		newCustomerPaymentTermEO.setCreatedBy(createUserEO);
		newCustomerPaymentTermEO.setCreatedAt(aCustomerEO.getCreateDate());
		newCustomerPaymentTermEO.setChangedBy(changeUserEO);
		newCustomerPaymentTermEO.setChangedAt(aCustomerEO.getChangeDate());
		newCustomerPaymentTermEO.setCustomerPaymentTermApprovalItem(null);

		return newCustomerPaymentTermEO;
	}

	@Override
	public BCiCustomerReportDataOTO resolveCustomerReportData(
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportLocale,
			Locale aReportFormattingLocale,
			BCcCustomerEO aCustomerEO,
			Date aProtocolFilterValidSince,
			Date aProtocolFilterValidUntil,
			boolean aIsValidityPeriodFilterUsedForCarModels,
			List<BCnCustomerReportPart> aCustomerReportPartList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcCustomerPersonEO mainCustomerPerson = aCustomerEO.getMainCustomerPerson();

		List<BCiCustomerPersonReportItemOTO> customerPersonList = aCustomerEO.getCustomerPersonCollection().stream()
				.filter(aCustomerPersonEO -> !BCsObjectUtils.objectsEqual(aCustomerPersonEO, mainCustomerPerson))
				.filter(BCcCustomerPersonEO::isActive)
				.map(aCustomerPersonEO -> customerTOHelper.fillCustomerPersonReportItemOTO(
						new BCcgdCustomerPersonReportItemOTO(),
						aCustomerPersonEO))
				.collect(Collectors.toList());

		List<String> customerDvlaCodeList = aCustomerEO.getCustomerDvlaCollection().stream()
				.map(BCcCustomerDvlaEO::getDvlaCode)
				.collect(Collectors.toList());

		List<BCiCustomerProtocolReportItemOTO> customerProtocolList = aCustomerEO.getProtocolCollection().stream()
				.filter(aProtocolEO -> BCnProtocolState.ACTIVE.equals(aProtocolEO.getProtocolState()))
				.map(aProtocolEO -> customerTOHelper.fillCustomerProtocolReportItemOTO(
						new BCcgdCustomerProtocolReportItemOTO(),
						aProtocolEO,
						aReportLocale,
						aReportFormattingLocale))
				.collect(Collectors.toList());

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				null,
				null,
				aCustomerEO.getCustomerId(),
				null,
				true,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCnProtocolState.getReleasedStates());

		boolean containsProtocols = false;
		boolean containsCustomerSubsidiaries = false;
		boolean containsBonuses = false;
		if (aCustomerReportPartList != null) {
			containsProtocols = aCustomerReportPartList.contains(BCnCustomerReportPart.PROTOCOL);
			containsCustomerSubsidiaries = aCustomerReportPartList.contains(BCnCustomerReportPart.CUSTOMER_SUBSIDIARY);
			containsBonuses = aCustomerReportPartList.contains(BCnCustomerReportPart.BONUS);
		}

		boolean containsBenefit = protocolList.stream()
				.map(BCcProtocolEO::getProtocolBenefitCollection)
				.anyMatch(collection -> !collection.isEmpty());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		String currentDateValue = BCsCommonUtils.formatDateTime(
				currentDate,
				"dd. MMMMM yyyy",
				BCsLocaleContextHolder.getTimeZone(),
				aReportLocale);

		BCcUserEO ownerUserEO = resolveOwnerUser(aCustomerEO);

		return customerTOHelper.fillCustomerReportDataOTO(
				new BCcgdCustomerReportDataOTO(),
				aTemplateMarketEO,
				aLanguageEO,
				aCustomerEO,
				ownerUserEO,
				aReportFormattingLocale,
				currentDateValue,
				containsCustomerSubsidiaries,
				containsProtocols,
				containsBenefit,
				containsBonuses,
				aProtocolFilterValidSince,
				aProtocolFilterValidUntil,
				aIsValidityPeriodFilterUsedForCarModels,
				customerPersonList,
				customerDvlaCodeList,
				customerProtocolList);
	}

	private BCcUserEO resolveOwnerUser(BCcCustomerEO aCustomerEO) {
		BCcUserEO userEO;
		BCnCustomerCareType customerCareType = aCustomerEO.getCustomerCareType();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			userEO = findResponsibleKamUser(aCustomerEO);

		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			BCcCustomerSalesAreaEO customerSalesAreaEO = aCustomerEO.getCustomerSalesAreaCollection().stream().findAny().orElse(null);
			if (customerSalesAreaEO == null) {
				return null;
			}

			BCcMarketMandantEO marketMandantEO = customerSalesAreaEO.getMarketMandant();

			userEO = findResponsibleZoneManagerUser(marketMandantEO.getMandantId(), aCustomerEO);
		}
		else {
			throw new IllegalArgumentException("Unsuported care type!");
		}

		return userEO;
	}

	@Override
	public BCiCustomerSubsidiaryReportDataOTO resolveCustomerSubsidiaryReportData(
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportFormattingLocale,
			BCcCustomerEO aCustomerEO) {

		if (!BCnCustomerRelationType.MASTER.equals(aCustomerEO.getCustomerRelationType())) {
			return null;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		List<BCcCustomerRelationEO> slaveRelationList = customerDAO.getCustomerRelationList(
				null,
				aCustomerEO.getCustomerId(),
				null,
				null,
				currentDate,
				currentDate,
				null);
		if (slaveRelationList.isEmpty()) {
			return null;
		}

		List<BCiCustomerSubsidiaryReportItemOTO> subsidiaryList = slaveRelationList.stream()
				.map(aSlaveRelationEO ->
						customerTOHelper.fillCustomerSubsidiaryReportItemOTO(
								new BCcgdCustomerSubsidiaryReportItemOTO(),
								aSlaveRelationEO,
								aReportFormattingLocale))
				.collect(Collectors.toList());

		return customerTOHelper.fillCustomerSubsidiaryReportDataOTO(
				new BCcgdCustomerSubsidiaryReportDataOTO(),
				aTemplateMarketEO,
				aLanguageEO,
				aCustomerEO,
				subsidiaryList);
	}

	@Override
	public BCiCustomerSubsidiaryReportDataOTO resolveCustomerSubsidiaryReportData(
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportFormattingLocale,
			BCcProtocolEO aProtocolEO) {

		List<BCiCustomerSubsidiaryReportItemOTO> subsidiaryList = aProtocolEO.getProtocolCustomerSubsidiaryAccessCollection().stream()
				.map(e -> customerTOHelper.fillCustomerSubsidiaryReportItemOTO(new BCcgdCustomerSubsidiaryReportItemOTO(), e))
				.collect(Collectors.toList());

		return customerTOHelper.fillCustomerSubsidiaryReportDataOTO(
				new BCcgdCustomerSubsidiaryReportDataOTO(),
				aTemplateMarketEO,
				aLanguageEO,
				aProtocolEO,
				subsidiaryList);
	}

}
