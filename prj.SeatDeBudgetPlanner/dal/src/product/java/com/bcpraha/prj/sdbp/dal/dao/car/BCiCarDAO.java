package com.bcpraha.prj.sdbp.dal.dao.car;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarValueType;
import com.bcpraha.prj.sdbp.bl.common.common.BCnValueChangeType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalApplicationState;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCondition;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelSetItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.car.BCiCarItemOTO;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarIdentification;
import com.bcpraha.prj.sdbp.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEquipmentEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarSelectionTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarValueHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalCarLogEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalDwhCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalDwhCarEquipmentEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalVkfCarNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCiCarDAO}
 * </p>
 * <p>
 * Description: Car DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2019 13:45
 */
public interface BCiCarDAO extends BCiCommonDAO {

	/* Car model */

	/**
	 * Gets car model
	 *
	 * @param aCarModelId car model id
	 * @param aLockMode lock mode
	 * @return the car model
	 */
	BCcCarModelEO getCarModel(BCcDataId aCarModelId, LockMode aLockMode);

	/**
	 * Finds the car model
	 *
	 * @param aCarBrand the car brand
	 * @param aCarLineCode The car model code
	 * @return the car model or <code>null</code>
	 */
	BCcCarModelEO findCarModel(BCnCarBrand aCarBrand, String aCarLineCode);

	/**
	 * Inserts car model
	 *
	 * @param aCarModelEO EO to insert
	 * @return reloaded EO
	 */
	BCcCarModelEO insertCarModel(BCcCarModelEO aCarModelEO);

	/**
	 * Deletes the car model
	 *
	 * @param aCarModelEO EO to delete
	 */
	void deleteCarModel(BCcCarModelEO aCarModelEO);

	/**
	 * Gets car model list
	 *
	 * @param aCarModelSetId identifier of a car model set id
	 * @param aActive active flag
	 * @param aCarModelIdCollection a collection of car model identifiers
	 * @return car model list
	 */
	List<BCcCarModelEO> getCarModelList(
			BCcDataId aCarModelSetId,
			Boolean aActive,
			Collection<BCcDataId> aCarModelIdCollection);

	/**
	 * Gets car model list
	 *
	 * @param aCarBrand car brand
	 * @param aCarModelSetIdCollection a collection of car model set identifiers
	 * @param aActive active flag in given car model set context
	 * @return car model set collection
	 */
	List<BCcCarModelEO> getCarModelList(
			BCnCarBrand aCarBrand,
			Collection<BCcDataId> aCarModelSetIdCollection,
			Boolean aActive);

	/**
	 * Gets car model list
	 *
	 * @param aCarBrandCondition the car brand condition
	 * @param aIsActive is active
	 * @return car model list
	 */
	List<BCcCarModelEO> getCarModelList(BCiCarBrandCondition aCarBrandCondition, Boolean aIsActive);

	/**
	 * Gets all car model ids
	 *
	 * @return list of all car model ids
	 */
	List<BCcDataId> getCarModelIdList();

	/**
	 * Gets list of car models of currently picked car brands
	 *
	 * @param aCarBrandCollection car brands to retrieve
	 * @param aDataFilter data filter
	 * @return list of car models
	 */
	List<BCiCarModelItemOTO> getCarModelItemList(
			Collection<BCnCarBrand> aCarBrandCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets total count of car models of currently picked car brands
	 *
	 * @param aCarBrandCollection car brands to retrieve
	 * @param aDataFilter data filter
	 * @return count of car models
	 */
	Long getCarModelItemCount(
			Collection<BCnCarBrand> aCarBrandCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Resolves whether the car model is referenced or not
	 *
	 * @param aCarModelId the identifier of the car model
	 * @return true, if the car model is referenced
	 */
	boolean resolveIsCarModelReferenced(BCcDataId aCarModelId);

	/**
	 * Gets car model set
	 *
	 * @param aCarModelSetId identifier of the car model set
	 * @param aLockMode lock mode
	 * @return car model set EO
	 */
	BCcCarModelSetEO getCarModelSet(BCcDataId aCarModelSetId, LockMode aLockMode);

	/**
	 * Finds car model set id list
	 *
	 * @param aYear year
	 * @param aPlanningInstrumentType planning instrument type
	 * @param aDataSourceType data source type
	 * @return car model set id list
	 */
	BCcCarModelSetEO findCarModelSet(Integer aYear, BCnPlanningInstrumentType aPlanningInstrumentType, BCnDataSourceType aDataSourceType);

	/**
	 * Inserts car model set to db
	 *
	 * @param aCarModelSetEO car model set EO
	 * @return inserted car model set
	 */
	BCcCarModelSetEO insertCarModelSet(BCcCarModelSetEO aCarModelSetEO);

	/**
	 * Deletes CarModelSet from database
	 *
	 * @param aCarModelSetEO car model set EO
	 */
	void deleteCarModelSet(BCcCarModelSetEO aCarModelSetEO);

	/**
	 * Gets all carModelSets from range
	 *
	 * @param aMinYear inclusive start of range
	 * @param aMaxYear inclusive end of range
	 * @param aPlanningInstrumentType instrument type
	 * @param aIsPlanningInstrumentTypeFilterEnabled is planning instrument type filter enabled
	 * @return list of carModelSetEO
	 */
	List<BCcCarModelSetEO> getCarModelSetList(
			Integer aMinYear,
			Integer aMaxYear,
			BCnPlanningInstrumentType aPlanningInstrumentType,
			boolean aIsPlanningInstrumentTypeFilterEnabled);

	/**
	 * Gets all carModelSets from certain year
	 *
	 * @param aYear year
	 * @return list of carModelSetEO
	 */
	List<BCcCarModelSetEO> getCarModelSetList(Integer aYear);

	/**
	 * Gets car model set item list
	 *
	 * @param aDataFilter data filter
	 * @return list of car model sets
	 */
	List<BCiCarModelSetItemOTO> getCarModelSetItemList(
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets car model set item count
	 *
	 * @param aDataFilter data filter
	 * @return car model set item count
	 */
	Long getCarModelSetItemCount(
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Resolve whether the carModelSet is already referenced
	 *
	 * @param aCarModelSetId car model set identifier
	 * @return true if referenced
	 */
	boolean resolveIsCarModelSetReferenced(BCcDataId aCarModelSetId);

	/* Car Model Context */

	/**
	 * Inserts car model context EO
	 *
	 * @param aCarModelContextEO car model context EO
	 * @return the car model context EO
	 */
	BCcCarModelContextEO insertCarModelContext(BCcCarModelContextEO aCarModelContextEO);

	/**
	 * Deletes car model context EO
	 *
	 * @param aCarModelContextEO car model context EO
	 */
	void deleteCarModelContext(BCcCarModelContextEO aCarModelContextEO);


	/* Car */

	/**
	 * Gets the car EO
	 *
	 * @param aCarId The identifier of the car
	 * @param aLockMode The lock mode
	 * @return the car EO
	 */
	BCcCarEO getCar(BCcDataId aCarId, LockMode aLockMode);

	/**
	 * Finds car according to given commission number and year
	 *
	 * @param aCommissionNumber commission number
	 * @param aCommissionYear commission year
	 * @param aVin vin
	 * @return found EO or <code>null</code>
	 */
	BCcCarEO findCar(String aCommissionNumber, Integer aCommissionYear, String aVin);

	/**
	 * Inserts car
	 *
	 * @param aCarEO EO to insert
	 * @return reloaded EO
	 */
	BCcCarEO insertCar(BCcCarEO aCarEO);

	/**
	 * Updates the car value
	 *
	 * @param <T> the type of the value
	 * @param aCarEO the car EO
	 * @param aCarValueType the car value type
	 * @param aValueChangeType the car value change type
	 * @param aValue teh value
	 * @param aDescription the description
	 * @param aChangeUserEO the change user
	 * @param aChangeDate the change date
	 */
	<T> void updateCarValue(
			BCcCarEO aCarEO,
			BCnCarValueType aCarValueType,
			BCnValueChangeType aValueChangeType,
			T aValue,
			String aDescription,
			BCcUserEO aChangeUserEO,
			Date aChangeDate);

	/**
	 * Gets list of currently filtered cars
	 *
	 * @param aTransactionId transaction id
	 * @param aTransportPlanningParameterId transport planning parameter id
	 * @param aStockPlanningParameterId stock planning parameter id
	 * @param aCorrectionPlanningParameterId correction planning parameter id
	 * @param aPotentialVolumePlanCondition condition
	 * @param aDataFilter the data filter
	 * @return car list
	 */
	List<BCiCarItemOTO> getCarItemList(
			BCcDataId aTransactionId,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets total count of available cars
	 *
	 * @param aTransactionId transaction id
	 * @param aTransportPlanningParameterId transport planning parameter id
	 * @param aStockPlanningParameterId stock planning parameter id
	 * @param aCorrectionPlanningParameterId correction planning parameter id
	 * @param aPotentialVolumePlanCondition condition
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getCarItemCount(
			BCcDataId aTransactionId,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets car id list
	 *
	 * @param aExcludedTransactionId excluded transaction id
	 * @param aTransportPlanningParameterId transport planning parameter id
	 * @param aStockPlanningParameterId stock planning parameter id
	 * @param aCorrectionPlanningParameterId correction planning parameter id
	 * @param aPotentialVolumePlanCondition potential volume plan condition
	 * @param aDataFilter data filter
	 * @return Car id list
	 */
	List<BCcDataId> getCarIdItemList(
			BCcDataId aExcludedTransactionId,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aExcludedCarStatusCodeCollection excluded car status codes
	 * @param aOrderDate order date
	 * @param aProductionDate production date
	 * @param aSellingDealerNumber selling dealer number
	 * @param aExcludedSellingDealerNumber excluded selling dealer number
	 * @param aTransshipPontIdCollection transship point id collection
	 * @param aCarLineCodeCollection car model codes
	 * @param aCustomerCategoryCodeCollection customer category codes
	 * @param aExcludedCustomerCategoryCodeCollection excluded customer category code collection
	 * @param aPrCodeCollection pr codes
	 * @param aNadinActionCodeCollection nadin action codes
	 * @param aExcludedNadinActionCodeCollection excluded nadin action code collection
	 * @param aSellingDealerIdCollection selling dealer id collection
	 * @param aExcludedSellingDealerIdCollection excluded selling dealer id collection
	 * @param aSupplierDealerIdCollection supplier dealer id collection
	 * @param aExcludedSupplierDealerIdCollection excluded supplier dealer id collection
	 * @param aIsReservedBySeat is reserved by seat
	 * @param aIsCustomerAssignmentDateNull is customer assignment date null
	 * @param aArrivedToImporterDate arrived to importer date
	 * @param aCurrentTransshipPointDepartureDate current transship point arrival date
	 * @param aCurrentStockArrivalDate current stock arrival date
	 * @param aCurrentCustomerDeliveryDate current customer delivery date
	 * @param aPotentialVolumePlanCondition condition
	 * @param aMinimalCarId min car id
	 * @param aRecordCount record count
	 * @return car id list
	 */
	List<BCcDataId> getCarIdList(
			Collection<String> aExcludedCarStatusCodeCollection,
			BCcDateRange aOrderDate,
			BCcDateRange aProductionDate,
			String aSellingDealerNumber,
			String aExcludedSellingDealerNumber,
			Collection<BCcDataId> aTransshipPontIdCollection,
			Collection<Pair<BCnCarBrand, String>> aCarLineCodeCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aExcludedCustomerCategoryCodeCollection,
			Collection<String> aPrCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			Collection<String> aExcludedNadinActionCodeCollection,
			Collection<BCcDataId> aSellingDealerIdCollection,
			Collection<BCcDataId> aExcludedSellingDealerIdCollection,
			Collection<BCcDataId> aSupplierDealerIdCollection,
			Collection<BCcDataId> aExcludedSupplierDealerIdCollection,
			Boolean aIsReservedBySeat,
			Boolean aIsCustomerAssignmentDateNull,
			BCcDateRange aArrivedToImporterDate,
			BCcDateRange aCurrentTransshipPointDepartureDate,
			BCcDateRange aCurrentStockArrivalDate,
			BCcDateRange aCurrentCustomerDeliveryDate,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCcDataId aMinimalCarId,
			Integer aRecordCount);

	/**
	 * Gets list of Car EO
	 *
	 * @param aCarIdCollection id list of the cars
	 * @param aSellingDealerNumber selling dealer number
	 * @param aExcludedSellingDealerNumber excluded selling dealer number
	 * @param aVinCollection vin collection
	 * @param aCarLineCodeCollection car model codes
	 * @param aCustomerCategoryCodeCollection customer category codes
	 * @param aExcludedCustomerCategoryCodeCollection excluded customer category code collection
	 * @param aNadinActionCodeCollection nadin action codes
	 * @param aExcludedNadinActionCodeCollection excluded nadin action code collection
	 * @param aIsReservedBySeat is reserved by seat
	 * @param aIsCustomerAssignmentDateNull is customer assignment date null
	 * @param aArrivedToImporterDate arrived to importer date
	 * @param aCurrentTransshipPointDepartureDate current transship point arrival date
	 * @param aCurrentStockArrivalDate current stock arrival date
	 * @param aCurrentCustomerDeliveryDate current customer delivery date
	 * @param aTransportPlanningParameterId transport planning parameter id
	 * @param aStockPlanningParameterId stock planning parameter id
	 * @param aCorrectionPlanningParameterId correction planning parameter id
	 * @param aPotentialVolumePlanCondition potential volume plan condition
	 * @return list of dealer cars
	 */
	List<BCcCarEO> getCarList(
			Collection<BCcDataId> aCarIdCollection,
			String aSellingDealerNumber,
			String aExcludedSellingDealerNumber,
			Collection<String> aVinCollection,
			Collection<Pair<BCnCarBrand, String>> aCarLineCodeCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aExcludedCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			Collection<String> aExcludedNadinActionCodeCollection,
			Boolean aIsReservedBySeat,
			Boolean aIsCustomerAssignmentDateNull,
			BCcDateRange aArrivedToImporterDate,
			BCcDateRange aCurrentTransshipPointDepartureDate,
			BCcDateRange aCurrentStockArrivalDate,
			BCcDateRange aCurrentCustomerDeliveryDate,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition);

	/**
	 * Counts cars
	 *
	 * @param aProductionDate production date
	 * @param aTransshipPontIdCollection transship point id set
	 * @param aCarLineCodeCollection car model codes
	 * @param aCustomerCategoryCodeCollection customer category codes
	 * @param aPrCodeCollection pr code collection
	 * @param aNadinActionCodeCollection nadin action codes
	 * @param aCurrentTransshipPointArrivalDate date range
	 * @param aCurrentTransshipPointDepartureDate date range
	 * @param aCurrentStockArrivalDate date range
	 * @param aCurrentCustomerDeliveryDate date range
	 * @param aIsEffectiveActualTransshipPointArrivalDateNull is date null
	 * @param aIsEffectiveActualTransshipPointDepartureDateNull is date null
	 * @param aIsEffectiveStockArrivalDateNull is date null
	 * @param aIsEffectiveActualCustomerDeliveryDateNull is date null
	 * @param aTransportPlanningParameterId transport planning parameter id
	 * @param aStockPlanningParameterId stock planning parameter id
	 * @param aCorrectionPlanningParameterId correction planning parameter id
	 * @param aPotentialVolumePlanCondition potential volume plan condition
	 * @return car count
	 */
	Long getCarCount(
			BCcDateRange aProductionDate,
			Collection<BCcDataId> aTransshipPontIdCollection,
			Collection<Pair<BCnCarBrand, String>> aCarLineCodeCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aPrCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDateRange aCurrentTransshipPointArrivalDate,
			BCcDateRange aCurrentTransshipPointDepartureDate,
			BCcDateRange aCurrentStockArrivalDate,
			BCcDateRange aCurrentCustomerDeliveryDate,
			Boolean aIsEffectiveActualTransshipPointArrivalDateNull,
			Boolean aIsEffectiveActualTransshipPointDepartureDateNull,
			Boolean aIsEffectiveStockArrivalDateNull,
			Boolean aIsEffectiveActualCustomerDeliveryDateNull,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition);

	/**
	 * Inserts car equipment
	 *
	 * @param aCarEquipmentEO EO to insert
	 * @return reloaded EO
	 */
	BCcCarEquipmentEO insertCarEquipment(BCcCarEquipmentEO aCarEquipmentEO);

	/**
	 * Deletes car equipment
	 *
	 * @param aCarEquipmentEO EO to delete
	 */
	void deleteCarEquipment(BCcCarEquipmentEO aCarEquipmentEO);

	/**
	 * Inserts car NADIN action
	 *
	 * @param aCarNadinActionEO EO to insert
	 * @return reloaded EO
	 */
	BCcCarNadinActionEO insertCarNadinAction(BCcCarNadinActionEO aCarNadinActionEO);

	/**
	 * Deletes car NADIN action
	 *
	 * @param aCarNadinActionEO EO to delete
	 */
	void deleteCarNadinAction(BCcCarNadinActionEO aCarNadinActionEO);

	/* Car selection transaction */

	/**
	 * Gets selected car id list
	 *
	 * @param aTransactionId identifier of the transaction
	 * @return selected car id list
	 */
	List<BCcDataId> getSelectedCarIdList(BCcDataId aTransactionId);

	/**
	 * Gets car selection transaction
	 *
	 * @param aCarId identifier of the car
	 * @param aTransactionId identifier of the transaction
	 * @return car selection transaction
	 */
	BCcCarSelectionTransactionEO findCarSelectionTransaction(BCcDataId aCarId, BCcDataId aTransactionId);

	/**
	 * Inserts car selection transaction
	 *
	 * @param aCarSelectionTransactionEO car selection transaction
	 * @return inserted car selection transaction
	 */
	BCcCarSelectionTransactionEO insertCarSelectionTransaction(BCcCarSelectionTransactionEO aCarSelectionTransactionEO);

	/**
	 * Deletes car selection transaction
	 *
	 * @param aCarSelectionTransactionEO car selection transaction
	 */
	void deleteCarSelectionTransaction(BCcCarSelectionTransactionEO aCarSelectionTransactionEO);

	/**
	 * Gets car selection transaction list
	 *
	 * @param aTransactionId identifier of the transaction
	 * @param aCarIdCollection id collection
	 * @return car selection list
	 */
	List<BCcCarSelectionTransactionEO> getCarSelectionTransactionList(
			BCcDataId aTransactionId,
			Collection<BCcDataId> aCarIdCollection);

	/**
	 * Counts car selections
	 *
	 * @param aTransactionId identifier of the transaction
	 * @return number of car selections matching the parameters
	 */
	Long getCarSelectionTransactionCount(BCcDataId aTransactionId);

	/* Car value history */

	/**
	 * Inserts the car value history
	 *
	 * @param aCarValueHistoryEO EO to insert
	 * @return Reloaded EO
	 */
	BCcCarValueHistoryEO insertCarValueHistory(BCcCarValueHistoryEO aCarValueHistoryEO);

	/**
	 * Gets the list of car values for certain car value type
	 *
	 * @param aCarId The car identifier
	 * @param aCarValueType The type of car value
	 * @return the list of car values
	 */
	List<BCcCarValueHistoryEO> getCarValueHistoryList(BCcDataId aCarId, BCnCarValueType aCarValueType);

	/* Car planning parameter */

	/**
	 * Inserts car planning parameter
	 *
	 * @param aCarPlanningParameterEO car planning parameter EO
	 * @return reloaded EO
	 */
	BCcCarPlanningParameterEO insertCarPlanningParameter(BCcCarPlanningParameterEO aCarPlanningParameterEO);

	/**
	 * Deletes planning parameter
	 *
	 * @param aCarPlanningParameterEO car planning parameter EO
	 */
	void deleteCarPlanningParameter(BCcCarPlanningParameterEO aCarPlanningParameterEO);

	/* External car */

	/**
	 * Inserts external car
	 *
	 * @param aExternalCarEO EO to insert
	 * @return reloaded EO
	 */
	BCcExternalCarEO insertExternalCar(BCcExternalCarEO aExternalCarEO);

	/* External car log */

	/**
	 * Inserts external car log
	 *
	 * @param aExternalCarLogEO EO to insert
	 * @return reloaded EO
	 */
	BCcExternalCarLogEO insertExternalCarLog(BCcExternalCarLogEO aExternalCarLogEO);

	/**
	 * Counts external car logs for the given external system log.
	 *
	 * @param aExternalSystemLogId external system log ID
	 * @return count
	 */
	Long countExternalCarLogs(BCcDataId aExternalSystemLogId);

	/* External systems (car data) */

	/**
	 * Gets the list of external DWH cars
	 *
	 * @param aOnlyNewOrUpdatedCars Indicates whether only cars, which are missing in the internal
	 * 		database or have been changed, are considered
	 * @param aLastCommissionNumber the last commission number
	 * @param aLastCommissionYear the last commission year
	 * @param aRecordCount record count
	 * @return the list of external DWH cars
	 */

	List<BCcExternalDwhCarEO> getExternalDwhCarList(
			boolean aOnlyNewOrUpdatedCars,
			String aLastCommissionNumber,
			Integer aLastCommissionYear,
			int aRecordCount);

	/**
	 * Counts external DWH cars, matching the provided criteria
	 *
	 * @param aOnlyNewOrUpdatedCars Indicates whether only cars, which are missing in the internal
	 * 		database or have been changed, are considered
	 * @return the count of external DWH cars
	 */
	Long countExternalDwhCars(boolean aOnlyNewOrUpdatedCars);

	/**
	 * Gets the map of the DWH car equipment list for the particular car
	 *
	 * @param aCarIdentificationCollection the collection of car identifications
	 * @return the map of the DWH car equipments
	 */
	Map<BCcCarIdentification, List<BCcExternalDwhCarEquipmentEO>> getExternalDwhCarEquipmentMap(Collection<BCcCarIdentification> aCarIdentificationCollection);

	/**
	 * External vkf car count
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aUpeExists Indicates whether the UPE exists or not
	 * @return external vkf car count
	 */
	Long getExternalVkfCarCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Boolean aUpeExists);

	/**
	 * Gets external vkf car count map
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae date end date
	 * @param aInvoiceDateStartDate invoice date start date
	 * @param aInvoiceDateEndDate invoice date end date
	 * @param aCarModelIdCollection car model id collection
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aUpeExists upe exists
	 * @return external vkf car count map
	 */
	Map<BCcDataId, Long> getExternalVkfCarCountMap(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Boolean aUpeExists);

	/**
	 * External vkf car upe sum
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @return external vkf car upe sum
	 */
	BigDecimal getExternalVkfCarUpeSum(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection);

	/**
	 * Gets external vkf car upe sum map
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae date end date
	 * @param aInvoiceDateStartDate invoice date start date
	 * @param aInvoiceDateEndDate invoice date end date
	 * @param aCarModelIdCollection car model id collection
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @return external vkf car upe sum map
	 */
	Map<BCcDataId, BigDecimal> getExternalVkfCarUpeSumMap(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<String> aCustomerCategoryCodeCollection);

	/**
	 * External vkf car count in "incentive application" context
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aIsAkDateEmpty Indicates whether the "ak date" is empty or not
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aIsAeDateEmpty Indicates whether the "ae date" is empty or not
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aIsInvoiceDateEmpty Indicates whether the "invoice date" is empty or not
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aExternalApplicationStateCollection external application state collection
	 * @param aIncentiveApplicationExist incentive application exist
	 * @param aIncentiveActionCompleteness modifies the aRequiredCompleteIncentiveActionCount param - if true completed action must equals to given value if false the count must not equals to given value
	 * @return external vkf car count
	 */
	Long getExternalVkfCarApplicationCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Boolean aIsAkDateEmpty,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Boolean aIsAeDateEmpty,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Boolean aIsInvoiceDateEmpty,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			boolean aIncentiveApplicationExist,
			Boolean aIncentiveActionCompleteness);

	/**
	 * External vkf car upe sum in "incentive application" context
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aExternalApplicationStateCollection external application state collection
	 * @param aIncentiveApplicationExist incentive application exist
	 * @param aIncentiveActionCompleteness check if there is at least one complete action and no incomplete one
	 * @return external vkf car upe sum
	 */
	BigDecimal getExternalVkfCarApplicationUpeSum(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			boolean aIncentiveApplicationExist,
			Boolean aIncentiveActionCompleteness);

	/**
	 * External vkf car upe count in "incentive application" context
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aExternalApplicationStateCollection external application state collection
	 * @param aIncentiveApplicationExist incentive application exist
	 * @param aIncentiveActionCompleteness check if there there is at least one complete action and no incomplete one
	 * @return external vkf car upe count
	 */
	Long getExternalVkfCarApplicationUpeCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			boolean aIncentiveApplicationExist,
			Boolean aIncentiveActionCompleteness);

	/**
	 * External dealer count with "incentive application"
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aExternalApplicationStateCollection external application state collection
	 * @return external vkf car count
	 */
	Long getExternalVkfCarApplicationDealerCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection);

	/**
	 * External vkf car count in "incentive application" context
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionDataSourceTypeCollection the promote action data source type collection
	 * @param aPromoteActionTypeGroupIdCollection the promote action type group collection
	 * @param aExternalApplicationStateCollection external application state collection
	 * @param aIncentiveActionCompleteness check if there there is at least one complete action and no incomplete one
	 * @return external vkf car count
	 */
	BigDecimal getExternalVkfCarApplicationAmountSum(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			Boolean aIncentiveActionCompleteness);

	/**
	 * Gets external vkf car application amount sum map
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae date end date
	 * @param aInvoiceDateStartDate invoice date start date
	 * @param aInvoiceDateEndDate invoice date end date
	 * @param aCarModelIdCollection car model id collection
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId promote action id
	 * @param aPromoteActionDataSourceTypeCollection promote action data source type collection
	 * @param aPromoteActionTypeGroupIdCollection promote action type group id collection
	 * @param aExternalApplicationStateCollection external application state collection
	 * @param aIncentiveActionCompleteness incentive action completeness
	 * @return external vkf car application amount sum map
	 */
	Map<BCcDataId, BigDecimal> getExternalVkfCarApplicationAmountSumMap(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			Boolean aIncentiveActionCompleteness);

	/**
	 * External vkf car count in "incentive application" context
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aBankSubventionExist bank subvention exist
	 * @param aBankSubventionCompleteness modifies the aRequiredCompleteBankSubventionCount param - if true completed subvention groups must equals to given value if false the count must not equal to given value
	 * @return external vkf car count
	 */
	Long getExternalVkfCarBankSubventionCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			boolean aBankSubventionExist,
			Boolean aBankSubventionCompleteness);

	/**
	 * External vkf car upe sum in "incentive application" context
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aBankSubventionExist bank subvention exist
	 * @param aBankSubventionCompleteness no incomplete bank subvention exist
	 * @return external vkf car upe sum
	 */
	BigDecimal getExternalVkfCarBankSubventionUpeSum(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			boolean aBankSubventionExist,
			Boolean aBankSubventionCompleteness);

	/**
	 * External vkf car upe sum in "incentive application" context
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aBankSubventionExist bank subvention exist
	 * @param aBankSubventionCompleteness no incomplete bank subvention exist
	 * @return external vkf car upe count
	 */
	Long getExternalVkfCarBankSubventionUpeCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			boolean aBankSubventionExist,
			Boolean aBankSubventionCompleteness);

	/**
	 * External vkf car count in "bank subvention" context
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionDataSourceTypeCollection the promote action data source type collection
	 * @param aPromoteActionTypeGroupIdCollection the promote action type group collection
	 * @param aBankSubventionCompleteness no incomplete bank subvention exist
	 * @return external vkf car count
	 */
	BigDecimal getExternalVkfCarBankSubventionAmountSum(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection,
			Boolean aBankSubventionCompleteness);

	/**
	 * Gets external vkf car bank subvention amount sum map
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae date end date
	 * @param aInvoiceDateStartDate invoice date start date
	 * @param aInvoiceDateEndDate invoice date end date
	 * @param aCarModelIdCollection car model id collection
	 * @param aCustomerCategoryCodeCollection customer category code collection
	 * @param aNadinActionCodeCollection nadin action code collection
	 * @param aPromoteActionId promote action id
	 * @param aPromoteActionDataSourceTypeCollection promote action data source type collection
	 * @param aPromoteActionTypeGroupIdCollection promote action type group id collection
	 * @param aBankSubventionCompleteness bank subvention completeness
	 * @return external vkf car bank subvention amount sum map
	 */
	Map<BCcDataId, BigDecimal> getExternalVkfCarBankSubventionAmountSumMap(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection,
			Boolean aBankSubventionCompleteness);

	/**
	 * Gets external vkf nadin code list
	 *
	 * @param aAkDateStartDate ak date start date
	 * @param aAkDateEndDate ak date end date
	 * @param aAeDateStartDate ae date start date
	 * @param aAeDateEndDate ae end date
	 * @param aInvoiceDateStartDate invoice start date
	 * @param aInvoiceDateEndDate invoice end date
	 * @param aExternalNadinActionDefinitionExist external nadin action definition exist
	 * @param aExternalNadinActionDefinitionStartYear start planning year - condition connected to the definition exist
	 * @param aExternalNadinActionDefinitionEndYear end planning year - condition connected to the definition exist
	 * @return nadin code list
	 */
	List<String> getExternalVkfNadinCodeList(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Boolean aExternalNadinActionDefinitionExist,
			Integer aExternalNadinActionDefinitionStartYear,
			Integer aExternalNadinActionDefinitionEndYear);

	/**
	 * Gets the map of the VKF car NADIN action list for the particular car
	 *
	 * @param aCarIdentificationCollection the collection of car identifications
	 * @return the map of the VKF car NADIN action
	 */
	Map<BCcCarIdentification, List<BCcExternalVkfCarNadinActionEO>> getExternalVkfCarNadinActionMap(Collection<BCcCarIdentification> aCarIdentificationCollection);

	/**
	 * @return pr code
	 */
	List<String> getPrCodeList();
}
