package com.bcpraha.prj.psafs.bl.core.security;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnPasswordEncryptionType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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
 * @date 4/30/2020 10:23 AM
 */
@Service
public class BCcSecurityCoreService extends BCcCommonCoreService implements BCiSecurityCoreService {

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public boolean verifyUserPassword(BCcDataId aUserId, String aPassword) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		BCnPasswordEncryptionType passwordEncryptionType = userEO.getPasswordEncryptionType();
		String password = userEO.getPassword();
		boolean verified;
		switch (passwordEncryptionType) {
		case ARGON2:
			verified = passwordEncoder.matches(aPassword, password);
			break;
		case LEGACY:
			String encryptedPassword = BCsCommonUtils.encryptPassword(aPassword);
			verified = password.equals(encryptedPassword);
			break;
		default:
			throw new IllegalStateException("Unsupported implementation of BCnPasswordEncryptionType: " + passwordEncryptionType);
		}

		return verified;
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
