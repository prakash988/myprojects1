package com.bcpraha.prj.sdsc.dal.dao.sale;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationState;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.sales.BCiCompetitionSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcExternalGsCarEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcExternalUnassignedGsCarEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationForGridEO;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationDAO}
 * </p>
 * <p>
 * Description: Sale DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2017 11:56
 */
public interface BCiSaleRegistrationDAO extends BCiCommonDAO {

	/**
	 * Finds sale registration by commission number and commission year.
	 *
	 * @param aDepartmentId department id
	 * @param aCommissionNumber the commission number
	 * @param aCommissionYear the commission year
	 * @return sale registration
	 */
	BCcSaleRegistrationEO findValidSaleRegistration(
			BCcDataId aDepartmentId,
			String aCommissionNumber,
			Integer aCommissionYear);

	/**
	 * Gets the sale registration
	 *
	 * @param aSalesRegistrationId the identifier of the sale registration
	 * @param aLockMode the lock mode
	 * @return the sale registration
	 */
	BCcSaleRegistrationEO getSalesRegistration(BCcDataId aSalesRegistrationId, LockMode aLockMode);

	/**
	 * Inserts sale registration
	 *
	 * @param aSaleRegistrationEO sale registration
	 * @return inserted sale registration
	 */
	BCcSaleRegistrationEO insertSaleRegistration(BCcSaleRegistrationEO aSaleRegistrationEO);

	/**
	 * Deletes sale registration
	 *
	 * @param aSaleRegistrationEO sale registration
	 */
	void deleteSaleRegistration(BCcSaleRegistrationEO aSaleRegistrationEO);

	/**
	 * Gets list of sale registrations ids
	 *
	 * @param aDepartmentId the department id
	 * @param aRegistrationStartDate the start date of the sale registration
	 * @param aRegistrationEndDate the end date of the sale registration
	 * @param aSellingStartDate the start selling date
	 * @param aSellingEndDate the end selling date
	 * @param aRegistrationOrSellingDate if true disjunction is used for registrationDate/selling date condition otherwise conjunction is used
	 * @param aOnlyIncompleteSaleRegistrations Indicates whether only incomplete sale registrations should
	 * 		be resolved
	 * @param aUpdatedCarDataExist Indicates whether only changed cars should be resolved
	 * @param aSalesmanIdCollection salesman id collection
	 * @param aMinimalSaleRegistrationId minimal sale registration id
	 * @param aStartIndex start index of a first list's record
	 * @param aRecordCount required count of records that should be returned
	 * @return list of sale registrations
	 */
	List<BCcDataId> getSaleRegistrationIdList(
			BCcDataId aDepartmentId,
			Date aRegistrationStartDate,
			Date aRegistrationEndDate,
			Date aSellingStartDate,
			Date aSellingEndDate,
			Boolean aRegistrationOrSellingDate,
			boolean aOnlyIncompleteSaleRegistrations,
			Boolean aUpdatedCarDataExist,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCcDataId aMinimalSaleRegistrationId,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets list of sale registrations
	 *
	 * @param aDepartmentId the department id
	 * @param aCompetitionId Identifier of the competition
	 * @param aInvalidCompetitionId Identifier of the competition in which the sale registration is not valid
	 * @param aSalesmanId Identifier of the salesman
	 * @param aCommissionNumber the commission number
	 * @param aCommissionYear the commission year
	 * @param aRegistrationStartDate the start date of the sale registration
	 * @param aRegistrationEndDate the end date of the sale registration
	 * @param aSellingStartDate the start selling date
	 * @param aSellingEndDate the end selling date
	 * @param aRegistrationOrSellingDate if true disjunction is used for registrationDate/selling date condition otherwise conjunction is used
	 * @param aSaleRegistrationState sale registration state
	 * @param aRegistrationStateChangedAtStartDate the start date of the registration state
	 * @param aRegistrationStateChangedAtEndDate the end date of the registration state
	 * @return sale registration list
	 */
	List<BCcSaleRegistrationEO> getSaleRegistrationList(
			BCcDataId aDepartmentId, BCcDataId aCompetitionId,
			BCcDataId aInvalidCompetitionId,
			BCcDataId aSalesmanId,
			String aCommissionNumber,
			Integer aCommissionYear,
			Date aRegistrationStartDate,
			Date aRegistrationEndDate,
			Date aSellingStartDate,
			Date aSellingEndDate,
			Boolean aRegistrationOrSellingDate,
			BCnSaleRegistrationState aSaleRegistrationState,
			Date aRegistrationStateChangedAtStartDate,
			Date aRegistrationStateChangedAtEndDate);

	/**
	 * Gets sale registration count
	 *
	 * @param aDepartmentId department id
	 * @param aCompetitionId Identifier of the competition
	 * @param aInvalidCompetitionId Identifier of the competition in which the sale registration is not valid
	 * @param aRegistrationStartDate registration start date
	 * @param aRegistrationEndDate registration end date
	 * @param aSellingStartDate selling start date
	 * @param aSellingEndDate selling end date
	 * @param aRegistrationOrSellingDate if true disjunction is used for registrationDate/selling date condition otherwise conjunction is used
	 * @param aRegionId the identifier of the region
	 * @param aDistrictId the identifier of the district
	 * @param aSalesmanId the identifier of the salesman
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aCarType the car type
	 * @param aCarBrand car brand
	 * @return sale registration count
	 */
	Long getSaleRegistrationCount(
			BCcDataId aDepartmentId, BCcDataId aCompetitionId,
			BCcDataId aInvalidCompetitionId,
			Date aRegistrationStartDate,
			Date aRegistrationEndDate,
			Date aSellingStartDate,
			Date aSellingEndDate,
			Boolean aRegistrationOrSellingDate,
			BCcDataId aRegionId,
			BCcDataId aDistrictId,
			BCcDataId aSalesmanId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCnCarType aCarType,
			BCnCarBrand aCarBrand);

	/**
	 * Gets sale registration salesman count
	 *
	 * @param aDepartmentId department id
	 * @param aCompetitionId Identifier of the competition
	 * @param aInvalidCompetitionId Identifier of the competition in which the sale registration is not valid
	 * @param aRegistrationStartDate registration start date
	 * @param aRegistrationEndDate registration end date
	 * @param aSellingStartDate selling start date
	 * @param aSellingEndDate selling end date
	 * @param aRegistrationOrSellingDate if true disjunction is used for registrationDate/selling date condition otherwise conjunction is used
	 * @return sale registration salesman count
	 */
	Long getSaleRegistrationSalesmanCount(
			BCcDataId aDepartmentId, BCcDataId aCompetitionId,
			BCcDataId aInvalidCompetitionId,
			Date aRegistrationStartDate,
			Date aRegistrationEndDate,
			Date aSellingStartDate,
			Date aSellingEndDate,
			Boolean aRegistrationOrSellingDate);

	/**
	 * Gets map of registered car count in competition grouped by the car line codes
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @return sale registration car line code map
	 */
	Map<String, Long> getCarLineCodeSaleRegistrationCountMap(BCcDataId aCompetitionId);

	/**
	 * Gets map of sale registration count in the competition grouped the customer category code
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @return sale registration customer category code map
	 */
	Map<String, Long> getCustomerCategoryCodeSaleRegistrationCountMap(BCcDataId aCompetitionId);

	/**
	 * Gets available sale registration count for given restrictions
	 *
	 * @param aSaleRegistrationValidityRestrictionCollection collection of sale registration
	 * 		restrictions
	 * @return available sale registration count
	 */
	Long getAvailableSaleRegistrationCount(Collection<BCiSaleRegistrationValidityRestrictionOTO> aSaleRegistrationValidityRestrictionCollection);

	/* HPTASK simon.kohout 18.01.2019 17:21 other dao?  */
	/* External GS car */

	/**
	 * Finds external gs car
	 *
	 * @param aCommissionNumber the commission number
	 * @param aCommissionYear commission year
	 * @return external gs car
	 */
	BCcExternalGsCarEO findExternalGsCar(String aCommissionNumber, Integer aCommissionYear);

	/**
	 * Finds external gs car
	 *
	 * @param aVin the vin
	 * @return external gs car
	 */
	BCcExternalGsCarEO findExternalGsCar(String aVin);

	/**
	 * Resolves the list of external GS cars
	 *
	 * @param aAssignedSalesmanId is sale assigned
	 * @param aSalesmanNumber the number of the salesman
	 * @param aSellingDateFrom the selling date filter (start date)
	 * @param aSellingDateTo the selling date filter (end date)
	 * @param aDealerNumberCollection the dealer number collection
	 * @param aCustomerCategoryCode customer category
	 * @param aDepartmentId sale registration department id
	 * @param aValidSaleRegistrationExist Indicates whether the external car has been already registered in the app or not
	 * @return the list of external GS DeSy cars
	 */
	List<BCcExternalGsCarEO> getExternalGsCarList(
			BCcDataId aAssignedSalesmanId,
			String aSalesmanNumber,
			Date aSellingDateFrom,
			Date aSellingDateTo,
			Collection<String> aDealerNumberCollection,
			String aCustomerCategoryCode,
			BCcDataId aDepartmentId,
			Boolean aValidSaleRegistrationExist);

	/**
	 * Inserts external unassigned gs car
	 *
	 * @param aExternalUnassignedGsCarEO external car
	 * @return inserted car
	 */
	BCcExternalUnassignedGsCarEO insertExternalUnassignedGsCar(BCcExternalUnassignedGsCarEO aExternalUnassignedGsCarEO);

	/**
	 * Gets sale registration for grid
	 *
	 * @param aDepartmentId department id
	 * @param aCommissionNumber the commission number
	 * @param aCommissionYear the commission year
	 * @param aVin the vin
	 * @return the sale registration for gird
	 */
	List<BCcSaleRegistrationForGridEO> getSaleRegistrationForGridList(
			BCcDataId aDepartmentId,
			String aCommissionNumber,
			Integer aCommissionYear,
			String aVin);

	/**
	 * Gets sale registration for grid
	 *
	 * @param aSaleRegistrationId the identifier of the sale registration
	 * @return sale registration for grid
	 */
	BCcSaleRegistrationForGridEO getSaleRegistrationForGrid(BCcDataId aSaleRegistrationId);

	/**
	 * Gets Sale Registration Item List.
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanId salesman Id.
	 * @param aYear year.
	 * @param aSaleRegistrationFilterType sale registration filter type.
	 * @param aDataFilter data filter.
	 * @return sale registration item list.
	 */
	List<BCiSaleRegistrationItemOTO> getSaleRegistrationItemList(
			BCcDataId aDepartmentId,
			BCcDataId aSalesmanId,
			Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets sale registration count.
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanId salesman Id.
	 * @param aYear year.
	 * @param aSaleRegistrationFilterType sale registration filter type.
	 * @param aDataFilter data filter.
	 * @return sale registration count.
	 */
	Long getSaleRegistrationCount(
			BCcDataId aDepartmentId, BCcDataId aSalesmanId, Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the position of the forum topic article in the result set
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @param aDepartmentId department id
	 * @param aSalesmanId the identifier of the salesman
	 * @param aYear year
	 * @param aSaleRegistrationFilterType sale registration filter type
	 * @param aDataFilter the data filter
	 * @return position of the article in the result set
	 */
	BCiRecordPositionInResultSetOTO getSaleRegistrationPositionByFilter(
			BCcDataId aSaleRegistrationId,
			BCcDataId aDepartmentId, BCcDataId aSalesmanId,
			Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Competition Sale Registration Item List.
	 *
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanId salesman id.
	 * @param aCompetitionId competition id.
	 * @param aDataFilter data filter.
	 * @return competition sale registration item list.
	 */
	List<BCiCompetitionSaleRegistrationItemOTO> getCompetitionSaleRegistrationItemList(
			BCcDataId aDepartmentId, BCcDataId aSalesmanId,
			BCcDataId aCompetitionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Competition Sale Registration count.
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanId salesman id.
	 * @param aCompetitionId competition id.
	 * @param aDataFilter data filter.
	 * @return competition sale registration count.
	 */
	Long getCompetitionSaleRegistrationCount(
			BCcDataId aDepartmentId,
			BCcDataId aSalesmanId,
			BCcDataId aCompetitionId,
			BCiDataFilterITO<?> aDataFilter);
}
