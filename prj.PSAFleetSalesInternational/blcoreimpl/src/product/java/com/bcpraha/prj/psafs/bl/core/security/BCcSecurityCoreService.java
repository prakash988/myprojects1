package com.bcpraha.prj.psafs.bl.core.security;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.EnumUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.spring.common.async.BCiAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnPasswordEncryptionType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.system.BCcSecurityManager;
import com.bcpraha.prj.psafs.bl.core.system.BCiApplicationSystemInfoProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcApplicationVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSecurityActionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSecurityActionUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemSharedLockEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcSecurityCoreService}
 * </p>
 * <p>
 * Description: security core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4 /30/2020 10:23 AM
 */
@Service
public class BCcSecurityCoreService extends BCcCommonCoreService implements BCiSecurityCoreService {

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private BCiSecurityUserRoleMatrixGeneratorStrategy securityUserRoleMatrixGeneratorStrategy;

	@Autowired
	private BCiApplicationSystemInfoProvider applicationSystemInfoProvider;

	@Autowired
	private BCiAsyncProcessTaskExecutor asyncProcessTaskExecutor;

	@PostConstruct
	private void initSecurityUserRoleMatrix() {

		boolean securityUserRoleMatrixGenerationOnInitEnabled = securityUserRoleMatrixGeneratorStrategy.isSecurityUserRoleMatrixGenerationOnInitEnabled();
		if (!securityUserRoleMatrixGenerationOnInitEnabled) {
			return;
		}

		asyncProcessTaskExecutor.createAsyncProcessTask(aProcessTask -> getTransactionalConcurrencyMediator().execute(
				() -> {

					BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

					BCcSystemSharedLockEO systemSharedLockEO = systemDAO.getSystemSharedLock(
							BCsCommonDaoConsts.APPLICATION_VERSION_LOCK_CODE,
							LockMode.PESSIMISTIC_WRITE);
					if (systemSharedLockEO == null) {
						throw new IllegalStateException("The application version lock was not found!");
					}

					String applicationVersion = applicationSystemInfoProvider.getApplicationVersion();
					this.generateSecurityUserRoleMatrix(applicationVersion);
				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Security context generation!"));

	}

	@Override
	public void generateSecurityUserRoleMatrix(String aVersionNumber) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcApplicationVersionEO applicationVersionEO = systemDAO.findApplicationVersion(aVersionNumber, LockMode.PESSIMISTIC_WRITE);
		if (applicationVersionEO != null) {
			return;
		}

		this.getLog().info("Security matrix generation starting [" + aVersionNumber + "]");
		applicationVersionEO = createApplicationVersion(aVersionNumber);

		Collection<Class<? extends BCiSecurityAction>> securityActionClassList = securityUserRoleMatrixGeneratorStrategy.getSecurityActionCollection();
		Collection<BCcUserRoleDefinitionEO> userRoleDefinitionList = securityUserRoleMatrixGeneratorStrategy.getUserRoleDefinitionCollection();

		generateSecurityActionUserRoleRelations(applicationVersionEO, userRoleDefinitionList, securityActionClassList);

		this.getLog().info("Security matrix generation finished [" + aVersionNumber + "]");
	}

	private <E extends Enum<E>> void generateSecurityActionUserRoleRelations(
			BCcApplicationVersionEO aApplicationVersionEO,
			Collection<BCcUserRoleDefinitionEO> aUserRoleDefinitionList,
			Collection<Class<? extends BCiSecurityAction>> aSecurityCationClassList) {

		Map<E, BCcSecurityActionEO> securityActionMap = new HashMap<>();

		for (BCcUserRoleDefinitionEO userRoleDefinitionEO : aUserRoleDefinitionList) {
			BCiSecurityManager securityManager = new BCcSecurityManager(
					userRoleDefinitionEO.getUserRole(),
					BCnMandant.PEUGEOT,
					true,
					false,
					true,
					true);
			for (Class<? extends BCiSecurityAction> actionClass : aSecurityCationClassList) {
				@SuppressWarnings("unchecked")
				Class<E> securityActionClass = (Class<E>) actionClass;
				List<E> enumList = EnumUtils.getEnumList(securityActionClass);

				for (E securityActionItem : enumList) {
					BCcSecurityActionEO securityActionEO = resolveSecurityAction(
							aApplicationVersionEO,
							securityActionClass,
							securityActionItem,
							securityActionMap);

					createSecurityActionUserRoleRelation(
							userRoleDefinitionEO,
							securityActionEO,
							(BCiSecurityAction) securityActionItem,
							securityManager);
				}
			}
		}
	}

	private BCcApplicationVersionEO createApplicationVersion(String aVersionNumber) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcApplicationVersionEO applicationVersionEO = new BCcApplicationVersionEO();

		applicationVersionEO.setVersionNumber(aVersionNumber);
		applicationVersionEO.setCreatedAt(BCsDateTimeUtils.createCurrentDate());

		return systemDAO.insertApplicationVersion(applicationVersionEO);
	}

	private <E extends Enum<E>> BCcSecurityActionEO resolveSecurityAction(
			BCcApplicationVersionEO aApplicationVersionEO,
			Class<E> aSecurityActionClass,
			E aSecurityActionItem,
			Map<E, BCcSecurityActionEO> aSecurityActionMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSecurityActionEO securityActionEO = aSecurityActionMap.get(aSecurityActionItem);

		if (securityActionEO != null) {
			return securityActionEO;
		}

		securityActionEO = new BCcSecurityActionEO();
		securityActionEO.setApplicationVersion(aApplicationVersionEO);
		securityActionEO.setSecurityActionClass(aSecurityActionClass.getSimpleName());
		securityActionEO.setSecurityActionCode(aSecurityActionItem.name());
		securityActionEO.setSecurityActionName(aSecurityActionItem.name());

		BCcSecurityActionEO newSecurityActionEO = systemDAO.insertSecurityAction(securityActionEO);
		aSecurityActionMap.put(aSecurityActionItem, newSecurityActionEO);

		return newSecurityActionEO;
	}

	private void createSecurityActionUserRoleRelation(
			BCcUserRoleDefinitionEO aUserRoleDefinitionEO,
			BCcSecurityActionEO aSecurityActionEO,
			BCiSecurityAction aSecurityAction,
			BCiSecurityManager aSecurityManager) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		boolean isEnabled = false;
		try {
			isEnabled = aSecurityManager.isPossibleTo(aSecurityAction);
		}
		catch (Throwable aException) {
			getLog().warn("Security manager configuration inconsistency! ", aException);
		}

		BCcSecurityActionUserRoleEO actionUserRoleEO = new BCcSecurityActionUserRoleEO();
		actionUserRoleEO.setSecurityAction(aSecurityActionEO);
		actionUserRoleEO.setUserRoleDefinition(aUserRoleDefinitionEO);
		actionUserRoleEO.setEnabled(isEnabled);
		systemDAO.insertSecurityActionUserRole(actionUserRoleEO);
	}

	@Override
	public BCiPasswordInfo encryptPassword(String aPassword) {

		String encryptedPassword = passwordEncoder.encode(aPassword);
		BCcPasswordInfo passwordInfo = new BCcPasswordInfo(aPassword, encryptedPassword, BCnPasswordEncryptionType.ARGON2);

		return passwordInfo;
	}

	@Override
	public BCiPasswordInfo encryptPassword(BCnPasswordEncryptionType aPasswordEncryptionType, String aPassword) {

		BCiPasswordInfo passwordInfo;
		switch (aPasswordEncryptionType) {
		case ARGON2:
			passwordInfo = encryptPassword(aPassword);
			break;
		case LEGACY:
			String encryptedPassword = BCsCommonUtils.encryptPassword(aPassword);
			passwordInfo = new BCcPasswordInfo(aPassword, encryptedPassword, aPasswordEncryptionType);
			break;
		default:
			throw new IllegalStateException("Unsupported implementation of BCnPasswordEncryptionType: " + aPasswordEncryptionType);
		}
		return passwordInfo;
	}

	private static class BCcPasswordInfo implements BCiPasswordInfo {

		private final String password;
		private final String encryptedPassword;
		private final BCnPasswordEncryptionType encryptionType;

		/**
		 * @param aPassword password
		 * @param aEncryptedPassword encrypted password
		 * @param aEncryptionType encryption type
		 */
		BCcPasswordInfo(String aPassword, String aEncryptedPassword, BCnPasswordEncryptionType aEncryptionType) {
			password = aPassword;
			encryptedPassword = aEncryptedPassword;
			encryptionType = aEncryptionType;
		}

		/**
		 * Gets password
		 *
		 * @return value of password
		 */
		public String getPassword() {
			return password;
		}

		/**
		 * Gets encryptedPassword
		 *
		 * @return value of encryptedPassword
		 */
		public String getEncryptedPassword() {
			return encryptedPassword;
		}

		/**
		 * Gets encryptionType
		 *
		 * @return value of encryptionType
		 */
		public BCnPasswordEncryptionType getEncryptionType() {
			return encryptionType;
		}
	}

}
