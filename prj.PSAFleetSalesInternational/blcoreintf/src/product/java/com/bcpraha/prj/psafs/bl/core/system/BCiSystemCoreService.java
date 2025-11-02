package com.bcpraha.prj.psafs.bl.core.system;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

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
 * @version $Rev$
 * @date 16.3.2013 20:58:52
 */
public interface BCiSystemCoreService {

	/**
	 * Cleans temporary files from the database
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 */
	void cleanDatabase(int aTemporaryDataMaxAge);

	/**
	 * Cleans old historic data
	 */
	void cleanHistoryData();

	/**
	 * Resolves the user role for the given mandant
	 *
	 * @param aMarketId The identifier of the market
	 * @param aMandantId The identifier of the mandant
	 * @param aUserId the identifier of the user
	 * @return the user role or <code>null</code>
	 */
	BCnUserRole resolveUserRole(BCcDataId aMarketId, BCcDataId aMandantId, BCcDataId aUserId);

	/**
	 * Resolves whether the user role exists for given mandant
	 *
	 * @param aMarketId The identifier of the market
	 * @param aUserId the identifier of the user
	 * @param aIsConfidentialDataAccessible is confidential data accessible
	 * @param aUserRoleCollection the collection of supported user roles
	 * @return <code>true</code> if the user role exists, <code>false</code> otherwise
	 */
	boolean resolveUserRoleExists(
			BCcDataId aMarketId,
			BCcDataId aUserId,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection);

	/**
	 * Encodes the transaction code
	 *
	 * @param aTransactionContext the transaction context
	 * @param aDataId the identifier of the data
	 * @return the transaction code
	 */
	String generateTransactionCode(BCnTransactionContext aTransactionContext, BCcDataId aDataId);

	/**
	 * Validates the transaction code
	 *
	 * @param aTransactionCode the transaction code
	 * @param aTransactionContext the transaction context
	 * @param aDataId the identifier of the data
	 */
	void validateTransactionCode(String aTransactionCode, BCnTransactionContext aTransactionContext, BCcDataId aDataId);

	/**
	 * Clears the system configuration caches
	 */
	void clearSystemConfigurationCaches();

}
