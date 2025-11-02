package com.bcpraha.prj.sdsc.bl.core.system;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSystemCoreService}
 * </p>
 * <p>
 * Description: System core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 24 $
 * @date 16.3.2013 20:58:52
 */
public interface BCiSystemCoreService {

	/**
	 * Updates db indexes
	 */
	void updateDbIndexes();

	/**
	 * Cleans temporary files from the database
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 */
	void cleanDatabase(int aTemporaryDataMaxAge);

	/**
	 * Modifies user state
	 *
	 * @param aSessionUser the core session
	 * @param aUserId the identifier of the user
	 * @param aUserState the user state
	 */
	void modifyUserState(BCiSessionUser aSessionUser, BCcDataId aUserId, BCnUserState aUserState);

	/**
	 * Updates data of all salesmans
	 */
	void updateSalesmanData();

	/**
	 * Updates salesman data
	 *
	 * @param aSalesmanId the identifier of the salesman
	 */
	void updateSalesmanData(BCcDataId aSalesmanId);

	/**
	 * Validates user email
	 *
	 * @param aUserId the identifier of the user
	 * @param aNewUserEmail the new email
	 * @param aApplicationModule the application module
	 * @param aThrowException throw exception flag
	 * @return is user email valid
	 */
	boolean validateUserEmail(BCcDataId aUserId, String aNewUserEmail, BCnApplicationModule aApplicationModule, boolean aThrowException);

	/**
	 * Resolves salesman ids grouped in one account group
	 *
	 * @param aDepartmentId the department id
	 * @param aSalesmanId the salesman id of master user
	 * @return grouped salesman id list
	 */
	Set<BCcDataId> resolveGroupedSalesmanIdSet(BCcDataId aDepartmentId, BCcDataId aSalesmanId);

}
