package com.bcpraha.prj.sdbp.dal.dao.planning;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCarCondition;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSheetState;
import com.bcpraha.prj.sdbp.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetUserRelationEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningTreeConfigurationEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningTreeItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcUpeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcUpeItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetDwhTransmissionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionCarEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionDealerEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetTotalItemEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCiPlanningDAO}
 * </p>
 * <p>
 * Description: Planning DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.07.2019 12:30
 */
public interface BCiPlanningDAO extends BCiCommonDAO {

	/**
	 * Gets the value level for given car model and customer category
	 *
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryId the identifier of the customer category
	 * @return the value level
	 */
	BCcValueLevelEO getValueLevel(BCcDataId aCarModelId, BCcDataId aCustomerCategoryId);

	/**
	 * Inserts value level
	 *
	 * @param aValueLevelEO value level to insert
	 * @return reloaded value level
	 */
	BCcValueLevelEO insertValueLevel(BCcValueLevelEO aValueLevelEO);

	/**
	 * Get the value level list for given car models and customer categories
	 *
	 * @param aCarModelIdCollection list of car model identifiers
	 * @param aCustomerCategoryIdCollection list of customer category identifiers
	 * @param aIncludeEmptyCarModel include empty car model
	 * @param aIncludeEmptyCustomerCategory include empty customer category
	 * @return list of value levels
	 */
	List<BCcValueLevelEO> getValueLevelList(
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			boolean aIncludeEmptyCarModel,
			boolean aIncludeEmptyCustomerCategory);

	/**
	 * Gets the value context for given value level and value context type
	 *
	 * @param aValueLevelId the identifier of the value level
	 * @param aValueContextType the value context type
	 * @return the value context
	 */
	BCcValueContextEO getValueContext(BCcDataId aValueLevelId, BCnValueContextType aValueContextType);

	/**
	 * Inserts value context EO
	 *
	 * @param aValueContextEO value context EO to insert
	 * @return reloaded value context EO
	 */
	BCcValueContextEO insertValueContext(BCcValueContextEO aValueContextEO);

	/**
	 * Gets planning tree configuration EO.
	 *
	 * @param aPlanningTreeConfigurationId the planning tree configuration id
	 * @param aLockMode the lock mode
	 * @return the planning tree configuration EO
	 */
	BCcPlanningTreeConfigurationEO getPlanningTreeConfiguration(BCcDataId aPlanningTreeConfigurationId, LockMode aLockMode);

	/**
	 * Gets planning tree configuration list.
	 *
	 * @param aUserEO the a user eo
	 * @param aNewerUserConfigurationExist whether a newer configuration exists for a user
	 * @param aCreatedAt created at
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return the planning tree configuration list
	 */
	List<BCcPlanningTreeConfigurationEO> getPlanningTreeConfigurationList(
			BCcUserEO aUserEO,
			Boolean aNewerUserConfigurationExist,
			BCcDateRange aCreatedAt,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Inserts planning tree configuration EO.
	 *
	 * @param aPlanningTreeConfigurationEO the planning tree configuration EO to insert
	 * @return the reloaded planning tree configuration EO
	 */
	BCcPlanningTreeConfigurationEO insertPlanningTreeConfiguration(BCcPlanningTreeConfigurationEO aPlanningTreeConfigurationEO);

	/**
	 * Deletes planning tree configuration EO
	 *
	 * @param aPlanningTreeConfigurationEO planning tree configuration EO to delete
	 */
	void deletePlanningTreeConfiguration(BCcPlanningTreeConfigurationEO aPlanningTreeConfigurationEO);

	/**
	 * Inserts planning tree item EO.
	 *
	 * @param aPlanningTreeItemEO the planning tree item eo
	 * @return the reloaded planning tree item EO
	 */
	BCcPlanningTreeItemEO insertPlanningTreeItem(BCcPlanningTreeItemEO aPlanningTreeItemEO);

	/**
	 * Gets planning year
	 *
	 * @param aPlanningYearId identifier of the planning year
	 * @param aLockMode lock mode
	 * @return the planning year
	 */
	BCcPlanningYearEO getPlanningYear(BCcDataId aPlanningYearId, LockMode aLockMode);

	/**
	 * Inserts planning year
	 *
	 * @param aPlanningYearEO planning year EO
	 * @return reloaded planning year EO
	 */
	BCcPlanningYearEO insertPlanningYear(BCcPlanningYearEO aPlanningYearEO);

	/**
	 * Finds planning year
	 *
	 * @param aYear year
	 * @return the planning year or null
	 */
	BCcPlanningYearEO findPlanningYear(int aYear);

	/**
	 * Gets planning year list
	 *
	 * @param aCarModelSetExist car model exist filter
	 * @param aMinYear min year
	 * @param aMaxYear max year
	 * @return the planning year list
	 */
	List<BCcPlanningYearEO> getPlanningYearList(Boolean aCarModelSetExist, Integer aMinYear, Integer aMaxYear);

	/**
	 * Gets planning instrument
	 *
	 * @param aPlanningInstrumentId planning instrument id
	 * @param aLockMode lock mode
	 * @return planning instrument EO
	 */
	BCcPlanningInstrumentEO getPlanningInstrument(BCcDataId aPlanningInstrumentId, LockMode aLockMode);

	/**
	 * Inserts planning instrumentBCcPotentialVolumePlanningSectionCarEO
	 *
	 * @param aPlanningInstrumentEO planning instrument EO
	 * @return reloaded planning instrument EO
	 */
	BCcPlanningInstrumentEO insertPlanningInstrument(BCcPlanningInstrumentEO aPlanningInstrumentEO);

	/**
	 * Gets monthly planning instrument
	 *
	 * @param aMonthlyPlanningInstrumentId monthly planning instrument id
	 * @param aLockMode lock mode
	 * @return monthly planning instrument EO
	 */
	BCcMonthlyPlanningInstrumentEO getMonthlyPlanningInstrument(BCcDataId aMonthlyPlanningInstrumentId, LockMode aLockMode);

	/**
	 * Inserts monthly planning instrument
	 *
	 * @param aMonthlyPlanningInstrumentEO monthly planning instrument EO
	 * @return reloaded monthly planning instrument EO
	 */
	BCcMonthlyPlanningInstrumentEO insertMonthlyPlanningInstrument(BCcMonthlyPlanningInstrumentEO aMonthlyPlanningInstrumentEO);

	/**
	 * Gets monthly planning instrument list.
	 *
	 * @param aPlanningInstrumentId the planning instrument id
	 * @return the monthly planning instrument list
	 */
	List<BCcMonthlyPlanningInstrumentEO> getMonthlyPlanningInstrumentList(BCcDataId aPlanningInstrumentId);

	/**
	 * Gets forecast planning instrument
	 *
	 * @param aForecastPlanningInstrumentId forecast planning instrument id
	 * @param aLockMode lock mode
	 * @return forecast planning instrument EO
	 */
	BCcForecastPlanningInstrumentEO getForecastPlanningInstrument(BCcDataId aForecastPlanningInstrumentId, LockMode aLockMode);

	/**
	 * Inserts forecast planning instrument
	 *
	 * @param aForecastPlanningInstrumentEO forecast planning instrument EO
	 * @return reloaded forecast planning instrument EO
	 */
	BCcForecastPlanningInstrumentEO insertForecastPlanningInstrument(BCcForecastPlanningInstrumentEO aForecastPlanningInstrumentEO);

	/**
	 * Gets forecast planning instrument list.
	 *
	 * @param aPlanningInstrumentId the planning instrument id
	 * @return the forecast planning instrument list
	 */
	List<BCcForecastPlanningInstrumentEO> getForecastPlanningInstrumentList(BCcDataId aPlanningInstrumentId);

	/**
	 * Gets planning instrument input
	 *
	 * @param <T> planning input type
	 * @param aClass planning input type class
	 * @param aPlanningInstrumentInputId the planning instrument input identifier
	 * @param aLockMode lock mode
	 * @return planning instrument input EO
	 */
	<T extends BCcPlanningInstrumentInputEO> T getPlanningInstrumentInput(
			Class<T> aClass,
			BCcDataId aPlanningInstrumentInputId,
			LockMode aLockMode);

	/**
	 * Gets monthly planning instrument input
	 *
	 * @param aMonthlyPlanningInstrumentInputId monthly planning instrument input id
	 * @param aLockMode lock mode
	 * @return monthly planning instrument input EO
	 */
	BCcMonthlyPlanningInstrumentInputEO getMonthlyPlanningInstrumentInput(BCcDataId aMonthlyPlanningInstrumentInputId, LockMode aLockMode);

	/**
	 * Gets monthly planning instrument input list.
	 *
	 * @param aMonthlyPlanningInstrumentId the monthly planning instrument id
	 * @return the monthly planning instrument input list
	 */
	List<BCcMonthlyPlanningInstrumentInputEO> getMonthlyPlanningInstrumentInputList(BCcDataId aMonthlyPlanningInstrumentId);

	/**
	 * Gets monthly planning instrument input count.
	 *
	 * @param aMonthlyPlanningInstrumentId the monthly planning instrument id
	 * @return the monthly planning instrument input count
	 */
	Long getMonthlyPlanningInstrumentInputCount(BCcDataId aMonthlyPlanningInstrumentId);

	/**
	 * Gets forecast planning instrument input
	 *
	 * @param aForecastPlanningInstrumentInputId forecast planning instrument input id
	 * @param aLockMode lock mode
	 * @return forecast planning instrument input EO
	 */
	BCcForecastPlanningInstrumentInputEO getForecastPlanningInstrumentInput(
			BCcDataId aForecastPlanningInstrumentInputId,
			LockMode aLockMode);

	/**
	 * Inserts forecast planning instrument input
	 *
	 * @param aForecastPlanningInstrumentInputEO forecast planning instrument input
	 * @return forecast planning instrument input
	 */
	BCcForecastPlanningInstrumentInputEO insertForecastPlanningInstrumentInput(BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO);

	/**
	 * Gets forecast planning instrument input list.
	 *
	 * @param aForecastPlanningInstrumentId the forecast planning instrument id
	 * @return the forecast planning instrument input list
	 */
	List<BCcForecastPlanningInstrumentInputEO> getForecastPlanningInstrumentInputList(BCcDataId aForecastPlanningInstrumentId);

	/**
	 * Gets forecast planning instrument input count.
	 *
	 * @param aForecastPlanningInstrumentId the forecast planning instrument id
	 * @return the forecast planning instrument input count
	 */
	Long getForecastPlanningInstrumentInputCount(BCcDataId aForecastPlanningInstrumentId);

	/**
	 * Inserts monthly planning instrument input
	 *
	 * @param aMonthlyPlanningInstrumentInputEO monthly planning instrument input EO
	 * @return reloaded monthly planning instrument input
	 */
	BCcMonthlyPlanningInstrumentInputEO insertMonthlyPlanningInstrumentInput(BCcMonthlyPlanningInstrumentInputEO aMonthlyPlanningInstrumentInputEO);

	/**
	 * Gets planning instrument version
	 *
	 * @param aPlanningInstrumentVersionId identifier of planning instrument version
	 * @param aLockMode lock mode
	 * @return the planning instrument version
	 */
	BCcPlanningInstrumentVersionEO getPlanningInstrumentVersion(BCcDataId aPlanningInstrumentVersionId, LockMode aLockMode);

	/**
	 * Inserts planning instrument version
	 *
	 * @param aPlanningInstrumentVersionEO planning instrument version
	 * @return planning instrument version
	 */
	BCcPlanningInstrumentVersionEO insertPlanningInstrumentVersion(BCcPlanningInstrumentVersionEO aPlanningInstrumentVersionEO);

	/**
	 * Gets planning sheet
	 *
	 * @param aPlanningSheetId planning sheet id
	 * @param aLockMode lock mode
	 * @return planning sheet
	 */
	BCcPlanningSheetEO getPlanningSheet(BCcDataId aPlanningSheetId, LockMode aLockMode);

	/**
	 * Gets planning sheet list
	 *
	 * @param aPlanningInstrumentInputId planning instrument input id
	 * @return planning sheet list
	 */
	List<BCcPlanningSheetEO> getPlanningSheetList(BCcDataId aPlanningInstrumentInputId);

	/**
	 * Inserts the planning sheet customer category context
	 *
	 * @param aPlanningSheetCustomerCategoryContextEO the planning sheet customer category context EO
	 * @return the planning sheet customer category context
	 */
	BCcPlanningSheetCustomerCategoryContextEO insertPlanningSheetCustomerCategoryContext(BCcPlanningSheetCustomerCategoryContextEO aPlanningSheetCustomerCategoryContextEO);

	/**
	 * Inserts the planning sheet car model context
	 *
	 * @param aPlanningSheetCarModelContextEO the planning sheet car model context EO
	 * @return the planning sheet car model context
	 */
	BCcPlanningSheetCarModelContextEO insertPlanningSheetCarModelContext(BCcPlanningSheetCarModelContextEO aPlanningSheetCarModelContextEO);

	/**
	 * Finds the volume planning sheet according to the planning instrument version and the data source type
	 *
	 * @param aPlanningInstrumentVersionId the identifier of the planning instrument version
	 * @param aDataSourceType the data source type
	 * @return the volume planning sheet or null
	 */
	BCcVolumePlanningSheetEO findVolumePlanningSheet(BCcDataId aPlanningInstrumentVersionId, BCnDataSourceType aDataSourceType);

	/**
	 * Gets volume planning sheet
	 *
	 * @param aPlanningSheetId planning sheet id
	 * @param aLockMode lock mode
	 * @return planning sheet
	 */
	BCcVolumePlanningSheetEO getVolumePlanningSheet(BCcDataId aPlanningSheetId, LockMode aLockMode);

	/**
	 * Inserts volume planning sheet
	 *
	 * @param aVolumePlanningSheetEO planning sheet
	 * @return planning sheet
	 */
	BCcVolumePlanningSheetEO insertVolumePlanningSheet(BCcVolumePlanningSheetEO aVolumePlanningSheetEO);

	/**
	 * Gets volume planning sheet list
	 *
	 * @param aYear year
	 * @param aPlanningInstrumentTypeCollection planning instrument type collection
	 * @param aTransmittedToDwh Indicates whether the planning version is transmitted to the DWh or not
	 * @param aPlanningSheetStateCollection planning instrument sheet states
	 * @param aDataSourceTypeCollection required data source types
	 * @param aForecastPlanningInstrumentId forecast planning instrument id
	 * @param aDwhTransmissionDateAscOrder transmitted to dwh asc oder
	 * @param aRecordCount record count
	 * @return list of volume planning sheets
	 */
	List<BCcVolumePlanningSheetEO> getVolumePlanningSheetList(
			Integer aYear,
			Collection<BCnPlanningInstrumentType> aPlanningInstrumentTypeCollection,
			Boolean aTransmittedToDwh,
			Collection<BCnPlanningSheetState> aPlanningSheetStateCollection,
			Collection<BCnDataSourceType> aDataSourceTypeCollection,
			BCcDataId aForecastPlanningInstrumentId,
			Boolean aDwhTransmissionDateAscOrder,
			Integer aRecordCount);

	/**
	 * @param aPlanningSheetVolumeValue planning sheet volume value
	 * @return reloaded EO
	 */
	BCcPlanningSheetVolumeValueEO insertPlanningSheetVolumeValue(BCcPlanningSheetVolumeValueEO aPlanningSheetVolumeValue);

	/**
	 * @param aPlanningSheetVolumeValue planning sheet volume value
	 */
	void deletePlanningSheetVolumeValue(BCcPlanningSheetVolumeValueEO aPlanningSheetVolumeValue);

	/**
	 * Gets the planning sheet volume value list
	 *
	 * @param aPlanningSheetId the identifier of the planning sheet
	 * @return the planning sheet volume value list
	 */
	List<BCcPlanningSheetVolumeValueEO> getPlanningSheetVolumeValueList(
			BCcDataId aPlanningSheetId);

	/**
	 * Gets the planning sheet volume value list
	 *
	 * @param aPlanningSheetId the identifier of the planning sheet
	 * @param aValueContextType the value context type
	 * @param aValueLevelIdCollection the identifier of the value level
	 * @param aCustomerCategoryId customer category id
	 * @param aCarModelId car model id
	 * @return the planning sheet volume value list
	 */
	List<BCcPlanningSheetVolumeValueEO> getPlanningSheetVolumeValueList(
			BCcDataId aPlanningSheetId,
			BCnValueContextType aValueContextType,
			Collection<BCcDataId> aValueLevelIdCollection,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCarModelId);

	/**
	 * Gets the list of car models with are used in this volume planning list
	 *
	 * @param aPlanningSheetId the identifier of the planning sheet
	 * @return the car model list
	 */
	List<BCcCarModelEO> getVolumePlanningSheetCarModelList(BCcDataId aPlanningSheetId);

	/**
	 * Gets customer category id list
	 *
	 * @param aValueContextType value context type
	 * @param aPlanningSheetId the planning sheet id
	 * @param aCustomerCategoryIdCollection customer category id collection
	 * @param aIgnoreEmptyValues Indicates whether cells with empty value are ignored
	 * @return volume planning sheet customer category id
	 */
	List<BCcDataId> getVolumePlanningSheetCustomerCategoryIdList(
			BCnValueContextType aValueContextType,
			BCcDataId aPlanningSheetId,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			boolean aIgnoreEmptyValues);

	/**
	 * Inserts volume planning sheet dwh transmission
	 *
	 * @param aVolumePlanningSheetDwhTransmissionEO volume planning sheet dwh transmission EO
	 * @return inserted volume planning sheet dwh transmission
	 */
	BCcVolumePlanningSheetDwhTransmissionEO insertVolumePlanningSheetDwhTransmission(BCcVolumePlanningSheetDwhTransmissionEO aVolumePlanningSheetDwhTransmissionEO);


	/* Potential volume planning sheet */

	/**
	 * @param aPlanningSheetId planning sheet id
	 * @param aLockMode lock mode
	 * @return potential volume planning sheet
	 */
	BCcPotentialVolumePlanningSheetEO getPotentialVolumePlanningSheet(BCcDataId aPlanningSheetId, LockMode aLockMode);

	/**
	 * Inserts potential volume planning sheet
	 *
	 * @param aPotentialVolumePlanningSheetEO potential volume planning sheet EO
	 * @return reloaded EO
	 */
	BCcPotentialVolumePlanningSheetEO insertPotentialVolumePlanningSheet(BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO);

	/**
	 * @param aDataSourceType data source type
	 * @param aPlanningInstrumentId planning instrument id
	 * @param aPotentialVolumePlanningSheetState potential volume planning sheet state
	 * @param aPotentialVolumePlanningSheetStateChangedAtAscOrder apply potential volume planning sheet state changedAt ascending ordering
	 * @param aRecordCount record count
	 * @return potential volume planning sheet list
	 */
	List<BCcPotentialVolumePlanningSheetEO> getPotentialVolumePlanningSheetList(
			BCnDataSourceType aDataSourceType,
			BCcDataId aPlanningInstrumentId,
			BCnPotentialVolumePlanningSheetState aPotentialVolumePlanningSheetState,
			Boolean aPotentialVolumePlanningSheetStateChangedAtAscOrder,
			Integer aRecordCount);

	/**
	 * Inserts potential volume planning sheet total item
	 *
	 * @param aPotentialVolumePlanningSheetTotalItemEO potential volume planning sheet total item EO
	 * @return reloaded EO
	 */
	BCcPotentialVolumePlanningSheetTotalItemEO insertPotentialVolumePlanningSheetTotalItemEO(BCcPotentialVolumePlanningSheetTotalItemEO aPotentialVolumePlanningSheetTotalItemEO);

	/**
	 * Gets potential volume planning section
	 *
	 * @param aPotentialVolumePlanningSectionId potential volume planning section id
	 * @param aLockMode lock mode
	 * @return potential volume planning section
	 */
	BCcPotentialVolumePlanningSectionEO getPotentialVolumePlanningSection(BCcDataId aPotentialVolumePlanningSectionId, LockMode aLockMode);

	/**
	 * Inserts potential volume planning section EO
	 *
	 * @param aPotentialVolumePlanningSectionEO potential volume planning section EO
	 * @return reloaded EO
	 */
	BCcPotentialVolumePlanningSectionEO insertPotentialVolumePlanningSection(BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO);

	/**
	 * Deletes potential volume planning section
	 *
	 * @param aPotentialVolumePlanningSectionEO potential volume planning section EO
	 */
	void deletePotentialVolumePlanningSection(BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO);

	/**
	 * Inserts potential volume planning section item EO
	 *
	 * @param aPotentialVolumePlanningSectionItemEO potential volume planning section item EO
	 * @return reloaded EO
	 */
	BCcPotentialVolumePlanningSectionItemEO insertPotentialVolumePlanningSectionItem(BCcPotentialVolumePlanningSectionItemEO aPotentialVolumePlanningSectionItemEO);

	/**
	 * Deletes potential volume planning section item EO
	 *
	 * @param aPotentialVolumePlanningSectionItemEO potential volume planning section item EO
	 */
	void deletePotentialVolumePlanningSectionItem(BCcPotentialVolumePlanningSectionItemEO aPotentialVolumePlanningSectionItemEO);

	/**
	 * Inserts potential volume planning section car EO
	 *
	 * @param aPotentialVolumePlanningSectionCarEO potential volume planning section car EO
	 * @return reloaded EO
	 */
	BCcPotentialVolumePlanningSectionCarEO insertPotentialVolumePlanningSectionCar(BCcPotentialVolumePlanningSectionCarEO aPotentialVolumePlanningSectionCarEO);

	/**
	 * Deletes potential volume planning section cars
	 *
	 * @param aPotentialVolumePlanningSectionCarEO potential volume planning section car
	 */
	void deletePotentialVolumePlanningSectionCar(BCcPotentialVolumePlanningSectionCarEO aPotentialVolumePlanningSectionCarEO);

	/**
	 * Gets section car list
	 *
	 * @param aPotentialVolumePlanningSectionId section id
	 * @param aCarIdCollection car id collection
	 * @param aPotentialVolumePlanningSectionCarIdCollection section car id collection
	 * @return section car list
	 */
	List<BCcPotentialVolumePlanningSectionCarEO> getPotentialVolumePlanningSectionCarList(
			BCcDataId aPotentialVolumePlanningSectionId,
			Collection<BCcDataId> aCarIdCollection,
			Collection<BCcDataId> aPotentialVolumePlanningSectionCarIdCollection);

	/**
	 * @param aPotentialVolumePlanningSectionId section id
	 * @param aCarExist check if car related car fulfill all car conditions
	 * @param aExcludedCarStatusCodeCollection excluded car status codes
	 * @param aOrderDate order date
	 * @param aSellingDealerNumber selling dealer number
	 * @param aExcludedSellingDealerNumber excluded selling dealer number
	 * @param aCarLineCodeCollection car model codes
	 * @param aCustomerCategoryCodeCollection customer category codes
	 * @param aExcludedCustomerCategoryCodeCollection excluded customer category code collection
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
	 * @param aMinimalPotentialVolumePlanningSectionCarId min id
	 * @param aRecordCount record count
	 * @return section car id list
	 */
	List<BCcDataId> getPotentialVolumePlanningSectionCarIdList(
			BCcDataId aPotentialVolumePlanningSectionId,
			boolean aCarExist,
			Collection<String> aExcludedCarStatusCodeCollection,
			BCcDateRange aOrderDate,
			String aSellingDealerNumber,
			String aExcludedSellingDealerNumber,
			Collection<Pair<BCnCarBrand, String>> aCarLineCodeCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aExcludedCustomerCategoryCodeCollection,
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
			BCcDataId aMinimalPotentialVolumePlanningSectionCarId,
			Integer aRecordCount);

	/**
	 * Inserts potential volume planning section customer category EO
	 *
	 * @param aPotentialVolumePlanningSectionCustomerCategoryEO potential volume planning section customer category EO
	 * @return reloaded EO
	 */
	BCcPotentialVolumePlanningSectionCustomerCategoryEO insertPotentialVolumePlanningSectionCustomerCategory(
			BCcPotentialVolumePlanningSectionCustomerCategoryEO aPotentialVolumePlanningSectionCustomerCategoryEO);

	/**
	 * Deletes potential volume planning section customer category EO
	 *
	 * @param aPotentialVolumePlanningSectionCustomerCategoryEO potential volume planning section customer category EO
	 */
	void deletePotentialVolumePlanningSectionCustomerCategory(BCcPotentialVolumePlanningSectionCustomerCategoryEO aPotentialVolumePlanningSectionCustomerCategoryEO);

	/**
	 * Inserts potential volume planning section nadin action EO
	 *
	 * @param aPotentialVolumePlanningSectionNadinActionEO potential volume planning section nadin action EO
	 * @return reloaded EO
	 */
	BCcPotentialVolumePlanningSectionNadinActionEO insertPotentialVolumePlanningSectionNadinAction(
			BCcPotentialVolumePlanningSectionNadinActionEO aPotentialVolumePlanningSectionNadinActionEO);

	/**
	 * Deletes potential volume planning section nadin action EO
	 *
	 * @param aPotentialVolumePlanningSectionNadinActionEO potential volume planning section nadin action EO
	 */
	void deletePotentialVolumePlanningSectionNadinAction(BCcPotentialVolumePlanningSectionNadinActionEO aPotentialVolumePlanningSectionNadinActionEO);

	/**
	 * Inserts potential volume planning section dealer EO
	 *
	 * @param aPotentialVolumePlanningSectionDealerEO potential volume planning section dealer EO
	 * @return reloaded EO
	 */
	BCcPotentialVolumePlanningSectionDealerEO insertPotentialVolumePlanningSectionDealer(
			BCcPotentialVolumePlanningSectionDealerEO aPotentialVolumePlanningSectionDealerEO);

	/**
	 * Deletes potential volume planning section dealer EO
	 *
	 * @param aPotentialVolumePlanningSectionDealerEO potential volume planning section dealer EO
	 */
	void deletePotentialVolumePlanningSectionDealer(BCcPotentialVolumePlanningSectionDealerEO aPotentialVolumePlanningSectionDealerEO);

	/**
	 * @param aPotentialVolumePlanningSectionIdCollection potential volume planning section id collection
	 * @param aPotentialVolumePlanCarCondition car condition
	 * @return car model/car count map
	 */
	Map<BCcDataId, Long> getPotentialVolumePlanningSectionCarModelCountMap(
			Collection<BCcDataId> aPotentialVolumePlanningSectionIdCollection,
			BCiPotentialVolumePlanCarCondition aPotentialVolumePlanCarCondition);

	/**
	 * @param aPotentialVolumePlanningSectionIdCollection potential volume planning section id collection
	 * @return car model/car count map
	 */
	Map<BCcDataId, Integer> getPotentialVolumePlanningSectionTotalPlannedVolumeValueMap(Collection<BCcDataId> aPotentialVolumePlanningSectionIdCollection);

	/**
	 * Finds planning sheet user relation
	 *
	 * @param aUserId user id
	 * @param aPlanningSheetId planning sheet id
	 * @return planning sheet user relation EO or null
	 */
	BCcPlanningSheetUserRelationEO findPlanningSheetUserRelation(BCcDataId aUserId, BCcDataId aPlanningSheetId);

	/**
	 * Gets planning sheet user relation list
	 *
	 * @param aUserId user id
	 * @param aFavourite favourite
	 * @param aLastVisited last visited
	 * @param aResultCount result count
	 * @return planning sheet list
	 */
	List<BCcPlanningSheetUserRelationEO> getPlanningSheetUserRelationList(
			BCcDataId aUserId,
			Boolean aFavourite,
			Boolean aLastVisited,
			Integer aResultCount);

	/**
	 * Inserts planning sheet user relation
	 *
	 * @param aPlanningSheetUserRelationEO planning sheet user relation EO
	 * @return reloaded EO
	 */
	BCcPlanningSheetUserRelationEO insertPlanningSheetUserRelationEO(BCcPlanningSheetUserRelationEO aPlanningSheetUserRelationEO);

	/**
	 * Finds upe or returns null
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 * @param aCustomerCategoryId customer category id
	 * @param aIsDefault is default
	 * @param aIsActive active
	 * @param aPlanningInstrumentType planning instrument type
	 * @param aYear year
	 * @return upe or null
	 */
	BCcUpeEO findUpe(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId,
			boolean aIsDefault,
			boolean aIsActive,
			BCnPlanningInstrumentType aPlanningInstrumentType,
			Integer aYear);

	/**
	 * Gets the upe item list
	 *
	 * @param aUpeId the identifier of the upe
	 * @param aYear year
	 * @param aCarModelIdCollection car model id collection
	 * @param aMonthCollection month collection
	 * @return upe item list
	 */
	List<BCcUpeItemEO> getUpeItemList(
			BCcDataId aUpeId,
			Integer aYear,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCnPlanningMonth> aMonthCollection);
}
