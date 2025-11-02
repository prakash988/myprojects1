package com.bcpraha.prj.psafs.bl.facade.customer;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerUserEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerUserInvitationMailService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerUserMailService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerUserPasswordMailService;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService.BCiPasswordInfo;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerUserITO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

/**
 * <p>
 * Title: {@link BCcCustomerUserFacade}
 * </p>
 * <p>
 * Description: The customer user facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 6. 12. 2015 19:14:20
 */
@Service
public class BCcCustomerUserFacade extends BCcCommonFacade implements BCiCustomerUserFacade {

	private static final String CUSTOMER_USER_ID_PARAM_NAME = "aCustomerUserId";
	private static final String CUSTOMER_ID_PARAM_NAME = "aCustomerId";

	@Autowired
	private BCcCustomerUserTOHelper customerUserTOHelper;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiCustomerUserInvitationMailService customerUserInvitationMailService;

	@Autowired
	private BCiCustomerUserPasswordMailService customerUserPasswordMailService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_USER_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerUserBrowseViewOTO getCustomerUserBrowseView(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcDataId customerId = resolveCustomerId(sessionUser, aCustomerId, false);

		List<BCiCustomerUserItemOTO> customerUserItemList = customerDAO.getCustomerUserItemList(
				sessionUser.getCurrentMandantId(),
				customerId,
				aDataFilter);
		Long customerUserCount = customerDAO.getCustomerUserCount(
				sessionUser.getCurrentMandantId(),
				customerId,
				aDataFilter);

		BCnPermissionLevel customerUserCreationPermissionLevel = customerSecurityResolver.resolveCustomerUserCreationPermissionLevel(
				sessionUser,
				customerId);
		BCnPermissionLevel customerUserListExportPermissionLevel = customerSecurityResolver.resolveCustomerUserListExportPermissionLevel(
				sessionUser,
				customerId);

		BCiCustomerUserBrowseViewOTO customerUserBrowseViewOTO = customerUserTOHelper.fillCustomerUserBrowseViewOTO(
				new BCcgdCustomerUserBrowseViewOTO(),
				customerUserItemList,
				customerUserCount,
				customerUserCreationPermissionLevel,
				customerUserListExportPermissionLevel
		);
		return customerUserBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_USER_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyCustomerUserGridConfiguration(
			BCcDataId aCustomerId,
			BCnCustomerUserGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		Set<String> excludedFieldNameSet = null;
		if (aCustomerId != null) {
			excludedFieldNameSet = Stream.of(
					BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER,
					BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CUSTOMER_NAME).collect(Collectors.toSet());
		}
		modifyGridConfiguration(aGridConfiguration, null, excludedFieldNameSet, null);
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_USER_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getCustomerUserBrowseExportAsyncProcess(final BCcDataId aCustomerId, final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerUserBrowseExport(
				aCustomerId,
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.EXPORT_CUSTOMER_USER_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCcDataId getCustomerUserBrowseExport(BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {
		return createCustomerUserBrowseExport(aCustomerId, aFilter, null);
	}

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCustomerUserBrowseExport(
			BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiSessionUser sessionUser = getSessionUser();

		final BCcDataId customerId = resolveCustomerId(sessionUser, aCustomerId, false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) aFilter1 -> {
					BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
					return customerDAO.getCustomerUserItemList(sessionUser.getCurrentMandantId(), customerId, aFilter1);
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.VIEW_CUSTOMER_USER, paramName = CUSTOMER_USER_ID_PARAM_NAME)
	public BCiCustomerUserDetailOTO getCustomerUserDetail(BCcDataId aCustomerUserId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerUserEO customerUserEO = customerDAO.getCustomerUser(aCustomerUserId, LockMode.NONE);
		BCcCustomerEO customerEO = customerUserEO.getCustomer();

		BCnUserRole customerUserRole = systemTOResolver.resolveUserRole(customerEO.getMandantId(), customerUserEO.getUser());

		Integer maximalCustomerUserCount = customerCoreService.resolveMaximalCustomerUserCount(customerEO.getCustomerId(), customerUserRole);
		Integer currentCustomerUserCount = customerCoreService.resolveCustomerUserCount(customerEO.getCustomerId(), customerUserRole, true);

		BCnPermissionLevel customerUserModificationPermissionLevel = customerSecurityResolver.resolveCustomerUserModificationPermissionLevel(
				sessionUser,
				aCustomerUserId);
		BCnPermissionLevel customerUserDeletionPermissionLevel = customerSecurityResolver.resolveCustomerUserDeletionPermissionLevel(
				sessionUser,
				aCustomerUserId);
		BCnPermissionLevel customerUserPasswordSendingPermissionLevel = customerSecurityResolver.resolveCustomerUserPasswordSendingPermissionLevel(
				sessionUser,
				aCustomerUserId);
		BCnPermissionLevel isActiveModificationPermissionLevel = customerSecurityResolver.resolveCustomerUserIsActiveModificationPermissionLevel(
				sessionUser,
				aCustomerUserId,
				false);

		BCiCustomerUserDetailOTO customerUserDetailOTO = customerUserTOHelper.fillCustomerUserDetailOTO(
				new BCcgdCustomerUserDetailOTO(),
				customerUserEO,
				customerUserRole,
				maximalCustomerUserCount,
				currentCustomerUserCount,
				customerUserModificationPermissionLevel,
				customerUserDeletionPermissionLevel,
				customerUserPasswordSendingPermissionLevel,
				isActiveModificationPermissionLevel);

		return customerUserDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_USER, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCustomerUserDetailOTO getCustomerUserDetailForNewCustomerUser(BCcDataId aCustomerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerId = resolveCustomerId(sessionUser, aCustomerId, true);

		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);

		BCnUserRole customerUserRole = customerCoreService.resolveDefaultCustomerUserRole(sessionUser);
		Integer maximalCustomerUserCount = customerCoreService.resolveMaximalCustomerUserCount(customerEO.getCustomerId(), customerUserRole);
		Integer currentCustomerUserCount = customerCoreService.resolveCustomerUserCount(customerEO.getCustomerId(), customerUserRole, true);

		BCnPermissionLevel customerUserModificationPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel customerUserDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerUserPasswordSendingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel isActiveModificationPermissionLevel = BCnPermissionLevel.ENABLED;

		BCiCustomerUserDetailOTO customerUserDetailOTO = customerUserTOHelper.fillCustomerUserDetailOTOForNewCustomerUser(
				new BCcgdCustomerUserDetailOTO(),
				customerUserRole,
				maximalCustomerUserCount,
				currentCustomerUserCount,
				customerUserModificationPermissionLevel,
				customerUserDeletionPermissionLevel,
				customerUserPasswordSendingPermissionLevel,
				isActiveModificationPermissionLevel);

		return customerUserDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.CREATE_CUSTOMER_USER, paramName = "aNewCustomerUserITO.customerId")
	public BCcDataId createCustomerUser(BCiNewCustomerUserITO aNewCustomerUserITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId customerId = resolveCustomerId(sessionUser, aNewCustomerUserITO.getCustomerId(), true);

		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.PESSIMISTIC_WRITE);

		/* User */
		String loginName = generateCustomerUserLoginName(customerEO, aNewCustomerUserITO);
		BCiPasswordInfo passwordInfo = customerCoreService.generateCustomerUserPassword(customerId);

		BCcUserEO newUserEO = new BCcUserEO();
		newUserEO.setLoginName(loginName);
		newUserEO.setPassword(passwordInfo.getEncryptedPassword());
		newUserEO.setPasswordEncryptionType(passwordInfo.getEncryptionType());
		newUserEO.setVisible(true);

		updateUser(newUserEO, aNewCustomerUserITO);

		newUserEO = systemDAO.insertUser(newUserEO);

		/* User role */
		BCnUserRole customerUserRole = customerCoreService.resolveDefaultCustomerUserRole(sessionUser);
		BCcUserRoleDefinitionEO userRoleDefinitionEO = systemDAO.getUserRoleDefinition(customerUserRole);

		BCcUserRoleEO newUserRoleEO = new BCcUserRoleEO();
		newUserRoleEO.setMandant(customerEO.getMandant());
		newUserRoleEO.setUser(newUserEO);
		newUserRoleEO.setUserRoleDefinition(userRoleDefinitionEO);

		systemDAO.insertUserRole(newUserRoleEO);

		/* Customer user */
		BCcCustomerUserEO newCustomerUserEO = new BCcCustomerUserEO();
		newCustomerUserEO.setCustomer(customerEO);
		newCustomerUserEO.setUser(newUserEO);
		newCustomerUserEO.setConsentToPersonDataProcessingGiven(false);
		newCustomerUserEO.setConsentToPersonDataProcessingGivenBy(null);
		newCustomerUserEO.setConsentToPersonDataProcessingGivenAt(null);

		updateCustomerUser(newCustomerUserEO, aNewCustomerUserITO);

		newCustomerUserEO = customerDAO.insertCustomerUser(newCustomerUserEO);

		return newCustomerUserEO.getCustomerUserId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.MODIFY_CUSTOMER_USER, paramName = "aChangedCustomerUserITO.customerUserId")
	public void modifyCustomerUser(BCiChangedCustomerUserITO aChangedCustomerUserITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerUserId = aChangedCustomerUserITO.getCustomerUserId();

		BCcCustomerUserEO customerUserEO = customerDAO.getCustomerUser(customerUserId, LockMode.PESSIMISTIC_WRITE);
		BCcUserEO userEO = customerUserEO.getUser();

		/* Data validation */
		if (!BCsObjectUtils.objectsEqual(userEO.isActive(), aChangedCustomerUserITO.getIsActive())) {
			BCnPermissionLevel customerUserIsActiveModificationPermissionLevel = customerSecurityResolver.resolveCustomerUserIsActiveModificationPermissionLevel(
					sessionUser,
					customerUserId,
					false);

			if (!BCnPermissionLevel.ENABLED.equals(customerUserIsActiveModificationPermissionLevel)) {
				throw new AccessDeniedException("The user activity can't be changed!");
			}
		}

		updateUser(userEO, aChangedCustomerUserITO);
		updateCustomerUser(customerUserEO, aChangedCustomerUserITO);
	}

	/**
	 * Updates the user record
	 *
	 * @param aUserEO the user
	 * @param aCustomerUserITO the source data
	 */
	private void updateUser(BCcUserEO aUserEO, BCiCustomerUserITO aCustomerUserITO) {

		aUserEO.setFirstName(aCustomerUserITO.getFirstName());
		aUserEO.setLastName(aCustomerUserITO.getLastName());
		aUserEO.setEmail(aCustomerUserITO.getEmail());
		aUserEO.setActive(aCustomerUserITO.getIsActive());
	}

	/**
	 * Updates the customer user record
	 *
	 * @param aCustomerUserEO the customer user
	 * @param aCustomerUserITO the source data
	 */
	private void updateCustomerUser(BCcCustomerUserEO aCustomerUserEO, BCiCustomerUserITO aCustomerUserITO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId salutationId = aCustomerUserITO.getSalutationId();

		BCcSalutationEO salutationEO = salutationId == null ? null : systemDAO.getSalutation(salutationId);

		aCustomerUserEO.setSalutation(salutationEO);
		aCustomerUserEO.setJobName(aCustomerUserITO.getJobName());
		aCustomerUserEO.setStreet(aCustomerUserITO.getStreet());
		aCustomerUserEO.setStreetNumber(aCustomerUserITO.getStreetNumber());
		aCustomerUserEO.setCity(aCustomerUserITO.getCity());
		aCustomerUserEO.setZip(aCustomerUserITO.getZip());
		aCustomerUserEO.setBusinessPhone(aCustomerUserITO.getBusinessPhone());
		aCustomerUserEO.setFax(aCustomerUserITO.getFax());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DELETE_CUSTOMER_USER, paramName = CUSTOMER_USER_ID_PARAM_NAME)
	public void deleteCustomerUser(BCcDataId aCustomerUserId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerUserEO customerUserEO = customerDAO.getCustomerUser(aCustomerUserId, LockMode.PESSIMISTIC_WRITE);
		BCcUserEO userEO = customerUserEO.getUser();

		customerDAO.deleteCustomerUser(customerUserEO);
		customerDAO.flush();

		systemDAO.deleteUser(userEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DELETE_CURRENT_CUSTOMER_USER)
	public void deleteCurrentCustomerUser() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerUserEO customerUserEO = customerDAO.findCustomerUser(sessionUser.getCurrentCustomerId(), sessionUser.getUserId());

		customerCoreService.deleteCustomerUser(customerUserEO.getCustomerUserId());

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.SEND_CUSTOMER_USER_PASSWORD, paramName = CUSTOMER_USER_ID_PARAM_NAME)
	public void sendCustomerUserPassword(BCcDataId aCustomerUserId) {

		final BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		final BCcCustomerUserEO customerUserEO = customerDAO.getCustomerUser(aCustomerUserId, LockMode.PESSIMISTIC_WRITE);
		BCcCustomerEO customerEO = customerUserEO.getCustomer();

		final BCiPasswordInfo passwordInfo = customerCoreService.generateCustomerUserPassword(customerEO.getCustomerId());

		BCiCustomerUserMailService customerUserMailService;
		if (customerUserEO.getFirstLoginDate() == null) {
			customerUserMailService = customerUserInvitationMailService;
		}
		else {
			customerUserMailService = customerUserPasswordMailService;
		}

		customerUserMailService.sendEmail(() -> {
			BCiCustomerUserEmailDataOTO customerUserEmailDataOTO = resolveCustomerUserEmailData(
					sessionUser,
					customerUserEO,
					passwordInfo.getPassword());
			return customerUserEmailDataOTO;
		});

		BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCcUserEO userEO = customerUserEO.getUser();

		userEO.setPassword(passwordInfo.getEncryptedPassword());
		userEO.setPasswordEncryptionType(passwordInfo.getEncryptionType());
		customerUserEO.setPasswordSentBy(currentUserEO);
		customerUserEO.setPasswordSentAt(BCsDateTimeUtils.createCurrentDate());
		customerUserEO.setFirstLoginDate(null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CUSTOMER_SECURITY_ACTION.DEACTIVATE_CUSTOMER_USERS)
	public void deactivateCustomerUsers(int aPasswordMaxAge) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		calendar.add(Calendar.DATE, -aPasswordMaxAge);

		Date date = BCsDateTimeUtils.getStartOfDay(calendar);

		List<BCcCustomerUserEO> customerUserList = customerDAO.getCustomerUserList(null, false, date, null);

		for (BCcCustomerUserEO customerUserEO : customerUserList) {
			getTransactionalConcurrencyMediator().execute(
					() -> customerCoreService.deleteCustomerUser(customerUserEO.getCustomerUserId()),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Customer user deactivation job - customerUserId: " + customerUserEO.getUserId());
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnUserRole> getAvailableCustomerUserRoleList() {
		List<BCnUserRole> userRoleList = new ArrayList<>();

		for (BCnUserRole userRole : BCnUserRole.values()) {
			if (userRole.isCustomerUserRole() && !BCnUserRole.CUSTOMER.equals(userRole)) {
				userRoleList.add(userRole);
			}
		}

		return userRoleList;
	}

	/**
	 * Resolves the customer user email data
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerUserEO the customer user EO
	 * @param aNewPassword the new password
	 * @return the customer user email data
	 */
	private BCiCustomerUserEmailDataOTO resolveCustomerUserEmailData(
			BCiSessionUser aSessionUser,
			BCcCustomerUserEO aCustomerUserEO,
			String aNewPassword) {

		BCcCustomerEO customerEO = aCustomerUserEO.getCustomer();

		BCcUserEO salesAreaResponsibleKamUserEO = customerTOResolver.findSalesAreaResponsibleKamUser(customerEO);

		BCiCustomerUserEmailDataOTO customerUserEmailDataOTO = customerUserTOHelper.fillCustomerUserEmailDataOTO(
				new BCcgdCustomerUserEmailDataOTO(),
				aCustomerUserEO,
				salesAreaResponsibleKamUserEO,
				aNewPassword,
				aSessionUser.getUserDisplayName());
		return customerUserEmailDataOTO;
	}

	/**
	 * Resolves the customer identifier
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId the customer identifier
	 * @return the customer identifier
	 */
	private BCcDataId resolveCustomerId(BCiSessionUser aSessionUser, BCcDataId aCustomerId, boolean aCustomerIdRequired) {

		BCcDataId customerId = aCustomerId;
		if (customerId == null) {
			customerId = aSessionUser.getCurrentCustomerId();
		}

		if ((customerId == null) && (aCustomerIdRequired)) {
			throw new IllegalArgumentException("Unknown customer identifier [null]!");
		}

		return customerId;
	}

	/**
	 * Generates the login name for the new customer user
	 *
	 * @param aCustomerEO the associated customer
	 * @param aNewCustomerUserITO the customer user data
	 * @return the generated login name
	 */
	private String generateCustomerUserLoginName(BCcCustomerEO aCustomerEO, BCiNewCustomerUserITO aNewCustomerUserITO) {

		String lastName = aNewCustomerUserITO.getLastName();
		lastName = lastName.replace(' ', '_');

		String normalizedLastName = Normalizer.normalize(lastName.toUpperCase(), Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]", "");

		String loginName = aCustomerEO.getBusinessCustomerNumber() + "_" + normalizedLastName;
		loginName = systemTOResolver.generateUniqueLoginName(loginName);

		return loginName;
	}

}
