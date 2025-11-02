package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.apache.commons.lang3.RandomStringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.system.BCnPasswordEncryptionType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.util.BCsEmailSupportUtils;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService.BCiPasswordInfo;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInCapableEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSalesAreaEO;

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

	private static final long MINIMAL_NEW_CUSTOMER_CONTRACT_DIFFERENCE_IN_DAYS = 365L;
	private static final BCnPasswordEncryptionType CUSTOMER_USER_ENCRYPTION_TYPE = BCnPasswordEncryptionType.LEGACY;

	@Autowired
	private BCiSecurityCoreService securityCoreService;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void updateCustomerType(BCcDataId aCustomerId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCnCustomerType customerType;
		boolean isNewCustomer;

		BCcCustomerEO masterCustomerEO = customerEO.getMasterCustomer();
		if (masterCustomerEO != null) {
			customerType = masterCustomerEO.getCustomerType();
			isNewCustomer = masterCustomerEO.isNewCustomer();
		}
		else {
			String businessCustomerNumber = customerEO.getBusinessCustomerNumber();
			BCcCustomerContractEO lastCustomerContractEO = customerEO.getLastCustomerContract();
			if ((businessCustomerNumber == null) || (lastCustomerContractEO == null)) {
				if (BCnCustomerBuyPhaseState.FREE.equals(customerEO.getCustomerBuyPhaseState())) {
					customerType = BCnCustomerType.FORMER_PROSPECTIVE_CUSTOMER;
				}
				else {
					customerType = BCnCustomerType.PROSPECTIVE_CUSTOMER;
				}
				isNewCustomer = false;
			}
			else {
				BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = lastCustomerContractEO.getLastCustomerContractHistory();
				BCnCustomerContractState customerContractState = lastCustomerContractHistoryEO.getContractState();

				if (BCnCustomerContractState.EXPIRED.equals(customerContractState) && lastCustomerContractHistoryEO.isNewContractNotRequired()) {
					customerType = BCnCustomerType.FORMER_CUSTOMER;
					isNewCustomer = false;
				}
				else {
					customerType = BCnCustomerType.CUSTOMER;
					isNewCustomer = resolveIsNewCustomer(customerEO);
				}
			}
		}

		customerEO.setCustomerType(customerType);
		customerEO.setNewCustomer(isNewCustomer);

		/* Slave customers have the same customer */
		Collection<BCcCustomerEO> slaveCustomerCollection = customerEO.getSlaveCustomerCollection();
		for (BCcCustomerEO slaveCustomerEO : slaveCustomerCollection) {
			slaveCustomerEO.setCustomerType(customerType);
			slaveCustomerEO.setNewCustomer(isNewCustomer);
		}
	}

	@Override
	public void updateCustomerResponsibleUsers(BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcSalesAreaEO kamSalesAreaEO = systemDAO.findKamSalesArea(customerEO.getMandantId(), customerEO.getZip());

		customerEO.setKamSalesArea(kamSalesAreaEO);
	}

	@Override
	public void updateCustomerContracts(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcCustomerContractEO lastCustomerContractEO = null;

		Collection<BCcCustomerContractEO> customerContractCollection = customerEO.getCustomerContractCollection();
		for (BCcCustomerContractEO customerContractEO : customerContractCollection) {
			updateCustomerContract(aSessionUser, customerContractEO, currentDate);

			lastCustomerContractEO = resolveLastCustomerContract(customerContractEO, lastCustomerContractEO, currentDate);
		}

		customerEO.setLastCustomerContract(lastCustomerContractEO);
	}

	@Override
	public void normalizeCustomerData(BCcDataId aCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.OPTIMISTIC);

		String streetNumber = customerEO.getStreetNumber();
		if (streetNumber == null) {
			String[] normalized = BCsCommonUtils.normalizeStreetString(customerEO.getStreet());
			customerEO.setStreet(normalized[0]);
			customerEO.setStreetNumber(normalized.length > 1 ? normalized[1] : null);
		}

		Collection<BCcCustomerPersonEO> customerPersonCollection = customerEO.getCustomerPersonCollection();
		for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {

			streetNumber = customerPersonEO.getStreetNumber();
			if (streetNumber == null) {
				String[] normalized = BCsCommonUtils.normalizeStreetString(customerPersonEO.getStreet());
				customerPersonEO.setStreet(normalized[0]);
				customerPersonEO.setStreetNumber(normalized.length > 1 ? normalized[1] : null);
			}
		}
	}

	@Override
	public void updateCustomerEmail(BCiSessionUser aSessionUser, BCcDataId aCustomerId, boolean aUpdateCustomerPersons) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
		BCcDataId mandantId = customerEO.getMandantId();

		updateEmail(aSessionUser, customerEO, mandantId);

		if (aUpdateCustomerPersons) {
			Collection<BCcCustomerPersonEO> customerPersonCollection = customerEO.getCustomerPersonCollection();
			for (BCcCustomerPersonEO customerPersonEO : customerPersonCollection) {
				updateEmail(aSessionUser, customerPersonEO, mandantId);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void updateCustomerPersonEmail(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerPersonEO customerPersonEO = customerDAO.getCustomerPerson(aCustomerPersonId, LockMode.NONE);

		updateEmail(aSessionUser, customerPersonEO, customerPersonEO.getCustomer().getMandantId());
	}

	@Override
	public BCnUserRole resolveDefaultCustomerUserRole(BCiSessionUser aSessionUser) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (userRole.isCustomerUserRole()) {
			return BCnUserRole.CUSTOMER_USER;
		}
		else {
			return BCnUserRole.MAIN_CUSTOMER_USER;
		}
	}

	@Override
	public Integer resolveCustomerUserCount(BCcDataId aCustomerId, BCnUserRole aCustomerUserRole, Boolean aActive) {

		if (!aCustomerUserRole.isCustomerUserRole()) {
			throw new IllegalArgumentException("Unknown customer user role [" + aCustomerUserRole + "]!");
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		int currentCustomerUserCount = 0;
		Collection<BCcCustomerUserEO> customerUserCollection = customerEO.getCustomerUserCollection();
		for (BCcCustomerUserEO customerUserEO : customerUserCollection) {
			BCcUserEO userEO = customerUserEO.getUser();
			if ((aActive == null) || (aActive == userEO.isActive())) {
				Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();
				for (BCcUserRoleEO userRoleEO : userRoleCollection) {
					if (BCsObjectUtils.objectsEqual(customerEO.getMandant(), userRoleEO.getMandant())
							&& BCsObjectUtils.objectsEqual(aCustomerUserRole, userRoleEO.getUserRoleDefinition().getUserRole())) {
						currentCustomerUserCount++;
					}
				}
			}
		}

		return currentCustomerUserCount;
	}

	@Override
	public Integer resolveMaximalCustomerUserCount(BCcDataId aCustomerId, BCnUserRole aCustomerUserRole) {

		Integer maximalCustomerUserCount;
		if (BCnUserRole.CUSTOMER_USER.equals(aCustomerUserRole)) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

			maximalCustomerUserCount = customerEO.getMaxCustomerUsers();
			if (maximalCustomerUserCount == null) {
				maximalCustomerUserCount = 0;
			}
		}
		else if (BCnUserRole.MAIN_CUSTOMER_USER.equals(aCustomerUserRole)) {
			maximalCustomerUserCount = 1;
		}
		else {
			throw new IllegalArgumentException("Unknown customer user role [" + aCustomerUserRole + "]!");
		}

		return maximalCustomerUserCount;
	}

	@Override
	public BCiPasswordInfo encryptCustomerUserPassword(
			BCcDataId aUserId,
			String aPassword,
			Supplier<RuntimeException> aDuplicatedPasswordExceptionSupplier) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerUserEO> customerUserList = customerDAO.resolveCustomerUserList(null, aUserId);

		BCiPasswordInfo passwordInfo = securityCoreService.encryptPassword(CUSTOMER_USER_ENCRYPTION_TYPE, aPassword);
		String encryptedNewPassword = passwordInfo.getEncryptedPassword();

		List<BCnPasswordEncryptionType> customerUserPasswordTypeList = Arrays.stream(BCnPasswordEncryptionType.values())
				.filter(BCnPasswordEncryptionType::isCustomerUserSupported)
				.collect(Collectors.toList());

		for (BCcCustomerUserEO customerUserEO : customerUserList) {
			BCcCustomerEO customerEO = customerUserEO.getCustomer();

			List<BCcCustomerUserEO> foundCustomerUserList = customerDAO.getCustomerUserList(
					customerEO.getCustomerId(),
					customerUserPasswordTypeList,
					encryptedNewPassword);

			if (!foundCustomerUserList.isEmpty()) {
				if (foundCustomerUserList.size() > 1 || !foundCustomerUserList.contains(customerUserEO)) {
					RuntimeException exception = aDuplicatedPasswordExceptionSupplier.get();
					throw exception != null ? exception : new IllegalStateException("Invalid password for the customer (password duplicated)");
				}
			}
		}

		return passwordInfo;
	}

	@Override
	public BCiPasswordInfo generateCustomerUserPassword(BCcDataId aCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		String businessCustomerNumber = customerEO.getBusinessCustomerNumber();

		List<BCnPasswordEncryptionType> customerUserPasswordTypeList = Arrays.stream(BCnPasswordEncryptionType.values())
				.filter(BCnPasswordEncryptionType::isCustomerUserSupported)
				.collect(Collectors.toList());

		BCiPasswordInfo passwordInfo = null;
		boolean passwordIsOk = false;
		while (!passwordIsOk) {

			String password = businessCustomerNumber
					+ RandomStringUtils.random(6, "abcdefghijklmnopqrstuvwxy0123456789ABCDEFGHIJKLMNOPQRSTUVWXY");
			passwordInfo = securityCoreService.encryptPassword(CUSTOMER_USER_ENCRYPTION_TYPE, password);

			List<BCcCustomerUserEO> customerUserList = customerDAO.getCustomerUserList(
					aCustomerId,
					customerUserPasswordTypeList,
					passwordInfo.getEncryptedPassword());

			passwordIsOk = customerUserList.isEmpty();
		}

		return passwordInfo;

	}

	@Override
	public void deleteCustomerUser(BCcDataId aCustomerUserId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerUserEO customerUserEO = customerDAO.getCustomerUser(aCustomerUserId, LockMode.PESSIMISTIC_WRITE);
		BCcDataId userId = customerUserEO.getUserId();

		customerDAO.deleteCustomerUser(customerUserEO);

		customerDAO.flush();

		BCcUserEO userEO = systemDAO.getUser(userId, LockMode.PESSIMISTIC_WRITE);

		boolean isUserReferenced = systemDAO.resolveIsUserReferenced(userEO.getUserId(), false);

		if (isUserReferenced) {
			String blockedValue = "***";

			userEO.setFirstName(blockedValue);
			userEO.setLastName(blockedValue);
			userEO.setEmail(null);
			userEO.setPhone(null);
			userEO.setContactDocumentationMaxDays(null);
			userEO.setActive(false);
			userEO.setVisible(false);

			List<BCcUserSalesAreaEO> userSalesAreaList = new ArrayList<>(userEO.getUserSalesAreaCollection());

			for (BCcUserSalesAreaEO userSalesAreaEO : userSalesAreaList) {
				systemDAO.deleteUserSalesArea(userSalesAreaEO);
			}

			ArrayList<BCcUserRoleEO> userRoleList = new ArrayList<>(userEO.getUserRoleCollection());

			for (BCcUserRoleEO userRoleEO : userRoleList) {
				systemDAO.deleteUserRole(userRoleEO);
			}
		}
		else {
			systemDAO.deleteUser(userEO);
		}
	}

	/**
	 * Updates the customer contract
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO Customer contract EO
	 * @param aCurrentDate Current date
	 */
	private void updateCustomerContract(BCiSessionUser aSessionUser, BCcCustomerContractEO aCustomerContractEO, Date aCurrentDate) {
		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();
		BCcUserRoleDefinitionEO responsibleUserRoleDefinitionEO = lastCustomerContractHistoryEO.getResponsibleUserRoleDefinition();

		if (BCnCustomerContractState.RELEASED.equals(contractState) || BCnCustomerContractState.EXPIRED.equals(contractState)) {
			Date validSince = aCustomerContractEO.getValidSince();
			if (aCurrentDate.after(validSince)) {
				contractState = BCnCustomerContractState.ACTIVE;
				responsibleUserRoleDefinitionEO = null;
			}
		}

		if (BCnCustomerContractState.ACTIVE.equals(contractState)) {
			Date validUntil = aCustomerContractEO.getValidUntil();
			if (aCurrentDate.after(validUntil)) {
				contractState = BCnCustomerContractState.EXPIRED;
				responsibleUserRoleDefinitionEO = null;
			}
		}

		/* Update of the follow-up contract */
		BCcCustomerContractEO followUpCustomerContractEO = findFollowUpCustomerContract(aSessionUser, aCustomerContractEO);
		aCustomerContractEO.setFollowUpContract(followUpCustomerContractEO);

		if (!BCsObjectUtils.objectsEqual(contractState, lastCustomerContractHistoryEO.getContractState())) {
			BCiDaoManager daoManager = getDaoManager();
			BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();

			BCcUserEO currentUserEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);

			BCcCustomerContractHistoryEO customerContractHistoryEO = new BCcCustomerContractHistoryEO();
			customerContractHistoryEO.setCustomerContract(aCustomerContractEO);
			customerContractHistoryEO.setContractType(lastCustomerContractHistoryEO.getContractType());
			customerContractHistoryEO.setContractUsageType(lastCustomerContractHistoryEO.getContractUsageType());
			customerContractHistoryEO.setContractState(contractState);
			customerContractHistoryEO.setContractStateChangedBy(currentUserEO);
			customerContractHistoryEO.setContractStateChangedAt(aCurrentDate);
			customerContractHistoryEO.setResponsibleUserRoleDefinition(responsibleUserRoleDefinitionEO);
			customerContractHistoryEO.setNewContractNotRequired(lastCustomerContractHistoryEO.isNewContractNotRequired());

			customerDAO.updateCustomerContract(aCustomerContractEO, customerContractHistoryEO);
		}
	}

	/**
	 * Updates the email of the opt-in-capable EO
	 *
	 * @param <T> parameter
	 * @param aSessionUser session user
	 * @param aOptInCapableEO opt-in capable EO (only {@link BCcCustomerEO} and
	 *    {@link BCcCustomerPersonEO} ATM)
	 * @param aMandantId madant ID
	 */
	private <T extends BCiOptInCapableEO<T>> void updateEmail(BCiSessionUser aSessionUser, T aOptInCapableEO, BCcDataId aMandantId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcSystemConfigurationEO systemConfiguration = systemDAO.getSystemConfiguration(aMandantId);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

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
				}
				else if (optInEmailEO.getResponseReceivedAt() == null && optInEmailEO.getCanceledAt() == null) {
					optInEmailEO.setCanceledAt(currentDate);
				}
			}
		}

		if (lastOptInEmailEO == null) {
			return;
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
			}
			else if (lastOptInEmailEO.getResponseReceivedAt() == null && lastOptInEmailEO.getCanceledAt() == null) {
				lastOptInEmailEO.setCanceledAt(currentDate);
			}
		}
	}

	/**
	 * Finds follow-up customer contract
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO Customer contract EO
	 * @return follow-up customer contract or <code>null</code>
	 */
	private BCcCustomerContractEO findFollowUpCustomerContract(BCiSessionUser aSessionUser, BCcCustomerContractEO aCustomerContractEO) {

		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();
		Collection<BCcCustomerContractEO> customerContractCollection = customerEO.getCustomerContractCollection();

		Date validUntil = aCustomerContractEO.getValidUntil();
		validUntil = BCsDateTimeUtils.resolveStartOfDay(validUntil, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		Date expectedValidSince = BCsDateTimeUtils.add(validUntil, BCsDateTimeUtils.MILLISECONDS_PER_DAY);

		BCcCustomerContractEO followUpCustomerContractEO = null;

		for (BCcCustomerContractEO customerContractEO : customerContractCollection) {
			if (BCsObjectUtils.objectsEqual(aCustomerContractEO, customerContractEO)) {
				continue;
			}

			Date validSince = customerContractEO.getValidSince();
			validSince = BCsDateTimeUtils.resolveStartOfDay(validSince, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

			if (BCsObjectUtils.objectsEqual(validSince, expectedValidSince)) {
				BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
				BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

				if (!BCnCustomerContractState.REFUSED.equals(contractState) && BCnCustomerContractState.CANCELED.equals(contractState)) {
					continue;
				}

				if (followUpCustomerContractEO == null) {
					followUpCustomerContractEO = customerContractEO;
				}
				else {
					Date createDate = customerContractEO.getCreateDate();
					Date followUpCreateDate = followUpCustomerContractEO.getCreateDate();

					if ((createDate != null) && (followUpCreateDate == null)) {
						followUpCustomerContractEO = customerContractEO;
					}
					else if ((createDate != null) /* && (followUpCreateDate != null) */ && (createDate.after(followUpCreateDate))) {
						followUpCustomerContractEO = customerContractEO;
					}
				}
			}
		}

		return followUpCustomerContractEO;
	}

	/**
	 * Resolves the last customer contract
	 *
	 * @param aCustomerContractEO Customer contract EO
	 * @param aLastCustomerContractEO The already calculated "last" customer contract
	 * @param aCurrentDate Current date
	 * @return the last customer contract
	 */
	private BCcCustomerContractEO resolveLastCustomerContract(
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractEO aLastCustomerContractEO,
			Date aCurrentDate) {

		if (aLastCustomerContractEO == null) {
			return aCustomerContractEO;
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = aLastCustomerContractEO.getLastCustomerContractHistory();
		BCnCustomerContractState lastContractState = lastCustomerContractHistoryEO.getContractState();

		if (BCnCustomerContractState.ACTIVE.equals(lastContractState)) {
			return aLastCustomerContractEO;
		}

		Date validSince = aCustomerContractEO.getValidSince();
		Date validUntil = aCustomerContractEO.getValidUntil();
		Date lastValidSince = aLastCustomerContractEO.getValidSince();
		Date lastValidUntil = aLastCustomerContractEO.getValidUntil();

		if (validSince.before(lastValidSince) && validSince.after(aCurrentDate)) {
			return aCustomerContractEO;
		}

		if (validUntil.after(lastValidUntil) && validUntil.before(aCurrentDate)) {
			return aCustomerContractEO;
		}

		if (validUntil.before(aCurrentDate) && lastValidSince.after(aCurrentDate)) {
			return aCustomerContractEO;
		}

		if (validSince.before(aCurrentDate) && validUntil.after(aCurrentDate)) {
			if (lastValidSince.before(aCurrentDate) && lastValidUntil.after(aCurrentDate)) {
				BCcCustomerContractHistoryEO customerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
				BCnCustomerContractState contractState = customerContractHistoryEO.getContractState();

				if (!BCnCustomerContractState.REFUSED.equals(contractState) && !BCnCustomerContractState.CANCELED.equals(contractState)) {
					return aCustomerContractEO;
				}
			}
			else {
				return aCustomerContractEO;
			}
		}

		return aLastCustomerContractEO;
	}

	/**
	 * Resolves whether the customer can be marked as "new customer"
	 *
	 * @param aCustomerEO the customer EO
	 * @return <code>true</code> if the customer is marked as "new customer"; <code>false</code>
	 * 		otherwise
	 */
	private boolean resolveIsNewCustomer(BCcCustomerEO aCustomerEO) {

		BCcCustomerContractEO lastCustomerContractEO = aCustomerEO.getLastCustomerContract();
		if (lastCustomerContractEO == null) {
			return false;
		}

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = lastCustomerContractEO.getLastCustomerContractHistory();
		BCnCustomerContractState contractState = lastCustomerContractHistoryEO.getContractState();

		if (!BCnCustomerContractState.ACTIVE.equals(contractState)) {
			return false;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date validSince = lastCustomerContractEO.getValidSince();

		Integer currentYear = BCsDateTimeUtils.createYearOfDate(
				currentDate,
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		Integer lastCustomerContractYear = BCsDateTimeUtils.createYearOfDate(
				validSince,
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		if (!BCsObjectUtils.objectsEqual(currentYear, lastCustomerContractYear)) {
			return false;
		}

		Collection<BCcCustomerContractEO> customerContractCollection = aCustomerEO.getCustomerContractCollection();
		BCcCustomerContractEO previousCustomerContractEO = customerContractCollection.stream()
				.filter(item -> {
					if (item.getValidSince().before(validSince)) {
						return false;
					}
					BCcCustomerContractHistoryEO itemLastCustomerContractHistoryEO = item.getLastCustomerContractHistory();
					BCnCustomerContractState itemContractState = itemLastCustomerContractHistoryEO.getContractState();

					return BCnCustomerContractState.EXPIRED.equals(itemContractState);
				})
				.max(Comparator.comparing(BCcCustomerContractEO::getValidSince))
				.orElse(null);

		if (previousCustomerContractEO == null) {
			return true;
		}

		Date previousValidSince = previousCustomerContractEO.getValidSince();
		long days = BCsDateTimeUtils.daysCountBetween(previousValidSince, validSince);

		return days >= MINIMAL_NEW_CUSTOMER_CONTRACT_DIFFERENCE_IN_DAYS;
	}
}
