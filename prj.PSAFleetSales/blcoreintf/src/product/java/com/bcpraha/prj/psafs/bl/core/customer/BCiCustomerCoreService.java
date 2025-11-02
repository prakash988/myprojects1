package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.function.Supplier;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService.BCiPasswordInfo;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCustomerCoreService}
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
 * @date 11. 12. 2013 11:14:11
 */
public interface BCiCustomerCoreService {

	/**
	 * Updates customer type
	 *
	 * @param aCustomerId Identifier of the customer
	 */
	void updateCustomerType(BCcDataId aCustomerId);

	/**
	 * Updates the customer's responsible users
	 *
	 * @param aCustomerId Identifier of the customer
	 */
	void updateCustomerResponsibleUsers(BCcDataId aCustomerId);

	/**
	 * Updates customer contracts
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 */
	void updateCustomerContracts(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Normalizes street name and street number for the given customer and all his customer persons
	 *
	 * @param aCustomerId Identifier of the customer
	 */
	void normalizeCustomerData(BCcDataId aCustomerId);

	/**
	 * Updates the customer email fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aUpdateCustomerPersons indicates whether the customer persons of this customer shall be
	 * 		processed too
	 */
	void updateCustomerEmail(BCiSessionUser aSessionUser, BCcDataId aCustomerId, boolean aUpdateCustomerPersons);

	/**
	 * Updates the customer person email fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 */
	void updateCustomerPersonEmail(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/* Customer user */

	/**
	 * Resolves the default user role for a customer user
	 *
	 * @param aSessionUser the session user
	 * @return the default user role
	 */
	BCnUserRole resolveDefaultCustomerUserRole(BCiSessionUser aSessionUser);

	/**
	 * Resolves the number of customer users for given customer
	 *
	 * @param aCustomerId the customer identifier
	 * @param aCustomerUserRole the customer user role
	 * @param aActive The activity flag
	 * @return the number of customer users
	 */
	Integer resolveCustomerUserCount(BCcDataId aCustomerId, BCnUserRole aCustomerUserRole, Boolean aActive);

	/**
	 * Resolves the maximal number of customer users for given customer
	 *
	 * @param aCustomerId the customer identifier
	 * @param aCustomerUserRole the customer user role
	 * @return the maximal number of customer users
	 */
	Integer resolveMaximalCustomerUserCount(BCcDataId aCustomerId, BCnUserRole aCustomerUserRole);

	/**
	 * @param aUserId user id
	 * @param aPassword password
	 * @param aDuplicatedPasswordExceptionSupplier exception supplier
	 * @return encrypted customer user password
	 */
	BCiPasswordInfo encryptCustomerUserPassword(
			BCcDataId aUserId,
			String aPassword,
			Supplier<RuntimeException> aDuplicatedPasswordExceptionSupplier);

	/**
	 * Generates customer user password
	 *
	 * @param aCustomerId the customer identifier
	 * @return generate customer user password
	 */
	BCiPasswordInfo generateCustomerUserPassword(BCcDataId aCustomerId);

	/**
	 * Deletes customer user
	 *
	 * @param aCustomerUserId the customer user identifier
	 */
	void deleteCustomerUser(BCcDataId aCustomerUserId);

}
