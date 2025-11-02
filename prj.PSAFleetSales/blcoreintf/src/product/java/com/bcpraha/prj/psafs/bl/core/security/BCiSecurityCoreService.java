package com.bcpraha.prj.psafs.bl.core.security;

import com.bcpraha.common.common.datamng.BCcDataId;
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
 * @date 4/30/2020 10:08 AM
 */
public interface BCiSecurityCoreService {

	/**
	 * @param aUserId user id
	 * @param aPassword password
	 * @return is password verified
	 */
	boolean verifyUserPassword(BCcDataId aUserId, String aPassword);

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
		 * @return password
		 */
		String getPassword();

		/**
		 * @return encrypted password
		 */
		String getEncryptedPassword();

		/**
		 * @return encryption type
		 */
		BCnPasswordEncryptionType getEncryptionType();
	}

}
