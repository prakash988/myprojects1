package com.bcpraha.prj.psafs.bl.core.customer;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.util.BCsEmailSupportUtils;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInCapableEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerProtocolStatisticsEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerCoreService}
 * </p>
 * <p>
 * Description: Customer core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 11. 12. 2013 11:16:33
 */
@Service
public class BCcCustomerCoreService extends BCcCommonCoreService implements BCiCustomerCoreService {

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Autowired
	private BCcCustomerHelper customerHelper;

	@Autowired
	private BCiCustomerPaymentTermNotificationService customerPaymentTermNotificationService;

	@Override
	public String normalizeCustomerNationalIdent(String aCustomerNationalIdent) {
		return customerHelper.normalizeCustomerNationalIdent(aCustomerNationalIdent);
	}

	@Override
	public boolean updateCustomerRelations(BCcDataId aCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		Set<BCcDataId> updatedCustomers = new HashSet<>();
		updateCustomerRelations(BCsDateTimeUtils.createCurrentDate(), customerEO, new HashSet<>(), updatedCustomers);

		for (BCcDataId customerId : updatedCustomers) {
			externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.CUSTOMER_UPDATE, customerId);
		}

		return !updatedCustomers.isEmpty();
	}

	private void updateCustomerRelations(
			Date aDate,
			BCcCustomerEO aCustomer,
			Set<BCcDataId> aProcessedCustomerSet,
			Set<BCcDataId> aUpdatedCustomerSet) {

		if (!aProcessedCustomerSet.add(aCustomer.getCustomerId())) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerRelationEO> masterRelationList = customerDAO.getCustomerRelationList(
				null,
				null,
				null,
				aCustomer.getCustomerId(),
				aDate,
				aDate,
				BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);

		if (masterRelationList.size() > 1) {
			throw new IllegalStateException("The customer [" + aCustomer.getCustomerId() + "] has assigned multiple masters!");
		}

		BCcCustomerEO originalMasterCustomerEO = aCustomer.getMasterCustomer();
		BCcCustomerEO masterCustomerEO = null;
		if (masterRelationList.size() == 1) {
			masterCustomerEO = masterRelationList.get(0).getMasterCustomer();
		}

		boolean updated = false;
		if (!BCsObjectUtils.objectsEqual(originalMasterCustomerEO, masterCustomerEO)) {
			updated = true;
			aCustomer.setMasterCustomer(masterCustomerEO);

			if (originalMasterCustomerEO != null) {
				originalMasterCustomerEO.getSlaveCustomerCollection().remove(aCustomer);
				updateCustomerRelations(aDate, originalMasterCustomerEO, aProcessedCustomerSet, aUpdatedCustomerSet);
			}
			if (masterCustomerEO != null) {
				masterCustomerEO.getSlaveCustomerCollection().add(aCustomer);
				updateCustomerRelations(aDate, masterCustomerEO, aProcessedCustomerSet, aUpdatedCustomerSet);
			}
		}

		List<BCcCustomerRelationEO> slaveRelationList = customerDAO.getCustomerRelationList(
				null,
				aCustomer.getCustomerId(),
				null,
				null,
				aDate,
				aDate,
				BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);

		if (masterCustomerEO != null && !slaveRelationList.isEmpty()) {
			throw new IllegalStateException("The customer [" + aCustomer.getCustomerId() + "] can not be master! ");
		}

		Set<BCcCustomerEO> slaveCustomerSet = new HashSet<>(aCustomer.getSlaveCustomerCollection());
		for (BCcCustomerRelationEO customerRelationEO : slaveRelationList) {
			BCcCustomerEO slaveCustomerEO = customerRelationEO.getSlaveCustomer();
			if (!slaveCustomerSet.remove(slaveCustomerEO)) {
				updated = true;
				updateCustomerRelations(aDate, slaveCustomerEO, aProcessedCustomerSet, aUpdatedCustomerSet);

				if (!BCsObjectUtils.objectsEqual(slaveCustomerEO.getMasterCustomer(), aCustomer)) {
					throw new IllegalStateException("The master customer is not updated!");
				}
			}
		}

		for (BCcCustomerEO slaveCustomerEO : slaveCustomerSet) {
			updated = true;
			updateCustomerRelations(aDate, slaveCustomerEO, aProcessedCustomerSet, aUpdatedCustomerSet);
			if (BCsObjectUtils.objectsEqual(slaveCustomerEO.getMasterCustomer(), aCustomer)) {
				throw new IllegalStateException("The master customer is not updated!");
			}
		}

		BCnCustomerRelationType relationType;
		if (masterCustomerEO != null) {
			relationType = BCnCustomerRelationType.SLAVE;
		}
		else if (!slaveRelationList.isEmpty() || aCustomer.getExternalSlaveCustomerDocument() != null) {
			relationType = BCnCustomerRelationType.MASTER;
		}
		else {
			relationType = BCnCustomerRelationType.NONE;
		}

		updateValue(
				relationType,
				aCustomer.getCustomerRelationType(),
				aCustomer::setCustomerRelationType,
				updated);
		if (updated) {
			aUpdatedCustomerSet.add(aCustomer.getCustomerId());
		}
	}

	@Override
	public boolean updateCustomerType(BCcDataId aCustomerId, boolean aNotifyCustomerChange, boolean aNotifySlaveCustomerChange) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCnCustomerType customerType;

		BCcCustomerEO masterCustomerEO = customerEO.getMasterCustomer();
		if (masterCustomerEO != null) {
			customerType = masterCustomerEO.getCustomerType();
		}
		else {
			Collection<BCcCustomerProtocolStatisticsEO> customerProtocolStatisticsCollection = customerEO.getCustomerProtocolStatisticsCollection();
			if (customerProtocolStatisticsCollection.isEmpty()) {
				if (BCnCustomerBuyPhaseState.FREE.equals(customerEO.getCustomerBuyPhaseState())) {
					customerType = BCnCustomerType.FORMER_PROSPECTIVE_CUSTOMER;
				}
				else {
					customerType = BCnCustomerType.PROSPECTIVE_CUSTOMER;
				}
			}
			else {
				boolean isCustomer = customerProtocolStatisticsCollection.stream()
						.anyMatch(aCustomerProtocolStatisticsEO -> BCnCustomerType.CUSTOMER.equals(aCustomerProtocolStatisticsEO.getSuggestedCustomerType()));

				if (isCustomer) {
					customerType = BCnCustomerType.CUSTOMER;
				}
				else {
					customerType = BCnCustomerType.FORMER_CUSTOMER;
				}
			}
		}

		boolean customerChanged = BCsCommonUtils.updateValue(
				customerType,
				customerEO.getCustomerType(),
				customerEO::setCustomerType,
				false);

		/* Slave customers have the same customer */
		Collection<BCcCustomerEO> slaveCustomerCollection = customerEO.getSlaveCustomerCollection();
		for (BCcCustomerEO slaveCustomerEO : slaveCustomerCollection) {
			boolean slaveCustomerChanged = BCsCommonUtils.updateValue(
					customerType,
					slaveCustomerEO.getCustomerType(),
					slaveCustomerEO::setCustomerType,
					false);

			if (aNotifyCustomerChange && slaveCustomerChanged) {
				externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.CUSTOMER_UPDATE, slaveCustomerEO.getCustomerId());
			}
		}

		if (aNotifyCustomerChange && customerChanged) {
			externalSystemNotifier.notifyExternalSystem(BCnExternalSystemNotificationType.CUSTOMER_UPDATE, customerEO.getCustomerId());
		}

		return customerChanged;
	}

	@Override
	public boolean updateCustomerResponsibleUsers(BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcKamDistrictEO kamDistrictEO;
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerEO.getCustomerCareType())) {
			kamDistrictEO = systemDAO.findKamDistrict(customerEO.getMarketId(), customerEO.getZip());
		}
		else {
			kamDistrictEO = null;
		}

		boolean kamDistrictChanged = BCsCommonUtils.updateValue(kamDistrictEO, customerEO.getKamDistrict(), customerEO::setKamDistrict, false);
		return kamDistrictChanged;
	}

	@Override
	public boolean updateCustomerCarPoolProfileData(BCcDataId aCustomerId, Integer aYear) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		int year;
		if (aYear == null) {
			year = BCsDateTimeUtils.createYearOfDate(
					BCsDateTimeUtils.createCurrentDate(),
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());
		}
		else {
			year = aYear;
		}

		BCcCustomerCarPoolProfileEO customerCarPoolProfileEO = customerDAO.findCustomerCarPoolProfile(aCustomerId, year);
		boolean changed = false;
		if (customerCarPoolProfileEO != null) {
			changed = updateCustomerCarPoolProfileData(customerCarPoolProfileEO);
		}

		return changed;
	}

	private boolean updateCustomerCarPoolProfileData(BCcCustomerCarPoolProfileEO aCustomerCarPoolProfileEO) {

		Integer totalCarCount = null;
		Integer estimatedTotalCarCount = null;
		for (BCcCustomerCarPoolEO customerCarPoolEO : aCustomerCarPoolProfileEO.getCustomerCarPoolCollection()) {
			if (!customerCarPoolEO.isTotal()) {
				continue;
			}
			BCcCarSegmentEO carSegmentEO = customerCarPoolEO.getCarSegment();
			if (carSegmentEO.isEstimatedTotal()) {
				estimatedTotalCarCount = BCsCommonUtils.sumIntegers(customerCarPoolEO.getCarCount(), estimatedTotalCarCount);
			}
			else {
				totalCarCount = BCsCommonUtils.sumIntegers(customerCarPoolEO.getCarCount(), totalCarCount);
			}
		}

		int carPoolCarCount = 0;
		if (estimatedTotalCarCount != null) {
			carPoolCarCount = estimatedTotalCarCount;
		}
		else if (totalCarCount != null) {
			carPoolCarCount = totalCarCount;
		}

		boolean changed = updateValue(
				carPoolCarCount,
				aCustomerCarPoolProfileEO.getCarPoolCarCount(),
				aCustomerCarPoolProfileEO::setCarPoolCarCount,
				false);
		return changed;
	}

	@Override
	public boolean normalizeCustomerData(BCcDataId aCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.OPTIMISTIC);

		boolean dataChanged = false;
		String streetNumber = customerEO.getStreetNumber();
		if (streetNumber == null) {
			String[] normalized = BCsCommonUtils.normalizeStreetString(customerEO.getStreet());

			dataChanged = BCsCommonUtils.updateValue(normalized[0], customerEO.getStreet(), customerEO::setStreet, false);
			dataChanged = BCsCommonUtils.updateValue(
					normalized.length > 1 ? normalized[1] : null,
					customerEO.getStreetNumber(),
					customerEO::setStreetNumber,
					dataChanged);
		}

		Collection<BCcCustomerPersonEO> customerPersonCollection = customerEO.getCustomerPersonCollection();
		for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {

			streetNumber = customerPersonEO.getStreetNumber();
			if (streetNumber == null) {
				String[] normalized = BCsCommonUtils.normalizeStreetString(customerPersonEO.getStreet());

				dataChanged = BCsCommonUtils.updateValue(normalized[0], customerPersonEO.getStreet(), customerPersonEO::setStreet, dataChanged);
				dataChanged = BCsCommonUtils.updateValue(
						normalized.length > 1 ? normalized[1] : null,
						customerPersonEO.getStreetNumber(),
						customerPersonEO::setStreetNumber,
						dataChanged);
			}
		}
		return dataChanged;
	}

	@Override
	public boolean updateCustomerEmail(BCiSessionUser aSessionUser, BCcDataId aCustomerId, boolean aUpdateCustomerPersons) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcDataId marketId = customerEO.getMarketId();

		boolean dataChanged = false;

		if (aUpdateCustomerPersons) {
			Collection<BCcCustomerPersonEO> customerPersonCollection = customerEO.getCustomerPersonCollection();
			for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {
				dataChanged = updateEmail(aSessionUser, customerPersonEO, marketId) || dataChanged;
			}
		}
		return dataChanged;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public boolean updateCustomerPersonEmail(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(aCustomerPersonId, LockMode.NONE);

		boolean changed = updateEmail(aSessionUser, customerPersonEO, customerPersonEO.getCustomer().getMarketId());
		return changed;
	}

	@Override
	public BCcDataId resolveCustomerOwner(BCcDataId aCustomerId, BCcDataId aMandantId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcUserEO userEO;
		BCnCustomerCareType customerCareType = customerEO.getCustomerCareType();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			userEO = findResponsibleKamUser(customerEO);
		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			userEO = findResponsibleZoneManagerUser(customerEO, aMandantId);
		}
		else {
			throw new IllegalStateException("Unsupported customer care type [" + customerCareType + "]!");
		}

		return userEO != null ? userEO.getUserId() : null;
	}

	@Override
	public boolean validateCustomerOwner(BCcDataId aCustomerId, List<String> aInvalidContextList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCnCustomerCareType customerCareType = customerEO.getCustomerCareType();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			BCcKamDistrictEO kamDistrictEO = customerEO.getFinalKamDistrict();
			if (kamDistrictEO == null) {
				return false;
			}
			BCcUserEO userEO = findResponsibleKamUser(customerEO);
			if (userEO == null) {
				aInvalidContextList.add(kamDistrictEO.getKamDistrictName());
				return false;
			}
			return true;
		}
		else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			Collection<BCcCustomerSalesAreaEO> customerSalesAreaCollection = customerEO.getCustomerSalesAreaCollection();
			if (customerSalesAreaCollection.isEmpty()) {
				return false;
			}

			boolean isValid = true;
			for (BCcCustomerSalesAreaEO customerSalesAreaEO : customerSalesAreaCollection) {
				BCcSalesAreaEO salesAreaEO = customerSalesAreaEO.getFinalSalesArea();
				if (salesAreaEO == null) {
					isValid = false;
					continue;
				}

				BCcUserEO userEO = salesAreaEO.getResponsibleUser();
				if (userEO == null) {
					isValid = false;
					aInvalidContextList.add(salesAreaEO.getSalesAreaName());
				}
			}

			return isValid;
		}
		else {
			throw new IllegalStateException("Unsupported customer care type [" + customerCareType + "]!");
		}
	}

	@Override
	public BCnUserRole[] resolveResponsibleUserRoles(BCnCustomerCareType aCustomerCareType) {

		BCnUserRole[] userRoles;
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(aCustomerCareType)) {
			userRoles = new BCnUserRole[] { BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER };
		}
		else if (BCnCustomerCareType.DEALER.equals(aCustomerCareType)) {
			userRoles = new BCnUserRole[] { BCnUserRole.NATIONAL_ZONE_MANAGER };
		}
		else {
			throw new IllegalStateException("Unsupported care type [" + aCustomerCareType + "]");
		}
		return userRoles;

	}

	@Override
	public BCcDataId findResponsibleKamUser(BCcDataId aCustomerId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcUserEO userEO = findResponsibleKamUser(customerEO);
		return userEO != null ? userEO.getUserId() : null;
	}

	private BCcUserEO findResponsibleKamUser(BCcCustomerEO aCustomerEO) {

		BCcKamDistrictEO finalKamDistrictEO = aCustomerEO.getFinalKamDistrict();
		if (finalKamDistrictEO == null) {
			return null;
		}

		BCcUserEO userEO = finalKamDistrictEO.getResponsibleUser();
		return userEO;
	}

	@Override
	public BCcDataId findResponsibleZoneManagerUser(BCcDataId aCustomerId, BCcDataId aMandantId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcUserEO userEO = findResponsibleZoneManagerUser(customerEO, aMandantId);

		return userEO != null ? userEO.getUserId() : null;
	}

	private BCcUserEO findResponsibleZoneManagerUser(BCcCustomerEO aCustomerEO, BCcDataId aMandantId) {

		BCcCustomerSalesAreaEO customerSalesAreaEO = aCustomerEO.getCustomerSalesAreaCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getMandantId(), aMandantId))
				.findAny()
				.orElse(null);

		if (customerSalesAreaEO == null) {
			return null;
		}

		BCcSalesAreaEO finalSalesAreaEO = customerSalesAreaEO.getFinalSalesArea();
		if (finalSalesAreaEO == null) {
			return null;
		}

		BCcUserEO responsibleUserEO = finalSalesAreaEO.getResponsibleUser();

		return responsibleUserEO;
	}

	@Override
	public BCcDataId resolveCustomerRrdiNumberMasterMarketMandant(BCcDataId aMarketMandantId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCcMarketMandantEO masterMarketMandantEO = resolveCustomerRrdiNumberMasterMarketMandant(marketMandantEO);
		return masterMarketMandantEO != null ? masterMarketMandantEO.getMarketMandantId() : null;
	}

	@Override
	public BCcDataId resolveCustomerRrdiNumberSlaveMarketMandant(BCcDataId aMarketMandantId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCcMarketMandantEO slaveMarketMandantEO = resolveCustomerRrdiNumberSlaveMarketMandant(marketMandantEO);
		return slaveMarketMandantEO != null ? slaveMarketMandantEO.getMarketMandantId() : null;
	}

	private BCcMarketMandantEO resolveCustomerRrdiNumberMasterMarketMandant(BCcMarketMandantEO aMarketMandantEO) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		if (!aMarketMandantEO.getMarket().isDsRrdiSharedWithCitroen()) {
			return null;
		}

		if (!BCnMandant.DS.equals(aMarketMandantEO.getMandant().getMandant())) {
			return null;
		}

		BCcMarketMandantEO masterMarketMandantEO = systemDAO.findMarketMandant(
				aMarketMandantEO.getMarketId(),
				BCnMandant.CITROEN);

		if (masterMarketMandantEO == null) {
			throw new IllegalStateException("Citroen mandant is not supported!");
		}

		return masterMarketMandantEO;
	}

	private BCcMarketMandantEO resolveCustomerRrdiNumberSlaveMarketMandant(BCcMarketMandantEO aMarketMandantEO) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		if (!aMarketMandantEO.getMarket().isDsRrdiSharedWithCitroen()) {
			return null;
		}

		if (!BCnMandant.CITROEN.equals(aMarketMandantEO.getMandant().getMandant())) {
			return null;
		}

		BCcMarketMandantEO slaveMarketMandantEO = systemDAO.findMarketMandant(
				aMarketMandantEO.getMarketId(),
				BCnMandant.DS);

		if (slaveMarketMandantEO == null) {
			throw new IllegalStateException("Citroen mandant is not supported!");
		}

		return slaveMarketMandantEO;
	}

	@Override
	public void deactivateCustomerRrdiNumberRelation(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerRrdiNumberId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = customerDAO.getCustomerRrdiNumber(aCustomerRrdiNumberId, LockMode.NONE);
		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		deactivateCustomerRrdiNumber(customerRrdiNumberEO, userEO, currentDate);

		BCcMarketMandantEO slaveMarketMandantEO = resolveCustomerRrdiNumberSlaveMarketMandant(
				customerRrdiNumberEO.getMarketMandant());
		if (slaveMarketMandantEO != null) {
			BCcCustomerRrdiNumberEO slaveCustomerRrdiNumberEO = customerDAO.findActiveCustomerRrdiNumber(
					customerRrdiNumberEO.getCustomer().getCustomerId(),
					slaveMarketMandantEO.getMarketMandantId());

			if (slaveCustomerRrdiNumberEO != null) {
				deactivateCustomerRrdiNumber(slaveCustomerRrdiNumberEO, userEO, currentDate);
			}
		}
	}

	private void deactivateCustomerRrdiNumber(BCcCustomerRrdiNumberEO aCustomerRrdiNumberEO, BCcUserEO aUserEO, Date aDate) {

		if (!aCustomerRrdiNumberEO.isActive()) {
			return;
		}

		aCustomerRrdiNumberEO.setActive(false);
		aCustomerRrdiNumberEO.setDeactivatedBy(aUserEO);
		aCustomerRrdiNumberEO.setDeactivatedAt(aDate);

		externalSystemNotifier.notifyExternalSystem(
				BCnExternalSystemNotificationType.CUSTOMER_RRDI_NUMBER_UPDATE,
				aCustomerRrdiNumberEO.getCustomerRrdiNumberId());
	}

	@Override
	public BCcDataId findOrCreateCustomerLeaser(
			BCcDataId aCustomerId,
			BCcDataId aLeaserCustomerId,
			BCcDataId aMarketMandantId,
			Date aDefaultValidSince,
			Date aDefaultValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcCustomerEO leaserCustomerEO = customerDAO.getCustomer(aLeaserCustomerId, LockMode.NONE);
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCcCustomerLeaserEO customerLeaserEO = customerHelper.findOrCreateCustomerLeaser(
				customerEO,
				leaserCustomerEO,
				marketMandantEO,
				aDefaultValidSince,
				aDefaultValidUntil);

		return customerLeaserEO.getCustomerLeaserId();
	}

	@Override
	public void recalculateCustomerLeaserData(BCcDataId aCustomerLeaserId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerLeaserEO customerLeaserEO = customerDAO.getCustomerLeaser(aCustomerLeaserId, LockMode.NONE);

		customerHelper.recalculateCustomerLeaserData(customerLeaserEO);
	}

	/**
	 * Updates the email of the opt-in-capable EO
	 *
	 * @param <T> parameter
	 * @param aSessionUser session user
	 * @param aOptInCapableEO opt-in capable EO (only {@link BCcCustomerEO} and
	 *    {@link BCcCustomerPersonEO} ATM)
	 * @param aMarketId market ID
	 * @return data changed
	 */
	private <T extends BCiOptInCapableEO<T>> boolean updateEmail(BCiSessionUser aSessionUser, T aOptInCapableEO, BCcDataId aMarketId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		/* HPTASK simon.kohout 20.08.2020 11:37 mandantId? */
		BCcMandantEO mandantEO = systemDAO.getMandant(BCnMandant.PEUGEOT);
		BCcSystemConfigurationEO systemConfiguration = systemDAO.getSystemConfiguration(aMarketId, mandantEO.getMandantId());
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		boolean emailChanged = false;
		BCiOptInEmailEO<T> lastOptInEmailEO = null;
		Collection<BCiOptInEmailEO<T>> optInEmailCollection = aOptInCapableEO.getOptInEmailCollection();
		for (BCiOptInEmailEO<T> optInEmailEO : optInEmailCollection) {
			if (lastOptInEmailEO == null) {
				lastOptInEmailEO = optInEmailEO;
			}
			else {
				if (BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL.equals(optInEmailEO.getEmailSupportType())) {
					optInEmailEO.setEmailSupportType(BCnEmailSupportType.NO_CONSENT);
					optInEmailEO.setResponseReceivedAt(null);
					optInEmailEO.setCanceledAt(currentDate);
					emailChanged = true;
				}
				else if (optInEmailEO.getResponseReceivedAt() == null && optInEmailEO.getCanceledAt() == null) {
					optInEmailEO.setCanceledAt(currentDate);
					emailChanged = true;
				}
			}
		}

		if (lastOptInEmailEO == null) {
			return false;
		}

		if (!BCsEmailSupportUtils.validateOptInEmailTimeSpan(
				lastOptInEmailEO.getSentAt(),
				systemConfiguration.getOptInEmailResponseInDays(),
				false)) {

			if (BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL.equals(lastOptInEmailEO.getEmailSupportType())) {

				BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

				lastOptInEmailEO.setEmailSupportType(BCnEmailSupportType.NO_CONSENT);
				lastOptInEmailEO.setResponseReceivedAt(null);
				lastOptInEmailEO.setCanceledAt(currentDate);

				aOptInCapableEO.setEmailSupportType(BCnEmailSupportType.NO_CONSENT);
				aOptInCapableEO.setEmailChangedBy(userEO);
				aOptInCapableEO.setEmailChangedAt(currentDate);

				emailChanged = true;
			}
			else if (lastOptInEmailEO.getResponseReceivedAt() == null && lastOptInEmailEO.getCanceledAt() == null) {
				lastOptInEmailEO.setCanceledAt(currentDate);
				emailChanged = true;
			}
		}

		return emailChanged;
	}

	@Override
	public boolean updateCustomerPaymentTerm(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		boolean dataChanged = false;
		BCcCustomerPaymentTermEO activeCustomerPaymentTermEO = null;
		for (BCcCustomerPaymentTermEO customerPaymentTermEO : customerEO.getCustomerPaymentTermCollection()) {
			BCnCustomerPaymentTermState state = customerPaymentTermEO.getState();

			if (BCnCustomerPaymentTermState.CANCELED.equals(state) || BCnCustomerPaymentTermState.REFUSED.equals(state)) {
				continue;
			}
			if (BCnCustomerPaymentTermState.IN_PROCESS.equals(state)) {
				customerPaymentTermEO.setCustomerVatIdent(customerEO.getCustomerVatIdent());
				customerPaymentTermEO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
				continue;
			}

			BCnCustomerPaymentTermState newState = state;
			boolean isValid = BCsObjectUtils.objectsEqual(customerPaymentTermEO.getCustomerVatIdent(), customerEO.getCustomerVatIdent());
			if (!isValid) {
				isValid = customerPaymentTermEO.getPaymentTermLeadTimeType().isDefault();
			}

			if (!isValid) {
				newState = BCnCustomerPaymentTermState.HOLD;

				BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerPaymentTermEO.getCustomerPaymentTermApprovalItem();
				if (customerPaymentTermApprovalItemEO != null) {
					BCnCustomerPaymentTermApprovalState customerPaymentTermApprovalState = customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalState();

					if (BCnCustomerPaymentTermApprovalState.ACCEPTED.equals(customerPaymentTermApprovalState)) {
						BCnCustomerPaymentTermState releasedState = resolveCustomerPaymentTermTimeReleasedState(customerPaymentTermEO);
						if (BCnCustomerPaymentTermState.EXPIRED.equals(releasedState)) {
							newState = BCnCustomerPaymentTermState.EXPIRED;
						}
						if (activeCustomerPaymentTermEO == null && BCnCustomerPaymentTermState.ACTIVE.equals(releasedState)) {
							activeCustomerPaymentTermEO = customerPaymentTermEO;
						}
					}
					else if (BCnCustomerPaymentTermApprovalState.REFUSED.equals(customerPaymentTermApprovalState)) {
						newState = BCnCustomerPaymentTermState.REFUSED;
					}
					else if (BCnCustomerPaymentTermApprovalState.CANCELLED.equals(customerPaymentTermApprovalState)) {
						newState = BCnCustomerPaymentTermState.CANCELED;
					}
				}
			}
			else if (BCnCustomerPaymentTermState.HOLD.equals(state)) {
				newState = resolveEffectiveCustomerPaymentTermState(customerPaymentTermEO);
			}
			else if (state.isReleased()) {
				newState = resolveCustomerPaymentTermTimeReleasedState(customerPaymentTermEO);
			}

			if (BCnCustomerPaymentTermState.ACTIVE.equals(newState)) {
				activeCustomerPaymentTermEO = customerPaymentTermEO;
			}

			boolean stateChanged = updateValue(newState, state, customerPaymentTermEO::setState, false);
			if (stateChanged) {
				if (BCnCustomerPaymentTermState.HOLD.equals(newState)) {
					customerPaymentTermNotificationService.notifyCustomerPaymentTermInvalidVat(customerPaymentTermEO.getCustomerPaymentTermId());
				}
				else if (BCnCustomerPaymentTermState.EXPIRED.equals(newState)) {
					customerPaymentTermNotificationService.notifyCustomerPaymentTermExpired(customerPaymentTermEO.getCustomerPaymentTermId());
				}
			}

			dataChanged = stateChanged || dataChanged;
		}

		dataChanged = updateValue(
				activeCustomerPaymentTermEO,
				customerEO.getCurrentCustomerPaymentTerm(),
				customerEO::setCurrentCustomerPaymentTerm, dataChanged);

		if (customerEO.getCurrentCustomerPaymentTerm() == null) {
			activeCustomerPaymentTermEO = createDefaultCurrentCustomerPaymentTermApprovalAuthorization(aSessionUser, customerEO);
			dataChanged = updateValue(
					activeCustomerPaymentTermEO,
					customerEO.getCurrentCustomerPaymentTerm(),
					customerEO::setCurrentCustomerPaymentTerm, dataChanged);
		}

		return dataChanged;

	}

	private BCnCustomerPaymentTermState resolveCustomerPaymentTermTimeReleasedState(BCcCustomerPaymentTermEO aCustomerPaymentTermEO) {
		Date validSince = aCustomerPaymentTermEO.getValidSince();
		Date validUntil = aCustomerPaymentTermEO.getValidUntil();
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		if (validSince.compareTo(currentDate) > 0) {
			return BCnCustomerPaymentTermState.RELEASED;
		}
		if (validUntil != null && validUntil.compareTo(currentDate) < 0) {
			return BCnCustomerPaymentTermState.EXPIRED;
		}
		return BCnCustomerPaymentTermState.ACTIVE;
	}

	@Override
	public BCnCustomerPaymentTermState resolveEffectiveCustomerPaymentTermState(BCcDataId aCustomerPaymentTermId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(aCustomerPaymentTermId, LockMode.NONE);
		BCnCustomerPaymentTermState state = resolveEffectiveCustomerPaymentTermState(customerPaymentTermEO);
		return state;
	}

	private BCnCustomerPaymentTermState resolveEffectiveCustomerPaymentTermState(BCcCustomerPaymentTermEO aCustomerPaymentTermEO) {

		if (!BCnCustomerPaymentTermState.HOLD.equals(aCustomerPaymentTermEO.getState())) {
			return aCustomerPaymentTermEO.getState();
		}

		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = aCustomerPaymentTermEO.getCustomerPaymentTermApprovalItem();
		if (customerPaymentTermApprovalItemEO == null) {
			return BCnCustomerPaymentTermState.IN_PROCESS;
		}

		BCnCustomerPaymentTermApprovalState customerPaymentTermApprovalState = customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalState();
		if (BCnCustomerPaymentTermApprovalState.ACCEPTED.equals(customerPaymentTermApprovalState)) {
			return resolveCustomerPaymentTermTimeReleasedState(aCustomerPaymentTermEO);
		}
		if (BCnCustomerPaymentTermApprovalState.REFUSED.equals(customerPaymentTermApprovalState)) {
			return BCnCustomerPaymentTermState.REFUSED;
		}
		if (BCnCustomerPaymentTermApprovalState.RUNNING.equals(customerPaymentTermApprovalState)) {
			return BCnCustomerPaymentTermState.RUNNING;
		}

		return BCnCustomerPaymentTermState.CANCELED;
	}

	@Override
	public void createCustomerPaymentTermApproval(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcDataId aCustomerPaymentTermId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(aCustomerPaymentTermId, LockMode.NONE);
		BCcCustomerEO customerEO = customerPaymentTermEO.getCustomer();

		BCcCustomerPaymentTermApprovalEO customerPaymentTermApprovalEO = createCustomerPaymentTermApproval(customerEO);
		creatCustomerPaymentTermApprovalItemEO(
				aSessionUser,
				customerPaymentTermApprovalEO,
				customerPaymentTermEO,
				customerEO.getCustomerRelationType());
		if (BCnCustomerRelationType.MASTER.equals(customerEO.getCustomerRelationType())) {
			for (BCcCustomerEO slaveCustomerEO : customerEO.getSlaveCustomerCollection()) {
				createSlaveCustomerPaymentTerm(
						aSessionUser,
						aModificationContext,
						customerPaymentTermApprovalEO,
						customerPaymentTermEO,
						slaveCustomerEO);
			}
		}
	}

	private BCcCustomerPaymentTermApprovalEO createCustomerPaymentTermApproval(BCcCustomerEO aCustomerEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcPaymentTermApprovalTypeEO paymentTermApprovalTypeEO = systemDAO.findPaymentTermApprovalType(aCustomerEO.getMarketId());
		if (paymentTermApprovalTypeEO == null) {
			throw localizableException(BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_NOPAYMENTTERMAPPROVALTYPE), BCnMessageType.ERROR);
		}

		Integer year = BCsDateTimeUtils.createYearOfDate(
				BCsDateTimeUtils.createCurrentDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		String customerPaymentTermApprovalCode = getBusinessCodeGeneratorProvider().generateCustomerPaymentTermApprovalCode(
				aCustomerEO.getMarketId(),
				year);

		BCcCustomerPaymentTermApprovalEO customerPaymentTermApprovalEO = new BCcCustomerPaymentTermApprovalEO();
		customerPaymentTermApprovalEO.setCustomerPaymentTermApprovalCode(customerPaymentTermApprovalCode);
		customerPaymentTermApprovalEO.setPaymentTermApprovalTypeVersion(paymentTermApprovalTypeEO.getCurrentPaymentTermApprovalTypeVersion());

		customerDAO.insertCustomerPaymentTermApproval(customerPaymentTermApprovalEO);

		return customerPaymentTermApprovalEO;
	}

	private BCcCustomerPaymentTermEO createSlaveCustomerPaymentTerm(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcCustomerPaymentTermApprovalEO aCustomerPaymentTermApprovalEO,
			BCcCustomerPaymentTermEO aMasterCustomerPaymentTermEO,
			BCcCustomerEO aSlaveCustomerEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcUserEO userEO = resolveModificationUser(aModificationContext);

		Set<BCcCustomerPaymentTermEO> customerPaymentTermSetToDelete = new HashSet<>();
		for (BCcCustomerPaymentTermEO slaveCustomerPaymentTermEO : aSlaveCustomerEO.getCustomerPaymentTermCollection()) {
			BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = slaveCustomerPaymentTermEO.getCustomerPaymentTermApprovalItem();
			BCnCustomerPaymentTermState state = resolveEffectiveCustomerPaymentTermState(slaveCustomerPaymentTermEO);
			if (BCnCustomerPaymentTermState.IN_PROCESS.equals(state)) {
				customerPaymentTermSetToDelete.add(slaveCustomerPaymentTermEO);
				continue;
			}
			if (customerPaymentTermApprovalItemEO != null
					&& BCnCustomerPaymentTermApprovalState.RUNNING.equals(customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalState())) {
				invalidateCustomerPaymentTermApproval(slaveCustomerPaymentTermEO.getCustomerPaymentTermId());
			}
		}

		customerPaymentTermSetToDelete.forEach(customerDAO::deleteCustomerPaymentTerm);

		BCcCustomerPaymentTermEO customerPaymentTermEO = new BCcCustomerPaymentTermEO();
		customerPaymentTermEO.setCustomer(aSlaveCustomerEO);
		customerPaymentTermEO.setPaymentTermLeadTime(aMasterCustomerPaymentTermEO.getPaymentTermLeadTime());
		customerPaymentTermEO.setPaymentTermLeadTimeType(aMasterCustomerPaymentTermEO.getPaymentTermLeadTimeType());
		customerPaymentTermEO.setValidSince(aMasterCustomerPaymentTermEO.getValidSince());
		customerPaymentTermEO.setValidUntil(aMasterCustomerPaymentTermEO.getValidUntil());
		customerPaymentTermEO.setCustomerNationalIdent(aSlaveCustomerEO.getCustomerNationalIdent());
		customerPaymentTermEO.setCustomerVatIdent(aSlaveCustomerEO.getCustomerVatIdent());
		customerPaymentTermEO.setState(BCnCustomerPaymentTermState.RUNNING);
		customerPaymentTermEO.setCreatedBy(userEO);
		customerPaymentTermEO.setCreatedAt(aModificationContext.getModificationDate());
		customerPaymentTermEO.setChangedBy(userEO);
		customerPaymentTermEO.setChangedAt(aModificationContext.getModificationDate());

		customerDAO.insertCustomerPaymentTerm(customerPaymentTermEO);

		creatCustomerPaymentTermApprovalItemEO(
				aSessionUser,
				aCustomerPaymentTermApprovalEO,
				customerPaymentTermEO,
				BCnCustomerRelationType.SLAVE);
		updateCustomerPaymentTerm(aSessionUser, aSlaveCustomerEO.getCustomerId());

		return customerPaymentTermEO;
	}

	private BCcCustomerPaymentTermApprovalItemEO creatCustomerPaymentTermApprovalItemEO(
			BCiSessionUser aSessionUser,
			BCcCustomerPaymentTermApprovalEO aCustomerPaymentTermApprovalEO,
			BCcCustomerPaymentTermEO aCustomerPaymentTermEO,
			BCnCustomerRelationType aCustomerRelationType) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = new BCcCustomerPaymentTermApprovalItemEO();
		customerPaymentTermApprovalItemEO.setCustomerPaymentTermApproval(aCustomerPaymentTermApprovalEO);
		customerPaymentTermApprovalItemEO.setCustomerPaymentTerm(aCustomerPaymentTermEO);
		customerPaymentTermApprovalItemEO.setCustomerRelationType(aCustomerRelationType);
		customerPaymentTermApprovalItemEO.setCustomerPaymentTermApprovalState(BCnCustomerPaymentTermApprovalState.RUNNING);

		customerDAO.insertCustomerPaymentTermApprovalItem(customerPaymentTermApprovalItemEO);

		BCcPaymentTermApprovalTypeVersionEO paymentTermApprovalTypeVersionEO = aCustomerPaymentTermApprovalEO.getPaymentTermApprovalTypeVersion();

		AtomicInteger currentRanking = new AtomicInteger(1);
		paymentTermApprovalTypeVersionEO.getPaymentTermApprovalTypeAuthorizationCollection().stream()
				.collect(Collectors.groupingBy(BCcPaymentTermApprovalTypeAuthorizationEO::getRanking))
				.entrySet().stream()
				.sorted(Map.Entry.comparingByKey())
				.map(Map.Entry::getValue)
				.forEachOrdered(aPaymentTermApprovalTypeAuthorizationList -> {
					BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO customerPaymentTermApprovalAuthorizationRankingGroupEO = new BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO();
					customerPaymentTermApprovalAuthorizationRankingGroupEO.setCustomerPaymentTermApprovalItem(customerPaymentTermApprovalItemEO);
					customerPaymentTermApprovalAuthorizationRankingGroupEO.setRanking(currentRanking.getAndIncrement());
					customerPaymentTermApprovalAuthorizationRankingGroupEO.setAuthorizationState(BCnCustomerPaymentTermApprovalAuthorizationState.NONE);
					customerPaymentTermApprovalAuthorizationRankingGroupEO.setValidationStartedAt(null);
					customerPaymentTermApprovalAuthorizationRankingGroupEO.setValidationFinishedAt(null);

					customerDAO.insertCustomerPaymentTermApprovalAuthorizationRankingGroup(customerPaymentTermApprovalAuthorizationRankingGroupEO);

					for (BCcPaymentTermApprovalTypeAuthorizationEO paymentTermApprovalTypeAuthorizationEO : aPaymentTermApprovalTypeAuthorizationList) {
						BCcCustomerPaymentTermApprovalAuthorizationEO customerPaymentTermApprovalAuthorizationEO = new BCcCustomerPaymentTermApprovalAuthorizationEO();
						customerPaymentTermApprovalAuthorizationEO.setCustomerPaymentTermApprovalAuthorizationRankingGroup(
								customerPaymentTermApprovalAuthorizationRankingGroupEO);
						customerPaymentTermApprovalAuthorizationEO.setPaymentTermApprovalAuthorizationGroup(paymentTermApprovalTypeAuthorizationEO.getPaymentTermApprovalAuthorizationGroup());
						customerPaymentTermApprovalAuthorizationEO.setAuthorizationState(BCnCustomerPaymentTermApprovalAuthorizationState.NONE);
						customerPaymentTermApprovalAuthorizationEO.setSortOrder(paymentTermApprovalTypeAuthorizationEO.getSortOrder());

						customerDAO.insertCustomerPaymentTermApprovalAuthorization(customerPaymentTermApprovalAuthorizationEO);

					}

				});

		updateCustomerPaymentTermApprovalAuthorizations(
				aSessionUser,
				customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalItemId());

		customerPaymentTermNotificationService.notifyCustomerPaymentTermApprovalCreated(customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalItemId());

		return customerPaymentTermApprovalItemEO;
	}

	@Override
	public boolean resolveIsPossibleToReuseMasterCustomerPaymentTerm(BCcDataId aMasterCustomerId, BCcDataId aSlaveCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO masterCustomerEO = customerDAO.getCustomer(aMasterCustomerId, LockMode.NONE);
		BCcCustomerEO slaveCustomerEO = customerDAO.getCustomer(aSlaveCustomerId, LockMode.NONE);
		boolean isPossibleToCreateCustomerPaymentTermForSubsidiary = resolveIsPossibleToCreateCustomerPaymentTermForSubsidiary(
				masterCustomerEO, slaveCustomerEO);
		return isPossibleToCreateCustomerPaymentTermForSubsidiary;
	}

	private boolean resolveIsPossibleToCreateCustomerPaymentTermForSubsidiary(
			BCcCustomerEO aMasterCustomerEO,
			BCcCustomerEO aSlaveCustomerEO) {

		BCcCustomerPaymentTermEO currentMasterCustomerPaymentTermEO = aMasterCustomerEO.getCurrentCustomerPaymentTerm();
		if (currentMasterCustomerPaymentTermEO == null || currentMasterCustomerPaymentTermEO.getPaymentTermLeadTimeType().isDefault()) {
			boolean runningApprovalProcess = aMasterCustomerEO.getCustomerPaymentTermCollection().stream()
					.anyMatch(e -> e.getCustomerPaymentTermApprovalItem() != null
							&& BCnCustomerPaymentTermApprovalState.RUNNING.equals(e.getCustomerPaymentTermApprovalItem().getCustomerPaymentTermApprovalState()));
			if (!runningApprovalProcess) {
				return false;
			}
		}

		if (StringUtils.isEmpty(aSlaveCustomerEO.getCustomerVatIdent())) {
			return false;
		}

		BCcCustomerPaymentTermEO currentCustomerPaymentTermEO = aSlaveCustomerEO.getCurrentCustomerPaymentTerm();
		if (currentCustomerPaymentTermEO == null) {
			return true;
		}

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = currentCustomerPaymentTermEO.getPaymentTermLeadTimeType();
		return paymentTermLeadTimeTypeEO.isDefault();

	}

	@Override
	public void createCustomerPaymentTermForSubsidiary(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcDataId aCustomerRelationId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerRelationEO customerRelationEO = customerDAO.getCustomerRelation(aCustomerRelationId, LockMode.NONE);
		BCcCustomerEO masterCustomerEO = customerRelationEO.getMasterCustomer();

		BCcCustomerPaymentTermEO masterCustomerPaymentTermEO = masterCustomerEO.getCustomerPaymentTermCollection().stream()
				.filter(e -> e.getCustomerPaymentTermApprovalItem() != null
						&& BCnCustomerPaymentTermApprovalState.RUNNING.equals(e.getCustomerPaymentTermApprovalItem().getCustomerPaymentTermApprovalState()))
				.findFirst()
				.orElse(null);

		BCcCustomerEO slaveCustomerEO = customerRelationEO.getSlaveCustomer();

		BCcCustomerPaymentTermApprovalEO customerPaymentTermApprovalEO;
		if (masterCustomerPaymentTermEO == null) {
			masterCustomerPaymentTermEO = masterCustomerEO.getCurrentCustomerPaymentTerm();
			if (masterCustomerPaymentTermEO == null || masterCustomerPaymentTermEO.getPaymentTermLeadTimeType().isDefault()) {
				return;
			}
			customerPaymentTermApprovalEO = createCustomerPaymentTermApproval(slaveCustomerEO);
		}
		else {
			customerPaymentTermApprovalEO = masterCustomerPaymentTermEO.getCustomerPaymentTermApprovalItem().getCustomerPaymentTermApproval();
		}

		createSlaveCustomerPaymentTerm(
				aSessionUser,
				aModificationContext,
				customerPaymentTermApprovalEO,
				masterCustomerPaymentTermEO,
				slaveCustomerEO);

	}

	private BCcCustomerPaymentTermEO createDefaultCurrentCustomerPaymentTermApprovalAuthorization(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		if (aCustomerEO.getCurrentCustomerPaymentTerm() != null) {
			return null;
		}

		Collection<BCcCustomerPaymentTermEO> customerPaymentTermCollection = aCustomerEO.getCustomerPaymentTermCollection();
		if (customerPaymentTermCollection.isEmpty()) {
			return null;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcCustomerPaymentTermEO previousCustomerPaymentTermEO = null;
		BCcCustomerPaymentTermEO nextCustomerPaymentTermEO = null;

		for (BCcCustomerPaymentTermEO customerPaymentTermEO : customerPaymentTermCollection) {
			BCnCustomerPaymentTermState state = resolveEffectiveCustomerPaymentTermState(customerPaymentTermEO);
			if (!state.isReleased()) {
				continue;
			}

			if (BCsCommonUtils.resolveIsInDateRange(
					BCcDateRange.of(customerPaymentTermEO.getValidSince(), customerPaymentTermEO.getValidUntil()),
					currentDate)) {
				return null;
			}

			if (customerPaymentTermEO.getValidUntil().compareTo(currentDate) < 0) {
				if (previousCustomerPaymentTermEO == null
						|| previousCustomerPaymentTermEO.getValidUntil().compareTo(customerPaymentTermEO.getValidUntil()) < 0) {
					previousCustomerPaymentTermEO = customerPaymentTermEO;
				}
			}
			else if (customerPaymentTermEO.getValidSince().compareTo(currentDate) > 0) {
				if (nextCustomerPaymentTermEO == null
						|| nextCustomerPaymentTermEO.getValidSince().compareTo(customerPaymentTermEO.getValidSince()) > 0) {
					nextCustomerPaymentTermEO = customerPaymentTermEO;
				}
			}
		}

		Date validSince;
		Date validUntil;
		if (previousCustomerPaymentTermEO == null) {
			validSince = BCsCommonUtils.normalizeValidSince(BCsCommonUtils.coalesce(
					aCustomerEO.getCreateDate(),
					aCustomerEO.getChangeDate(),
					currentDate));
		}
		else {
			validSince = BCsCommonUtils.normalizeValidSince(previousCustomerPaymentTermEO.getValidUntil(), 1);
		}

		if (nextCustomerPaymentTermEO == null) {
			validUntil = BCsCommonUtils.normalizeValidUntil(BCsCommonUtils.normalizeValidUntil(BCsCommonConsts.DEFAULT_CUSTOMER_PAYMENT_VALID_UNTIL));
		}
		else {
			validUntil = BCsCommonUtils.normalizeValidUntil(nextCustomerPaymentTermEO.getValidSince(), -1);
		}

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = systemDAO.getDefaultPaymentTermLeadTimeType();
		BCcCustomerPaymentTermEO customerPaymentTermEO = new BCcCustomerPaymentTermEO();
		customerPaymentTermEO.setCustomer(aCustomerEO);
		customerPaymentTermEO.setPaymentTermLeadTimeType(paymentTermLeadTimeTypeEO);
		customerPaymentTermEO.setState(BCnCustomerPaymentTermState.ACTIVE);
		customerPaymentTermEO.setValidSince(validSince);
		customerPaymentTermEO.setValidUntil(validUntil);

		customerPaymentTermEO.setCreatedAt(currentDate);
		customerPaymentTermEO.setCreatedBy(userEO);
		customerPaymentTermEO.setChangedAt(currentDate);
		customerPaymentTermEO.setChangedBy(userEO);

		customerDAO.insertCustomerPaymentTerm(customerPaymentTermEO);
		return customerPaymentTermEO;
	}

	@Override
	public void updateCustomerPaymentTermApprovalAuthorizations(BCiSessionUser aSessionUser, BCcDataId aCustomerPaymentTermApprovalItemId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerDAO.getCustomerPaymentTermApprovalItem(
				aCustomerPaymentTermApprovalItemId,
				LockMode.NONE);

		if (!BCnCustomerPaymentTermApprovalState.RUNNING.equals(customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalState())) {
			return;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		boolean lastGroupApproved = false;
		boolean firstGroup = true;
		boolean isRefused = false;
		for (BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO customerPaymentTermApprovalAuthorizationRankingGroupEO : customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalAuthorizationRankingGroupCollection()) {

			Collection<BCcCustomerPaymentTermApprovalAuthorizationEO> customerPaymentTermApprovalAuthorizationCollection = customerPaymentTermApprovalAuthorizationRankingGroupEO.getCustomerPaymentTermApprovalAuthorizationCollection();
			if (firstGroup) {
				if (BCnCustomerPaymentTermApprovalAuthorizationState.NONE.equals(customerPaymentTermApprovalAuthorizationRankingGroupEO.getAuthorizationState())) {
					lastGroupApproved = true;
				}
				firstGroup = false;
			}

			if (lastGroupApproved) {
				lastGroupApproved = false;

				customerPaymentTermApprovalAuthorizationRankingGroupEO.setAuthorizationState(BCnCustomerPaymentTermApprovalAuthorizationState.PENDING);
				customerPaymentTermApprovalAuthorizationRankingGroupEO.setValidationStartedAt(currentDate);
				customerPaymentTermApprovalAuthorizationCollection.forEach(e -> e.setAuthorizationState(
						BCnCustomerPaymentTermApprovalAuthorizationState.PENDING));

				customerPaymentTermNotificationService.notifyCustomerPaymentTermApprovalValidation(
						customerPaymentTermApprovalAuthorizationRankingGroupEO.getCustomerPaymentTermApprovalAuthorizationRankingGroupId());
				break;
			}

			if (!BCnCustomerPaymentTermApprovalAuthorizationState.PENDING.equals(customerPaymentTermApprovalAuthorizationRankingGroupEO.getAuthorizationState())) {
				continue;
			}

			boolean anyRejected = false;
			boolean allApproved = true;
			for (BCcCustomerPaymentTermApprovalAuthorizationEO customerPaymentTermApprovalAuthorizationEO : customerPaymentTermApprovalAuthorizationCollection) {
				if (!BCnCustomerPaymentTermApprovalAuthorizationState.ACCEPTED.equals(customerPaymentTermApprovalAuthorizationEO.getAuthorizationState())) {
					allApproved = false;
				}
				if (BCnCustomerPaymentTermApprovalAuthorizationState.REFUSED.equals(customerPaymentTermApprovalAuthorizationEO.getAuthorizationState())) {
					anyRejected = true;
					break;
				}
			}

			if (anyRejected) {
				customerPaymentTermApprovalAuthorizationCollection.stream()
						.filter(e -> BCnCustomerPaymentTermApprovalAuthorizationState.PENDING.equals(e.getAuthorizationState()))
						.forEach(e -> e.setAuthorizationState(BCnCustomerPaymentTermApprovalAuthorizationState.NONE));
				customerPaymentTermApprovalAuthorizationRankingGroupEO.setAuthorizationState(BCnCustomerPaymentTermApprovalAuthorizationState.REFUSED);
				customerPaymentTermApprovalAuthorizationRankingGroupEO.setValidationFinishedAt(currentDate);

				isRefused = true;

			}
			else if (allApproved) {
				customerPaymentTermApprovalAuthorizationRankingGroupEO.setAuthorizationState(BCnCustomerPaymentTermApprovalAuthorizationState.ACCEPTED);
				customerPaymentTermApprovalAuthorizationRankingGroupEO.setValidationFinishedAt(currentDate);
				lastGroupApproved = true;
			}
		}

		if (lastGroupApproved) {
			updateCustomerPaymentTermApprovalState(
					aSessionUser,
					customerPaymentTermApprovalItemEO,
					BCnCustomerPaymentTermApprovalState.ACCEPTED);

			customerPaymentTermNotificationService.notifyCustomerPaymentTermApprovalApproved(customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalItemId());

		}
		else if (isRefused) {
			updateCustomerPaymentTermApprovalState(
					aSessionUser,
					customerPaymentTermApprovalItemEO,
					BCnCustomerPaymentTermApprovalState.REFUSED);

			customerPaymentTermNotificationService.notifyCustomerPaymentTermApprovalRejected(
					customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalItemId());
		}
		else {
			BCcCustomerPaymentTermEO customerPaymentTermEO = customerPaymentTermApprovalItemEO.getCustomerPaymentTerm();
			boolean isValid = !StringUtils.isEmpty(customerPaymentTermEO.getCustomerVatIdent());
			if (!isValid) {
				/* Reset pending authorizations */
				customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalAuthorizationRankingGroupCollection().stream()
						.flatMap(e -> e.getCustomerPaymentTermApprovalAuthorizationCollection().stream())
						.filter(e -> BCnCustomerPaymentTermApprovalAuthorizationState.PENDING.equals(e.getAuthorizationState()))
						.forEach(e -> e.setAuthorizationState(BCnCustomerPaymentTermApprovalAuthorizationState.NONE));
				updateCustomerPaymentTermApprovalState(
						aSessionUser,
						customerPaymentTermApprovalItemEO,
						BCnCustomerPaymentTermApprovalState.REFUSED);
			}
		}

	}

	private void updateCustomerPaymentTermApprovalState(
			BCiSessionUser aSessionUser,
			BCcCustomerPaymentTermApprovalItemEO aCustomerPaymentTermApprovalItemEO,
			BCnCustomerPaymentTermApprovalState aCustomerPaymentTermApprovalState) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerPaymentTermEO customerPaymentTermEO = aCustomerPaymentTermApprovalItemEO.getCustomerPaymentTerm();
		aCustomerPaymentTermApprovalItemEO.setCustomerPaymentTermApprovalState(aCustomerPaymentTermApprovalState);

		if (BCnCustomerPaymentTermApprovalState.REFUSED.equals(aCustomerPaymentTermApprovalState)) {
			customerPaymentTermEO.setState(BCnCustomerPaymentTermState.REFUSED);
		}
		BCcCustomerEO customerEO = customerPaymentTermEO.getCustomer();
		if (BCnCustomerPaymentTermApprovalState.ACCEPTED.equals(aCustomerPaymentTermApprovalState)) {
			customerPaymentTermEO.setState(BCnCustomerPaymentTermState.RELEASED);
			Date minimalValidSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);

			if (minimalValidSince.after(customerPaymentTermEO.getValidSince())) {
				if (minimalValidSince.after(customerPaymentTermEO.getValidUntil())) {
					throw new IllegalArgumentException("The customer payment term can not be released, because it is already expired! ["
							+ customerPaymentTermEO.getCustomerPaymentTermId() + "]!");
				}
				customerPaymentTermEO.setValidSince(minimalValidSince);
			}
			new ArrayList<>(customerEO.getCustomerPaymentTermCollection()).stream()
					.filter(e -> !BCsObjectUtils.objectsEqual(e, customerPaymentTermEO) && resolveEffectiveCustomerPaymentTermState(e).isReleased())
					.filter(e -> e.getValidUntil().after(customerPaymentTermEO.getValidSince()))
					.forEach(e -> {
						if (e.getValidSince().before(customerPaymentTermEO.getValidSince())) {
							e.setValidUntil(BCsCommonUtils.normalizeValidUntil(customerPaymentTermEO.getValidSince(), -1));
						}
						else if (e.getPaymentTermLeadTimeType().isDefault()) {
							e.setState(BCnCustomerPaymentTermState.CANCELED);
						}
						else {
							customerDAO.deleteCustomerPaymentTerm(e);
						}
					});
		}

		updateCustomerPaymentTerm(aSessionUser, customerEO.getCustomerId());

	}

	@Override
	public void invalidateCustomerPaymentTermApproval(BCcDataId aCustomerPaymentTermId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPaymentTermEO customerPaymentTermEO = customerDAO.getCustomerPaymentTerm(aCustomerPaymentTermId, LockMode.NONE);
		customerPaymentTermEO.setState(BCnCustomerPaymentTermState.CANCELED);

		BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItemEO = customerPaymentTermEO.getCustomerPaymentTermApprovalItem();
		if (customerPaymentTermApprovalItemEO == null) {
			return;
		}

		customerPaymentTermApprovalItemEO.setCustomerPaymentTermApprovalState(BCnCustomerPaymentTermApprovalState.CANCELLED);
		customerPaymentTermNotificationService.notifyCustomerPaymentTermApprovalCancelled(customerPaymentTermApprovalItemEO.getCustomerPaymentTermApprovalItemId());
	}
}