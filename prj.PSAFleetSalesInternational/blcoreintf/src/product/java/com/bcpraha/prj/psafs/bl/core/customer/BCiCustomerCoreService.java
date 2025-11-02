package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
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
	 * @param aCustomerNationalIdent customer national ident
	 * @return normalized customer national ident
	 */
	String normalizeCustomerNationalIdent(String aCustomerNationalIdent);

	/**
	 * Updates customer relations
	 *
	 * @param aCustomerId the customer identifier
	 * @return customer flag change
	 */
	boolean updateCustomerRelations(BCcDataId aCustomerId);

	/**
	 * Updates customer type
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aNotifyCustomerChange notify external system about change in customer type
	 * @param aNotifySlaveCustomerChange notify external system about change in customer type of slave customers
	 * @return customer change flag
	 */
	boolean updateCustomerType(BCcDataId aCustomerId, boolean aNotifyCustomerChange, boolean aNotifySlaveCustomerChange);

	/**
	 * Updates the customer's responsible users
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer change flag
	 */
	boolean updateCustomerResponsibleUsers(BCcDataId aCustomerId);

	/**
	 * Updates the customer car pool data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aYear the year
	 * @return customer change flag
	 */
	boolean updateCustomerCarPoolProfileData(BCcDataId aCustomerId, Integer aYear);

	/**
	 * Normalizes street name and street number for the given customer and all his customer persons
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return customer change flag
	 */
	boolean normalizeCustomerData(BCcDataId aCustomerId);

	/**
	 * Updates the customer email fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @param aUpdateCustomerPersons indicates whether the customer persons of this customer shall be
	 * @return customer change flag
	 */
	boolean updateCustomerEmail(BCiSessionUser aSessionUser, BCcDataId aCustomerId, boolean aUpdateCustomerPersons);

	/**
	 * Updates the customer person email fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return customer change flag
	 */
	boolean updateCustomerPersonEmail(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves customer owner
	 *
	 * @param aCustomerId the customer id
	 * @param aMandantId the mandant
	 * @return customer owner
	 */
	BCcDataId resolveCustomerOwner(BCcDataId aCustomerId, BCcDataId aMandantId);

	/**
	 * Validates customer owner. If there is no owner for given customer, localized exception is thrown
	 *
	 * @param aCustomerId the customer id
	 * @param aInvalidContextList list of invalid contexts where the owner is missing
	 * @return validation result
	 */
	boolean validateCustomerOwner(BCcDataId aCustomerId, List<String> aInvalidContextList);

	/**
	 * Resolves responsible user role
	 *
	 * @param aCustomerCareType care type
	 * @return customer user role
	 */
	BCnUserRole[] resolveResponsibleUserRoles(BCnCustomerCareType aCustomerCareType);

	/**
	 * Finds the responsible KAM user for given customer
	 *
	 * @param aCustomerId the customer id
	 * @return the responsible KAM user or <code>null</code>
	 */
	BCcDataId findResponsibleKamUser(BCcDataId aCustomerId);

	/**
	 * Finds the responsible B2B user for given customer
	 *
	 * @param aCustomerId the customer id
	 * @param aMandantId mandant id
	 * @return the responsible B2B user or <code>null</code>
	 */
	BCcDataId findResponsibleZoneManagerUser(BCcDataId aCustomerId, BCcDataId aMandantId);

	/***
	 * Resolves master market mandant for customer rrdi context
	 *
	 * @param aMarketMandantId the market mandant id
	 * @return market mandant id or null if there is no master market mandant
	 */
	BCcDataId resolveCustomerRrdiNumberMasterMarketMandant(BCcDataId aMarketMandantId);

	/***
	 * Resolves slave market mandant for customer rrdi context
	 *
	 * @param aMarketMandantId the market mandant id
	 * @return market mandant id or null if there is no slave market mandant
	 */
	BCcDataId resolveCustomerRrdiNumberSlaveMarketMandant(BCcDataId aMarketMandantId);

	/**
	 * Deactivates customer rrdi number relation
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerRrdiNumberId customer rrdi number id
	 */
	void deactivateCustomerRrdiNumberRelation(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerRrdiNumberId);

	/**
	 * Finds or create customer user
	 *
	 * @param aCustomerId the customer id
	 * @param aLeaserCustomerId the leaser customer id
	 * @param aMarketMandantId the market mandant id
	 * @param aDefaultValidSince default valid since
	 * @param aDefaultValidUntil default valid until
	 * @return the customer leaser id
	 */
	BCcDataId findOrCreateCustomerLeaser(
			BCcDataId aCustomerId,
			BCcDataId aLeaserCustomerId,
			BCcDataId aMarketMandantId,
			Date aDefaultValidSince,
			Date aDefaultValidUntil);

	/**
	 * Updates customer leaser data
	 *
	 * @param aCustomerLeaserId customer leaser id
	 */
	void recalculateCustomerLeaserData(BCcDataId aCustomerLeaserId);

	/**
	 * Update current customer payment term
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId Identifier of the customer
	 * @return data changed
	 */
	boolean updateCustomerPaymentTerm(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves effective state (converts HOLD state to real state)
	 *
	 * @param aCustomerPaymentTermId customer payment term id
	 * @return effective state
	 */
	BCnCustomerPaymentTermState resolveEffectiveCustomerPaymentTermState(BCcDataId aCustomerPaymentTermId);

	/**
	 * @param aSessionUser session user
	 * @param aModificationContext session user
	 * @param aCustomerPaymentTermId customer id
	 */
	void createCustomerPaymentTermApproval(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcDataId aCustomerPaymentTermId);

	/**
	 * Checks if it is possible to create customer payment term for subsidiary
	 *
	 * @param aMasterCustomerId the master customer id
	 * @param aSlaveCustomerId the slave customer id
	 * @return <code>true</code> if it is possible to create customer payment term for subsidiary
	 */
	boolean resolveIsPossibleToReuseMasterCustomerPaymentTerm(BCcDataId aMasterCustomerId, BCcDataId aSlaveCustomerId);

	/**
	 * @param aSessionUser session user
	 * @param aModificationContext modification context
	 * @param aCustomerRelationId customer relation id
	 */
	void createCustomerPaymentTermForSubsidiary(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcDataId aCustomerRelationId);

	/**
	 * Updates authorizations for given approval item
	 *
	 * @param aSessionUser session user
	 * @param aCustomerPaymentTermApprovalItemId customer payment term approval item id
	 */
	void updateCustomerPaymentTermApprovalAuthorizations(BCiSessionUser aSessionUser, BCcDataId aCustomerPaymentTermApprovalItemId);

	/**
	 * Invalidates payment term approval
	 *
	 * @param aCustomerPaymentTermId customer payment term id
	 */
	void invalidateCustomerPaymentTermApproval(BCcDataId aCustomerPaymentTermId);

}
