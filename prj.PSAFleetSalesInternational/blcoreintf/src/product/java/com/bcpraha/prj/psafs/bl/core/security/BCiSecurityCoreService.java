package com.bcpraha.prj.psafs.bl.core.security;

import com.bcpraha.prj.psafs.bl.common.system.BCnPasswordEncryptionType;

/**
 * <p>
 * Title: {@link BCiSecurityCoreService}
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
 * @date 4 /30/2020 10:08 AM
 */
public interface BCiSecurityCoreService {

	/**
	 * Generate security user role matrix.
	 *
	 * @param aVersionNumber the aVersionNumber
	 */
	void generateSecurityUserRoleMatrix(String aVersionNumber);

	/**
	 * @param aPassword password
	 * @return password info
	 */
	BCiPasswordInfo encryptPassword(String aPassword);

	/**
	 * @param aPasswordEncryptionType password encryption type
	 * @param aPassword password
	 * @return encrypted password
	 */
	BCiPasswordInfo encryptPassword(BCnPasswordEncryptionType aPasswordEncryptionType, String aPassword);


	interface BCiPasswordInfo {

		/**
		 * Gets password.
		 *
		 * @return password password
		 */
		String getPassword();

		/**
		 * Gets encrypted password.
		 *
		 * @return encrypted password
		 */
		String getEncryptedPassword();

		/**
		 * Gets encryption type.
		 *
		 * @return encryption type
		 */
		BCnPasswordEncryptionType getEncryptionType();
	}

}
