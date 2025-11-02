package com.bcpraha.prj.sdbp.dal.dao.system;

import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcDealerEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransshipPointEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserSessionEO;

/**
 * <p>
 * Title: {@link BCiSystemDAO}
 * </p>
 * <p>
 * Description: System DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1545 $
 * @date 10.2.2013 14:47:03
 */
public interface BCiSystemDAO extends BCiCommonDAO {

	/**
	 * Gets the current database schema version.
	 *
	 * @return current database schema version
	 */
	String getCurrentDatabaseSchemaVersion();

	/* User */

	/**
	 * Gets user according to the user identifier
	 *
	 * @param aUserId Identifier of the user
	 * @param aLockMode Lock mode
	 * @return User
	 */
	BCcUserEO getUser(BCcDataId aUserId, LockMode aLockMode);

	/**
	 * Finds an user according to the login name
	 *
	 * @param aSsoPortalUserIdent Identification of the SSO portal user
	 * @param aLoginName Login name
	 * @param aCaseInsensitive Search mode
	 * @return Found user or <code>null</code>
	 */
	BCcUserEO findUser(String aSsoPortalUserIdent, String aLoginName, boolean aCaseInsensitive);

	/**
	 * Inserts user
	 *
	 * @param aUserEO User EO
	 * @return reloaded user
	 */
	BCcUserEO insertUser(BCcUserEO aUserEO);

	/**
	 * Deletes user
	 *
	 * @param aUserEO User EO
	 */
	void deleteUser(BCcUserEO aUserEO);

	/**
	 * Gets user role definition
	 *
	 * @param aUserRole User role
	 * @return user role definition
	 */
	BCcUserRoleDefinitionEO getUserRoleDefinition(BCnUserRole aUserRole);

	/**
	 * Finds user role definition EO
	 *
	 * @param aExternalSsoUserRoleCode external sso user role code
	 * @return user role definition EO or NULL
	 */
	BCcUserRoleDefinitionEO findUserRoleDefinition(String aExternalSsoUserRoleCode);

	/**
	 * Gets list of user role definitions
	 *
	 * @return user role definition
	 */
	List<BCcUserRoleDefinitionEO> getUserRoleDefinitionList();

	/**
	 * Inserts user role
	 *
	 * @param aUserRoleEO user role EO
	 * @return inserted EO
	 */
	BCcUserRoleEO insertUserRole(BCcUserRoleEO aUserRoleEO);

	/**
	 * Deletes user role EO
	 *
	 * @param aUserRoleEO user role EO
	 */
	void deleteUserRole(BCcUserRoleEO aUserRoleEO);

	/**
	 * Gets the user com.bcpraha.prj.sdbp.bl.facade.session
	 *
	 * @param aUserSessionId The identifier of the user com.bcpraha.prj.sdbp.bl.facade.session
	 * @param aLockMode Lock mode
	 * @return the user com.bcpraha.prj.sdbp.bl.facade.session
	 */
	BCcUserSessionEO getUserSession(BCcDataId aUserSessionId, LockMode aLockMode);

	/**
	 * Inserts user com.bcpraha.prj.sdbp.bl.facade.session
	 *
	 * @param aUserSessionEO user com.bcpraha.prj.sdbp.bl.facade.session EO
	 * @return inserted EO
	 */
	BCcUserSessionEO insertUserSession(BCcUserSessionEO aUserSessionEO);

	/**
	 * Deletes user com.bcpraha.prj.sdbp.bl.facade.session
	 *
	 * @param aUserSessionEO user com.bcpraha.prj.sdbp.bl.facade.session EO
	 */
	void deleteUserSession(BCcUserSessionEO aUserSessionEO);

	/**
	 * Gets the list of user sessions of the given user
	 *
	 * @param aUserId Identifier of the user
	 * @return the list of user sessions
	 */
	List<BCcUserSessionEO> getUserSessionList(BCcDataId aUserId);


	/* Dealer */

	/**
	 * Gets dealer according to the dealer identifier
	 *
	 * @param aDealerId Identifier of the dealer
	 * @param aLockMode Lock mode
	 * @return Dealer
	 */
	BCcDealerEO getDealer(BCcDataId aDealerId, LockMode aLockMode);

	/**
	 * Finds dealer according to the given dealer number
	 *
	 * @param aDealerNumber dealer number
	 * @return found dealer or <code>null</code>
	 */
	BCcDealerEO findDealer(String aDealerNumber);

	/**
	 * Inserts dealer.
	 *
	 * @param aDealerEO EO to insert
	 * @return reloaded EO
	 */
	BCcDealerEO insertDealer(BCcDealerEO aDealerEO);

	/**
	 * Gets dealer list
	 *
	 * @return Dealer
	 */
	List<BCcDealerEO> getDealerList();

	/* Transship point */

	/**
	 * @param aTransshipPointId the transhipment point id
	 * @return the transship point
	 */
	BCcTransshipPointEO getTransshipPoint(BCcDataId aTransshipPointId);

	/**
	 * Finds the transship point according to the given code
	 *
	 * @param aTransshipPointNumber transship point code
	 * @return found transship point or <code>null</code>
	 */
	BCcTransshipPointEO findTransshipPoint(String aTransshipPointNumber);

	/**
	 * Inserts the transship point.
	 *
	 * @param aTransshipPointEO EO to insert
	 * @return reloaded EO
	 */
	BCcTransshipPointEO insertTransshipPoint(BCcTransshipPointEO aTransshipPointEO);

	/**
	 * @return transship point list
	 */
	List<BCcTransshipPointEO> getTransshipPointList();

	/* System configuration */

	/**
	 * @return gets system configuration
	 */
	BCcSystemConfigurationEO getSystemConfiguration();

	/**
	 * Generates promote action code
	 *
	 * @param aYear year
	 * @return car model code
	 */
	String generatePromoteActionCode(Integer aYear);

	/* Transaction */

	/**
	 * Gets user according to the transaction identifier
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aLockMode Lock mode
	 * @return the transaction
	 */
	BCcTransactionEO getTransaction(BCcDataId aTransactionId, LockMode aLockMode);

	/**
	 * Inserts the transaction
	 *
	 * @param aTransactionEO Transaction EO
	 * @return reloaded transaction
	 */
	BCcTransactionEO insertTransaction(BCcTransactionEO aTransactionEO);

	/**
	 * Deletes transactions
	 *
	 * @param aTransactionEO Transaction EO
	 */
	void deleteTransaction(BCcTransactionEO aTransactionEO);

	/**
	 * Gets list of transactions
	 *
	 * @param aCreateStartDate Create start date
	 * @param aCreateEndDate Create end date
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return list of transactions
	 */
	List<BCcTransactionEO> getTransactionList(Date aCreateStartDate, Date aCreateEndDate, Integer aStartIndex, Integer aRecordCount);

}
