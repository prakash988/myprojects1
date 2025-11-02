package com.bcpraha.prj.psafs.dal.dao.car;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFaultType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationAdvertisingSubsidyItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationAdvertisingSubsidyExportEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationFaultEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationLogEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBodyEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCountryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCustomerSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarDesignEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEngineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarFuelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarGearBoxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLcdvCodeEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarTaxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCiCarDAO}
 * </p>
 * <p>
 * Description: Car DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 378 $
 * @date 10.2.2013 14:43:21
 */
public interface BCiCarDAO extends BCiCommonDAO {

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
	 * Finds car model according to the car model name. If there are more records, the last one is returned
	 *
	 * @param aMandantId mandant ID
	 * @param aCarModelName car model name
	 * @return found EO or <code>null</code>
	 */
	BCcCarModelEO findLastCarModelByName(BCcDataId aMandantId, String aCarModelName);

	/**
	 * Finds car model
	 *
	 * @param aMandantId mandant id
	 * @param aCarModelCode car model code
	 * @return car model
	 */
	BCcCarModelEO findCarModelByCode(BCcDataId aMandantId, String aCarModelCode);

	/**
	 * Finds the car model with specialized year, mandantId according to the car model set
	 *
	 * @param aMandantId mandant id
	 * @param aYear year
	 * @param aCarModelType the car model type
	 * @param aCarModelName the car model name
	 * @return the found car model or <code>null</code>
	 */
	BCcCarModelEO findCarModelByName(
			BCcDataId aMandantId,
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
	 * Generates car model code
	 *
	 * @param aMandant mandant
	 * @param aCarModelType the car model type
	 * @param aYear year
	 * @return car model code
	 */
	String generateCarModelCode(BCcMandantEO aMandant, BCnCarModelType aCarModelType, Integer aYear);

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
	 * Resolves car model list.
	 *
	 * @param aCarModelIdCollection a collection of car model ids
	 * @return car model list
	 */
	List<BCcCarModelEO> getCarModelList(Collection<BCcDataId> aCarModelIdCollection);

	/**
	 * Gets car model list
	 *
	 * @param aMandantId mandant id
	 * @param aYear year
	 * @param aCarModelType car model type
	 * @param aLcdvCodePrefix lcdv code prefix
	 * @param aCarUtilizationCode car utilization code
	 * @param aExcludedCarModelIdCollection excluded id collection
	 * @param aSearchPattern the search pattern
	 * @return car model list
	 */
	List<BCcCarModelEO> getCarModelList(
			BCcDataId aMandantId,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aLcdvCodePrefix,
			String aCarUtilizationCode,
			Collection<BCcDataId> aExcludedCarModelIdCollection,
			String aSearchPattern);

	/**
	 * Gets the car model list
	 *
	 * @param aMandantId mandant id
	 * @param aCarModelType car model type
	 * @param aLcdvCodeCollection lcdv code
	 * @return the car model list
	 */
	List<BCcCarModelEO> getCarModelList(BCcDataId aMandantId, BCnCarModelType aCarModelType, Collection<String> aLcdvCodeCollection);

	/**
	 * Gets the car model list
	 *
	 * @param aCarModelSetId car model set id
	 * @param aLcdvCodeCollection lcdv code
	 * @return the car model list
	 */
	List<BCcCarModelEO> getCarModelList(BCcDataId aCarModelSetId, Collection<String> aLcdvCodeCollection);

	/**
	 * Gets car model list
	 *
	 * @param aMandantId mandant id
	 * @param aMinimalSimilarLcdvCodeCount mimal similar lcdv code count
	 * @return car model list
	 */
	List<BCcCarModelEO> getCarModelListInSimilarCollection(BCcDataId aMandantId, Integer aMinimalSimilarLcdvCodeCount);

	/**
	 * Get list of currently filtered car model
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter car model filter
	 * @return car model list
	 */
	List<BCiCarModelFlatItemOTO> getCarModelItemList(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available car models.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter car model filter
	 * @return total count
	 */
	Long getCarModelItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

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
	 * @param aMandantId mandant id
	 * @param aCarModelSetCode set code
	 * @return the found car model set or <code>null</code>
	 */
	BCcCarModelSetEO findCarModelSet(BCcDataId aMandantId, String aCarModelSetCode);

	/**
	 * Finds the car model set with specialized year, mandantId according to the car model set name.
	 *
	 * @param aMandantId mandant id
	 * @param aYear year
	 * @param aCarModelSetName the account group name
	 * @return the found car model set or <code>null</code>
	 */
	BCcCarModelSetEO findCarModelSetByName(BCcDataId aMandantId, Integer aYear, String aCarModelSetName);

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
	 * Get list of currently filtered car model set
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter car model set filter
	 * @return car model set list
	 */
	List<BCiCarModelSetItemOTO> getCarModelSetItemList(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available car model sets.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter car model set filter
	 * @return total count
	 */
	Long getCarModelSetItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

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
	 * Generates car model set code
	 *
	 * @param aMandant Identifier of the mandant
	 * @param aCarModelSetType the car model set type
	 * @param aYear year
	 * @return car model set code
	 */
	String generateCarModelSetCode(BCcMandantEO aMandant, BCnCarModelType aCarModelSetType, Integer aYear);

	/**
	 * Gets car model set list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aYear the year
	 * @param aCarModelSetType the car model set type
	 * @return car model set list
	 */
	List<BCcCarModelSetEO> getCarModelSetList(
			BCcDataId aMandantId,
			Integer aYear,
			BCnCarModelType aCarModelSetType);

	/**
	 * Gets car model set year list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCarModelSetType the car model set type
	 * @param aCustomerContractState the customer contract state
	 * @return the car model set year list
	 */
	List<Integer> getCarModelSetYearList(
			BCcDataId aMandantId,
			BCnCarModelType aCarModelSetType,
			BCnCustomerContractState aCustomerContractState);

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

	/**
	 * Gets the vehicle segment
	 *
	 * @param aVehicleSegmentId Identifier of the vehicle segment
	 * @return vehicle segment
	 */
	BCcVehicleSegmentEO getVehicleSegment(BCcDataId aVehicleSegmentId);

	/**
	 * Gets the vehicle segment for the estimated total
	 *
	 * @param aMandantId Identifier of the mandant
	 * @return vehicle segment
	 */
	BCcVehicleSegmentEO getEstimatedTotalVehicleSegment(BCcDataId aMandantId);

	/**
	 * Resolves the list of vehicle segments for given mandant
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aOnlyActive Indicates whether only active segments have been considered
	 * @return Array of vehicle segments
	 */
	List<BCcVehicleSegmentEO> resolveVehicleSegmentList(BCcDataId aMandantId, boolean aOnlyActive);

	/* Car bonus application */

	/**
	 * Gets the car bonus application
	 *
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @param aLockMode Lock mode
	 * @return car bonus application
	 */
	BCcCarBonusApplicationEO getCarBonusApplication(BCcDataId aCarBonusApplicationId, LockMode aLockMode);

	/**
	 * Finds the car bonus application according to the number
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCarBonusApplicationNumber The number of the car bonus application, <code>null</code> to
	 * 		ignore this criterion
	 * @return car bonus application or <code>null</code>
	 */
	BCcCarBonusApplicationEO findCarBonusApplication(BCcDataId aMandantId, String aCarBonusApplicationNumber);

	/**
	 * Finds next car bonus application order number index
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aOrderNumber the order number
	 * @return the order number index
	 */
	int findNextCarBonusApplicationOrderNumberIndex(BCcDataId aMandantId, String aOrderNumber);

	/**
	 * Inserts car bonus application EO
	 *
	 * @param aCarBonusApplicationEO car bonus application EO
	 * @return reloaded data
	 */
	BCcCarBonusApplicationEO insertCarBonusApplication(BCcCarBonusApplicationEO aCarBonusApplicationEO);

	/**
	 * Deletes car bonus application EO
	 *
	 * @param aCarBonusApplicationEO car bonus application EO
	 */
	void deleteCarBonusApplication(BCcCarBonusApplicationEO aCarBonusApplicationEO);

	/**
	 * Gets map where key is vin and value is list of car bonus application
	 *
	 * @param aMandantId mandant id
	 * @param aExternalCarVinCollection collection of vin
	 * @param aDeleted deleted
	 * @return map of lists of car bonus application
	 */
	Map<String, List<BCcCarBonusApplicationEO>> getCarBonusApplicationByVinMap(
			BCcDataId aMandantId,
			Collection<String> aExternalCarVinCollection,
			Boolean aDeleted);

	/**
	 * @param aBankProductNumberCollection bank product number collection
	 * @param aDeleted deleted
	 * @return map of lists of car bonus application
	 */
	Map<String, List<BCcCarBonusApplicationEO>> getCarBonusApplicationByBankProductNumberMap(
			Collection<String> aBankProductNumberCollection,
			Boolean aDeleted);

	/**
	 * Gets the list of car bonus applications
	 *
	 * @param aCarBonusApplicationIdCollection the identifiers of the applications
	 * @return the list of car bonus applications
	 */
	List<BCcCarBonusApplicationEO> getCarBonusApplicationList(Collection<BCcDataId> aCarBonusApplicationIdCollection);

	/**
	 * Gets the list of car bonus applications for the customer contract or single car model
	 *
	 * @param aCustomerContractId the identifier of the customer contract
	 * @param aCustomerContractCarModelBonusId the identifier of the customer contract car model bonus
	 * @return the list of car bonus applications
	 */
	List<BCcCarBonusApplicationEO> getCarBonusApplicationList(BCcDataId aCustomerContractId, BCcDataId aCustomerContractCarModelBonusId);

	/**
	 * Gets list of car bonus applications
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aExternalCarId the identifier of the external car
	 * @param aDeleted The delete flag
	 * @return List of found car bonus applications
	 */
	List<BCcCarBonusApplicationEO> getCarBonusApplicationList(BCcDataId aMandantId, BCcDataId aExternalCarId, Boolean aDeleted);

	/**
	 * Gets list of car bonus applications
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId customer ID
	 * @param aCreatedAtStartDate create date
	 * @param aCreatedAtEndDate create date
	 * @param aOrderNumber The order number
	 * @param aBankProductNumber the bank product number
	 * @param aExternalCarVin The vin of an associated external car
	 * @param aWithExternalCar <code>false</code> to get only records that have no external car bound
	 * 		to them yet, <code>true</code> to get the opposite. <code>null</code> to ignore this
	 * 		condition
	 * @param aCarBonusApplicationExported <code>false</code> to get only records that have not been
	 * 		exported through the car bonus application ESSOR export yet, <code>true</code> to get
	 * 		the opposite. <code>null</code> to ignore this condition
	 * @param aCarBonusApplicationExportLogId export log id
	 * @param aSpecialBonusExported <code>false</code> to get only records that have not been exported
	 * 		through the special bonus ESSOR export yet, <code>true</code> to get the opposite.
	 * 		<code>null</code> to ignore this condition
	 * @param aAdvertisingSubsidyExported <code>false</code> to get only records that have not been
	 * 		exported through the advertising subsidy ESSOR export yet, <code>true</code> to get the
	 * 		opposite. <code>null</code> to ignore this condition
	 * @param aAdvertisingSubsidyExportRequired <code>false</code> to get only records that are not
	 * 		required to be exported through the advertising subsidy ESSOR export yet,
	 * 		<code>true</code> to get the opposite. <code>null</code> to ignore this condition
	 * @param aDeleted The delete flag
	 * @param aDeletedAtStartDate delete date
	 * @param aDeletedAtEndDate delete date
	 * @param aCarBonusApplicationStates states
	 * @return List of found car bonus applications
	 */
	List<BCcCarBonusApplicationEO> getCarBonusApplicationList(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			Date aCreatedAtStartDate,
			Date aCreatedAtEndDate,
			String aOrderNumber,
			String aBankProductNumber,
			String aExternalCarVin,
			Boolean aWithExternalCar,
			Boolean aCarBonusApplicationExported,
			BCcDataId aCarBonusApplicationExportLogId,
			Boolean aSpecialBonusExported,
			Boolean aAdvertisingSubsidyExported,
			Boolean aAdvertisingSubsidyExportRequired,
			Boolean aDeleted,
			Date aDeletedAtStartDate,
			Date aDeletedAtEndDate,
			BCnCarBonusApplicationState... aCarBonusApplicationStates);

	/**
	 * Gets list of car bonus applications ids
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aWithExternalCar <code>false</code> to get only records that have no external car bound
	 * 		to them yet, <code>true</code> to get the opposite. <code>null</code> to ignore this
	 * 		condition
	 * @param aCarBonusApplicationExported <code>false</code> to get only records that have not been
	 * 		exported through the car bonus application ESSOR export yet, <code>true</code> to get
	 * 		the opposite. <code>null</code> to ignore this condition
	 * @param aSpecialBonusExported <code>false</code> to get only records that have not been exported
	 * 		through the special bonus ESSOR export yet, <code>true</code> to get the opposite.
	 * 		<code>null</code> to ignore this condition
	 * @param aAdvertisingSubsidyExported <code>false</code> to get only records that have not been
	 * 		exported through the advertising subsidy ESSOR export yet, <code>true</code> to get the
	 * 		opposite. <code>null</code> to ignore this condition
	 * @param aAdvertisingSubsidyExportRequired <code>false</code> to get only records that are not
	 * 		required to be exported through the advertising subsidy ESSOR export yet,
	 * 		<code>true</code> to get the opposite. <code>null</code> to ignore this condition
	 * @param aDeleted The delete flag
	 * @param aCarBonusApplicationStates states
	 * @return List of found car bonus applications
	 */
	List<BCcDataId> getCarBonusApplicationIdList(
			BCcDataId aMandantId,
			Boolean aWithExternalCar,
			Boolean aCarBonusApplicationExported,
			Boolean aSpecialBonusExported,
			Boolean aAdvertisingSubsidyExported,
			Boolean aAdvertisingSubsidyExportRequired,
			Boolean aDeleted,
			BCnCarBonusApplicationState... aCarBonusApplicationStates);

	/**
	 * Counts car bonus applications
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId customer ID
	 * @param aOrderNumber The order number
	 * @param aExternalCarVin The vin of an associated external car
	 * @param aWithExternalCar <code>false</code> to get only records that have no external car bound
	 * 		to them yet, <code>true</code> to get the opposite. <code>null</code> to ignore this
	 * 		condition
	 * @param aCarBonusApplicationExported <code>false</code> to get only records that have not been
	 * 		exported through the car bonus application ESSOR export yet, <code>true</code> to get
	 * 		the opposite. <code>null</code> to ignore this condition
	 * @param aSpecialBonusExported <code>false</code> to get only records that have not been exported
	 * 		through the special bonus ESSOR export yet, <code>true</code> to get the opposite.
	 * 		<code>null</code> to ignore this condition
	 * @param aAdvertisingSubsidyExported <code>false</code> to get only records that have not been
	 * 		exported through the advertising subsidy ESSOR export yet, <code>true</code> to get the
	 * 		opposite. <code>null</code> to ignore this condition
	 * @param aAdvertisingSubsidyExportRequired <code>false</code> to get only records that are not
	 * 		required to be exported through the advertising subsidy ESSOR export yet,
	 * 		<code>true</code> to get the opposite. <code>null</code> to ignore this condition
	 * @param aDeleted The delete flag
	 * @return Number of found car bonus applications
	 */
	Long countCarBonusApplications(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			String aOrderNumber,
			String aExternalCarVin,
			Boolean aWithExternalCar,
			Boolean aCarBonusApplicationExported,
			Boolean aSpecialBonusExported,
			Boolean aAdvertisingSubsidyExported,
			Boolean aAdvertisingSubsidyExportRequired,
			Boolean aDeleted);

	/**
	 * Counts car bonus applications per quarter
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId customer ID
	 * @param aCarBonusApplicationState car bonus application state
	 * @param aYear year
	 * @return Number of found car bonus applications (quarter -> count)
	 */
	Map<Integer, Long> countCarBonusApplicationsPerQuarter(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCnCarBonusApplicationState aCarBonusApplicationState,
			Integer aYear);

	/**
	 * Counts car bonus application
	 *
	 * @param aMandantId the identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers (that created the car bonus application)
	 * @param aCustomerId the identifier of the customer
	 * @param aSalesAreaResponsibleKamUserId the identifier of the responsible user
	 * @param aCustomerTypes Array of the customer types
	 * @param aCustomerClassificationId the identifier of the customer classification
	 * @param aIsNewCustomer the flag "is new customer"
	 * @param aCustomerContractTypeId the identifier of the customer contract type
	 * @param aLastCustomerContractMinimalDate last customer contract minimal date
	 * @param aCustomerWithSalesTarget the flag "customer with sales target"
	 * @param aCustomerSalesTargetYear the customer sales target year
	 * @param aCustomerSalesTargetMonths the customer sales target months
	 * @param aSalesContractStartDate the start sales contract date
	 * @param aSalesContractEndDate the end sales contract date
	 * @param aPreferExternalCarSalesContractDate Indicates whether the external car sales contract
	 * 		date is preferred if exists
	 * @param aFirstRegistrationStartDate the start first registration date
	 * @param aFirstRegistrationEndDate the end first registration date
	 * @param aDeleted the delete flag
	 * @param aCarBonusApplicationState car bonus state
	 * @return the number of car bonus applications
	 */
	Long countCarBonusApplications(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCcDataId aCustomerId,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsNewCustomer,
			BCcDataId aCustomerContractTypeId,
			Date aLastCustomerContractMinimalDate,
			Boolean aCustomerWithSalesTarget,
			Integer aCustomerSalesTargetYear,
			Integer[] aCustomerSalesTargetMonths,
			Date aSalesContractStartDate,
			Date aSalesContractEndDate,
			boolean aPreferExternalCarSalesContractDate,
			Date aFirstRegistrationStartDate,
			Date aFirstRegistrationEndDate,
			Boolean aDeleted,
			BCnCarBonusApplicationState aCarBonusApplicationState);

	/**
	 * Gets the map of the fault types and total number of related applications
	 *
	 * @param aMandantId the identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers (that created the car bonus application)
	 * @return The map of the fault types and total number of related applications
	 */
	Map<BCnCarBonusApplicationFaultType, Long> getCarBonusApplicationFaultMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds);

	/**
	 * Gets car bonus application position in the browse list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerIds Array of dealer identifiers (connected to the customers)
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers (that created the car bonus application)
	 * @param aCarBonusApplicationId Identifier of the car bonus application.
	 * @param aDataFilter car bonus application filter
	 * @return position of the car bonus application in the result set
	 */
	BCiRecordPositionInResultSetOTO getCarBonusApplicationPositionByFilter(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCcDataId aCarBonusApplicationId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get list of currently filtered customer contracts;
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerIds Array of dealer identifiers (connected to the customers)
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers (that created the car bonus application)
	 * @param aDataFilter task data filter
	 * @return customer contract list
	 */
	List<BCiCarBonusApplicationItemOTO> getCarBonusApplicationItemList(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get count of currently filtered customer contracts.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerIds Array of dealer identifiers (connected to the customers)
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers (that created the car bonus application)
	 * @param aDataFilter task data filter
	 * @return count of currently filtered customer contracts
	 */
	Long getCarBonusApplicationItemCount(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets list of car bonus application external car items
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aSaleRegistrationStartDate sale registration start date
	 * @param aSaleRegistrationEndDate sale registration end date
	 * @return list of car bonus application external car items
	 */
	List<BCiCarBonusApplicationExternalCarItemOTO> getCarBonusApplicationExternalCarItemList(
			BCcDataId aMandantId,
			Date aSaleRegistrationStartDate,
			Date aSaleRegistrationEndDate);

	/**
	 * Get list of currently filtered car bonus applications (advertising subsidy);
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerIds Array of dealer identifiers (connected to the customers)
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers (that created the car bonus application)
	 * @param aDataFilter task data filter
	 * @return car bonus application (advertising subsidy) list
	 */
	List<BCiCarBonusApplicationAdvertisingSubsidyItemOTO> getCarBonusApplicationAdvertisingSubsidyItemList(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get count of currently filtered car bonus applications (advertising subsidy)
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerIds Array of dealer identifiers (connected to the customers)
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers (that created the car bonus application)
	 * @param aDataFilter task data filter
	 * @return number of car bonus applications (advertising subsidy)
	 */
	Long getCarBonusApplicationAdvertisingSubsidyItemCount(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Generates the car bonus application number
	 *
	 * @param aMandantId The identifier of the mandant
	 * @return generated car bonus application number
	 */
	String generateCarBonusApplicationNumber(BCcDataId aMandantId);

	/**
	 * Finds car bonus application bank product for given external bank product
	 *
	 * @param aExternalBankProductId the external bank product id
	 * @return car bonus application bank product
	 */
	BCcCarBonusApplicationBankProductEO findCarBonusApplicationBankProduct(BCcDataId aExternalBankProductId);

	/**
	 * Inserts car bonus application bank product
	 *
	 * @param aCarBonusApplicationBankProductEO car bonus application bank product
	 * @return inserted car bonus application bank product
	 */
	BCcCarBonusApplicationBankProductEO insertCarBonusApplicationBankProduct(BCcCarBonusApplicationBankProductEO aCarBonusApplicationBankProductEO);

	/**
	 * Deletes car bonus application bank product
	 *
	 * @param aCarBonusApplicationBankProductEO car bonus application bank product
	 */
	void deleteCarBonusApplicationBankProduct(BCcCarBonusApplicationBankProductEO aCarBonusApplicationBankProductEO);

	/**
	 * Gets car bonus application bank product map for given external bank product
	 *
	 * @param aExternalBankProductIdCollection the external bank product id collection
	 * @return car bonus application bank product collection
	 */
	Map<BCcDataId, BCcCarBonusApplicationBankProductEO> getCarBonusApplicationBankProductMap(Collection<BCcDataId> aExternalBankProductIdCollection);

	/**
	 * Inserts car bonus application fault
	 *
	 * @param aCarBonusApplicationFaultEO car bonus application fault EO
	 * @return inserted EO
	 */
	BCcCarBonusApplicationFaultEO insertCarBonusApplicationFault(BCcCarBonusApplicationFaultEO aCarBonusApplicationFaultEO);

	/**
	 * Deletes car bonus application fault
	 *
	 * @param aCarBonusApplicationFaultEO car bonus application fault EO
	 */
	void deleteCarBonusApplicationFault(BCcCarBonusApplicationFaultEO aCarBonusApplicationFaultEO);

	/**
	 * Finds car bonus application payment according to the given external payment identification
	 *
	 * @param aExternalPaymentIdent external payment identification
	 * @return found EO or <code>null</code>
	 */
	BCcCarBonusApplicationPaymentEO findCarBonusApplicationPayment(String aExternalPaymentIdent);

	/**
	 * Inserts car bonus application payment and reloads the data
	 *
	 * @param aCarBonusApplicationPaymentEO EO to insert
	 * @return reloaded EO
	 */
	BCcCarBonusApplicationPaymentEO insertCarBonusApplicationPayment(BCcCarBonusApplicationPaymentEO aCarBonusApplicationPaymentEO);

	/**
	 * Deletes the car bonus application payment
	 *
	 * @param aCarBonusApplicationPaymentEO the EO to delete
	 */
	void deleteCarBonusApplicationPayment(BCcCarBonusApplicationPaymentEO aCarBonusApplicationPaymentEO);

	/**
	 * Gets the map of the external payment identifications and car bonus application payments
	 *
	 * @param aExternalPaymentIdents external payment identifications
	 * @return map
	 */
	Map<String, BCcCarBonusApplicationPaymentEO> getCarBonusApplicationPaymentMap(String[] aExternalPaymentIdents);

	/**
	 * Inserts car bonus application advertising subsidy export and reloads the data
	 *
	 * @param aCarBonusApplicationAdvertisingSubsidyExportEO EO to insert
	 * @return reloaded EO
	 */
	BCcCarBonusApplicationAdvertisingSubsidyExportEO insertCarBonusApplicationAdvertisingSubsidyExport(
			BCcCarBonusApplicationAdvertisingSubsidyExportEO aCarBonusApplicationAdvertisingSubsidyExportEO);

	/**
	 * Deletes the car bonus application advertising subsidy export
	 *
	 * @param aCarBonusApplicationAdvertisingSubsidyExportEO the EO to delete
	 */
	void deleteCarBonusApplicationAdvertisingSubsidyExport(
			BCcCarBonusApplicationAdvertisingSubsidyExportEO aCarBonusApplicationAdvertisingSubsidyExportEO);

	/**
	 * Inserts car bonus application special bonus and reloads the data
	 *
	 * @param aCarBonusApplicationSpecialBonusEO EO to insert
	 * @return reloaded EO
	 */
	BCcCarBonusApplicationSpecialBonusEO insertCarBonusApplicationSpecialBonus(
			BCcCarBonusApplicationSpecialBonusEO aCarBonusApplicationSpecialBonusEO);

	/**
	 * Deletes the car bonus application special bonus
	 *
	 * @param aCarBonusApplicationSpecialBonusEO the EO to delete
	 */
	void deleteCarBonusApplicationSpecialBonus(BCcCarBonusApplicationSpecialBonusEO aCarBonusApplicationSpecialBonusEO);

	/**
	 * Inserts car bonus application log and reloads the data
	 *
	 * @param aCarBonusApplicationLogEO EO to insert
	 * @return reloaded EO
	 */
	BCcCarBonusApplicationLogEO insertCarBonusApplicationLog(BCcCarBonusApplicationLogEO aCarBonusApplicationLogEO);

	/**
	 * Deletes the car bonus application log
	 *
	 * @param aCarBonusApplicationLogEO the EO to delete
	 */
	void deleteCarBonusApplicationLog(BCcCarBonusApplicationLogEO aCarBonusApplicationLogEO);

	/**
	 * Finds external car according to given mandant and VIN or order number
	 *
	 * @param aMandantId mandant
	 * @param aVin VIN
	 * @param aOrderNumber Order number
	 * @param aProductionOrderNumber the production order number
	 * @param aSalesContractNumber the sales contract number
	 * @return found EO, <code>null</code> if none applicable found
	 */
	BCcExternalCarEO findExternalCar(
			BCcDataId aMandantId,
			String aVin,
			String aOrderNumber,
			String aProductionOrderNumber,
			String aSalesContractNumber);

	/**
	 * Gets external car
	 *
	 * @param aExternalCarId the identifier of the external car
	 * @param aLockMode the lock mode
	 * @return external car
	 */
	BCcExternalCarEO getExternalCar(BCcDataId aExternalCarId, LockMode aLockMode);

	/**
	 * Inserts external car EO
	 *
	 * @param aExternalCarEO the EO
	 * @return reloaded data
	 */
	BCcExternalCarEO insertExternalCar(BCcExternalCarEO aExternalCarEO);

	/**
	 * Updates external car EO
	 *
	 * @param aExternalCarEO the EO
	 */
	void updateExternalCar(BCcExternalCarEO aExternalCarEO);

	/**
	 * Deletes external car EO
	 *
	 * @param aExternalCarEO the EO
	 */
	void deleteExternalCar(BCcExternalCarEO aExternalCarEO);

	/**
	 * Resolves whether the external car is referenced or not
	 *
	 * @param aExternalCarId Identifier of the external car
	 * @return <code>true</code> if the external car is referenced or not
	 */
	boolean resolveIsExternalCarReferenced(BCcDataId aExternalCarId);

	/**
	 * Resolves the maximal car export date
	 *
	 * @param aMandantId Identifier of the mandant
	 * @return the maximal car export date
	 */
	Date resolveExternalCarExportDate(BCcDataId aMandantId);

	/**
	 * Resolves the list of the external cars
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerNumbers the array of dealer numbers
	 * @param aSalesContractStartDate sales contract start date
	 * @param aSalesContractEndDate sales contract end date
	 * @param aEmptySalesContractDateAllowed empty sales contract date allowed
	 * @param aSearchPattern the search pattern
	 * @param aStartIndex the start index
	 * @param aRecordCount the number of record
	 * @return the list of the external cars
	 */
	List<BCcExternalCarEO> getExternalCarList(
			BCcDataId aMandantId,
			String[] aDealerNumbers,
			Date aSalesContractStartDate,
			Date aSalesContractEndDate,
			boolean aEmptySalesContractDateAllowed,
			String aSearchPattern,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Get list of currently filtered external car;
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter task data filter
	 * @return external car list
	 */
	List<BCiExternalCarItemOTO> getExternalCarItemList(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get count of currently filtered external car
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter task data filter
	 * @return number of external car
	 */
	Long getExternalCarItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);


	/* External car model version */

	/**
	 * Finds car model version EO
	 *
	 * @param aMandantId the mandant id
	 * @param aLcdvCode lcdv code
	 * @return car model version
	 */
	BCcExternalCarModelVersionEO findExternalCarModelVersion(BCcDataId aMandantId, String aLcdvCode);

	/**
	 * Inserts external car model version
	 *
	 * @param aExternalCarModelVersionEO external car model version
	 * @return inserted data
	 */
	BCcExternalCarModelVersionEO insertExternalCarModelVersion(BCcExternalCarModelVersionEO aExternalCarModelVersionEO);

	/**
	 * Gets external car model version list
	 *
	 * @param aMandantId mandant id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates attribute states
	 * @return external car model version list
	 */
	List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState... aCarModelAttributeStates);

	/**
	 * Gets external car model version list
	 *
	 * @param aMandantId mandant id
	 * @param aIncludedCarLineCodeSet included code set
	 * @param aExcludedCarLineCodeSet excluded code set
	 * @param aIncludedCarBodyCodeSet included code set
	 * @param aExcludedCarBodyCodeSet excluded code set
	 * @param aIncludedCarDesignCodeSet included code set
	 * @param aExcludedCarDesignCodeSet excluded code set
	 * @param aIncludedCarEngineCodeSet included code set
	 * @param aExcludedCarEngineCodeSet excluded code set
	 * @param aIncludedCarGearBoxCodeSet included code set
	 * @param aExcludedCarGearBoxCodeSet excluded code set
	 * @param aIncludedCarCountryCodeSet included code set
	 * @param aExcludedCarCountryCodeSet excluded code set
	 * @param aIncludedCarCustomerSegmentCodeSet included code set
	 * @param aExcludedCarCustomerSegmentCodeSet excluded code set
	 * @param aIncludedCarModelYearCodeSet included code set
	 * @param aExcludedCarModelYearCodeSet excluded code set
	 * @param aIncludedCarFuelCodeSet included code set
	 * @param aExcludedCarFuelCodeSet excluded code set
	 * @param aIncludedCarUtilizationCodeSet included code set
	 * @param aExcludedCarUtilizationCodeSet excluded code set
	 * @param aCarModelAttributeStates attribute states
	 * @return version list
	 */
	List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMandantId,
			Set<String> aIncludedCarLineCodeSet,
			Set<String> aExcludedCarLineCodeSet,
			Set<String> aIncludedCarBodyCodeSet,
			Set<String> aExcludedCarBodyCodeSet,
			Set<String> aIncludedCarDesignCodeSet,
			Set<String> aExcludedCarDesignCodeSet,
			Set<String> aIncludedCarEngineCodeSet,
			Set<String> aExcludedCarEngineCodeSet,
			Set<String> aIncludedCarGearBoxCodeSet,
			Set<String> aExcludedCarGearBoxCodeSet,
			Set<String> aIncludedCarCountryCodeSet,
			Set<String> aExcludedCarCountryCodeSet,
			Set<String> aIncludedCarCustomerSegmentCodeSet,
			Set<String> aExcludedCarCustomerSegmentCodeSet,
			Set<String> aIncludedCarModelYearCodeSet,
			Set<String> aExcludedCarModelYearCodeSet,
			Set<String> aIncludedCarFuelCodeSet,
			Set<String> aExcludedCarFuelCodeSet,
			Set<String> aIncludedCarUtilizationCodeSet,
			Set<String> aExcludedCarUtilizationCodeSet,
			BCnCarModelAttributeState... aCarModelAttributeStates);

	/* External car line */

	/**
	 * Finds external car line
	 *
	 * @param aMandantId mandant id
	 * @param aCarLineCode car line code
	 * @return external car line
	 */
	BCcExternalCarLineEO findExternalCarLine(BCcDataId aMandantId, String aCarLineCode);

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
	 * Gets external car line list
	 *
	 * @param aMandantId mandant id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern search pattern
	 * @return external car line list
	 */
	List<BCcExternalCarLineEO> getExternalCarLineList(
			BCcDataId aMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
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
	 * @param aMandantId mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car body list
	 */
	List<BCcExternalCarBodyEO> getExternalCarBodyList(
			BCcDataId aMandantId,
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
	 * @param aMandantId mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car country list
	 */
	List<BCcExternalCarCountryEO> getExternalCarCountryList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId, Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/**
	 * Resolves the maximal car body sort order
	 *
	 * @param aMandantId Identifier of the mandant
	 * @return the maximal car body sort order
	 */
	Integer resolveExternalCarCountryMaxSortOrder(BCcDataId aMandantId);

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
	 * @param aMandantId mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car customer segment list
	 */
	List<BCcExternalCarCustomerSegmentEO> getExternalCarCustomerSegmentList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/**
	 * Resolves the maximal car customer segment sort order
	 *
	 * @param aMandantId Identifier of the mandant
	 * @return the maximal car customer segment max sort order
	 */
	Integer resolveExternalCarCustomerSegmentMaxSortOrder(BCcDataId aMandantId);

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
	 * @param aMandantId mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car design list
	 */
	List<BCcExternalCarDesignEO> getExternalCarDesignList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId, Date aImportStartDate,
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
	 * @param aMandantId mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car engine list
	 */
	List<BCcExternalCarEngineEO> getExternalCarEngineList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/* External car fuel */

	/**
	 * Finds external car fuel
	 *
	 * @param aMandantId mandant id
	 * @param aCarFuelCode car fuel code
	 * @return external car fuel
	 */
	BCcExternalCarFuelEO findExternalCarFuel(BCcDataId aMandantId, String aCarFuelCode);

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
	 * @param aMandantId mandant id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the searchPattern
	 * @return external car fuel list
	 */
	List<BCcExternalCarFuelEO> getExternalCarFuelList(
			BCcDataId aMandantId,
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
	 * @param aMandantId mandant id
	 * @param aCarLineId the identifier of the car line
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car gear box list
	 */
	List<BCcExternalCarGearBoxEO> getExternalCarGearBoxList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId, Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/* External car tax */

	/**
	 * Finds external car tax
	 *
	 * @param aMandantId mandant id
	 * @param aCarTaxCode car tax code
	 * @return external car tax
	 */
	BCcExternalCarTaxEO findExternalCarTax(BCcDataId aMandantId, String aCarTaxCode);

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
	 * @param aMandantId mandant id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car tax list
	 */
	List<BCcExternalCarTaxEO> getExternalCarTaxList(
			BCcDataId aMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/**
	 * Resolves the maximal car body sort order
	 *
	 * @param aMandantId Identifier of the mandant
	 * @return the maximal car body sort order
	 */
	Integer resolveExternalCarTaxMaxSortOrder(BCcDataId aMandantId);

	/* External car utilization */

	/**
	 * Finds external car utilization
	 *
	 * @param aMandantId mandant id
	 * @param aCarUtilizationCode car utilization code
	 * @return external car utilization
	 */
	BCcExternalCarUtilizationEO findExternalCarUtilization(BCcDataId aMandantId, String aCarUtilizationCode);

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
	 * @param aMandantId mandant id
	 * @param aImportStartDate start import date
	 * @param aImportEndDate end import date
	 * @param aCarModelAttributeStates car model attribute states
	 * @param aSearchPattern the search pattern
	 * @return external car utilization list
	 */
	List<BCcExternalCarUtilizationEO> getExternalCarUtilizationList(
			BCcDataId aMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern);

	/**
	 * Inserts external car lcdv code EO
	 *
	 * @param aExternalCarLcdvCodeEO the EO
	 * @return reloaded data
	 */
	BCcExternalCarLcdvCodeEO insertExternalCarLcdvCode(BCcExternalCarLcdvCodeEO aExternalCarLcdvCodeEO);

	/**
	 * Deletes external car lcdv codeEO
	 *
	 * @param aExternalCarLcdvCodeEO the EO
	 */
	void deleteExternalCarLcdvCode(BCcExternalCarLcdvCodeEO aExternalCarLcdvCodeEO);

	/**
	 * Gets external car lcdv code list
	 *
	 * @param aMandantId mandant id
	 * @param aCarModelVersionName car model version name
	 * @param aLcdvCode lcdv code
	 * @return reloaded data
	 */
	List<BCcExternalCarLcdvCodeEO> getExternalCarLcdvCodeList(BCcDataId aMandantId, String aCarModelVersionName, String aLcdvCode);

	/**
	 * Gets map of Lcdv codes from {@link BCcExternalCarEO} grouped by carModelVersion
	 *
	 * @param aMandantId mandant id
	 * @param aStartChangeDate start date
	 * @param aEndChangeDate end date
	 * @return map
	 */
	Map<String, List<String>> getExternalCarModelVersionMap(BCcDataId aMandantId, Date aStartChangeDate, Date aEndChangeDate);

	/**
	 * Resolves the number of retail cars
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aRegionId Identifier of the region
	 * @param aDealerId Identifier of the dealer
	 * @param aStartSalesContractDate Order date - start date filter
	 * @param aEndSalesContractDate Order date - end date filter
	 * @param aCustomerContractUsageTypes Array of customer contract usage types
	 * @return the number of retail cars
	 */
	Integer resolveRetailCarCount(
			BCcDataId aMandantId,
			BCcDataId aRegionId,
			BCcDataId aDealerId,
			Date aStartSalesContractDate,
			Date aEndSalesContractDate,
			String... aCustomerContractUsageTypes);
}
