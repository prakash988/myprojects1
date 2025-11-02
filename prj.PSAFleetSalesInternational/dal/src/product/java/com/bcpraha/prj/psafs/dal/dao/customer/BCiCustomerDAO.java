package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerPaymentTermStateCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerProtocolCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolStateCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerbranch.BCiCustomerBranchItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerorigin.BCiCustomerOriginItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermApprovalFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerRrdiNumberRelationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeConversionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDvlaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermApprovalItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonResponsiblePersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerProtocolStatisticsEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerReportDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerReportDocumentItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerTrafficLightEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLeaserLogEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerLogEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCiCustomerDAO}
 * </p>
 * <p>
 * Description: Customer DAO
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
 * @date 10.2.2013 14:43:21
 */
public interface BCiCustomerDAO extends BCiCommonDAO {

	/* Library data */

	/**
	 * Gets customer classification
	 *
	 * @param aCustomerClassificationId Identifier of the customer classification
	 * @return customer classification
	 */
	BCcCustomerClassificationEO getCustomerClassification(BCcDataId aCustomerClassificationId);

	/**
	 * Finds customer classification for given code and mandant
	 *
	 * @param aMarketId Identifier of the mandant
	 * @param aCustomerClassificationCode customer classification code
	 * @return customer classification
	 */
	BCcCustomerClassificationEO getCustomerClassification(BCcDataId aMarketId, String aCustomerClassificationCode);

	/**
	 * Gets customer classification list
	 *
	 * @param aMarketId Identifier of the market
	 * @param aCustomerCareType Customer care type
	 * @return customer classification list
	 */
	List<BCcCustomerClassificationEO> getCustomerClassificationList(BCcDataId aMarketId, BCnCustomerCareType aCustomerCareType);

	/**
	 * Gets customer business type
	 *
	 * @param aCustomerBusinessTypeId Identifier of the customer business type
	 * @return customer business type
	 */
	BCcCustomerBusinessTypeEO getCustomerBusinessType(BCcDataId aCustomerBusinessTypeId);

	/**
	 * Finds customer business type
	 *
	 * @param aCustomerCareType the customer care type
	 * @param aCustomerBusinessTypeCode customer business type code
	 * @return customer business type
	 */
	BCcCustomerBusinessTypeEO findCustomerBusinessType(BCnCustomerCareType aCustomerCareType, String aCustomerBusinessTypeCode);

	/**
	 * Gets customer business type list
	 *
	 * @param aIsInternational is international
	 * @param aCustomerCareType customer care type
	 * @return customer business type list
	 */
	List<BCcCustomerBusinessTypeEO> getCustomerBusinessTypeList(Boolean aIsInternational, BCnCustomerCareType aCustomerCareType);

	/**
	 * Finds customer business type conversion
	 *
	 * @param aSourceCustomerBusinessTypeId source customer business type id
	 * @param aSourceCustomerCareType source customer care type
	 * @param aTargetCustomerCareType target customer care type
	 * @return customer business type conversion
	 */
	BCcCustomerBusinessTypeConversionEO findCustomerBusinessTypeConversion(
			BCcDataId aSourceCustomerBusinessTypeId,
			BCnCustomerCareType aSourceCustomerCareType,
			BCnCustomerCareType aTargetCustomerCareType);

	/**
	 * Gets customer business classification
	 *
	 * @param aCustomerBusinessClassificationId Identifier of the customer business classification
	 * @return customer business classification
	 */
	BCcCustomerBusinessClassificationEO getCustomerBusinessClassification(BCcDataId aCustomerBusinessClassificationId);

	/**
	 * Gets customer business classification list
	 *
	 * @param aMarketId market id
	 * @return customer business classification list
	 */
	List<BCcCustomerBusinessClassificationEO> getCustomerBusinessClassificationList(BCcDataId aMarketId);

	/**
	 * Gets customer category
	 *
	 * @param aCustomerCategoryId Identifier of the customer category
	 * @return customer category
	 */
	BCcCustomerCategoryEO getCustomerCategory(BCcDataId aCustomerCategoryId);

	/**
	 * Finds the customer category
	 *
	 * @param aCustomerCategoryCode the code of the customer category
	 * @return customer category or null
	 */
	BCcCustomerCategoryEO findCustomerCategory(String aCustomerCategoryCode);

	/**
	 * Gets customer category list
	 *
	 * @return customer category list
	 */
	List<BCcCustomerCategoryEO> getCustomerCategoryList();

	/**
	 * Gets customer traffic light
	 *
	 * @param aCustomerTrafficLightId Identifier of the customer traffic light
	 * @return customer traffic light
	 */
	BCcCustomerTrafficLightEO getCustomerTrafficLight(BCcDataId aCustomerTrafficLightId);

	/**
	 * Finds the customer traffic light
	 *
	 * @param aIsInternational is international
	 * @param aCustomerTrafficLightCode the code of the customer traffic light
	 * @return customer traffic light or null
	 */
	BCcCustomerTrafficLightEO findCustomerTrafficLight(Boolean aIsInternational, String aCustomerTrafficLightCode);

	/**
	 * Gets customer traffic light list
	 *
	 * @param aIsInternational is international
	 * @return customer traffic light list
	 */
	List<BCcCustomerTrafficLightEO> getCustomerTrafficLightList(Boolean aIsInternational);

	/* Customer origin */

	/**
	 * Gets customer origin
	 *
	 * @param aCustomerOriginId Identifier of the customer origin
	 * @param aLockMode lock mode
	 * @return customer origin
	 */
	BCcCustomerOriginEO getCustomerOrigin(BCcDataId aCustomerOriginId, LockMode aLockMode);

	/**
	 * Resolves if a customer origin is referenced or not.
	 *
	 * @param aCustomerOriginId ID of a customer origin
	 * @return <code>true</code> if the customer origin is referenced
	 */
	boolean resolveIsCustomerOriginReferenced(BCcDataId aCustomerOriginId);

	/**
	 * Inserts customer origin.
	 *
	 * @param aCustomerOriginEO Customer Origin EO
	 * @return reloaded customer origin
	 */
	BCcCustomerOriginEO insertCustomerOrigin(BCcCustomerOriginEO aCustomerOriginEO);

	/**
	 * Deletes customer origin.
	 *
	 * @param aCustomerOriginEO Customer Origin EO
	 */
	void deleteCustomerOrigin(BCcCustomerOriginEO aCustomerOriginEO);

	/**
	 * Gets customer origin list
	 *
	 * @param aMarketId market id
	 * @param aCustomerOriginGroupId Identifier of the customer origin group
	 * @param aCustomerCareType customer care type
	 * @param aActive Activity filter
	 * @param aCustomerOriginName customer origin name
	 * @param aCustomerOriginCode customer origin code
	 * @param aExternalCustomerOriginCode external customer origin code
	 * @return customer origin list
	 */
	List<BCcCustomerOriginEO> getCustomerOriginList(
			BCcDataId aMarketId,
			BCcDataId aCustomerOriginGroupId,
			BCnCustomerCareType aCustomerCareType,
			Boolean aActive,
			String aCustomerOriginName,
			String aCustomerOriginCode,
			String aExternalCustomerOriginCode);

	/**
	 * Gets customer origin item list
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return list of customer origin items
	 */
	List<BCiCustomerOriginItemOTO> getCustomerOriginItemList(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of customer origin items
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return number of customer origin items
	 */
	Long getCustomerOriginItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets customer origin group
	 *
	 * @param aCustomerOriginGroupId Identifier of the customer origin group
	 * @return customer originGroup
	 */
	BCcCustomerOriginGroupEO getCustomerOriginGroup(BCcDataId aCustomerOriginGroupId);

	/**
	 * Inserts customer origin group
	 *
	 * @param aCustomerOriginGroupEO customer origin group EO
	 * @return customer origin group
	 */
	BCcCustomerOriginGroupEO insertCustomerOriginGroup(BCcCustomerOriginGroupEO aCustomerOriginGroupEO);

	/**
	 * Gets customer origin group list
	 *
	 * @param aMarketId Identifier of the market
	 * @param aCustomerCareType the customer care type filter
	 * @param aActive Activity filter
	 * @return customer origin group list
	 */
	List<BCcCustomerOriginGroupEO> getCustomerOriginGroupList(BCcDataId aMarketId, BCnCustomerCareType aCustomerCareType, Boolean aActive);


	/* Customer DVLA */

	/**
	 * Gets customer DVLA EO by ID
	 *
	 * @param aCustomerDvlaId Id of customer DVLA
	 * @param aLockMode lock mode
	 * @return customer DVLA EO
	 */
	BCcCustomerDvlaEO getCustomerDvla(BCcDataId aCustomerDvlaId, LockMode aLockMode);

	/**
	 * Inserts customer DVLA EO
	 *
	 * @param aCustomerDvlaEO EO to insert
	 * @return reloaded EO
	 */
	BCcCustomerDvlaEO insertCustomerDvla(BCcCustomerDvlaEO aCustomerDvlaEO);

	/**
	 * Deletes the customer DVLA
	 *
	 * @param aCustomerDvlaEO Customer DVLA EO
	 */
	void deleteCustomerDvla(BCcCustomerDvlaEO aCustomerDvlaEO);

	/* Customer interest */

	/**
	 * Gets customer interest
	 *
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @param aLockMode lock mode
	 * @return customer interest
	 */
	BCcCustomerInterestEO getCustomerInterest(BCcDataId aCustomerInterestId, LockMode aLockMode);

	/**
	 * Finds customer interest
	 *
	 * @param aCustomerInterestGroupId customer interest group ID
	 * @param aCustomerInterestCode customer interest code to search for
	 * @param aCustomerInterestName customer interest name
	 * @return found EO or <code>null</code>
	 */
	BCcCustomerInterestEO findCustomerInterest(
			BCcDataId aCustomerInterestGroupId,
			String aCustomerInterestCode,
			String aCustomerInterestName);

	/**
	 * Inserts customer interest
	 *
	 * @param aCustomerInterestEO EO to insert
	 * @return reloaded EO
	 */
	BCcCustomerInterestEO insertCustomerInterest(BCcCustomerInterestEO aCustomerInterestEO);

	/**
	 * Deletes customer interest EO
	 *
	 * @param aCustomerInterestEO EO to be deleted
	 */
	void deleteCustomerInterest(BCcCustomerInterestEO aCustomerInterestEO);

	/**
	 * Resolves whether the customer interest is referenced or not
	 *
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return <code>true</code> if the customer interest is referenced or not
	 */
	boolean resolveIsCustomerInterestReferenced(BCcDataId aCustomerInterestId);

	/**
	 * Gets customer interest list
	 *
	 * @param aMarketId Identifier of the market
	 * @param aCustomerInterestType The type of the customer interest
	 * @param aActive Activity filter
	 * @return customer interest list
	 */
	List<BCcCustomerInterestEO> getCustomerInterestList(BCcDataId aMarketId, BCnCustomerInterestType aCustomerInterestType, Boolean aActive);

	/**
	 * Get list of currently filtered customer interests
	 *
	 * @param aMarketId Identifier of the market
	 * @param aDataFilter customer data filter
	 * @return customer interest list
	 */
	List<BCiCustomerInterestItemOTO> getCustomerInterestItemList(BCcDataId aMarketId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available customer interests.
	 *
	 * @param aMarketId Identifier of the market
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getCustomerInterestItemCount(BCcDataId aMarketId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets customer interest group
	 *
	 * @param aCustomerInterestGroupId customer interest group ID
	 * @param aLockMode lock mode
	 * @return found EO
	 */
	BCcCustomerInterestGroupEO getCustomerInterestGroup(BCcDataId aCustomerInterestGroupId, LockMode aLockMode);

	/**
	 * Gets customer interest group list
	 *
	 * @param aMarketId Identifier of the market
	 * @param aCustomerInterestType The type of the customer interest
	 * @return customer interest group list
	 */
	List<BCcCustomerInterestGroupEO> getCustomerInterestGroupList(BCcDataId aMarketId, BCnCustomerInterestType aCustomerInterestType);

	/* Customer branch */

	/**
	 * Gets customer branch
	 *
	 * @param aCustomerBranchId Identifier of the customer branch
	 * @param aLockMode lock mode
	 * @return customer branch
	 */
	BCcCustomerBranchEO getCustomerBranch(BCcDataId aCustomerBranchId, LockMode aLockMode);

	/**
	 * Finds customer branch
	 *
	 * @param aMarketId Identifier of the market
	 * @param aCustomerBranchCode customer branch code
	 * @return customer branch
	 */
	BCcCustomerBranchEO findCustomerBranch(BCcDataId aMarketId, String aCustomerBranchCode);

	/**
	 * Finds customer branch
	 *
	 * @param aMarketId Identifier of the market
	 * @param aExternalCustomerBranchCode external customer branch code
	 * @return customer branch
	 */
	BCcCustomerBranchEO findCustomerBranchByExternalCode(
			BCcDataId aMarketId,
			String aExternalCustomerBranchCode);

	/**
	 * Resolves if a customer branch is referenced or not.
	 *
	 * @param aCustomerBranchId ID of a customer branch
	 * @return <code>true</code> if the customer branch is referenced
	 */
	boolean resolveIsCustomerBranchReferenced(BCcDataId aCustomerBranchId);

	/**
	 * Inserts customer branch.
	 *
	 * @param aCustomerBranchEO Customer Branch EO
	 * @return reloaded customer branch
	 */
	BCcCustomerBranchEO insertCustomerBranch(BCcCustomerBranchEO aCustomerBranchEO);

	/**
	 * Deletes customer branch.
	 *
	 * @param aCustomerBranchEO Customer Branch EO
	 */
	void deleteCustomerBranch(BCcCustomerBranchEO aCustomerBranchEO);

	/**
	 * Gets customer branch list
	 *
	 * @param aMarketId Identifier of the market
	 * @param aActive Activity filter
	 * @param aCustomerBranchName customer branch name
	 * @param aCustomerBranchCode customer branch code
	 * @param aExternalCustomerBranchCode external customer branch code
	 * @return customer branch list
	 */
	List<BCcCustomerBranchEO> getCustomerBranchList(
			BCcDataId aMarketId,
			Boolean aActive,
			String aCustomerBranchName,
			String aCustomerBranchCode,
			String aExternalCustomerBranchCode);

	/**
	 * Gets customer branch item list
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return list of customer branch items
	 */
	List<BCiCustomerBranchItemOTO> getCustomerBranchItemList(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of customer branch items
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return number of customer branch items
	 */
	Long getCustomerBranchItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts customer branch group
	 *
	 * @param aCustomerBranchGroupEO customer branch group EO
	 * @return customer branch group
	 */
	BCcCustomerBranchGroupEO insertCustomerBranchGroup(BCcCustomerBranchGroupEO aCustomerBranchGroupEO);

	/**
	 * Finds customer branch group for the given market.
	 *
	 * @param aMarketId Identifier of the market
	 * @return found customer branch group or <code>null</code>
	 */
	List<BCcCustomerBranchGroupEO> getCustomerBranchGroupList(BCcDataId aMarketId);

	/* Customer */

	/**
	 * Gets customer
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aLockMode Lock mode
	 * @return customer
	 */
	BCcCustomerEO getCustomer(BCcDataId aCustomerId, LockMode aLockMode);

	/**
	 * Finds customer according to the customer code
	 *
	 * @param aMarketId Identifier of the market
	 * @param aCustomerCode the customer code
	 * @return found customer or <code>null</code>
	 */
	BCcCustomerEO findCustomer(BCcDataId aMarketId, String aCustomerCode);

	/**
	 * Finds customer according to the national ident. Parent customer is preferred in case of shared national id among customer structure.
	 *
	 * @param aMarketId Identifier of the market
	 * @param aCustomerNationalIdent the customer national ident
	 * @return found customer or <code>null</code>
	 */
	BCcCustomerEO findCustomerByNationalIdent(BCcDataId aMarketId, String aCustomerNationalIdent);

	/**
	 * @param aMarketMandantId the market mandant id
	 * @param aRrdiNumber rrdi number
	 * @param aReferenceDate reference date
	 * @return customer
	 */
	BCcCustomerEO findCustomerByRrdi(BCcDataId aMarketMandantId, String aRrdiNumber, Date aReferenceDate);

	/**
	 * Resolves whether the customer is referenced or not
	 *
	 * @param aCustomerId Identifier of the person
	 * @return <code>true</code> if the customer is referenced or not
	 */
	boolean resolveIsCustomerReferenced(BCcDataId aCustomerId);

	/**
	 * Inserts customer
	 *
	 * @param aCustomerEO Customer EO
	 * @return reloaded customer
	 */
	BCcCustomerEO insertCustomer(BCcCustomerEO aCustomerEO);

	/**
	 * Deletes customer data
	 *
	 * @param aCustomerEO Customer EO
	 */
	void deleteCustomer(BCcCustomerEO aCustomerEO);

	/**
	 * Gets the list of customers
	 *
	 * @param aCustomerIdCollection the collection of customer identifiers
	 * @return the list of customers
	 */
	List<BCcCustomerEO> getCustomerList(Collection<BCcDataId> aCustomerIdCollection);

	/**
	 * Gets the list of customers
	 *
	 * @param aMarketId Identifier of the market
	 * @param aCustomerNationalIdent customer national ident
	 * @param aCustomerVatIdent customer vat ident
	 * @param aDunsNumber customer duns number
	 * @param aMasterCustomerExists master customer exists
	 * @return the list of customers
	 */
	List<BCcCustomerEO> getCustomerList(
			BCcDataId aMarketId,
			String aCustomerNationalIdent,
			String aCustomerVatIdent, String aDunsNumber,
			Boolean aMasterCustomerExists);

	/**
	 * Finds customers data according to specified search pattern
	 *
	 * @param aMarketCondition market condition
	 * @param aMarketId Identifier of the market
	 * @param aCustomerProtocolCondition the customer protocol condition
	 * @param aExcludedCustomerIds excluded customer ids
	 * @param aCustomerCareType care type
	 * @param aCustomerTypes Array of customer types
	 * @param aMasterCustomerRelationIdCollection ids of master customer in relation with given customers
	 * @param aCustomerLeaserIdCollection customer leasers in leaser relation with given customer
	 * @param aLeaserCustomerIdCollection leaser customers in leaser relation with given customer
	 * @param aIsLeaser the "leaser" filter
	 * @param aCustomerRelationTypes Array of customer relation types
	 * @param aResponsibleSalesAreaKamUserIds Array of responsible sales area KAM users
	 * @param aIsDirectCustomerCare is direct customer care?
	 * @param aCustomerBranchIds Array of customer branch identifiers
	 * @param aCustomerInterestIds Array of customer interest identifiers
	 * @param aZipCodes Array of zip codes
	 * @param aSearchPattern Search pattern
	 * @param aRecordCount record count
	 * @return List of found customers
	 */
	List<BCcCustomerEO> getCustomerList(
			BCiMarketCondition aMarketCondition,
			BCcDataId aMarketId,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCcDataId[] aExcludedCustomerIds,
			BCnCustomerCareType aCustomerCareType,
			BCnCustomerType[] aCustomerTypes,
			Collection<BCcDataId> aMasterCustomerRelationIdCollection,
			Collection<BCcDataId> aCustomerLeaserIdCollection,
			Collection<BCcDataId> aLeaserCustomerIdCollection,
			Boolean aIsLeaser,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			String[] aZipCodes,
			String aSearchPattern,
			Integer aRecordCount);

	/**
	 * Finds customers data according to specified search pattern and returns only projected IDs
	 *
	 * @param aMarketCondition market condition
	 * @param aMarketId market id
	 * @param aKamDistrictIdSet kam district id set
	 * @param aSalesAreaIdSet sales area id set
	 * @param aCustomerCareType customer care type
	 * @param aCustomerTypes Array of customer types
	 * @param aMasterCustomerId master customer id
	 * @param aCustomerRelationTypes Array of customer relation types
	 * @param aResponsibleSalesAreaKamUserIds Array of responsible sales area KAM users
	 * @param aCustomerClassificationId customer classification ID
	 * @param aIsDirectCustomerCare is direct customer care?
	 * @param aCustomerBranchIds Array of customer branch identifiers
	 * @param aCustomerInterestIds Array of customer interest identifiers
	 * @param aZipCodes Array of zip codes
	 * @param aCustomerDataRecalculatedAtMaxDate customer data recalculated at max date
	 * @param aCustomerPaymentTermStateConditionList customer payment term state condition list
	 * @param aProtocolStateConditionList customer sate condition list
	 * @param aMasterCustomerRelationMinCount master customer relation min count
	 * @param aMasterCustomerRelationMaxCount master customer relation max count
	 * @param aProtocolMinCount minimal number of protocols
	 * @param aProtocolMaxCount maximal number of protocols
	 * @param aInvalidSlaveCustomerExists missing slaves or invalid slaves
	 * @param aScoringReferenceProtocolRequestSolicitationExpirationMaxDate scoring reference expiration max date
	 * @param aSearchPattern Search pattern
	 * @param aMinimalCustomerId minimal customer id
	 * @param aRecordCount record count
	 * @return List of found customer IDs
	 */
	List<BCcDataId> getCustomerIdList(
			BCiMarketCondition aMarketCondition,
			BCcDataId aMarketId,
			Set<BCcDataId> aKamDistrictIdSet,
			Set<BCcDataId> aSalesAreaIdSet,
			BCnCustomerCareType aCustomerCareType,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId aMasterCustomerId,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			String[] aZipCodes,
			Date aCustomerDataRecalculatedAtMaxDate,
			List<BCiCustomerPaymentTermStateCondition> aCustomerPaymentTermStateConditionList,
			List<BCiProtocolStateCondition> aProtocolStateConditionList,
			Integer aMasterCustomerRelationMinCount,
			Integer aMasterCustomerRelationMaxCount,
			Integer aProtocolMinCount,
			Integer aProtocolMaxCount,
			Boolean aInvalidSlaveCustomerExists,
			Date aScoringReferenceProtocolRequestSolicitationExpirationMaxDate,
			String aSearchPattern,
			BCcDataId aMinimalCustomerId,
			Integer aRecordCount);

	/**
	 * Counts all customer entries
	 *
	 * @param aMarketCondition market condition
	 * @param aMarketId market id
	 * @param aCustomerCareType customer care type
	 * @param aCustomerTypes Array of customer types
	 * @param aCustomerRelationTypes Array of customer relation types
	 * @param aResponsibleSalesAreaKamUserIds Array of responsible sales area KAM users
	 * @param aCustomerClassificationId customer classification ID
	 * @param aIsDirectCustomerCare is direct customer care?
	 * @param aCustomerBranchIds Array of customer branch identifiers
	 * @param aCustomerInterestIds Array of customer interest identifiers
	 * @param aZipCodes Array of zip codes
	 * @param aSearchPattern Search pattern
	 * @return number of customers
	 */
	Long countCustomers(
			BCiMarketCondition aMarketCondition,
			BCcDataId aMarketId,
			BCnCustomerCareType aCustomerCareType,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			String[] aZipCodes,
			String aSearchPattern);

	/**
	 * Get list of currently filtered customers
	 *
	 * @param aMarketCondition market condition
	 * @param aCustomerCareType care type
	 * @param aCustomerProtocolCondition the customer protocol condition
	 * @param aDataFilter customer data filter
	 * @return customer data list
	 */
	List<BCiCustomerItemOTO> getCustomerItemList(
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get count of currently filtered customers
	 *
	 * @param aMarketCondition market condition
	 * @param aCustomerCareType care type
	 * @param aCustomerProtocolCondition the customer protocol condition
	 * @param aDataFilter customer data filter
	 * @return customer count
	 */
	Long getCustomerItemCount(
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 *
	 * @param aMarketId identifier of the market
	 * @return Customer number sequence
	 *
	 */
	BCcCustomerNumberSequenceEO findOrCreateCustomerNumberSequence(BCcDataId aMarketId);

	/**
	 * Gets map containing number of customers for each customer type
	 *
	 * @param aMarketCondition market condition
	 * @param aCustomerCareType care type
	 * @param aCustomerProtocolCondition the customer protocol condition
	 * @param aKamDistrictUserId identifier of the responsible KAM user
	 * @param aOnlyDirectCustomerCare Indicates whether only customers with direct customer care are
	 * 		considered
	 * @return map containing number of customers for each customer type
	 */
	Map<BCnCustomerType, Integer> getCustomerOverviewMap(
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCcDataId aKamDistrictUserId,
			boolean aOnlyDirectCustomerCare);

	/**
	 * Gets map containing number of customers for each customer classification
	 *
	 * @param aMarketCondition market condition
	 * @param aKamDistrictResponsibleUserId identifier of the responsible KAM user
	 * @param aCustomerType Customer type
	 * @return map containing number of customers for each customer classification
	 */
	Map<BCcDataId, Integer> getCustomerClassificationOverviewMap(
			BCiMarketCondition aMarketCondition,
			BCcDataId aKamDistrictResponsibleUserId,
			BCnCustomerType aCustomerType);

	/* Customer sales area */

	/**
	 * Gets customer sales area.
	 *
	 * @param aCustomerSalesAreaId the customer sales area
	 * @param aLockMode the a lock mode
	 * @return the customer sales area
	 */
	BCcCustomerSalesAreaEO getCustomerSalesArea(BCcDataId aCustomerSalesAreaId, LockMode aLockMode);

	/**
	 * Insert customer sales area b cc customer sales area.
	 *
	 * @param aCustomerSalesAreaEO the customer sales area
	 * @return the customer sales area
	 */
	BCcCustomerSalesAreaEO insertCustomerSalesArea(BCcCustomerSalesAreaEO aCustomerSalesAreaEO);

	/**
	 * Delete customer sales area.
	 *
	 * @param aCustomerSalesAreaEO the a customer sales area eo
	 */
	void deleteCustomerSalesArea(BCcCustomerSalesAreaEO aCustomerSalesAreaEO);

	/* Customer document */

	/**
	 * Gets customer document
	 *
	 * @param aCustomerDocumentId Identifier of the customer document
	 * @param aLockMode Lock mode
	 * @return customer document
	 */
	BCcCustomerDocumentEO getCustomerDocument(BCcDataId aCustomerDocumentId, LockMode aLockMode);

	/**
	 * Inserts customer document
	 *
	 * @param aCustomerDocumentEO Customer document
	 * @return reloaded customer document
	 */
	BCcCustomerDocumentEO insertCustomerDocument(BCcCustomerDocumentEO aCustomerDocumentEO);

	/**
	 * Deletes the customer document
	 *
	 * @param aCustomerDocumentEO Customer document
	 */
	void deleteCustomerDocument(BCcCustomerDocumentEO aCustomerDocumentEO);

	/**
	 * Get list of currently filtered customer's document
	 * documents.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aIsInternal The internal document filter flag
	 * @param aDataFilter data filter
	 * @return customer document list
	 */
	List<BCiCustomerDocumentItemOTO> getCustomerDocumentItemList(
			BCcDataId aCustomerId,
			Boolean aIsInternal,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get currently filtered customer's document  count
	 * documents.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aIsInternal The internal document filter flag
	 * @param aDataFilter data filter
	 * @return customer document count
	 */
	Long getCustomerDocumentItemCount(
			BCcDataId aCustomerId,
			Boolean aIsInternal,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets customer report document
	 *
	 * @param aCustomerReportDocumentId Identifier of the customer report document
	 * @param aLockMode Lock mode
	 * @return customer report document
	 */
	BCcCustomerReportDocumentEO getCustomerReportDocument(BCcDataId aCustomerReportDocumentId, LockMode aLockMode);

	/**
	 * @param aCustomerReportDocumentEO customer report document EO
	 * @return inserted EO
	 */
	BCcCustomerReportDocumentEO insertCustomerReportDocument(BCcCustomerReportDocumentEO aCustomerReportDocumentEO);

	/**
	 * Gets customer report document list
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aCustomerId customer id
	 * @param aCustomerReportType the customer report type
	 * @param aLeaserCustomerId the leaser customer id
	 * @param aIsConfidential is confidential
	 * @param aDealerIdCollection dealer id collection
	 * @param aProtocolStateCollection the protocol state collection
	 * @param aProtocolFinancingTypeCollection financing type collection
	 * @param aProtocolLeaserTypeCollection the protocol leaser type collection
	 * @return customer document list
	 */
	List<BCcCustomerReportDocumentEO> getCustomerReportDocumentList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCnCustomerReportType aCustomerReportType,
			BCcDataId aLeaserCustomerId,
			Boolean aIsConfidential,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection);

	/**
	 * @param aCustomerReportType customer report type
	 * @param aLeaserCustomerId leaser customer id
	 * @param aProtocolId protocol identifier
	 * @param aBonusId identifier of the bonus
	 * @return maximal customer report document item create date
	 */
	Date getMaximalCustomerReportDocumentCreatedAt(
			BCnCustomerReportType aCustomerReportType,
			BCcDataId aLeaserCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId);

	/**
	 * @param aCustomerReportDocumentItemEO customer report document item
	 * @return inserted EO
	 */
	BCcCustomerReportDocumentItemEO insertCustomerReportDocumentItem(BCcCustomerReportDocumentItemEO aCustomerReportDocumentItemEO);

	/* Customer relation */

	/**
	 * Gets customer relation
	 *
	 * @param aCustomerRelationId Identifier of the customer relation
	 * @param aLockMode Lock mode
	 * @return customer relation
	 */
	BCcCustomerRelationEO getCustomerRelation(BCcDataId aCustomerRelationId, LockMode aLockMode);

	/**
	 * Inserts customer relation
	 *
	 * @param aCustomerRelationEO Customer relation
	 * @return reloaded customer relation
	 */
	BCcCustomerRelationEO insertCustomerRelation(BCcCustomerRelationEO aCustomerRelationEO);

	/**
	 * Deletes the customer relation
	 *
	 * @param aCustomerRelationEO Customer relation
	 */
	void deleteCustomerRelation(BCcCustomerRelationEO aCustomerRelationEO);

	/**
	 * Gets customer relation list
	 *
	 * @param aCustomerId customer id
	 * @param aMasterCustomerId master customer id
	 * @param aMasterCustomerIdCollection master customer id collection
	 * @param aSlaveCustomerId slave customer id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aCustomerRelationKind customer relation kind
	 * @return customer relation list
	 */
	List<BCcCustomerRelationEO> getCustomerRelationList(
			BCcDataId aCustomerId,
			BCcDataId aMasterCustomerId,
			Collection<BCcDataId> aMasterCustomerIdCollection,
			BCcDataId aSlaveCustomerId,
			Date aValidSince,
			Date aValidUntil,
			BCnCustomerRelationKind aCustomerRelationKind);

	/* customer subsidiary */

	/**
	 * Get list of currently filtered customer subsidiary
	 *
	 * @param aMasterCustomerId identifier of the master customer
	 * @param aMarketCondition market condition
	 * @param aCustomerCareType customer care type
	 * @param aCustomerProtocolCondition the customer protocol condition
	 * @param aDataFilter customer subsidiary data filter
	 * @return customer subsidiary item list
	 */
	List<BCiCustomerSubsidiaryItemOTO> getCustomerSubsidiaryItemList(
			BCcDataId aMasterCustomerId,
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available customer subsidiary.
	 *
	 * @param aMasterCustomerId identifier of the master customer
	 * @param aMarketCondition market condition
	 * @param aCustomerCareType customer care type
	 * @param aCustomerProtocolCondition the customer protocol condition
	 * @param aDataFilter customer subsidiary data filter
	 * @return customer subsidiary item list
	 */
	Long getCustomerSubsidiaryItemCount(
			BCcDataId aMasterCustomerId,
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets master customer map
	 *
	 * @param aCustomerIdCollection the customer identifier
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aCustomerRelationKind relation kind
	 * @return map
	 */
	Map<BCcDataId, List<BCcCustomerEO>> getMasterCustomerMap(
			Collection<BCcDataId> aCustomerIdCollection,
			Date aValidSince, Date aValidUntil,
			BCnCustomerRelationKind aCustomerRelationKind);

	/**
	 * Gets slave customer map
	 *
	 * @param aCustomerIdCollection the customer identifier
	 * @param aValidSince valid until
	 * @param aValidUntil valid since
	 * @param aCustomerRelationKind relation kind
	 * @return map
	 */
	Map<BCcDataId, List<BCcCustomerEO>> getSlaveCustomerMap(
			Collection<BCcDataId> aCustomerIdCollection,
			Date aValidSince,
			Date aValidUntil,
			BCnCustomerRelationKind aCustomerRelationKind);

	/**
	 * Get total count of available slave customers.
	 *
	 * @param aMasterCustomerId Identifier of the master customer
	 * @return slave customer count
	 */
	Long getSlaveCustomerCount(BCcDataId aMasterCustomerId);


	/* Customer car pool profile */

	/**
	 * Gets customer car pool profile
	 *
	 * @param aCustomerCarPoolProfileId Identifier of the customer car pool profile
	 * @param aLockMode Lock mode
	 * @return customer car pool profile
	 */
	BCcCustomerCarPoolProfileEO getCustomerCarPoolProfile(BCcDataId aCustomerCarPoolProfileId, LockMode aLockMode);

	/**
	 * Gets  customer car pool profile
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aYear year
	 * @return customer car pool profile
	 */
	BCcCustomerCarPoolProfileEO findCustomerCarPoolProfile(BCcDataId aCustomerId, Integer aYear);

	/**
	 * Inserts  customer car pool profile
	 *
	 * @param aCustomerCarPoolProfileEO customer car pool profile to insert
	 * @return reloaded customer car pool profile
	 */
	BCcCustomerCarPoolProfileEO insertCustomerCarPoolProfile(BCcCustomerCarPoolProfileEO aCustomerCarPoolProfileEO);

	/**
	 * Gets customer car pool profile id list
	 *
	 * @param aYear year
	 * @return customer car pool profile id list
	 */
	List<BCcDataId> getCustomerCarPoolProfileIdList(Integer aYear);

	/**
	 * Gets customer car pool profile leaser
	 *
	 * @param aCustomerCarPoolProfileLeaserId Identifier of the customer car pool profile leaser
	 * @param aLockMode Lock mode
	 * @return customer car pool profile leaser
	 */
	BCcCustomerCarPoolProfileLeaserEO getCustomerCarPoolProfileLeaser(BCcDataId aCustomerCarPoolProfileLeaserId, LockMode aLockMode);

	/**
	 * Inserts customer car pool profile leaser
	 *
	 * @param aCustomerCarPoolProfileLeaserEO customer car pool profile leaser to insert
	 * @return reloaded customer car pool profile leaser
	 */
	BCcCustomerCarPoolProfileLeaserEO insertCustomerCarPoolProfileLeaser(BCcCustomerCarPoolProfileLeaserEO aCustomerCarPoolProfileLeaserEO);

	/**
	 * Deletes customer car pool profile leaser
	 *
	 * @param aCustomerCarPoolProfileLeaserEO customer car pool profile leaser to delete
	 */
	void deleteCustomerCarPoolProfileLeaser(BCcCustomerCarPoolProfileLeaserEO aCustomerCarPoolProfileLeaserEO);

	/**
	 * Gets customer car pool profile leaser list
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aLeaserCustomerId the identifier of the leaser customer
	 * @return customer car pool profile leaser list
	 */
	List<BCcCustomerCarPoolProfileLeaserEO> getCustomerCarPoolProfileLeaserList(BCcDataId aCustomerId, BCcDataId aLeaserCustomerId);

	/**
	 * Gets customer car pool profile leaser count
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aLeaserCustomerId the identifier of the leaser customer
	 * @return customer car pool profile leaser count
	 */
	Long getCustomerCarPoolProfileLeaserCount(BCcDataId aCustomerId, BCcDataId aLeaserCustomerId);

	/* Customer car pool */

	/**
	 * Inserts customer car pool
	 *
	 * @param aCustomerCarPoolEO customer car pool to insert
	 * @return reloaded customer car pool
	 */
	BCcCustomerCarPoolEO insertCustomerCarPool(BCcCustomerCarPoolEO aCustomerCarPoolEO);

	/**
	 * Deletes customer car pool
	 *
	 * @param aCustomerCarPoolEO customer car pool to delete
	 */
	void deleteCustomerCarPool(BCcCustomerCarPoolEO aCustomerCarPoolEO);

	/* Customer interest */

	/**
	 * Inserts customer interest
	 *
	 * @param aCustomerCustomerInterestEO Customer interest
	 * @return reloaded customer customer interest
	 */
	BCcCustomerCustomerInterestEO insertCustomerCustomerInterest(BCcCustomerCustomerInterestEO aCustomerCustomerInterestEO);

	/**
	 * Deletes the customer customer interest
	 *
	 * @param aCustomerCustomerInterestEO Customer interest
	 */
	void deleteCustomerCustomerInterest(BCcCustomerCustomerInterestEO aCustomerCustomerInterestEO);

	/* Customer leaser */

	/**
	 * Gets the customer leaser
	 *
	 * @param aCustomerLeaserId the identifier of the customer leaser
	 * @param aLockMode the lock mode
	 * @return the customer leaser
	 */
	BCcCustomerLeaserEO getCustomerLeaser(BCcDataId aCustomerLeaserId, LockMode aLockMode);

	/**
	 * Finds the customer leaser
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aLeaserCustomerId the identifier of the leaser customer
	 * @param aMarketMandantId the identifier of the market mandant
	 * @return the customer leaser or NULL
	 */
	BCcCustomerLeaserEO findCustomerLeaser(BCcDataId aCustomerId, BCcDataId aLeaserCustomerId, BCcDataId aMarketMandantId);

	/**
	 * Inserts customer leaser
	 *
	 * @param aCustomerLeaserEO Customer leaser
	 * @return reloaded customer leaser
	 */
	BCcCustomerLeaserEO insertCustomerLeaser(BCcCustomerLeaserEO aCustomerLeaserEO);

	/**
	 * Deletes the customer leaser
	 *
	 * @param aCustomerLeaserEO Customer leaser
	 */
	void deleteCustomerLeaser(BCcCustomerLeaserEO aCustomerLeaserEO);

	/**
	 * Gets customer leaser list
	 *
	 * @param aCustomerId customer id
	 * @param aLeaserCustomerId leaser customer id
	 * @return customer leaser list
	 */
	List<BCcCustomerLeaserEO> getCustomerLeaserList(BCcDataId aCustomerId, BCcDataId aLeaserCustomerId);

	/* External customer leaser */

	/**
	 * Gets external customerLeaser
	 *
	 * @param aExternalCustomerLeaserId external customerLeaser id
	 * @param aLockMode lock mode
	 * @return external customerLeaser
	 */
	BCcExternalCustomerLeaserEO getExternalCustomerLeaser(BCcDataId aExternalCustomerLeaserId, LockMode aLockMode);

	/**
	 * Inserts external customerLeaser
	 *
	 * @param aExternalCustomerLeaserEO external customerLeaser
	 * @return external customerLeaser
	 */
	BCcExternalCustomerLeaserEO insertExternalCustomerLeaser(BCcExternalCustomerLeaserEO aExternalCustomerLeaserEO);

	/**
	 * Gets external customerLeaser id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external customerLeaser id list
	 */
	List<BCcDataId> getExternalCustomerLeaserIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/**
	 * Inserts external customerLeaser log
	 *
	 * @param aExternalCustomerLeaserLogEO external customerLeaser log EO
	 * @return external customerLeaser log
	 */
	BCcExternalCustomerLeaserLogEO insertExternalCustomerLeaserLog(BCcExternalCustomerLeaserLogEO aExternalCustomerLeaserLogEO);

	/**
	 * Deletes external customerLeaser log
	 *
	 * @param aExternalCustomerLeaserLogEO external customerLeaser log
	 */
	void deleteExternalCustomerLeaserLog(BCcExternalCustomerLeaserLogEO aExternalCustomerLeaserLogEO);


	/* Customer person */

	/**
	 * Gets customer person
	 *
	 * @param aCustomerPersonId Identifier of the customer person
	 * @param aLockMode Lock mode
	 * @return customer person
	 */
	BCcCustomerPersonEO getCustomerPerson(BCcDataId aCustomerPersonId, LockMode aLockMode);

	/**
	 * Finds customer person of the given customer
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aFirstName First name
	 * @param aLastName Last name
	 * @return found customer person or <code>null</code> if the customer person was not found or
	 * 		there are more customer persons
	 */
	BCcCustomerPersonEO findCustomerPerson(BCcDataId aCustomerId, String aFirstName, String aLastName);

	/**
	 * Resolves whether the customer person is referenced or not
	 *
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return <code>true</code> if the customer person is referenced or not
	 */
	boolean resolveIsCustomerPersonReferenced(BCcDataId aCustomerPersonId);

	/**
	 * Inserts customer person
	 *
	 * @param aCustomerPersonEO Customer person
	 * @param aConsentToPersonalDataProcessingEO Consent to personal data processing
	 * @param aIsMainCustomerPerson is main customer person
	 * @return reloaded customer person
	 */
	BCcCustomerPersonEO insertCustomerPerson(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO,
			boolean aIsMainCustomerPerson);

	/**
	 * Updates customer person
	 *
	 * @param aCustomerPersonEO Customer person
	 * @param aConsentToPersonalDataProcessingEO Consent to personal data processing
	 * @param aIsMainCustomerPerson is main customer person
	 */
	void updateCustomerPerson(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO,
			boolean aIsMainCustomerPerson);

	/**
	 * Deletes the customer person
	 *
	 * @param aCustomerPersonEO Customer person EO
	 */
	void deleteCustomerPerson(BCcCustomerPersonEO aCustomerPersonEO);

	/**
	 * Finds customer persons data according to specified search pattern
	 *
	 * @param aMarketCondition market condition
	 * @param aCustomerId the customer id
	 * @param aCustomerIdCollection customer id collection
	 * @param aCustomerTypes Array of customer types
	 * @param aResponsibleSalesAreaKamUserIds Array of responsible sales area KAM user identifiers
	 * @param aCustomerBranchIds Array of customer branch identifiers
	 * @param aCustomerInterestIds Array of customer interest identifiers
	 * @param aCustomerPersonInterestIds Array of customer person interest identifiers
	 * @param aCustomerPersonResponsibleUserIds Array of responsible users for the customer persons
	 * @param aIsActive is active
	 * @param aIsMainCustomerPerson Indicates whether the customer person is main or not
	 * @param aCustomerPersonSecretaryExist secretary exist or not
	 * @param aIsPhoneNotAllowed Indicates whether the phone communication is not allowed or not
	 * @param aIsMobileNotAllowed Indicates whether the mobile communication is not allowed or not
	 * @param aIsPostNotAllowed Indicates whether the "post" communication is not allowed or not
	 * @param aIsEmailNotAllowed Indicates whether the "email" communication is not allowed or not
	 * @param aZipCodes Array of zip codes
	 * @param aSearchPattern Search pattern
	 * @return List of found customer persons
	 */
	List<BCcCustomerPersonEO> resolveCustomerPersonList(
			BCiMarketCondition aMarketCondition,
			BCcDataId aCustomerId,
			Collection<BCcDataId> aCustomerIdCollection,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId[] aCustomerPersonInterestIds,
			BCcDataId[] aCustomerPersonResponsibleUserIds,
			Boolean aIsActive,
			Boolean aIsMainCustomerPerson,
			Boolean aCustomerPersonSecretaryExist,
			Boolean aIsPhoneNotAllowed,
			Boolean aIsMobileNotAllowed,
			Boolean aIsPostNotAllowed,
			Boolean aIsEmailNotAllowed,
			String[] aZipCodes,
			String aSearchPattern);

	/**
	 * Counts customer persons according to specified search pattern
	 *
	 * @param aMarketCondition market condition
	 * @param aCustomerTypes Array of customer types
	 * @param aResponsibleSalesAreaKamUserIds Array of responsible sales area KAM user identifiers
	 * @param aCustomerBranchIds Array of customer branch identifiers
	 * @param aCustomerInterestIds Array of customer interest identifiers
	 * @param aCustomerPersonInterestIds Array of customer person interest identifiers
	 * @param aCustomerPersonResponsibleUserIds Array of responsible users for the customer persons
	 * @param aIsMainCustomerPerson Indicates whether the customer person is main or not
	 * @param aSecretaryCustomerPersonId secretary customer person id
	 * @param aIsPhoneNotAllowed Indicates whether the phone communication is not allowed or not
	 * @param aIsMobileNotAllowed Indicates whether the mobile communication is not allowed or not
	 * @param aIsPostNotAllowed Indicates whether the "post" communication is not allowed or not
	 * @param aIsEmailNotAllowed Indicates whether the "email" communication is not allowed or not
	 * @param aZipCodes Array of zip codes
	 * @param aSearchPattern Search pattern
	 * @return Number of customer persons
	 */
	Long countCustomerPersons(
			BCiMarketCondition aMarketCondition,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId[] aCustomerPersonInterestIds,
			BCcDataId[] aCustomerPersonResponsibleUserIds,
			Boolean aIsMainCustomerPerson,
			BCcDataId aSecretaryCustomerPersonId,
			Boolean aIsPhoneNotAllowed,
			Boolean aIsMobileNotAllowed,
			Boolean aIsPostNotAllowed,
			Boolean aIsEmailNotAllowed,
			String[] aZipCodes,
			String aSearchPattern);

	/**
	 * Get list of currently filtered customer's person
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter task data filter
	 * @return customer  list
	 */
	List<BCiCustomerPersonItemOTO> getCustomerPersonItemList(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get currently filtered customer's person total count
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter task data filter
	 * @return total count
	 */
	Long getCustomerPersonItemCount(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts customer person interests
	 *
	 * @param aCustomerPersonInterestEO Customer person interest
	 * @return reloaded customer person interest
	 */
	BCcCustomerPersonInterestEO insertCustomerPersonInterest(BCcCustomerPersonInterestEO aCustomerPersonInterestEO);

	/**
	 * Deletes the customer person interests
	 *
	 * @param aCustomerPersonInterestEO Customer person interest EO
	 */
	void deleteCustomerPersonInterest(BCcCustomerPersonInterestEO aCustomerPersonInterestEO);

	/**
	 * Inserts customer person responsible persons
	 *
	 * @param aCustomerPersonResponsiblePersonEO Customer person responsible person
	 * @return reloaded customer person responsible person
	 */
	BCcCustomerPersonResponsiblePersonEO insertCustomerPersonResponsiblePerson(
			BCcCustomerPersonResponsiblePersonEO aCustomerPersonResponsiblePersonEO);

	/**
	 * Deletes the customer person responsible persons
	 *
	 * @param aCustomerPersonResponsiblePersonEO Customer person responsible person EO
	 */
	void deleteCustomerPersonResponsiblePerson(BCcCustomerPersonResponsiblePersonEO aCustomerPersonResponsiblePersonEO);

	/**
	 * Gets the customer person opt-in email
	 *
	 * @param aCustomerPersonOptInEmailId ID
	 * @param aLockMode lock mode
	 * @return found EO
	 */
	BCcCustomerPersonOptInEmailEO getCustomerPersonOptInEmail(BCcDataId aCustomerPersonOptInEmailId, LockMode aLockMode);

	/**
	 * Inserts customer person opt-in email EO
	 *
	 * @param aCustomerPersonOptInEmailEO EO to insert
	 * @return reloaded EO
	 */
	BCcCustomerPersonOptInEmailEO insertCustomerPersonOptInEmail(BCcCustomerPersonOptInEmailEO aCustomerPersonOptInEmailEO);

	/* Customer RRDI number (relation) */

	/**
	 * Gets customer rrdi number
	 *
	 * @param aCustomerRrdiNumberId the customer rrdi number id
	 * @param aLockMode the lock mode
	 * @return customer rrdi number
	 */
	BCcCustomerRrdiNumberEO getCustomerRrdiNumber(BCcDataId aCustomerRrdiNumberId, LockMode aLockMode);

	/**
	 * Inserts customer rrdi number EO
	 *
	 * @param aCustomerRrdiNumberEO EO to insert
	 * @return reloaded EO
	 */
	BCcCustomerRrdiNumberEO insertCustomerRrdiNumber(BCcCustomerRrdiNumberEO aCustomerRrdiNumberEO);

	/**
	 * Finds the active relation for given customer and market mandant
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aMarketMandantId Identifier of the market/mandant
	 * @return found relation or null
	 */
	BCcCustomerRrdiNumberEO findActiveCustomerRrdiNumber(BCcDataId aCustomerId, BCcDataId aMarketMandantId);

	/**
	 * Finds active relation for given market mandant and RRDI number
	 *
	 * @param aMarketMandantId Identifier of the market/mandant
	 * @param aRrdiNumber the RRDI number
	 * @return found relation or null
	 */
	BCcCustomerRrdiNumberEO findActiveCustomerRrdiNumber(BCcDataId aMarketMandantId, String aRrdiNumber);

	/**
	 * Gets customer rrdi number list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aRrdiNumber rrdi number
	 * @param aReferenceDate reference date
	 * @return customer rrdi numbers
	 */
	List<BCcCustomerRrdiNumberEO> getCustomerRrdiNumberList(BCcDataId aMarketMandantId, String aRrdiNumber, Date aReferenceDate);

	/**
	 * Gets customer rrdi number list
	 *
	 * @param aActive active
	 * @param aRrdiTerminationAtStartDate rrdi termination at start date
	 * @param aRrdiTerminationAtEndDate rrdi termination at end date
	 * @param aExternalSystemLogId external system log id
	 * @param aIncludeInvalidRelations include records that does not have valid relation to arcad
	 * @param aIsSlaveRrdiNumber is slave rrdi number - see ({@link BCcMarketEO#isDsRrdiSharedWithCitroen()})
	 * @param aLastCustomerRrdiNumberId last customer rrdi number id
	 * @param aRecordCount record count
	 * @return customer rrdi number id
	 */
	List<BCcDataId> getCustomerRrdiNumberIdList(
			Boolean aActive,
			Date aRrdiTerminationAtStartDate,
			Date aRrdiTerminationAtEndDate,
			BCcDataId aExternalSystemLogId,
			Boolean aIncludeInvalidRelations,
			Boolean aIsSlaveRrdiNumber,
			BCcDataId aLastCustomerRrdiNumberId,
			Integer aRecordCount);

	/**
	 * Get list of currently filtered customer Rrdi number relation
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter task data filter
	 * @return customer Rrdi number relation data list
	 */
	List<BCiCustomerRrdiNumberRelationItemOTO> getCustomerRrdiNumberRelationItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get count of currently filtered customer Rrdi number relation
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter task data filter
	 * @return customer Rrdi number relation person count
	 */
	Long getCustomerRrdiNumberRelationItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter);

	/* Customer payment term */

	/**
	 * Gets customer payment term
	 *
	 * @param aCustomerPaymentTermId customer payment term id
	 * @param aLockMode lock mode
	 * @return customer payment term
	 */
	BCcCustomerPaymentTermEO getCustomerPaymentTerm(BCcDataId aCustomerPaymentTermId, LockMode aLockMode);

	/**
	 * Inserts customer payment term
	 *
	 * @param aCustomerPaymentTermEO customer payment term
	 * @return inserted EO
	 */
	BCcCustomerPaymentTermEO insertCustomerPaymentTerm(BCcCustomerPaymentTermEO aCustomerPaymentTermEO);

	/**
	 * Gets customer payment term list
	 *
	 * @param aCustomerId the customer id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aCustomerPaymentTermStateCollection state collection
	 * @return customer payment term list
	 */
	List<BCcCustomerPaymentTermEO> getCustomerPaymentTermList(
			BCcDataId aCustomerId,
			BCcDateRange aValidSince,
			BCcDateRange aValidUntil,
			Collection<BCnCustomerPaymentTermState> aCustomerPaymentTermStateCollection);

	/**
	 * Deletes customer payment term
	 *
	 * @param aCustomerPaymentTermEO customer payment term
	 */
	void deleteCustomerPaymentTerm(BCcCustomerPaymentTermEO aCustomerPaymentTermEO);

	/**
	 * Get list of currently filtered customer payment terms
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter data filter
	 * @return customer payment term flat item list
	 */
	List<BCiCustomerPaymentTermFlatItemOTO> getCustomerPaymentTermFlatItemList(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get count currently filtered customer payment terms
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter data filter
	 * @return customer payment term flat item count
	 */
	Long getCustomerPaymentTermFlatItemCount(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aMarketId Identifier of the market
	 * @param aYear year
	 * @return Customer payment term sequence
	 */
	BCcCustomerPaymentTermSequenceEO findOrCreateCustomerPaymentTermSequence(BCcDataId aMarketId, Integer aYear);


	/**
	 * @param aCustomerPaymentTermApprovalId customer payment term approval id
	 * @param aLockMode lock mode
	 * @return customer payment term approval
	 */
	BCcCustomerPaymentTermApprovalEO getCustomerPaymentTermApproval(BCcDataId aCustomerPaymentTermApprovalId, LockMode aLockMode);

	/**
	 * Inserts customer payment term approval EO
	 *
	 * @param aCustomerPaymentTermApprovalEO customer payment term approval EO
	 * @return customer payment term approval
	 */
	BCcCustomerPaymentTermApprovalEO insertCustomerPaymentTermApproval(BCcCustomerPaymentTermApprovalEO aCustomerPaymentTermApprovalEO);

	/**
	 * Gets customer payment term approval item
	 *
	 * @param aCustomerPaymentTermApprovalItemId customer payment term approval item id
	 * @param aLockMode lock mode
	 * @return customer payment term approval item
	 */
	BCcCustomerPaymentTermApprovalItemEO getCustomerPaymentTermApprovalItem(BCcDataId aCustomerPaymentTermApprovalItemId, LockMode aLockMode);

	/**
	 * Gets customer payment term approval item
	 *
	 * @param aCustomerPaymentTermApprovalId customer payment term approval id
	 * @return customer payment term approval item
	 */
	BCcCustomerPaymentTermApprovalItemEO getCustomerPaymentTermApprovalMainItem(BCcDataId aCustomerPaymentTermApprovalId);

	/**
	 * Inserts customer payment term approval item EO
	 *
	 * @param aCustomerPaymentTermApprovalItemEO customer payment term approval item EO
	 * @return customer payment term approval item EO
	 */
	BCcCustomerPaymentTermApprovalItemEO insertCustomerPaymentTermApprovalItem(BCcCustomerPaymentTermApprovalItemEO aCustomerPaymentTermApprovalItemEO);

	/**
	 * Inserts customer payment term approval authorization ranking group EO
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationRankingGroupEO customer payment term approval authorization ranking group EO
	 * @return customer payment term approval authorization ranking group EO
	 */
	BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO insertCustomerPaymentTermApprovalAuthorizationRankingGroup(
			BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO aCustomerPaymentTermApprovalAuthorizationRankingGroupEO);

	/**
	 * Gets customer payment term approval authorization ranking group
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationRankingGroupId customer payment term approval authorization ranking group id
	 * @param aLockMode lock mode
	 * @return customer payment term approval authorization ranking group
	 */
	BCcCustomerPaymentTermApprovalAuthorizationRankingGroupEO getCustomerPaymentTermApprovalAuthorizationRankingGroup(
			BCcDataId aCustomerPaymentTermApprovalAuthorizationRankingGroupId,
			LockMode aLockMode);

	/**
	 * Gets customer payment term approval authorization
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationId customer payment term approval authorization id
	 * @param aLockMode lock mode
	 * @return customer payment term approval authorization
	 */
	BCcCustomerPaymentTermApprovalAuthorizationEO getCustomerPaymentTermApprovalAuthorization(
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId,
			LockMode aLockMode);

	/**
	 * Inserts customer payment term approval authorization EO
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationEO customer payment term approval authorization EO
	 * @return customer payment term approval authorization EO
	 */
	BCcCustomerPaymentTermApprovalAuthorizationEO insertCustomerPaymentTermApprovalAuthorization(BCcCustomerPaymentTermApprovalAuthorizationEO aCustomerPaymentTermApprovalAuthorizationEO);

	/**
	 * @param aMarketCondition market condition
	 * @param aCustomerPaymentTermApprovalId customer payment term approval id
	 * @param aFieldDefinitionList field definition list
	 * @param aDataFilter data filter
	 * @return item list
	 */
	List<BCiCustomerPaymentTermApprovalFlatItemOTO> getCustomerPaymentTermApprovalFlatItemList(
			BCiMarketCondition aMarketCondition, BCcDataId aCustomerPaymentTermApprovalId,
			List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> aFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aMarketCondition market condition
	 * @param aCustomerPaymentTermApprovalId customer payment term approval id
	 * @param aFieldDefinitionList field definition list
	 * @param aDataFilter data filter
	 * @return item count
	 */
	Long getCustomerPaymentTermApprovalFlatItemCount(
			BCiMarketCondition aMarketCondition, BCcDataId aCustomerPaymentTermApprovalId,
			List<BCiCustomerPaymentTermApprovalAuthorizationGroupFieldDefinition> aFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter);

	/* Customer protocol statistics */

	/**
	 * Inserts customer protocol statistics EO
	 *
	 * @param aCustomerProtocolStatisticsEO EO to insert
	 * @return reloaded EO
	 */
	BCcCustomerProtocolStatisticsEO insertCustomerProtocolStatistics(BCcCustomerProtocolStatisticsEO aCustomerProtocolStatisticsEO);

	/**
	 * Deletes the customer protocol statistics
	 *
	 * @param aCustomerProtocolStatisticsEO Customer protocol statistics EO
	 */
	void deleteCustomerProtocolStatistics(BCcCustomerProtocolStatisticsEO aCustomerProtocolStatisticsEO);

	/* External customer */

	/**
	 * Finds external customer EO by ID
	 *
	 * @param aExternalCustomerId ID to look for
	 * @param aLockMode lock mode
	 * @return found EO
	 */
	BCcExternalCustomerEO getExternalCustomer(BCcDataId aExternalCustomerId, LockMode aLockMode);

	/**
	 * Finds external customer for given external system and external customer identification
	 *
	 * @param aExternalSystemId ID of the external system this customer belongs under
	 * @param aMarketId the market identifier
	 * @param aMarketMandantId the market mandant identifier
	 * @param aExternalCustomerIdent external customer identification to search for
	 * @return found EO or null
	 */
	BCcExternalCustomerEO findExternalCustomer(
			BCcDataId aExternalSystemId,
			BCcDataId aMarketId,
			BCcDataId aMarketMandantId,
			String aExternalCustomerIdent);

	/**
	 * Finds external customer for a given customer ID, market mandant ID and external system code
	 *
	 * @param aCustomerId ID of the customer
	 * @param aMarketMandantId ID of the market mandant
	 * @param aExternalSystemCode external system code
	 * @return found EO or null
	 */
	BCcExternalCustomerEO findExternalCustomer(BCcDataId aCustomerId, BCcDataId aMarketMandantId, String aExternalSystemCode);

	/**
	 * Inserts external customer
	 *
	 * @param aExternalCustomerEO EO to insert
	 * @return reloaded EO
	 */
	BCcExternalCustomerEO insertExternalCustomer(BCcExternalCustomerEO aExternalCustomerEO);

	/**
	 * Deletes external customer
	 *
	 * @param aExternalCustomerEO EO to delete
	 */
	void deleteExternalCustomer(BCcExternalCustomerEO aExternalCustomerEO);

	/**
	 * Gets external customer id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external customer id list
	 */
	List<BCcDataId> getExternalCustomerIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/**
	 * @param aMarketId the market id
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @return external customer list
	 */
	List<BCcExternalCustomerEO> getExternalCustomerList(
			BCcDataId aMarketId,
			String aExternalSystemCode,
			Boolean aIsExportRequired);

	/**
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemId external system id
	 * @param aCustomerId customer id
	 * @param aIsExportRequired is export required
	 * @return external customer list
	 */
	List<BCcExternalCustomerEO> getExternalCustomerList(
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCcDataId aCustomerId,
			Boolean aIsExportRequired);

	/**
	 * Inserts external customer log
	 *
	 * @param aExternalCustomerLogEO external customer log
	 * @return external customer log
	 */
	BCcExternalCustomerLogEO insertExternalCustomerLog(BCcExternalCustomerLogEO aExternalCustomerLogEO);

	/**
	 * Deletes external customer log
	 *
	 * @param aExternalCustomerLogEO external customer log
	 */
	void deleteExternalCustomerLog(BCcExternalCustomerLogEO aExternalCustomerLogEO);

	/* External customer person */

	/**
	 * Finds external customer person EO by ID
	 *
	 * @param aExternalCustomerPersonId ID to look for
	 * @param aLockMode lock mode
	 * @return found EO
	 */
	BCcExternalCustomerPersonEO getExternalCustomerPerson(BCcDataId aExternalCustomerPersonId, LockMode aLockMode);

	/**
	 * Finds external customer person for given ident
	 *
	 * @param aExternalSystemId ID of the external system this customer person belongs under
	 * @param aExternalCustomerPersonIdent ident to search for
	 * @return found EO or null
	 */
	BCcExternalCustomerPersonEO findExternalCustomerPerson(BCcDataId aExternalSystemId, String aExternalCustomerPersonIdent);

	/**
	 * Inserts external customer person
	 *
	 * @param aExternalCustomerPersonEO EO to insert
	 * @return reloaded EO
	 */
	BCcExternalCustomerPersonEO insertExternalCustomerPerson(BCcExternalCustomerPersonEO aExternalCustomerPersonEO);
}
