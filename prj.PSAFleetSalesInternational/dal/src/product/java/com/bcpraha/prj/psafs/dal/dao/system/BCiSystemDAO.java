package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiSecurityActionFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserLoginStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.benefit.BCiBenefitItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.centralaccount.BCiCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailNotificationConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailTemplateConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.kamdistrict.BCiKamDistrictItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.salesarea.BCiSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketMandantSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiSecurityActionItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcApplicationVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountProtocolSalesTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailNotificationConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailNotificationEventTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailTemplateConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalRegionLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSalesAreaLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLocaleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaRelationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSecurityActionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSecurityActionUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemSharedLockEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskExecutorEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskHazelcastQueueItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRolePropertiesEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSystemMessageEO;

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
 * @version $Rev$
 * @date 10.2.2013 14:47:03
 */
public interface BCiSystemDAO extends BCiCommonDAO {

	/**
	 * Gets the current database schema version.
	 *
	 * @return current database schema version
	 */
	String getCurrentDatabaseSchemaVersion();

	/**
	 * Gets application version
	 *
	 * @param aApplicationVersionId application version id
	 * @param aLockMode lock mode
	 * @return application version
	 */
	BCcApplicationVersionEO getApplicationVersion(BCcDataId aApplicationVersionId, LockMode aLockMode);

	/**
	 * Finds application version by version number.
	 *
	 * @param aVersionNumber the version number
	 * @param aLockMode lock mode
	 * @return the application version by version
	 */
	BCcApplicationVersionEO findApplicationVersion(String aVersionNumber, LockMode aLockMode);

	/**
	 * @return last application Version
	 */
	BCcApplicationVersionEO findLastApplicationVersion();

	/**
	 * Inserts application version.
	 *
	 * @param aApplicationVersionEO the application version eo
	 * @return reloaded application version eo
	 */
	BCcApplicationVersionEO insertApplicationVersion(BCcApplicationVersionEO aApplicationVersionEO);

	/**
	 * Get the list of Application versions
	 *
	 * @return list of application versions
	 */
	List<BCcApplicationVersionEO> getApplicationVersionList();

	/**
	 * Inserts security action
	 *
	 * @param aSecurityActionEO the security action eo
	 * @return reloaded security action eo
	 */
	BCcSecurityActionEO insertSecurityAction(BCcSecurityActionEO aSecurityActionEO);

	/**
	 * Inserts security action user role
	 *
	 * @param aSecurityActionUserRoleEO the security action user role eo
	 * @return reloaded security action user role eo
	 */
	BCcSecurityActionUserRoleEO insertSecurityActionUserRole(BCcSecurityActionUserRoleEO aSecurityActionUserRoleEO);

	/**
	 * @param aApplicationVersionId application_version_ID
	 * @param aSecurityActionFieldDefinitionList SecurityActionFieldDefinitionList
	 * @param aDataFilter DataFilter
	 * @return List of BCiSecurityActionItemOTO
	 */
	List<BCiSecurityActionItemOTO> getSecurityActionItemList(
			BCcDataId aApplicationVersionId,
			List<BCiSecurityActionFieldDefinition> aSecurityActionFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aApplicationVersionId application_version_ID
	 * @param aSecurityActionFieldDefinitionList SecurityActionFieldDefinitionList
	 * @param aDataFilter DataFilter
	 * @return the number of the security actions
	 */
	Long getSecurityActionItemCount(
			BCcDataId aApplicationVersionId,
			List<BCiSecurityActionFieldDefinition> aSecurityActionFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter);

	/* Market */

	/**
	 * Gets market
	 *
	 * @param aMarketId Identifier of the market
	 * @return market
	 */
	BCcMarketEO getMarket(BCcDataId aMarketId);

	/**
	 * Gets market
	 *
	 * @param aMarketId Identifier of the market
	 * @param aLockMode lock mode
	 * @return market
	 */
	BCcMarketEO getMarket(BCcDataId aMarketId, LockMode aLockMode);

	/**
	 * Finds market
	 *
	 * @param aMarketCode code of the market
	 * @return market or null
	 */
	BCcMarketEO findMarket(String aMarketCode);

	/**
	 * @param aIso2Code iso 2 code
	 * @return market EO or null
	 */
	BCcMarketEO getMarketByCountryIso2Code(String aIso2Code);

	/**
	 * Gets market
	 *
	 * @param aMarketCode the market code
	 * @return market EO
	 */
	BCcMarketEO getMarket(String aMarketCode);

	/**
	 * @return international market
	 */
	BCcMarketEO getInternationalMarket();

	/**
	 * Gets market list
	 *
	 * @param aMarketIdCollection market id collection
	 * @param aIsInternationalMarket is international market
	 * @param aIsProtocolManagementSupported is protocol management supported,
	 * @param aIsFinancialApprovalSupported is financial approval supported
	 * @param aSortByMarketName sort by market name
	 * @return market list
	 */
	List<BCcMarketEO> getMarketList(
			Collection<BCcDataId> aMarketIdCollection,
			Boolean aIsInternationalMarket,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported,
			boolean aSortByMarketName);

	/**
	 * @return market id list
	 */
	List<BCcDataId> getMarketIdList();

	/**
	 * Finds external market
	 *
	 * @param aExternalSystemId external system id
	 * @param aExternalMarketIdent external market ident
	 * @return external market or null
	 */
	BCcExternalMarketEO findExternalMarket(BCcDataId aExternalSystemId, String aExternalMarketIdent);

	/* Mandant */

	/**
	 * Gets mandant
	 *
	 * @param aMandantId Identifier of the mandant
	 * @return mandant
	 */
	BCcMandantEO getMandant(BCcDataId aMandantId);

	/**
	 * Gets mandant according to the mandant type
	 *
	 * @param aMandant mandant type
	 * @return mandant
	 */
	BCcMandantEO getMandant(BCnMandant aMandant);

	/**
	 * Gets mandant list
	 *
	 * @param aMandantIdCollection the mandant id list
	 * @return mandant list
	 */
	List<BCcMandantEO> getMandantList(Collection<BCcDataId> aMandantIdCollection);

	/**
	 * Gets mandant id list
	 *
	 * @param aMarketId the identifier of the market
	 * @return mandant id list
	 */
	List<BCcDataId> getMandantIdList(BCcDataId aMarketId);

	/**
	 * Gets mandant list
	 *
	 * @param aMarketId the identifier of the market
	 * @return mandant list
	 */
	List<BCcMandantEO> getMandantList(BCcDataId aMarketId);

	/**
	 * Finds market mandant
	 *
	 * @param aMarketId the identifier of the market
	 * @param aMandant mandant
	 * @return market mandant
	 */
	BCcMarketMandantEO findMarketMandant(BCcDataId aMarketId, BCnMandant aMandant);

	/**
	 * Finds market mandant
	 *
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @return market mandant
	 */
	BCcMarketMandantEO findMarketMandant(BCcDataId aMarketId, BCcDataId aMandantId);

	/**
	 * Gets market mandant
	 *
	 * @param aMarketMandantId the market mandant identifier
	 * @return market mandant
	 */
	BCcMarketMandantEO getMarketMandant(BCcDataId aMarketMandantId);

	/**
	 * Gets market mandant
	 *
	 * @param aMarketId the market identifier
	 * @param aMandantId the mandant identifier
	 * @return market mandant
	 */
	BCcMarketMandantEO getMarketMandant(BCcDataId aMarketId, BCcDataId aMandantId);

	/**
	 * Gets market mandant
	 *
	 * @param aMarketId the market id
	 * @param aExternalMandantCode external mandant code
	 * @return market mandant
	 */
	BCcMarketMandantEO getMarketMandant(BCcDataId aMarketId, String aExternalMandantCode);

	/**
	 * Gets market mandant list
	 *
	 * @param aMarketMandantCondition market mandant collection
	 * @param aExcludedMarketMandantIdCollection excluded market mandant id collection
	 * @return market mandant list
	 */
	List<BCcMarketMandantEO> getMarketMandantList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCcDataId> aExcludedMarketMandantIdCollection);

	/* Kam district  */

	/**
	 * Gets sales area according to the kam district identifier
	 *
	 * @param aKamDistrictId Identifier of the kam district
	 * @param aLockMode lock mode
	 * @return kam district
	 */
	BCcKamDistrictEO getKamDistrict(BCcDataId aKamDistrictId, LockMode aLockMode);

	/**
	 * Finds KAM district according to the zip code
	 *
	 * @param aMarketId Identifier of the mandant
	 * @param aZipCode the ZIP code
	 * @return sales area or <code>null</code>
	 */
	BCcKamDistrictEO findKamDistrict(BCcDataId aMarketId, String aZipCode);

	/**
	 * Finds KAM district according to the name
	 *
	 * @param aMarketId Identifier of the mandant
	 * @param aKamDistrictName the kam district name
	 * @return sales area or <code>null</code>
	 */
	BCcKamDistrictEO findKamDistrictByName(BCcDataId aMarketId, String aKamDistrictName);

	/**
	 * Inserts KAM district
	 *
	 * @param aKamDistrictEO the KAM district
	 * @return the persisted KAM district
	 */
	BCcKamDistrictEO insertKamDistrict(BCcKamDistrictEO aKamDistrictEO);

	/**
	 * Deletes KAM district
	 *
	 * @param aKamDistrictEO the KAM district
	 */
	void deleteKamDistrict(BCcKamDistrictEO aKamDistrictEO);

	/**
	 * Resolves if a KAM district is referenced or not.
	 *
	 * @param aKamDistrictId ID of a KAM district
	 * @return <code>true</code> if the KAM district is referenced
	 */
	boolean resolveIsKamDistrictReferenced(BCcDataId aKamDistrictId);

	/**
	 * Gets KAM district list
	 *
	 * @param aMarketCondition the market condition
	 * @param aMarketId market id
	 * @param aUserId user id
	 * @param aAssignedToUser is assigned to user
	 * @param aKamDistrictName kam district name
	 * @param aKamDistrictCode kam district code
	 * @param aSearchPattern search pattern
	 * @param aRecordCount record count
	 * @return user
	 */
	List<BCcKamDistrictEO> getKamDistrictList(
			BCiMarketCondition aMarketCondition,
			BCcDataId aMarketId,
			BCcDataId aUserId,
			Boolean aAssignedToUser,
			String aKamDistrictName,
			String aKamDistrictCode,
			String aSearchPattern,
			Integer aRecordCount);

	/**
	 * Gets KAM district item list
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return list of KAM district items
	 */
	List<BCiKamDistrictItemOTO> getKamDistrictItemList(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of KAM district items
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return number of KAM district items
	 */
	Long getKamDistrictItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter);

	/* Sales area */

	/**
	 * Gets sales area according to the sales area identifier
	 *
	 * @param aSalesAreaId Identifier of the Sales area
	 * @param aLockMode lock mode
	 * @return sales area
	 */
	BCcSalesAreaEO getSalesArea(BCcDataId aSalesAreaId, LockMode aLockMode);

	/**
	 * Finds sales area according to the sales area code
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aSalesAreaType the sales area type
	 * @param aSalesAreaCode Sales area code
	 * @return sales area or <code>null</code>
	 */
	BCcSalesAreaEO findSalesArea(
			BCcDataId aMarketMandantId,
			BCnSalesAreaType aSalesAreaType,
			String aSalesAreaCode);

	/**
	 * Inserts sales area
	 *
	 * @param aSalesAreaEO Sales area EO
	 * @return reloaded sales area
	 */
	BCcSalesAreaEO insertSalesArea(BCcSalesAreaEO aSalesAreaEO);

	/**
	 * Deletes sales area
	 *
	 * @param aSalesAreaEO Sales area EO
	 */
	void deleteSalesArea(BCcSalesAreaEO aSalesAreaEO);

	/**
	 * @param aSalesAreaId identifier of the sales area
	 * @return indicates whenever sales area is referenced or not
	 */
	boolean resolveIsSalesAreaReferenced(BCcDataId aSalesAreaId);

	/**
	 * Gets list of sales areas assigned to active dealers
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketMandantId Identifier of market mandant
	 * @param aMarketId Identifier of market
	 * @param aMandantId Identifier of mandant
	 * @param aSalesAreaTypeCollection the sales area type filter
	 * @param aBusinessTypeCollection the business type filter
	 * @param aAssignedToActiveDealers Indicates whether only sales areas from active dealers are selected
	 * @param aAssignedToUsers Indicates whether only sales areas which are assigned to users are selected
	 * @param aAssignedAsSlaveSalesArea sales areas which are assigned to sales area relation as slave
	 * @param aMasterSalesAreaTypeCollection the sales area types (It can be specified only in case the AssignedAsSlaveSalesArea is defined)
	 * @param aSearchPattern search pattern
	 * @param aRecordCount record count
	 * @return list of sales areas
	 */
	List<BCcSalesAreaEO> getSalesAreaList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketMandantId,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			Collection<BCnSalesAreaType> aSalesAreaTypeCollection,
			Collection<BCnDealerBusinessType> aBusinessTypeCollection,
			boolean aAssignedToActiveDealers,
			boolean aAssignedToUsers,
			Boolean aAssignedAsSlaveSalesArea,
			Collection<BCnSalesAreaType> aMasterSalesAreaTypeCollection,
			String aSearchPattern,
			Integer aRecordCount);

	/**
	 * @param aSalesAreaIdCollection sales area id collection
	 * @param aMarketMandantIdCollection market mandant id collection
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aSalesAreaType the sales area type
	 * @param aSalesAreaName the sales area name
	 * @param aSalesAreaCode the sales area code
	 * @param aUserId user id
	 * @param aIsDefault the default flag
	 * @return sales area
	 */
	List<BCcSalesAreaEO> getSalesAreaList(
			List<BCcDataId> aSalesAreaIdCollection,
			Collection<BCcDataId> aMarketMandantIdCollection,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnSalesAreaType aSalesAreaType,
			String aSalesAreaName,
			String aSalesAreaCode,
			BCcDataId aUserId,
			Boolean aIsDefault);

	/**
	 * Gets list of unassigned sales areas
	 *
	 * @param aMarketId Identifier of market
	 * @param aMandantId Identifier of the mandant
	 * @param aSalesAreaType the sales area type
	 * @param aUserId Identifier iof user
	 * @return list of unassigned sales areas
	 */
	List<BCcSalesAreaEO> getUnassignedSalesAreaList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnSalesAreaType aSalesAreaType,
			BCcDataId aUserId);

	/**
	 * Gets sales area item list
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aSalesAreaType sales area type
	 * @param aDataFilter the data filter
	 * @return list of sales area items
	 */
	List<BCiSalesAreaItemOTO> getSalesAreaItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnSalesAreaType aSalesAreaType,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of sales area items
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aSalesAreaType sales area type
	 * @param aDataFilter the data filter
	 * @return number of sales area items
	 */
	Long getSalesAreaItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnSalesAreaType aSalesAreaType,
			BCiDataFilterITO<?> aDataFilter);

	/* Sales area relation */

	/**
	 * Finds the sales area relation
	 *
	 * @param aSlaveSalesAreaId the identifier of the slave sales area
	 * @param aMasterSalesAreaType the master sales area type
	 * @return the sales area relation or null
	 */
	BCcSalesAreaRelationEO findSalesAreaRelation(BCcDataId aSlaveSalesAreaId, BCnSalesAreaType aMasterSalesAreaType);

	/**
	 * Inserts sales area relation
	 *
	 * @param aSalesAreaRelationEO the sales area relation
	 * @return the sales area relation
	 */
	BCcSalesAreaRelationEO insertSalesAreaRelation(BCcSalesAreaRelationEO aSalesAreaRelationEO);

	/**
	 * Deletes sales area relation
	 *
	 * @param aSalesAreaRelationEO Sales area relation EO
	 */
	void deleteSalesAreaRelation(BCcSalesAreaRelationEO aSalesAreaRelationEO);

	/* External sales area */

	/**
	 * Inserts external salesArea
	 *
	 * @param aExternalSalesAreaEO external salesArea
	 * @return external salesArea
	 */
	BCcExternalSalesAreaEO insertExternalSalesArea(BCcExternalSalesAreaEO aExternalSalesAreaEO);

	/**
	 * Inserts external salesArea log
	 *
	 * @param aExternalSalesAreaLogEO external salesArea log EO
	 * @return external salesArea log
	 */
	BCcExternalSalesAreaLogEO insertExternalSalesAreaLog(BCcExternalSalesAreaLogEO aExternalSalesAreaLogEO);

	/* Region */

	/**
	 * Gets region according to the region identifier
	 *
	 * @param aRegionId Identifier of the region
	 * @return region
	 */
	BCcRegionEO getRegion(BCcDataId aRegionId);

	/**
	 * Finds region according to the region code
	 *
	 * @param aMarketMandantId market mandant ID
	 * @param aRegionCode Code of the region
	 * @return region
	 */
	BCcRegionEO findRegion(BCcDataId aMarketMandantId, String aRegionCode);

	/**
	 * Finds default region
	 *
	 * @param aMarketMandantId market mandant ID
	 * @return default region
	 */
	BCcRegionEO findDefaultRegion(BCcDataId aMarketMandantId);

	/**
	 * Inserts a region
	 *
	 * @param aRegionEO EO to insert
	 * @return reloaded EO
	 */
	BCcRegionEO insertRegion(BCcRegionEO aRegionEO);

	/**
	 * Gets a list of all regions for the given mandant
	 *
	 * @param aMandantId mandant ID
	 * @return list of region EOs
	 */
	List<BCcRegionEO> getRegionList(BCcDataId aMandantId);

	/* External region */

	/**
	 * Inserts external region
	 *
	 * @param aExternalRegionEO external region
	 * @return external region
	 */
	BCcExternalRegionEO insertExternalRegion(BCcExternalRegionEO aExternalRegionEO);

	/**
	 * Inserts external region log
	 *
	 * @param aExternalRegionLogEO external region log EO
	 * @return external region log
	 */
	BCcExternalRegionLogEO insertExternalRegionLog(BCcExternalRegionLogEO aExternalRegionLogEO);

	/* Salutation */

	/**
	 * Gets salutation according to the salutation identifier
	 *
	 * @param aSalutationId Identifier of the salutation
	 * @return salutation
	 */
	BCcSalutationEO getSalutation(BCcDataId aSalutationId);

	/**
	 * @param aSalutationCode salutation code
	 * @return salutation EO or null
	 */
	BCcSalutationEO findSalutation(String aSalutationCode);

	/**
	 * Gets salutation list
	 *
	 * @return salutation list
	 */
	List<BCcSalutationEO> getSalutationList();

	/* Job */

	/**
	 * Gets job according to the job identifier
	 *
	 * @param aJobId Identifier of the job
	 * @return job
	 */
	BCcJobEO getJob(BCcDataId aJobId);

	/**
	 * Gets job list
	 *
	 * @param aOnlyDealerJobs Indicates whether only dealers jobs are returned
	 * @return job list
	 */
	List<BCcJobEO> getJobList(boolean aOnlyDealerJobs);

	/* Financing type */

	/**
	 * Gets financing type according to the financing type identifier
	 *
	 * @param aFinancingTypeId Identifier of the financing type
	 * @return financing type
	 */
	BCcFinancingTypeEO getFinancingType(BCcDataId aFinancingTypeId);

	/**
	 * Gets financing type list
	 *
	 * @return financing type list
	 */
	List<BCcFinancingTypeEO> getFinancingTypeList();

	/* Benefit */

	/**
	 * Gets the benefit according to the benefit identifier
	 *
	 * @param aBenefitId Identifier of the benefit
	 * @param aLockMode lock mode
	 * @return the benefit
	 */
	BCcBenefitEO getBenefit(BCcDataId aBenefitId, LockMode aLockMode);

	/**
	 * Inserts Benefit EO
	 *
	 * @param aBenefitEO EO to insert
	 * @return reloaded EO
	 */
	BCcBenefitEO insertBenefit(BCcBenefitEO aBenefitEO);

	/**
	 * Deletes Benefit EO
	 *
	 * @param aBenefitEO benefit EO to delete
	 */
	void deleteBenefit(BCcBenefitEO aBenefitEO);

	/**
	 * Resolves if the benefit is referenced or not.
	 *
	 * @param aBenefitId teh identifier of the benefit
	 * @return <code>true</code> if the benefit is referenced
	 */
	boolean resolveIsBenefitReferenced(BCcDataId aBenefitId);

	/**
	 * Gets a benefit list
	 *
	 * @param aMarketId market id
	 * @param aBenefitName benefit name
	 * @param aBenefitCode benefit code
	 * @return list of benefits
	 */
	List<BCcBenefitEO> getBenefitList(BCcDataId aMarketId, String aBenefitName, String aBenefitCode);

	/**
	 * Gets Benefit Item List
	 *
	 * @param aMarketCondition market condition
	 * @param aDataFilter data filter
	 * @return benefit item list
	 */
	List<BCiBenefitItemOTO> getBenefitItemList(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Benefit Item Count
	 *
	 * @param aMarketCondition market condition
	 * @param aDataFilter data filter
	 * @return benefit item count
	 */
	Long getBenefitItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter);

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
	 * @param aUserIdent user ident
	 * @param aLockMode lock mode (optional)
	 * @return user EO or null
	 */
	BCcUserEO findUser(String aUserIdent, LockMode aLockMode);

	/**
	 * Finds an user according to the username
	 *
	 * @param aUsername username
	 * @param aCaseInsensitive Search mode
	 * @return Found user or <code>null</code>
	 */
	BCcUserEO findUserByUsername(String aUsername, boolean aCaseInsensitive);

	/**
	 * @param aCommonPersistentEO common persistent EO
	 * @return createUser
	 */
	BCcUserEO getCreateEntityUser(BCcCommonPersistentEO aCommonPersistentEO);

	/**
	 * @param aCommonPersistentEO common persistent EO
	 * @return changeUser
	 */
	BCcUserEO getChangeEntityUser(BCcCommonPersistentEO aCommonPersistentEO);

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
	 * Finds users data according to specified search pattern
	 *
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @param aSearchPattern Search pattern
	 * @param aOnlyVisibleUsers Indicates whether only visible users are considered
	 * @param aIncludeInvisibleUserId The identifier of the user who is added also if the user is not
	 * 		visible and the flag onlyVisibleUsers is set
	 * @param aEmailCollection collection of the email (case insensitive search)
	 * @return List of found users
	 */
	List<BCcUserEO> getUserList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			String aSearchPattern,
			boolean aOnlyVisibleUsers,
			BCcDataId aIncludeInvisibleUserId,
			Collection<String> aEmailCollection);

	/**
	 * Finds users data according to specified user roles
	 *
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsConfidentialDataAccessible is confidential data accessible
	 * @param aUserRoleCollection the collection of user roles
	 * @param aActive Activity flag filter
	 * @param aUserKamDistrictExist user kam district exist
	 * @param aUserZmSalesAreaExist user sales area exist (zm)
	 * @param aUserF2mSalesAreaExist user sales area exist (f2m)
	 * @param aUserLoginStartDate Filter for user login (start date)
	 * @param aUserLoginEndDate Filter for user login (end date)
	 * @param aExcludedUserIds Array of excluded users
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	List<BCcUserEO> getUserList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive,
			Boolean aUserKamDistrictExist,
			Boolean aUserZmSalesAreaExist,
			Boolean aUserF2mSalesAreaExist,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			BCcDataId[] aExcludedUserIds,
			String aSearchPattern);

	/**
	 * Gets user list
	 *
	 * @param aUserIdCollection user id collection
	 * @return user list
	 */
	List<BCcUserEO> getUserList(Collection<BCcDataId> aUserIdCollection);

	/**
	 * Gets user id set
	 *
	 * @param aKamDistrictOrSalesAreaMarketId the identifier of the market (used either for kamDistrict or salesArea)
	 * @return list of user identifiers
	 */
	List<BCcDataId> getUserIdList(BCcDataId aKamDistrictOrSalesAreaMarketId);

	/**
	 * Counts users
	 *
	 * @param aMarketId Identifier of the market
	 * @param aIsConfidentialDataAccessible is confidential data accessible
	 * @param aUserRoleCollection the collection of user roles
	 * @param aActive Activity flag filter
	 * @return user count
	 */
	Long getUserCount(
			BCcDataId aMarketId,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive);

	/**
	 * Resolves whether the user is referenced or not
	 *
	 * @param aUserId Identifier of the user
	 * @return <code>true</code> if the user is referenced or not
	 */
	boolean resolveIsUserReferenced(BCcDataId aUserId);

	/**
	 * Get list of currently filtered user and total count of available users.
	 *
	 * @param aDataFilter data filter
	 * @return user data list
	 */
	List<BCiUserItemOTO> getUserItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of currently filtered count users.
	 *
	 * @param aDataFilter data filter
	 * @return user data list
	 */
	Long getUserItemCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Finds user number sequence.
	 *
	 * @return user number sequence
	 */
	BCcUserNumberSequenceEO findOrCreateUserNumberSequence();

	/**
	 * Gets user role definition
	 *
	 * @param aUserRole User role
	 * @return user role definition
	 */
	BCcUserRoleDefinitionEO getUserRoleDefinition(BCnUserRole aUserRole);

	/**
	 * Gets user role definition by external code
	 *
	 * @param aExternalUserRoleCode external user role definition
	 * @return user role definition
	 */
	BCcUserRoleDefinitionEO getUserRoleDefinition(String aExternalUserRoleCode);

	/**
	 * Gets list of user role definitions
	 *
	 * @param aIsExternalUserRoleCodeEmpty is code empty
	 * @return user role definition
	 */
	List<BCcUserRoleDefinitionEO> getUserRoleDefinitionList(Boolean aIsExternalUserRoleCodeEmpty);

	/**
	 * Gets user role for user by specific mandant
	 *
	 * @param aUserId Identifier of the user
	 * @param aMandantId Identifier of the mandant
	 * @return user role
	 */
	BCcUserRoleEO findUserRole(BCcDataId aUserId, BCcDataId aMandantId);

	/**
	 * Gets user role
	 *
	 * @param aUserRoleId user role id
	 * @param aLockMode lock mode
	 * @return inserted EO
	 */
	BCcUserRoleEO getUserRole(BCcDataId aUserRoleId, LockMode aLockMode);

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
	 * Gets the responsible user role map for given users id collection
	 *
	 * @param aUserIdList Collection of identifiers of the users
	 * @param aMarketId market id
	 * @return Found user role map
	 */
	Map<BCcUserEO, List<BCcUserRoleEO>> getUserRoleMap(Collection<BCcDataId> aUserIdList, BCcDataId aMarketId);

	/**
	 * Inserts user role properties
	 *
	 * @param aUserRolePropertiesEO user role
	 * @return user role properties
	 */
	BCcUserRolePropertiesEO insertUserRoleProperties(BCcUserRolePropertiesEO aUserRolePropertiesEO);

	/**
	 * @param aUserRoleMarketRestrictionEO user role market restriction EO
	 * @return inserted EO
	 */
	BCcUserRoleMarketRestrictionEO insertUserRoleMarketRestriction(BCcUserRoleMarketRestrictionEO aUserRoleMarketRestrictionEO);

	/**
	 * @param aUserRoleMarketRestrictionEO user role market restriction EO
	 */
	void deleteUserRoleMarketRestriction(BCcUserRoleMarketRestrictionEO aUserRoleMarketRestrictionEO);

	/**
	 * @param aUserRoleMarketMandantRestrictionEO user role market mandant restriction EO
	 * @return inserted EO
	 */
	BCcUserRoleMarketMandantRestrictionEO insertUserRoleMarketMandantRestriction(BCcUserRoleMarketMandantRestrictionEO aUserRoleMarketMandantRestrictionEO);

	/**
	 * @param aUserRoleMarketMandantRestrictionEO user role market mandant restriction EO
	 */
	void deleteUserRoleMarketMandantRestriction(BCcUserRoleMarketMandantRestrictionEO aUserRoleMarketMandantRestrictionEO);

	/**
	 * Finds user session
	 *
	 * @param aUserSessionId The identifier of the user session
	 * @return user session
	 */
	BCcUserSessionEO findUserSession(BCcDataId aUserSessionId);

	/**
	 * Gets the user session
	 *
	 * @param aUserSessionId The identifier of the user session
	 * @param aLockMode Lock mode
	 * @return the user session
	 */
	BCcUserSessionEO getUserSession(BCcDataId aUserSessionId, LockMode aLockMode);

	/**
	 * Inserts user session
	 *
	 * @param aUserSessionEO user session EO
	 * @return inserted EO
	 */
	BCcUserSessionEO insertUserSession(BCcUserSessionEO aUserSessionEO);

	/**
	 * Deletes user session
	 *
	 * @param aUserSessionEO user session EO
	 */
	void deleteUserSession(BCcUserSessionEO aUserSessionEO);

	/**
	 * Gets the list of user sessions of the given user
	 *
	 * @param aUserId Identifier of the user
	 * @return the list of user sessions
	 */
	List<BCcUserSessionEO> getUserSessionList(BCcDataId aUserId);

	/**
	 * Gets the map containing the latest login dates of the users who fulfill the conditions
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aUserRoleCollection the collection of user roles
	 * @param aActive Activity flag filter
	 * @param aSearchPattern Search pattern
	 * @return the map containing the latest login dates of the users
	 */
	Map<BCcDataId, Date> getLatestUserLoginMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive,
			String aSearchPattern);

	/**
	 * Gets the map containing the user login statistics of the users who fulfill the conditions
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aUserRoleCollection The collection of user roles
	 * @param aActive Activity flag filter
	 * @param aUserLoginStartDate Filter for user login(s) (start date)
	 * @param aUserLoginEndDate Filter for user login(s) (end date)
	 * @param aSearchPattern Search pattern
	 * @return the map containing the latest login dates of the users
	 */
	Map<BCcDataId, BCiUserLoginStatisticsItemOTO> getUserLoginStatisticsMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			String aSearchPattern);

	/**
	 * Finds the first login date for any user of the provided user role
	 *
	 * @param aMandantId mandant ID
	 * @param aUserRole user role, <code>null</code> to consider all user roles
	 * @return found date
	 */
	Date findFirstLoginDateForUserRole(BCcDataId aMandantId, BCnUserRole aUserRole);

	/**
	 * @param aIso2Code iso 2 code
	 * @return language EO or null
	 */
	BCcLanguageEO findLanguageByIso2Code(String aIso2Code);

	/**
	 * Gets language
	 *
	 * @param aLanguageId Identifier of the language
	 * @return system message
	 */
	BCcLanguageEO getLanguage(BCcDataId aLanguageId);

	/**
	 * Gets language
	 *
	 * @param aLanguageCode the language code
	 * @return language EO
	 */
	BCcLanguageEO getLanguage(String aLanguageCode);

	/**
	 * Gets language list
	 *
	 * @param aIso2CodeCollection is2 code collection
	 * @return language list
	 */
	List<BCcLanguageEO> getLanguageList(Collection<String> aIso2CodeCollection);

	/**
	 * Gets locale
	 *
	 * @param aLocaleId locale id
	 * @param aLockMode lock mode
	 * @return locale
	 */
	BCcLocaleEO getLocale(BCcDataId aLocaleId, LockMode aLockMode);

	/**
	 * Gets locale
	 *
	 * @param aLocale java locale
	 * @return locale
	 */
	BCcLocaleEO getLocale(Locale aLocale);


	/* Country */

	/**
	 * Finds country
	 *
	 * @param aIso2Code code
	 * @return country
	 */
	BCcCountryEO findCountryByIso2Code(String aIso2Code);

	/**
	 * Gets country
	 *
	 * @param aCountryId Identifier of the country
	 * @return country
	 */
	BCcCountryEO getCountry(BCcDataId aCountryId);

	/**
	 * Gets country
	 *
	 * @return country
	 */
	List<BCcCountryEO> getCountryList();


	/* Currency */

	/**
	 * @param aIso3Code iso3 code
	 * @return currency
	 */
	BCcCurrencyEO findCurrencyByIso3Code(String aIso3Code);

	/**
	 * Gets currency
	 *
	 * @param aCurrencyId Identifier of the currency
	 * @return currency
	 */
	BCcCurrencyEO getCurrency(BCcDataId aCurrencyId);

	/**
	 * Gets currency
	 *
	 * @return currency
	 */
	List<BCcCurrencyEO> getCurrencyList();

	/* System configuration */

	/**
	 * Gets system configuration
	 *
	 * @param aSystemConfigurationId Identifier of the system configuration
	 * @param aLockMode lock mode
	 * @return system configuration
	 */
	BCcSystemConfigurationEO getSystemConfiguration(BCcDataId aSystemConfigurationId, LockMode aLockMode);

	/**
	 * Gets system configuration for the market mandant
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @return system configuration
	 */
	BCcSystemConfigurationEO getSystemConfiguration(BCcDataId aMarketMandantId);

	/**
	 * Gets system configuration for the market and mandant
	 *
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @return system configuration
	 */
	BCcSystemConfigurationEO getSystemConfiguration(BCcDataId aMarketId, BCcDataId aMandantId);

	/**
	 * Gets system configuration list
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketId the identifier of the market
	 * @param aIsRegularInitExportSupported is regular init export supported
	 * @param aIsProtocolManagementSupported is protocol management supported
	 * @param aIsFinancialApprovalSupported is financial approval supported
	 * @param aIsScoringToolSupported is scoring tool supported
	 * @return system configuration list
	 */
	List<BCcSystemConfigurationEO> getSystemConfigurationList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			Boolean aIsRegularInitExportSupported,
			Boolean aIsProtocolManagementSupported,
			Boolean aIsFinancialApprovalSupported,
			Boolean aIsScoringToolSupported);

	/**
	 * Gets market system configuration list
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return market system configuration list
	 */
	List<BCiMarketSystemConfigurationItemOTO> getMarketSystemConfigurationItemList(
			BCiMarketCondition aMarketCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of market system configuration items
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return number of market system configuration items
	 */
	Long getMarketSystemConfigurationItemCount(
			BCiMarketCondition aMarketCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets market mandant system configuration list
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aMarketId the market identifier
	 * @param aDataFilter the data filter
	 * @return market mandant system configuration list
	 */
	List<BCiMarketMandantSystemConfigurationItemOTO> getMarketMandantSystemConfigurationItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of market mandant system configuration items
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aMarketId the market identifier
	 * @param aDataFilter the data filter
	 * @return number of market mandant system configuration items
	 */
	Long getMarketMandantSystemConfigurationItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCiDataFilterITO<?> aDataFilter);

	/* Central Account System configuration */

	/**
	 * Inserts Central Account System Configuration EO
	 *
	 * @param aCentralAccountSystemConfigurationEO EO to insert
	 * @return reloaded EO
	 */
	BCcCentralAccountSystemConfigurationEO insertCentralAccountSystemConfiguration(BCcCentralAccountSystemConfigurationEO aCentralAccountSystemConfigurationEO);

	/**
	 * Deletes Central Account System Configuration EO
	 *
	 * @param aCentralAccountSystemConfigurationEO EO to delete
	 */
	void deleteCentralAccountSystemConfiguration(BCcCentralAccountSystemConfigurationEO aCentralAccountSystemConfigurationEO);

	/* System message */

	/**
	 * Gets system message
	 *
	 * @param aSystemMessageId Identifier of the system message
	 * @return system message
	 */
	BCcSystemMessageEO getSystemMessage(BCcDataId aSystemMessageId);

	/**
	 * Finds system message for the user
	 *
	 * @param aSystemMessageId Identifier of the system message
	 * @param aUserId Identifier of the user
	 * @return user system message or <code>null</code>
	 */
	BCcUserSystemMessageEO findUserSystemMessage(BCcDataId aSystemMessageId, BCcDataId aUserId);

	/**
	 * Gets the list of system messages
	 *
	 * @param aMandantId the identifier of mandant
	 * @param aActive the activity flag
	 * @return the list of system messages
	 */
	List<BCcSystemMessageEO> getSystemMessageList(BCcDataId aMandantId, Boolean aActive);

	/**
	 * Inserts user system message
	 *
	 * @param aUserSystemMessageEO user system message
	 * @return inserted EO
	 */
	BCcUserSystemMessageEO insertUserSystemMessage(BCcUserSystemMessageEO aUserSystemMessageEO);

	/**
	 * Deletes user system message
	 *
	 * @param aUserSystemMessageEO user system message
	 */
	void deleteUserSystemMessage(BCcUserSystemMessageEO aUserSystemMessageEO);

	/* System email */

	/**
	 * Inserts email
	 *
	 * @param aEmailEO Email EO
	 * @return reloaded email
	 */
	BCcEmailEO insertEmail(BCcEmailEO aEmailEO);

	/* Email template configuration */

	/**
	 * Gets the email template configuration
	 *
	 * @param aEmailTemplateConfigurationId the identifier of the email template configuration
	 * @param aLockMode the lock mode
	 * @return the email template configuration
	 */
	BCcEmailTemplateConfigurationEO getEmailTemplateConfiguration(
			BCcDataId aEmailTemplateConfigurationId,
			LockMode aLockMode);

	/**
	 * Gets email template configuration list
	 *
	 * @param aMarketExists Indicates whether the market exists or not
	 * @param aMarketId market id
	 * @param aLanguageId language id
	 * @param aEmailTemplateType email template type
	 * @return email template configuration list
	 */
	List<BCcEmailTemplateConfigurationEO> getEmailTemplateConfigurationList(
			Boolean aMarketExists,
			BCcDataId aMarketId,
			BCcDataId aLanguageId,
			BCnEmailTemplateType aEmailTemplateType);

	/**
	 * Finds email template configuration
	 *
	 * @param aMarketCode the market code
	 * @param aLanguageIso2Code the language iso 2 code
	 * @param aEmailTemplateType email template type
	 * @return email template configuration
	 */
	BCcEmailTemplateConfigurationEO findEmailTemplateConfiguration(
			String aMarketCode,
			String aLanguageIso2Code,
			BCnEmailTemplateType aEmailTemplateType);

	/**
	 * Inserts email template configuration EO
	 *
	 * @param aEmailTemplateConfigurationEO EO to insert
	 * @return reloaded EO
	 */
	BCcEmailTemplateConfigurationEO insertEmailTemplateConfiguration(BCcEmailTemplateConfigurationEO aEmailTemplateConfigurationEO);

	/**
	 * Deletes email template configuration EO
	 *
	 * @param aEmailTemplateConfigurationEO email template configuration EO to delete
	 */
	void deleteEmailTemplateConfiguration(BCcEmailTemplateConfigurationEO aEmailTemplateConfigurationEO);

	/**
	 * Gets email template configuration item list
	 *
	 * @param aMarketCondition market condition
	 * @param aEmailTemplateTypeCollection email template type collection
	 * @param aDataFilter data filter
	 * @return email template configuration item list
	 */
	List<BCiEmailTemplateConfigurationItemOTO> getEmailTemplateConfigurationItemList(
			BCiMarketCondition aMarketCondition,
			Collection<BCnEmailTemplateType> aEmailTemplateTypeCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets email template notification item count
	 *
	 * @param aMarketCondition market configuration
	 * @param aEmailTemplateTypeCollection email template type collection
	 * @param aDataFilter data filter
	 * @return email template configuration item count
	 */
	Long getEmailTemplateConfigurationItemCount(
			BCiMarketCondition aMarketCondition,
			Collection<BCnEmailTemplateType> aEmailTemplateTypeCollection,
			BCiDataFilterITO<?> aDataFilter);

	/* Email notification configuration */

	/**
	 * Gets the email notification configuration
	 *
	 * @param aEmailNotificationConfigurationId the identifier of the email notification configuration
	 * @param aLockMode the lock mode
	 * @return the email notification configuration
	 */
	BCcEmailNotificationConfigurationEO getEmailNotificationConfiguration(
			BCcDataId aEmailNotificationConfigurationId,
			LockMode aLockMode);

	/**
	 * Gets email notification configuration list
	 *
	 * @param aMarketId market id
	 * @param aEventType event type
	 * @return email notification configuration list
	 */
	List<BCcEmailNotificationConfigurationEO> getEmailNotificationConfigurationList(
			BCcDataId aMarketId,
			BCnEmailNotificationEventType aEventType);

	/**
	 * Gets email notification configuration item list
	 *
	 * @param aMarketCondition market condition
	 * @param aDataFilter data filter
	 * @return email notification configuration item list
	 */
	List<BCiEmailNotificationConfigurationItemOTO> getEmailNotificationConfigurationItemList(
			BCiMarketCondition aMarketCondition,
			BCiDataFilterITO<?> aDataFilter
	);

	/**
	 * Gets email notification configuration item count
	 *
	 * @param aMarketCondition market configuration
	 * @param aDataFilter data filter
	 * @return email notification configuration item count
	 */
	Long getEmailNotificationConfigurationItemCount(
			BCiMarketCondition aMarketCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts email notification configuration EO
	 *
	 * @param aEmailNotificationConfigurationEO EO to insert
	 * @return reloaded EO
	 */
	BCcEmailNotificationConfigurationEO insertEmailNotificationConfiguration(BCcEmailNotificationConfigurationEO aEmailNotificationConfigurationEO);

	/**
	 * Deletes email notification configuration EO
	 *
	 * @param aEmailNotificationConfigurationEO email notification configuration EO to delete
	 */
	void deleteEmailNotificationConfiguration(BCcEmailNotificationConfigurationEO aEmailNotificationConfigurationEO);

	/* Email notification event type */

	/**
	 * Gets the email notification event type
	 *
	 * @param aEmailNotificationEventTypeId the identifier of the email notification event type
	 * @param aLockMode the lock mode
	 * @return the email notification event type
	 */
	BCcEmailNotificationEventTypeEO getEmailNotificationEventType(
			BCcDataId aEmailNotificationEventTypeId,
			LockMode aLockMode);

	/**
	 * Inserts email notification event type EO
	 *
	 * @param aEmailNotificationEventTypeEO EO to insert
	 * @return reloaded EO
	 */
	BCcEmailNotificationEventTypeEO insertEmailNotificationEventType(BCcEmailNotificationEventTypeEO aEmailNotificationEventTypeEO);

	/**
	 * Deletes email notification event type EO
	 *
	 * @param aEmailNotificationEventTypeEO email notification event type EO to delete
	 */
	void deleteEmailNotificationEventType(BCcEmailNotificationEventTypeEO aEmailNotificationEventTypeEO);

	/* Payment term lead time */

	/**
	 * Gets payment term lead time
	 *
	 * @param aPaymentTermLeadTimeId Identifier of the payment term lead time
	 * @param aLockMode lock mode
	 * @return payment term lead time
	 */
	BCcPaymentTermLeadTimeEO getPaymentTermLeadTime(BCcDataId aPaymentTermLeadTimeId, LockMode aLockMode);

	/**
	 * Inserts the payment term lead time
	 *
	 * @param aPaymentTermLeadTimeEO Payment term lead time EO
	 * @return reloaded payment term lead time
	 */
	BCcPaymentTermLeadTimeEO insertPaymentTermLeadTime(BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO);

	/**
	 * Deletes payment term lead time
	 *
	 * @param aPaymentTermLeadTimeEO Payment term lead time EO
	 */
	void deletePaymentTermLeadTime(BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO);

	/**
	 * Resolves if a Payment term lead time is referenced or not.
	 *
	 * @param aPaymentTermLeadTimeId ID of a Payment term lead time
	 * @return <code>true</code> if the Payment term lead time is referenced
	 */
	boolean resolveIsPaymentTermLeadTimeUsed(BCcDataId aPaymentTermLeadTimeId);

	/**
	 * @param aActive is active
	 * @param aMarketId market restriction id
	 * @param aPaymentTermLeadTimeCode payment term lead time code
	 * @param aLeadTimeInDays lead time in days
	 * @return payment term lead time types
	 */
	List<BCcPaymentTermLeadTimeEO> getPaymentTermLeadTimeList(
			Boolean aActive, BCcDataId aMarketId,
			String aPaymentTermLeadTimeCode,
			Integer aLeadTimeInDays);

	/**
	 * Gets payment term lead time item list
	 *
	 * @param aDataFilter the data filter
	 * @return list of payment term lead time items
	 */
	List<BCiPaymentTermLeadTimeItemOTO> getPaymentTermLeadTimeItemList(
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of payment term lead time items
	 *
	 * @param aDataFilter the data filter
	 * @return number of payment term lead time items
	 */
	Long getPaymentTermLeadTimeItemCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets payment term lead time restriction
	 *
	 * @param aPaymentTermLeadTimeRestrictionId Identifier of the payment term lead time restriction
	 * @param aLockMode lock mode
	 * @return payment term lead time restriction
	 */
	BCcPaymentTermLeadTimeRestrictionEO getPaymentTermLeadTimeRestriction(BCcDataId aPaymentTermLeadTimeRestrictionId, LockMode aLockMode);

	/**
	 * Inserts the payment term lead time restriction
	 *
	 * @param aPaymentTermLeadTimeRestrictionEO Payment term lead time restriction EO
	 * @return reloaded payment term lead time restriction
	 */
	BCcPaymentTermLeadTimeRestrictionEO insertPaymentTermLeadTimeRestriction(BCcPaymentTermLeadTimeRestrictionEO aPaymentTermLeadTimeRestrictionEO);

	/**
	 * Deletes payment term lead time restriction
	 *
	 * @param aPaymentTermLeadTimeRestrictionEO Payment term lead time restriction EO
	 */
	void deletePaymentTermLeadTimeRestriction(BCcPaymentTermLeadTimeRestrictionEO aPaymentTermLeadTimeRestrictionEO);

	/* Payment term lead time type*/

	/**
	 * Gets payment term lead time type
	 *
	 * @param aPaymentTermLeadTimeTypeId Identifier of the payment term lead time type
	 * @param aLockMode lock mode
	 * @return payment term lead time type
	 */
	BCcPaymentTermLeadTimeTypeEO getPaymentTermLeadTimeType(BCcDataId aPaymentTermLeadTimeTypeId, LockMode aLockMode);

	/**
	 * Gets default payment term lead time type
	 *
	 * @return default payment term lead time type
	 */
	BCcPaymentTermLeadTimeTypeEO getDefaultPaymentTermLeadTimeType();

	/**
	 * Inserts the payment term lead time type
	 *
	 * @param aPaymentTermLeadTimeTypeEO Payment term lead time type EO
	 * @return reloaded payment term lead time type
	 */
	BCcPaymentTermLeadTimeTypeEO insertPaymentTermLeadTimeType(BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO);

	/**
	 * Deletes payment term lead time type
	 *
	 * @param aPaymentTermLeadTimeTypeEO Payment term lead time type EO
	 */
	void deletePaymentTermLeadTimeType(BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO);

	/**
	 * Resolves if a Payment term lead time type is used or not.
	 *
	 * @param aPaymentTermLeadTimeTypeId ID of a Payment term lead time type
	 * @return <code>true</code> if the Payment term lead time type is referenced
	 */
	boolean resolveIsPaymentTermLeadTimeTypeUsed(BCcDataId aPaymentTermLeadTimeTypeId);

	/**
	 * @param aMarketCondition market condition
	 * @param aActive is active
	 * @param aIsDefault is default
	 * @param aMarketId market restriction id
	 * @param aPaymentTermLeadTimeTypeCode payment term lead time type code
	 * @param aPaymentTermLeadTimeTypeName payment term lead time type  name
	 * @return payment term lead time types
	 */
	List<BCcPaymentTermLeadTimeTypeEO> getPaymentTermLeadTimeTypeList(
			BCiMarketCondition aMarketCondition,
			Boolean aActive,
			Boolean aIsDefault,
			BCcDataId aMarketId,
			String aPaymentTermLeadTimeTypeCode,
			String aPaymentTermLeadTimeTypeName);

	/**
	 * Gets payment term lead time type item list
	 *
	 * @param aDataFilter the data filter
	 * @return list of payment term lead time type items
	 */
	List<BCiPaymentTermLeadTimeTypeFlatItemOTO> getPaymentTermLeadTimeTypeItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of payment term lead time type items
	 *
	 * @param aDataFilter the data filter
	 * @return number of payment term lead time type items
	 */
	Long getPaymentTermLeadTimeTypeItemCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets payment term lead time type restriction
	 *
	 * @param aPaymentTermLeadTimeTypeRestrictionId Identifier of the payment term lead time type restriction
	 * @param aLockMode lock mode
	 * @return payment term lead time type restriction
	 */
	BCcPaymentTermLeadTimeTypeRestrictionEO getPaymentTermLeadTimeTypeRestriction(
			BCcDataId aPaymentTermLeadTimeTypeRestrictionId,
			LockMode aLockMode);

	/**
	 * Inserts the payment term lead time type restriction
	 *
	 * @param aPaymentTermLeadTimeTypeRestrictionEO Payment term lead time type restriction EO
	 * @return reloaded payment term lead time type restriction
	 */
	BCcPaymentTermLeadTimeTypeRestrictionEO insertPaymentTermLeadTimeTypeRestriction(BCcPaymentTermLeadTimeTypeRestrictionEO aPaymentTermLeadTimeTypeRestrictionEO);

	/**
	 * Deletes payment term lead time type restriction
	 *
	 * @param aPaymentTermLeadTimeTypeRestrictionEO Payment term lead time type restriction EO
	 */
	void deletePaymentTermLeadTimeTypeRestriction(BCcPaymentTermLeadTimeTypeRestrictionEO aPaymentTermLeadTimeTypeRestrictionEO);

	/* Payment term approval */

	/**
	 * Finds payment term approval type for the market
	 *
	 * @param aMarketId Identifier of the market
	 * @return payment term approval type or <code>null</code>
	 */
	BCcPaymentTermApprovalTypeEO findPaymentTermApprovalType(BCcDataId aMarketId);

	/**
	 * Inserts the payment term approval type
	 *
	 * @param aPaymentTermApprovalTypeEO Payment term approval type EO
	 * @return reloaded payment term approval type
	 */
	BCcPaymentTermApprovalTypeEO insertPaymentTermApprovalType(BCcPaymentTermApprovalTypeEO aPaymentTermApprovalTypeEO);

	/**
	 * Gets payment term approval type
	 *
	 * @param aPaymentApprovalTypeId Identifier of the payment term approval type
	 * @param aLockMode lock mode
	 * @return payment term approval type
	 */
	BCcPaymentTermApprovalTypeEO getPaymentTermApprovalType(BCcDataId aPaymentApprovalTypeId, LockMode aLockMode);

	/**
	 * Inserts the payment term approval type version
	 *
	 * @param aPaymentTermApprovalTypeVersionEO Payment term approval type version EO
	 * @return reloaded payment term approval type version
	 */
	BCcPaymentTermApprovalTypeVersionEO insertPaymentTermApprovalTypeVersion(BCcPaymentTermApprovalTypeVersionEO aPaymentTermApprovalTypeVersionEO);

	/**
	 * Inserts the payment term approval type authorization
	 *
	 * @param aPaymentTermApprovalTypeAuthorizationEO Payment term approval type authorization EO
	 * @return reloaded payment term approval type authorization
	 */
	BCcPaymentTermApprovalTypeAuthorizationEO insertPaymentTermApprovalTypeAuthorization(BCcPaymentTermApprovalTypeAuthorizationEO aPaymentTermApprovalTypeAuthorizationEO);

	/**
	 * Gets payment term approval authorization group
	 *
	 * @param aPaymentTermApprovalAuthorizationGroupId Identifier of the payment term approval authorization group
	 * @param aLockMode lock mode
	 * @return payment term approval authorization group
	 */
	BCcPaymentTermApprovalAuthorizationGroupEO getPaymentTermApprovalAuthorizationGroup(
			BCcDataId aPaymentTermApprovalAuthorizationGroupId,
			LockMode aLockMode);

	/**
	 * Fins payment term approval authorization group
	 *
	 * @param aUserRole user role
	 * @return payment term approval authorization group
	 */
	BCcPaymentTermApprovalAuthorizationGroupEO findPaymentTermApprovalAuthorizationGroup(BCnUserRole aUserRole);

	/**
	 * Gets payment term approval authorization group list
	 *
	 * @param aExcludedPaymentTermApprovalAuthorizationGroupIdCollection excluded payment term approval authorization group id collection
	 * @return list of payment term approval authorization groups
	 */
	List<BCcPaymentTermApprovalAuthorizationGroupEO> getPaymentTermApprovalAuthorizationGroupList(Collection<BCcDataId> aExcludedPaymentTermApprovalAuthorizationGroupIdCollection);

	/* Central account */

	/**
	 * @param aCentralAccountId Identifier of the central account
	 * @param aLockMode lock mode
	 * @return central account
	 */
	BCcCentralAccountEO getCentralAccount(BCcDataId aCentralAccountId, LockMode aLockMode);

	/**
	 * Finds a central account to provided RRDI number
	 *
	 * @param aMarketMandantId market mandant ID
	 * @param aRrdiNumber the RRDI number
	 * @return Central Account
	 */
	BCcCentralAccountEO findCentralAccountByRrdiNumber(BCcDataId aMarketMandantId, String aRrdiNumber);

	/**
	 * Finds a central account to provided web dac number
	 *
	 * @param aMarketMandantId market mandant ID
	 * @param aWebDacNumber the web dac number
	 * @return Central Account
	 */
	BCcCentralAccountEO findCentralAccountByWebDacNumber(BCcDataId aMarketMandantId, String aWebDacNumber);

	/**
	 * Inserts central account EO
	 *
	 * @param aCentralAccountEO central account EO
	 * @return reloaded central account EO
	 */
	BCcCentralAccountEO insertCentralAccount(BCcCentralAccountEO aCentralAccountEO);

	/**
	 * deletes central account EO
	 *
	 * @param aCentralAccountEO central account EO
	 */
	void deleteCentralAccount(BCcCentralAccountEO aCentralAccountEO);

	/**
	 * Gets count of central account
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aActorType actor type
	 * @return count of central account for given actor type
	 */
	Long getCentralAccountCount(BCcDataId aMarketMandantId, String aActorType);

	/**
	 * Gets list of central account items
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return list of central account items
	 */
	List<BCiCentralAccountItemOTO> getCentralAccountItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of central account items
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return count of central account items
	 */
	Long getCentralAccountItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/* Central account protocol sales type */

	/**
	 * Gets central account protocol sales type EO
	 *
	 * @param aCentralAccountProtocolSalesTypeId central account protocol sales type id
	 * @param aLockMode lock mode
	 * @return central account protocol sales type eo
	 */
	BCcCentralAccountProtocolSalesTypeEO getCentralAccountProtocolSalesType(BCcDataId aCentralAccountProtocolSalesTypeId, LockMode aLockMode);

	/**
	 * Inserts central account protocol sales type EO
	 *
	 * @param aCentralAccountProtocolSalesTypeEO central account protocol sales type EO
	 * @return reloaded central account protocol sales type EO
	 */
	BCcCentralAccountProtocolSalesTypeEO insertCentralAccountProtocolSalesType(BCcCentralAccountProtocolSalesTypeEO aCentralAccountProtocolSalesTypeEO);

	/**
	 * deletes central account protocol sales type EO
	 *
	 * @param aCentralAccountProtocolSalesTypeEO central account protocol sales type EO
	 */
	void deleteCentralAccountProtocolSalesType(BCcCentralAccountProtocolSalesTypeEO aCentralAccountProtocolSalesTypeEO);

	/* Task */

	/**
	 * Gets Task
	 *
	 * @param aTaskId task id
	 * @param aLockMode lock mode
	 * @return task
	 */
	BCcTaskEO getTask(BCcDataId aTaskId, LockMode aLockMode);

	/**
	 * Inserts Task
	 *
	 * @param aTaskEO task
	 * @return reloaded task
	 */
	BCcTaskEO insertTask(BCcTaskEO aTaskEO);

	/**
	 * deletes Task
	 *
	 * @param aTaskEO task
	 */
	void deleteTask(BCcTaskEO aTaskEO);

	/**
	 * gets list of tasks
	 *
	 * @param aTaskExecutorIdCollection task executors id collection
	 * @param aTaskState task state
	 * @param aPerformedAt performed at
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return list of tasks
	 */
	List<BCcTaskEO> getTaskList(
			Collection<BCcDataId> aTaskExecutorIdCollection,
			BCnTaskState aTaskState,
			BCcDateRange aPerformedAt,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * gets list of tasks
	 *
	 * @param aTaskExecutorIdCollection task executors id collection
	 * @param aTaskState task sate
	 * @param aLastTaskId last task id
	 * @param aRecordCount record count
	 * @return list of tasks
	 */
	List<BCcDataId> getTaskIdList(
			Collection<BCcDataId> aTaskExecutorIdCollection,
			BCnTaskState aTaskState,
			BCcDataId aLastTaskId,
			Integer aRecordCount);


	/* Task Executor */

	/**
	 * Gets Task Executor
	 *
	 * @param aTaskExecutorId task Executor id
	 * @param aLockMode lock mode
	 * @return task Executor
	 */
	BCcTaskExecutorEO getTaskExecutor(BCcDataId aTaskExecutorId, LockMode aLockMode);

	/**
	 * Finds Task executor
	 *
	 * @param aTaskExecutorId task executor id
	 * @param aLockMode lock mode
	 * @return task executor or null
	 */
	BCcTaskExecutorEO findTaskExecutor(BCcDataId aTaskExecutorId, LockMode aLockMode);

	/**
	 * Inserts Task Executor
	 *
	 * @param aTaskExecutorEO task Executor
	 * @return reloaded task
	 */
	BCcTaskExecutorEO insertTaskExecutor(BCcTaskExecutorEO aTaskExecutorEO);

	/**
	 * deletes Task Executor
	 *
	 * @param aTaskExecutorEO task Executor
	 */
	void deleteTaskExecutor(BCcTaskExecutorEO aTaskExecutorEO);

	/**
	 * gets list of task executors
	 *
	 * @param aMaxCheckinDate max last checkin date
	 * @return list of task executors
	 */
	List<BCcTaskExecutorEO> getTaskExecutorList(Date aMaxCheckinDate);

	/**
	 * gets list of task executor ids
	 *
	 * @param aCheckinDate max last checkin date
	 * @return list of task executor ids
	 */
	List<BCcDataId> getTaskExecutorIdList(BCcDateRange aCheckinDate);

	/* Task Hazelcast Queue Item */

	/**
	 * Gets Task Hazelcast Queue Item
	 *
	 * @param aTaskHazelcastQueueItemId task Hazelcast Queue Item id
	 * @param aLockMode lock mode
	 * @return task Hazelcast Queue Item
	 */
	BCcTaskHazelcastQueueItemEO getTaskHazelcastQueueItem(BCcDataId aTaskHazelcastQueueItemId, LockMode aLockMode);

	/**
	 * Inserts Task Hazelcast Queue Item
	 *
	 * @param aTaskHazelcastQueueItemEO task Hazelcast Queue Item
	 * @return reloaded task Hazelcast Queue Item
	 */
	BCcTaskHazelcastQueueItemEO insertTaskHazelcastQueueItem(BCcTaskHazelcastQueueItemEO aTaskHazelcastQueueItemEO);

	/**
	 * deletes Task Hazelcast Queue Item
	 *
	 * @param aTaskHazelcastQueueItemEO task Hazelcast Queue Item
	 */
	void deleteTaskHazelcastQueueItem(BCcTaskHazelcastQueueItemEO aTaskHazelcastQueueItemEO);

	/**
	 * gets task hazelcast queue item eo list
	 *
	 * @param aTaskHazelcastQueueItemIdList id list
	 * @return task hazelcast queue item eo list
	 */
	List<BCcTaskHazelcastQueueItemEO> getTaskHazelcastQueueItemList(Collection<BCcDataId> aTaskHazelcastQueueItemIdList);

	/**
	 * gets task hazelcast queue item id list
	 *
	 * @return task hazelcast queue item id list
	 */
	List<BCcDataId> getTaskHazelcastQueueItemIdList();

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
	 * @param aParentTransactionExist parent transaction exist
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return list of transactions
	 */
	List<BCcTransactionEO> getTransactionList(
			Date aCreateStartDate,
			Date aCreateEndDate,
			Boolean aParentTransactionExist,
			Integer aStartIndex,
			Integer aRecordCount);

	/* System shared lock */

	/**
	 * Gets the system shared lock
	 *
	 * @param aSharedLockCode the shared lock code
	 * @param aLockMode the lock mode
	 * @return the system shared lock
	 */
	BCcSystemSharedLockEO getSystemSharedLock(String aSharedLockCode, LockMode aLockMode);

}
