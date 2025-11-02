package com.bcpraha.prj.psafs.dal.dao.car;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelIdent;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.car.BCnExternalCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCapReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiExternalCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCalculatedCarModelAttributeConditionsEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCapReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBodyEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCountryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCustomerSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarDesignEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEngineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarFuelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarGearBoxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelSerieEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelSpecialSerieEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarTaxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCommercialCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCommercialCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalLogisticCarModelVersionEO;

/**
 * <p>
 * Title: {@link BCiCarModelDAO}
 * </p>
 * <p>
 * Description: Car model DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.09.2020 11:30
 */
public interface BCiCarModelDAO extends BCiCommonDAO {

	/* Car model */

	/**
	 * Gets car model
	 *
	 * @param aCarModelId car Model ID
	 * @param aLockMode lock mode
	 * @return car model
	 */
	BCcCarModelEO getCarModel(BCcDataId aCarModelId, LockMode aLockMode);

	/**
	 * Gets car model
	 *
	 * @param aCarModelIdent car model ident
	 * @return car model
	 */
	BCiCarModelEO getCarModel(BCiCarModelIdent aCarModelIdent);

	/**
	 * Finds car model according to the car model name. If there are more records, the last one is returned
	 *
	 * @param aMarketMandantId market mandant ID
	 * @param aCarModelName car model name
	 * @return found EO or <code>null</code>
	 */
	BCcCarModelEO findLastCarModelByName(BCcDataId aMarketMandantId, String aCarModelName);

	/**
	 * Finds car model
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarModelCode car model code
	 * @return car model
	 */
	BCcCarModelEO findCarModelByCode(BCcDataId aMarketMandantId, String aCarModelCode);

	/**
	 * Finds the car model with specialized year, mandantId according to the car model set
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @param aCarModelType the car model type
	 * @param aCarModelName the car model name
	 * @return the found car model or <code>null</code>
	 */
	BCcCarModelEO findCarModelByName(
			BCcDataId aMarketMandantId,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelName);

	/**
	 * Inserts the car model
	 *
	 * @param aCarModelEO the car model
	 * @return the car model
	 */
	BCcCarModelEO insertCarModel(BCcCarModelEO aCarModelEO);

	/**
	 * Deletes the car model
	 *
	 * @param aCarModelEO the car model
	 */
	void deleteCarModel(BCcCarModelEO aCarModelEO);

	/**
	 * Inserts car model attribute
	 *
	 * @param aCarModelAttributeEO car model attribute eo
	 * @return car model attribute
	 */
	BCcCarModelAttributeEO insertCarModelAttribute(BCcCarModelAttributeEO aCarModelAttributeEO);

	/**
	 * Deletes car model attribute
	 *
	 * @param aCarModelAttributeEO car model attribute
	 */
	void deleteCarModelAttribute(BCcCarModelAttributeEO aCarModelAttributeEO);

	/**
	 * Resolves whether the car model is referenced or not
	 *
	 * @param aCarModelId Identifier of the car model
	 * @return <code>true</code> if the car model is referenced or not
	 */
	boolean resolveIsCarModelReferenced(BCcDataId aCarModelId);

	/**
	 * Resolves whether the car model is used or not
	 *
	 * @param aCarModelId Identifier of the car model
	 * @return <code>true</code> if the car model is used or not
	 */
	boolean resolveIsCarModelUsed(BCcDataId aCarModelId);

	/**
	 * Gets car model number sequence list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarModelTypes car model types
	 * @return car model number sequence list
	 */
	List<BCcCarModelNumberSequenceEO> getCarModelNumberSequenceList(
			BCcDataId aMarketMandantId,
			BCnCarModelType... aCarModelTypes);

	/**
	 * Finds car model number sequence for the market mandant. This one method is used for generating carModelCode and carModelSetCode.
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aCarModelType car model type
	 * @param aYear year
	 * @return car model number sequence
	 */
	BCcCarModelNumberSequenceEO findOrCreateCarModelNumberSequence(
			BCcDataId aMarketMandantId,
			BCnCarModelType aCarModelType,
			Integer aYear);

	/**
	 * Resolves car model list.
	 *
	 * @param aCarModelIdCollection a collection of car model ids
	 * @return car model list
	 */
	List<BCcCarModelEO> getCarModelList(Collection<BCcDataId> aCarModelIdCollection);

	/**
	 * Gets the list of car models with specialized year, mandantId according to the car model set
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @param aCarModelType the car model type
	 * @param aCarModelName the car model name
	 * @return the found car model or <code>null</code>
	 */
	List<BCcCarModelEO> getCarModelList(
			BCcDataId aMarketMandantId,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelName);

	/**
	 * Gets car model list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aOriginTypeCollection origin type collection
	 * @param aYear year
	 * @param aCarModelTypeCollection car model type collection
	 * @param aCarModelVersionCodePrefix lcdv code prefix
	 * @param aCarUtilizationCode car utilization code
	 * @param aCarModelAttributeMap car model attribute map
	 * @param aExcludedCarModelIdCollection excluded id collection
	 * @param aSearchPattern the search pattern
	 * @return car model list
	 */
	List<BCcCarModelEO> getCarModelList(
			BCcDataId aMarketMandantId,
			Collection<BCnDataOriginType> aOriginTypeCollection,
			Integer aYear,
			Collection<BCnCarModelType> aCarModelTypeCollection,
			String aCarModelVersionCodePrefix,
			String aCarUtilizationCode,
			Map<BCnCarModelAttributeType, String> aCarModelAttributeMap,
			Collection<BCcDataId> aExcludedCarModelIdCollection,
			String aSearchPattern);

	/**
	 * Gets the car model list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarModelTypes car model types
	 * @return the car model list
	 */
	List<BCcCarModelEO> getCarModelList(BCcDataId aMarketMandantId, BCnCarModelType... aCarModelTypes);

	/**
	 * Gets the car model count
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarModelTypes car model types
	 * @return the car model count
	 */
	long getCarModelCount(
			BCcDataId aMarketMandantId,
			BCnCarModelType... aCarModelTypes);

	/**
	 * Gets the car model list
	 *
	 * @param aCarModelSetId car model set id
	 * @param aCarModelVersionCodeCollection lcdv code
	 * @return the car model list
	 */
	List<BCcCarModelEO> getCarModelList(BCcDataId aCarModelSetId, Collection<String> aCarModelVersionCodeCollection);

	/**
	 * Gets car model list
	 *
	 * @param aExternalCarModelVersionId external car model version id
	 * @param aExternalSystemId external system id
	 * @param aExternalSystemLogExist log exist (for aExternalSystemId or all if aExternalSystemId is null)
	 * @param aIsExportRequired is export required (for aExternalSystemId or all if aExternalSystemId is null)
	 * @return list of car models
	 */
	List<BCcCarModelEO> getCarModelList(
			BCcDataId aExternalCarModelVersionId,
			BCcDataId aExternalSystemId,
			Boolean aExternalSystemLogExist,
			Boolean aIsExportRequired);

	/**
	 * @param aExternalCarModelVersionId external car model version id
	 * @param aCarModelSetId car model set id
	 * @return car model id list
	 */
	List<BCcDataId> getCarModelIdList(BCcDataId aExternalCarModelVersionId, BCcDataId aCarModelSetId);

	/**
	 * Get list of currently filtered car model
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCarModelDefinitionType car model definition type
	 * @param aDataFilter car model filter
	 * @return car model list
	 */
	List<BCiCarModelFlatItemOTO> getCarModelItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available car models.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCarModelDefinitionType car model definition type
	 * @param aDataFilter car model filter
	 * @return total count
	 */
	Long getCarModelItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts the calculated car model attribute conditions EO
	 *
	 * @param aCalculatedCarModelAttributeConditionsEO calculated car model attribute conditions EO
	 * @return inserted EO
	 */
	BCcCalculatedCarModelAttributeConditionsEO insertCalculatedCarModelAttributeConditions(BCcCalculatedCarModelAttributeConditionsEO aCalculatedCarModelAttributeConditionsEO);

	/**
	 * Deletes the calculated car model attribute conditions EO
	 *
	 * @param aCalculatedCarModelAttributeConditionsEO the source EO
	 */
	void deleteCalculatedCarModelAttributeConditions(BCcCalculatedCarModelAttributeConditionsEO aCalculatedCarModelAttributeConditionsEO);

	/* Car model history */

	/**
	 * @param aCarModelHistoryEO car model history EO
	 * @return reloaded car model history EO
	 */
	BCcCarModelHistoryEO insertCarModelHistory(BCcCarModelHistoryEO aCarModelHistoryEO);

	/**
	 * Get list of currently filtered car model history
	 *
	 * @param aCarModelId car model identifier
	 * @param aDataFilter car model history filter
	 * @return car model history list
	 */
	List<BCiCarModelHistoryItemOTO> getCarModelHistoryItemList(BCcDataId aCarModelId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available car model history.
	 *
	 * @param aCarModelId car model identifier
	 * @param aDataFilter car model history filter
	 * @return total count
	 */
	Long getCarModelHistoryItemCount(BCcDataId aCarModelId, BCiDataFilterITO<?> aDataFilter);

	/* Car model attribute history */

	/**
	 * @param aCarModelAttributeHistoryEO car model attribute history EO
	 * @return reloaded car model attribute history EO
	 */
	BCcCarModelAttributeHistoryEO insertCarModelAttributeHistory(BCcCarModelAttributeHistoryEO aCarModelAttributeHistoryEO);

	/* External car model */

	/**
	 * Gets external carModel
	 *
	 * @param aExternalCarModelId external carModel id
	 * @param aLockMode lock mode
	 * @return external carModel
	 */
	BCcExternalCarModelEO getExternalCarModel(BCcDataId aExternalCarModelId, LockMode aLockMode);

	/**
	 * Inserts external carModel
	 *
	 * @param aExternalCarModelEO external carModel
	 * @return external carModel
	 */
	BCcExternalCarModelEO insertExternalCarModel(BCcExternalCarModelEO aExternalCarModelEO);

	/**
	 * Gets external carModel id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aExternalCarModelType external car model type
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external carModel id list
	 */
	List<BCcDataId> getExternalCarModelIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			BCnExternalCarModelType aExternalCarModelType,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/**
	 * Inserts external carModel log
	 *
	 * @param aExternalCarModelLogEO external carModel log EO
	 * @return external carModel log
	 */
	BCcExternalCarModelLogEO insertExternalCarModelLog(BCcExternalCarModelLogEO aExternalCarModelLogEO);

	/**
	 * Deletes external carModel log
	 *
	 * @param aExternalCarModelLogEO external carModel log
	 */
	void deleteExternalCarModelLog(BCcExternalCarModelLogEO aExternalCarModelLogEO);


	/*  Car model set */

	/**
	 * Gets car model set
	 *
	 * @param aCarModelSetId car Model set ID
	 * @param aLockMode lock mode
	 * @return car model set
	 */
	BCcCarModelSetEO getCarModelSet(BCcDataId aCarModelSetId, LockMode aLockMode);

	/**
	 * Finds car model set
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarModelSetCode set code
	 * @return the found car model set or <code>null</code>
	 */
	BCcCarModelSetEO findCarModelSet(BCcDataId aMarketMandantId, String aCarModelSetCode);

	/**
	 * Finds car model set according to the "availableForDealers" flag
	 *
	 * @param aMarketMandantId market mandant id
	 * @return the found car model set or <code>null</code>
	 */
	BCcCarModelSetEO findCarModelSetByAvailableForDealers(BCcDataId aMarketMandantId);

	/**
	 * Finds the car model set with specialized year, mandantId according to the car model set name.
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aYear year
	 * @param aCarModelSetName the account group name
	 * @return the found car model set or <code>null</code>
	 */
	BCcCarModelSetEO findCarModelSetByName(BCcDataId aMarketMandantId, Integer aYear, String aCarModelSetName);

	/**
	 * Inserts the car model set
	 *
	 * @param aCarModelSetEO the car model set
	 * @return the car model set
	 */
	BCcCarModelSetEO insertCarModelSet(BCcCarModelSetEO aCarModelSetEO);

	/**
	 * Deletes the car model set
	 *
	 * @param aCarModelSetEO the car model set
	 */
	void deleteCarModelSet(BCcCarModelSetEO aCarModelSetEO);

	/**
	 * Get list of currently filtered car model sets.
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aDataFilter car model set filter
	 * @return car model set list
	 */
	List<BCiCarModelSetItemOTO> getCarModelSetItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available car model sets.
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aDataFilter car model set filter
	 * @return total count
	 */
	Long getCarModelSetItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Resolves whether the car model set is referenced or not
	 *
	 * @param aCarModelSetId Identifier of the car model set
	 * @return <code>true</code> if the car model set is referenced or not
	 */
	boolean resolveIsCarModelSetReferenced(BCcDataId aCarModelSetId);

	/**
	 * Resolves whether the car model set is used or not
	 *
	 * @param aCarModelSetId Identifier of the car model set
	 * @return <code>true</code> if the car model set is used or not
	 */
	boolean resolveIsCarModelSetUsed(BCcDataId aCarModelSetId);

	/**
	 * Gets car model set list
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aOriginTypeCollection the origin type collection
	 * @param aYear the year
	 * @param aCarModelSetTypes the car model set types
	 * @return car model set list
	 */
	List<BCcCarModelSetEO> getCarModelSetList(
			BCcDataId aMarketMandantId,
			Set<BCnDataOriginType> aOriginTypeCollection,
			Integer aYear,
			BCnCarModelType... aCarModelSetTypes);

	/**
	 * Gets car model set count
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aOriginTypeCollection the origin type collection
	 * @param aYear the year
	 * @param aCarModelSetTypes the car model set types
	 * @return car model set count
	 */
	long getCarModelSetCount(
			BCcDataId aMarketMandantId,
			Set<BCnDataOriginType> aOriginTypeCollection,
			Integer aYear,
			BCnCarModelType... aCarModelSetTypes);

	/**
	 * Gets car model set year list
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aCarModelSetType the car model set type
	 * @param aProtocolState the protocol state
	 * @return the car model set year list
	 */
	List<Integer> getCarModelSetYearList(
			BCcDataId aMarketMandantId,
			BCnCarModelType aCarModelSetType,
			BCnProtocolState aProtocolState);

	/**
	 * Inserts car model set item
	 *
	 * @param aCarModelSetItemEO car model set item id
	 * @return inserted car model set item
	 */
	BCcCarModelSetItemEO insertCarModelSetItem(BCcCarModelSetItemEO aCarModelSetItemEO);

	/**
	 * Deletes car model set item
	 *
	 * @param aCarModelSetItemEO car model set item
	 */
	void deleteCarModelSetItem(BCcCarModelSetItemEO aCarModelSetItemEO);

	/* Car model transaction */

	/**
	 * Gets car model transaction
	 *
	 * @param aCarModelTransactionId car model transaction id
	 * @param aLockMode lock mode
	 * @return car model transaction
	 */
	BCcCarModelTransactionEO getCarModelTransaction(BCcDataId aCarModelTransactionId, LockMode aLockMode);

	/**
	 * Inserts car model transaction
	 *
	 * @param aCarModelTransactionEO car model transaction
	 * @return inserted car model transaction
	 */
	BCcCarModelTransactionEO insertCarModelTransaction(BCcCarModelTransactionEO aCarModelTransactionEO);

	/**
	 * Deletes car model transaction
	 *
	 * @param aCarModelTransactionEO car model transaction
	 */
	void deleteCarModelTransaction(BCcCarModelTransactionEO aCarModelTransactionEO);

	/**
	 * Gets the car model transaction list
	 *
	 * @param aCarModelId the identifier of the car model
	 * @return the car model transaction list
	 */
	List<BCcCarModelTransactionEO> getCarModelTransactionList(BCcDataId aCarModelId);


	/* Car model version */

	/**
	 * Gets car model version
	 *
	 * @param aCarModelVersionId car model version id
	 * @param aLockMode lock mode
	 * @return external car model version
	 */
	BCcCarModelVersionEO getCarModelVersion(BCcDataId aCarModelVersionId, LockMode aLockMode);

	/**
	 * Gets car model version list
	 *
	 * @param aExternalCarModelVersionId external car model version id
	 * @return list of car model versions
	 */
	List<BCcCarModelVersionEO> getCarModelVersionList(BCcDataId aExternalCarModelVersionId);

	/**
	 * Gets car model version list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolStateList protocol state list
	 * @param aProtocolValidSinceDateRange protocol valid since date range
	 * @param aProtocolValidUntilDateRange protocol valid until date range
	 * @param aIsDeleted is deleted
	 * @param aLastCarModelVersionId last car model version id
	 * @param aRecordCount record count
	 * @return car model version list
	 */
	List<BCcCarModelVersionEO> getCarModelVersionList(
			BCcDataId aMarketMandantId,
			Collection<BCnProtocolState> aProtocolStateList,
			BCcDateRange aProtocolValidSinceDateRange,
			BCcDateRange aProtocolValidUntilDateRange,
			Boolean aIsDeleted,
			BCcDataId aLastCarModelVersionId,
			int aRecordCount);

	/**
	 * Finds car model version
	 *
	 * @param aCarModelId car model id
	 * @param aExternalCarModelVersionId external car model version id
	 * @return car model version or null
	 */
	BCcCarModelVersionEO findCarModelVersion(BCcDataId aCarModelId, BCcDataId aExternalCarModelVersionId);

	/**
	 * Finds car model version
	 *
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aExternalCarModelVersionId external car model version id
	 * @return car model version or null
	 */
	BCcCarModelVersionEO findCarModelVersionByProtocolBaseCondition(BCcDataId aProtocolBaseConditionId, BCcDataId aExternalCarModelVersionId);

	/**
	 * Inserts car model versions
	 *
	 * @param aCarModelVersionEO car model version
	 * @return inserted car model version
	 */
	BCcCarModelVersionEO insertCarModelVersion(BCcCarModelVersionEO aCarModelVersionEO);

	/**
	 * Deletes car model version
	 *
	 * @param aCarModelVersionEO car model version
	 */
	void deleteCarModelVersion(BCcCarModelVersionEO aCarModelVersionEO);

	/**
	 * Resolves whether the car model version is referenced or not
	 *
	 * @param aCarModelVersionId Identifier of the car model version
	 * @return <code>true</code> if the car model version is referenced or not
	 */
	boolean resolveIsCarModelVersionReferenced(BCcDataId aCarModelVersionId);

	/**
	 * Get car model version ist
	 *
	 * @param aCarModelId car model id
	 * @param aDataFilter the data filter
	 * @return car model version list
	 */
	List<BCiCarModelVersionItemOTO> getCarModelVersionItemList(BCcDataId aCarModelId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get car model version item count
	 *
	 * @param aCarModelId car model id
	 * @param aDataFilter data filter
	 * @return car model version item count
	 */
	Long getCarModelVersionItemCount(BCcDataId aCarModelId, BCiDataFilterITO<?> aDataFilter);

	/* Car model option */

	/**
	 * Gets car model option
	 *
	 * @param aCarModelOptionId car model option id
	 * @param aLockMode lock mode
	 * @return external car model option
	 */
	BCcCarModelOptionEO getCarModelOption(BCcDataId aCarModelOptionId, LockMode aLockMode);

	/**
	 * @param aCarModelId car model id
	 * @param aExternalCarModelOptionId the external car model option identifier
	 * @return car model option
	 */
	BCcCarModelOptionEO findCarModelOption(BCcDataId aCarModelId, BCcDataId aExternalCarModelOptionId);

	/**
	 * Inserts car model option
	 *
	 * @param aCarModelOptionEO car model option EO
	 * @return car model option
	 */
	BCcCarModelOptionEO insertCarModelOption(BCcCarModelOptionEO aCarModelOptionEO);

	/**
	 * Deletes car model option
	 *
	 * @param aCarModelOptionEO car model option EO
	 */
	void deleteCarModelOption(BCcCarModelOptionEO aCarModelOptionEO);

	/**
	 * Resolves whether the car model option is referenced or not
	 *
	 * @param aCarModelOptionId Identifier of the car model option
	 * @return <code>true</code> if the car model option is referenced or not
	 */
	boolean resolveIsCarModelOptionReferenced(BCcDataId aCarModelOptionId);

	/* External car model version */

	/**
	 * Finds car model version EO
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aCarModelVersionCode lcdv code
	 * @return car model version
	 */
	BCcExternalCarModelVersionEO findExternalCarModelVersion(BCcDataId aMarketMandantId, String aCarModelVersionCode);

	/**
	 * Gets external car model version
	 *
	 * @param aExternalCarModelVersionId external car model version id
	 * @param aLockMode lock mode
	 * @return external car model version
	 */
	BCcExternalCarModelVersionEO getExternalCarModelVersion(BCcDataId aExternalCarModelVersionId, LockMode aLockMode);

	/**
	 * Inserts external car model version
	 *
	 * @param aExternalCarModelVersionEO external car model version
	 * @return inserted data
	 */
	BCcExternalCarModelVersionEO insertExternalCarModelVersion(BCcExternalCarModelVersionEO aExternalCarModelVersionEO);

	/**
	 * Deletes external car model  version
	 *
	 * @param aExternalCarModelVersionEO external car model  version
	 */
	void deleteExternalCarModelVersion(BCcExternalCarModelVersionEO aExternalCarModelVersionEO);

	/**
	 * Gets external car model version list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aFpcMarketMandantId fpc market mandant id
	 * @param aCarModelDefinitionType car model definition type
	 * @param aFpcStartDateOrder fpc start date order
	 * @param aFpcStartDateOrderNullable is field in range or is null
	 * @param aFpcEndDateOrder fpc end date order
	 * @param aFpcEndDateOrderNullable is field in range or is null
	 * @param aFpcStartDateSales fpc start date sales
	 * @param aFpcStartDateSalesNullable is field in range or is null
	 * @param aFpcEndDateSales fpc end date sales
	 * @param aFpcEndDateSalesNullable is field in range or is null
	 * @param aCarModelAttributeStateCollection attribute state collection
	 * @param aMinimalExternalCarModelVersionId min external car model version id
	 * @param aRecordCount record count
	 * @return external car model version list
	 */
	List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMarketMandantId,
			BCcDataId aFpcMarketMandantId,
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCcDateRange aFpcStartDateOrder,
			Boolean aFpcStartDateOrderNullable,
			BCcDateRange aFpcEndDateOrder,
			Boolean aFpcEndDateOrderNullable,
			BCcDateRange aFpcStartDateSales,
			Boolean aFpcStartDateSalesNullable,
			BCcDateRange aFpcEndDateSales,
			Boolean aFpcEndDateSalesNullable,
			Collection<BCnCarModelAttributeState> aCarModelAttributeStateCollection,
			BCcDataId aMinimalExternalCarModelVersionId,
			Integer aRecordCount);

	/**
	 * Gets external car model version list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @param aIncomplete incomplete
	 * @param aCarModelAttributeStates attribute states
	 * @return external car model version list
	 */
	List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMarketMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncomplete,
			BCnCarModelAttributeState[] aCarModelAttributeStates);

	/**
	 * Gets external car model version list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarModelAttributeConditionMap car model attribute condition map
	 * @param aIncomplete incomplete
	 * @param aCarModelAttributeStates attribute states
	 * @return version list
	 */
	List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMarketMandantId,
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aCarModelAttributeConditionMap,
			Boolean aIncomplete,
			BCnCarModelAttributeState... aCarModelAttributeStates);

	/**
	 * Gets external car model version list
	 *
	 * @param aMarketId market id
	 * @param aCarModelVersionCodeCollection the collection of the lcdv codes
	 * @return version list
	 */
	List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMarketId,
			Collection<String> aCarModelVersionCodeCollection);

	/**
	 * Gets external car model option map
	 *
	 * @param aCarModelId car model id (used as source of external versions)
	 * @param aCarModelTransactionId car model transaction id (used as source of external versions)
	 * @param aIncomplete incomplete
	 * @param aIsPriceNull is price null
	 * @return car model option map
	 */
	Map<BCcExternalCarModelOptionEO, BCiExternalCarModelOptionItemOTO> getExternalCarModelOptionMap(
			BCcDataId aCarModelId,
			BCcDataId aCarModelTransactionId,
			Boolean aIncomplete,
			Boolean aIsPriceNull);

	/* External car line */

	/**
	 * Finds external car line
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineCode car line code
	 * @return external car line
	 */
	BCcExternalCarLineEO findExternalCarLine(BCcDataId aMarketMandantId, String aCarLineCode);

	/**
	 * Gets external car line
	 *
	 * @param aCarLineId car line id
	 * @param aLockMode lock mode
	 * @return car line
	 */
	BCcExternalCarLineEO getExternalCarLine(BCcDataId aCarLineId, LockMode aLockMode);

	/**
	 * Inserts external car line
	 *
	 * @param aExternalCarLineEO external car line
	 * @return inserted data
	 */
	BCcExternalCarLineEO insertExternalCarLine(BCcExternalCarLineEO aExternalCarLineEO);

	/**
	 * Deletes external car line
	 *
	 * @param aExternalCarLineEO external line
	 */
	void deleteExternalCarLine(BCcExternalCarLineEO aExternalCarLineEO);

	/**
	 * Gets external car line list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aMarketMandantIdCollection market mandant id collection
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aIncomplete incomplete flag
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern search pattern
	 * @return external car line list
	 */
	List<BCcExternalCarLineEO> getExternalCarLineList(
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aMarketMandantIdCollection,
			Date aImportStartDate,
			Date aImportEndDate,
			Boolean aIncomplete,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);


	/* External car body */

	/**
	 * Finds external car body
	 *
	 * @param aCarLineId the identifier of the car line
	 * @param aCarBodyCode car body code
	 * @return external car body
	 */
	BCcExternalCarBodyEO findExternalCarBody(
			BCcDataId aCarLineId,
			String aCarBodyCode);

	/**
	 * Inserts external car body
	 *
	 * @param aExternalCarBodyEO external car body
	 * @return inserted data
	 */
	BCcExternalCarBodyEO insertExternalCarBody(BCcExternalCarBodyEO aExternalCarBodyEO);

	/**
	 * Gets external car body list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car body list
	 */
	List<BCcExternalCarBodyEO> getExternalCarBodyList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);


	/* External car country */

	/**
	 * Finds external car country
	 *
	 * @param aCarLineId the identifier of the car line
	 * @param aCarCountryCode car country code
	 * @return external car country
	 */
	BCcExternalCarCountryEO findExternalCarCountry(
			BCcDataId aCarLineId,
			String aCarCountryCode);

	/**
	 * Inserts external car country
	 *
	 * @param aExternalCarCountryEO external car country
	 * @return inserted data
	 */
	BCcExternalCarCountryEO insertExternalCarCountry(BCcExternalCarCountryEO aExternalCarCountryEO);

	/**
	 * Gets external car country list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car country list
	 */
	List<BCcExternalCarCountryEO> getExternalCarCountryList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/**
	 * Resolves the maximal car body sort order
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @return the maximal car body sort order
	 */
	Integer resolveExternalCarCountryMaxSortOrder(BCcDataId aMarketMandantId);

	/* External car customer segment */

	/**
	 * Finds external car customer segment
	 *
	 * @param aCarLineId the identifier of the car line
	 * @param aCarCustomerSegmentCode car customer segment code
	 * @return external car customer segment
	 */
	BCcExternalCarCustomerSegmentEO findExternalCarCustomerSegment(
			BCcDataId aCarLineId,
			String aCarCustomerSegmentCode);

	/**
	 * Inserts external car customer segment
	 *
	 * @param aExternalCarCustomerSegmentEO car customer segment
	 * @return inserted data
	 */
	BCcExternalCarCustomerSegmentEO insertExternalCarCustomerSegment(BCcExternalCarCustomerSegmentEO aExternalCarCustomerSegmentEO);

	/**
	 * Gets external car customer segment list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car customer segment list
	 */
	List<BCcExternalCarCustomerSegmentEO> getExternalCarCustomerSegmentList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/**
	 * Resolves the maximal car customer segment sort order
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @return the maximal car customer segment max sort order
	 */
	Integer resolveExternalCarCustomerSegmentMaxSortOrder(BCcDataId aMarketMandantId);

	/* External car design */

	/**
	 * Finds external car design
	 *
	 * @param aCarLineId the identifier of the car line
	 * @param aCarDesignCode car design code
	 * @return external car design
	 */
	BCcExternalCarDesignEO findExternalCarDesign(
			BCcDataId aCarLineId,
			String aCarDesignCode);

	/**
	 * Inserts external car design
	 *
	 * @param aExternalCarDesignEO external car design
	 * @return inserted data
	 */
	BCcExternalCarDesignEO insertExternalCarDesign(BCcExternalCarDesignEO aExternalCarDesignEO);

	/**
	 * Gets external car design list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car design list
	 */
	List<BCcExternalCarDesignEO> getExternalCarDesignList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/* External car engine */

	/**
	 * Finds external car engine
	 *
	 * @param aCarLineId the identifier of the car line
	 * @param aCarEngineCode car engine code
	 * @return external car engine
	 */
	BCcExternalCarEngineEO findExternalCarEngine(
			BCcDataId aCarLineId,
			String aCarEngineCode);

	/**
	 * Inserts external car engine
	 *
	 * @param aExternalCarEngineEO external car engine
	 * @return inserted data
	 */
	BCcExternalCarEngineEO insertExternalCarEngine(BCcExternalCarEngineEO aExternalCarEngineEO);

	/**
	 * Gets external car engine list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car engine list
	 */
	List<BCcExternalCarEngineEO> getExternalCarEngineList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/* External car fuel */

	/**
	 * Finds external car fuel
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarFuelCode car fuel code
	 * @return external car fuel
	 */
	BCcExternalCarFuelEO findExternalCarFuel(BCcDataId aMarketMandantId, String aCarFuelCode);

	/**
	 * Inserts external car fuel
	 *
	 * @param aExternalCarFuelEO external car fuel
	 * @return inserted data
	 */
	BCcExternalCarFuelEO insertExternalCarFuel(BCcExternalCarFuelEO aExternalCarFuelEO);

	/**
	 * Gets external car fuel list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the searchPattern
	 * @return external car fuel list
	 */
	List<BCcExternalCarFuelEO> getExternalCarFuelList(
			BCcDataId aMarketMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/* External car gear box */

	/**
	 * Finds external car gear box
	 *
	 * @param aCarLineId the identifier of the car line the identifier of the car line
	 * @param aCarGearBoxCode car gear box code
	 * @return external car gear box
	 */
	BCcExternalCarGearBoxEO findExternalCarGearBox(
			BCcDataId aCarLineId,
			String aCarGearBoxCode);

	/**
	 * Inserts external car gear box
	 *
	 * @param aExternalCarGearBoxEO car gear box
	 * @return inserted data
	 */
	BCcExternalCarGearBoxEO insertExternalCarGearBox(BCcExternalCarGearBoxEO aExternalCarGearBoxEO);

	/**
	 * Gets external car gear box list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car gear box list
	 */
	List<BCcExternalCarGearBoxEO> getExternalCarGearBoxList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/* External car tax */

	/**
	 * Finds external car tax
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarTaxCode car tax code
	 * @return external car tax
	 */
	BCcExternalCarTaxEO findExternalCarTax(BCcDataId aMarketMandantId, String aCarTaxCode);

	/**
	 * Inserts external car tax
	 *
	 * @param aExternalCarTaxEO external car tax
	 * @return inserted data
	 */
	BCcExternalCarTaxEO insertExternalCarTax(BCcExternalCarTaxEO aExternalCarTaxEO);

	/**
	 * Gets external car tax list
	 *
	 * @param aMarketMandantId mandant id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car tax list
	 */
	List<BCcExternalCarTaxEO> getExternalCarTaxList(
			BCcDataId aMarketMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/**
	 * Resolves the maximal car body sort order
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @return the maximal car body sort order
	 */
	Integer resolveExternalCarTaxMaxSortOrder(BCcDataId aMarketMandantId);

	/* External car utilization */

	/**
	 * Finds external car utilization
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarUtilizationCode car utilization code
	 * @return external car utilization
	 */
	BCcExternalCarUtilizationEO findExternalCarUtilization(BCcDataId aMarketMandantId, String aCarUtilizationCode);

	/**
	 * Inserts external car utilization
	 *
	 * @param aExternalCarUtilizationEO external car utilization
	 * @return inserted data
	 */
	BCcExternalCarUtilizationEO insertExternalCarUtilization(BCcExternalCarUtilizationEO aExternalCarUtilizationEO);

	/**
	 * Gets external car utilization list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car utilization list
	 */
	List<BCcExternalCarUtilizationEO> getExternalCarUtilizationList(
			BCcDataId aMarketMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/* Commercial car model */

	/**
	 * Finds external commercial car model
	 *
	 * @param aCarLineId market mandant id
	 * @param aCommercialCarModelCode commercial car model code
	 * @return external commercial car model
	 */
	BCcExternalCommercialCarModelEO findExternalCommercialCarModel(BCcDataId aCarLineId, String aCommercialCarModelCode);

	/**
	 * Finds external commercial car model
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineCode the car line code
	 * @param aCommercialCarModelCode commercial car model code
	 * @return external commercial car model
	 */
	BCcExternalCommercialCarModelEO findExternalCommercialCarModel(BCcDataId aMarketMandantId, String aCarLineCode, String aCommercialCarModelCode);

	/**
	 * Inserts external commercial car model
	 *
	 * @param aExternalCommercialCarModelEO external commercial car model
	 * @return inserted data
	 */
	BCcExternalCommercialCarModelEO insertExternalCommercialCarModel(BCcExternalCommercialCarModelEO aExternalCommercialCarModelEO);

	/**
	 * Gets external commercial car model list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId car line id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external commercial car model list
	 */
	List<BCcExternalCommercialCarModelEO> getExternalCommercialCarModelList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId, Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/* Commercial car model version */

	/**
	 * Finds external commercial car model version
	 *
	 * @param aCarLineId market mandant id
	 * @param aCommercialCarModelVersionCode commercial car model version code
	 * @return external commercial car modelVersion
	 */
	BCcExternalCommercialCarModelVersionEO findExternalCommercialCarModelVersion(BCcDataId aCarLineId, String aCommercialCarModelVersionCode);

	/**
	 * Inserts external commercial car model version
	 *
	 * @param aExternalCommercialCarModelVersionEO external commercial car model version
	 * @return inserted data
	 */
	BCcExternalCommercialCarModelVersionEO insertExternalCommercialCarModelVersion(BCcExternalCommercialCarModelVersionEO aExternalCommercialCarModelVersionEO);

	/**
	 * Gets external commercial car model version list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId car line id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external commercial car model list
	 */
	List<BCcExternalCommercialCarModelVersionEO> getExternalCommercialCarModelVersionList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/* Logistic car model version */

	/**
	 * Finds external logistic car model version
	 *
	 * @param aCarLineId market mandant id
	 * @param aLogisticCarModelVersionCode logistic car model version code
	 * @return external logistic car modelVersion
	 */
	BCcExternalLogisticCarModelVersionEO findExternalLogisticCarModelVersion(BCcDataId aCarLineId, String aLogisticCarModelVersionCode);

	/**
	 * Inserts external logistic car model version
	 *
	 * @param aExternalLogisticCarModelVersionEO external logistic car model version
	 * @return inserted data
	 */
	BCcExternalLogisticCarModelVersionEO insertExternalLogisticCarModelVersion(BCcExternalLogisticCarModelVersionEO aExternalLogisticCarModelVersionEO);

	/**
	 * Gets external logistic car model version list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId car line id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external logistic car model list
	 */
	List<BCcExternalLogisticCarModelVersionEO> getExternalLogisticCarModelVersionList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/**
	 * Finds external car model  serie
	 *
	 * @param aCarLineId market mandant id
	 * @param aCarModelSerieCode car model  serie code
	 * @return external car model  serie
	 */
	BCcExternalCarModelSerieEO findExternalCarModelSerie(BCcDataId aCarLineId, String aCarModelSerieCode);

	/**
	 * Inserts external car model  serie
	 *
	 * @param aExternalCarModelSerieEO external car model  serie
	 * @return inserted data
	 */
	BCcExternalCarModelSerieEO insertExternalCarModelSerie(BCcExternalCarModelSerieEO aExternalCarModelSerieEO);

	/**
	 * Gets external car model  serie list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId car line id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car model  serie list
	 */
	List<BCcExternalCarModelSerieEO> getExternalCarModelSerieList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/**
	 * Finds external car model special serie
	 *
	 * @param aCarLineId market mandant id
	 * @param aCarModelSpecialSerieCode car model special serie code
	 * @return external car model special serie
	 */
	BCcExternalCarModelSpecialSerieEO findExternalCarModelSpecialSerie(BCcDataId aCarLineId, String aCarModelSpecialSerieCode);

	/**
	 * Inserts external car model special serie
	 *
	 * @param aExternalCarModelSpecialSerieEO external car model special serie
	 * @return inserted data
	 */
	BCcExternalCarModelSpecialSerieEO insertExternalCarModelSpecialSerie(BCcExternalCarModelSpecialSerieEO aExternalCarModelSpecialSerieEO);

	/**
	 * Gets external car model special serie list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarLineId car line id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car model special serie list
	 */
	List<BCcExternalCarModelSpecialSerieEO> getExternalCarModelSpecialSerieList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId, Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);




	/* External car model option category */

	/**
	 * Finds car model option category EO
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aCarModelOptionCategoryCode car model option category code
	 * @return car model option category
	 */
	BCcExternalCarModelOptionCategoryEO findExternalCarModelOptionCategory(BCcDataId aMarketMandantId, String aCarModelOptionCategoryCode);

	/**
	 * @param aExternalCarModelOptionCategoryId external car model option category id
	 * @param aLockMode lock mode
	 * @return external car model option category
	 */
	BCcExternalCarModelOptionCategoryEO getExternalCarModelOptionCategory(BCcDataId aExternalCarModelOptionCategoryId, LockMode aLockMode);

	/**
	 * Inserts external car model option category
	 *
	 * @param aExternalCarModelOptionCategoryEO external car model option category
	 * @return inserted data
	 */
	BCcExternalCarModelOptionCategoryEO insertExternalCarModelOptionCategory(BCcExternalCarModelOptionCategoryEO aExternalCarModelOptionCategoryEO);

	/**
	 * Deletes external car model option category
	 *
	 * @param aExternalCarModelOptionCategoryEO external car model option category
	 */
	void deleteExternalCarModelOptionCategory(BCcExternalCarModelOptionCategoryEO aExternalCarModelOptionCategoryEO);

	/**
	 * Gets external car model option category list
	 *
	 * @param aMarketMandantId market mandant
	 * @param aIncomplete incomplete
	 * @return external car model option category list
	 */
	List<BCcExternalCarModelOptionCategoryEO> getExternalCarModelOptionCategoryList(BCcDataId aMarketMandantId, Boolean aIncomplete);

	/* External car model option */

	/**
	 * Finds external car model option
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aCarModelOptionCode car model option code
	 * @return external car model option
	 */
	BCcExternalCarModelOptionEO findExternalCarModelOption(BCcDataId aMarketMandantId, String aCarModelOptionCode);

	/**
	 * External car model option
	 *
	 * @param aExternalCarModelOptionId external car model option id
	 * @param aLockMode lock mode
	 * @return car model option
	 */
	BCcExternalCarModelOptionEO getExternalCarModelOption(BCcDataId aExternalCarModelOptionId, LockMode aLockMode);

	/**
	 * Inserts external car model option
	 *
	 * @param aExternalCarModelOptionEO external car model option
	 * @return inserted data
	 */
	BCcExternalCarModelOptionEO insertExternalCarModelOption(BCcExternalCarModelOptionEO aExternalCarModelOptionEO);

	/**
	 * Deletes external car model option
	 *
	 * @param aExternalCarModelOptionEO external car model option
	 */
	void deleteExternalCarModelOption(BCcExternalCarModelOptionEO aExternalCarModelOptionEO);

	/**
	 * Gets external car model option  list
	 *
	 * @param aMarketMandantId market mandant
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aIncomplete incomplete
	 * @return external car model option  list
	 */
	List<BCcExternalCarModelOptionEO> getExternalCarModelOptionList(
			BCcDataId aMarketMandantId, BCcDataId aProtocolBaseConditionId, Boolean aIncomplete);

	/* External car model version option */

	/**
	 * @param aExternalCarModelVersionId external car model version id
	 * @param aExternalCarModelOptionId external car model option id
	 * @return external car model version option
	 */
	BCcExternalCarModelVersionOptionEO findExternalCarModelVersionOption(
			BCcDataId aExternalCarModelVersionId,
			BCcDataId aExternalCarModelOptionId);

	/**
	 * @param aExternalCarModelVersionOptionEO external car model option version
	 * @return inserted option version
	 */
	BCcExternalCarModelVersionOptionEO insertExternalCarModelVersionOption(BCcExternalCarModelVersionOptionEO aExternalCarModelVersionOptionEO);

	/**
	 * Deletes external car model version option
	 *
	 * @param aExternalCarModelVersionOptionEO external car model version option
	 */
	void deleteExternalCarModelVersionOption(BCcExternalCarModelVersionOptionEO aExternalCarModelVersionOptionEO);

	/**
	 * Gets external car model version option list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aExternalCarModelVersionId external car model version id
	 * @param aExternalCarModelOptionIdCollection external car model option id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aIncomplete incomplete
	 * @param aCarModelAttributeStates attribute states
	 * @return external car model version option list
	 */
	List<BCcExternalCarModelVersionOptionEO> getExternalCarModelVersionOptionList(
			BCcDataId aMarketMandantId,
			BCcDataId aExternalCarModelVersionId,
			Collection<BCcDataId> aExternalCarModelOptionIdCollection,
			Date aImportStartDate,
			Date aImportEndDate,
			Boolean aIncomplete,
			BCnCarModelAttributeState[] aCarModelAttributeStates);

	/* External cap reference */

	/**
	 * Finds external cap reference
	 *
	 * @param aMarketMandantId identifier of the market mandant
	 * @param aCapIdent cap id
	 * @param aCapCode cap code
	 * @return external cap reference
	 */
	BCcExternalCapReferenceEO findExternalCapReference(BCcDataId aMarketMandantId, String aCapIdent, String aCapCode);

	/**
	 * Inserts external cap reference
	 *
	 * @param aExternalCapReferenceEO external cap reference
	 * @return inserted data
	 */
	BCcExternalCapReferenceEO insertExternalCapReferenceEO(BCcExternalCapReferenceEO aExternalCapReferenceEO);

	/**
	 * Get list of currently filtered CAP references.
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aDataFilter CAP reference filter
	 * @return CAP reference list
	 */
	List<BCiCapReferenceItemOTO> getCapReferenceItemList(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available CAP references.
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aDataFilter CAP reference filter
	 * @return total count
	 */
	Long getCapReferenceItemCount(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter);

}
