package com.bcpraha.prj.sdsc.bl.facade.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationTestParameter}
 * </p>
 * <p>
 * Description: Sale registration test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/18/2019 12:46 PM
 */
public class BCcSaleRegistrationTestParameter extends BCcCommonTestParameter implements BCiSalesRegistrationTestParameter {

	private final BCcDataId salesmanGroupDefinitionId;
	private final BCcDataId districtId;
	private final BCcDataId regionId;
	private final BCcDataId saleRegistrationId;
	private final BCcDataId competitionId;
	private final BCnSalesRatingType salesRatingType;
	private final BCnSalesRatingFilterType salesRatingFilterType;
	private final Integer expectedSaleRegistrationRatingOverviewItemCount;
	private final BCiSaleRegistrationCreationTestParameter saleRegistrationCreationTestParameter;
	private final Integer expectedSaleRegistrationBrowseViewItemCount;
	private final Integer expectedSaleRegistrationStatisticsItemCount;
	private final Integer expectedSaleRegistrationForceValidationItemCount;
	private final String commissionNumber;
	private final Integer commissionYear;
	private final String vin;
	private final BCiSaleRegistrationExpectedExceptions expectedExceptions;
	private final BCnSaleRatingCarBrandFilter saleRatingCarBrandFilter;

	/**
	 * @param aUserTestParameter user test parameter.
	 * @param aSalesmanGroupDefinitionId salesman group definition id.
	 * @param aDistrictId district id.
	 * @param aRegionId region id.
	 * @param aSaleRegistrationId sale registration id.
	 * @param aCompetitionId competition id.
	 * @param aSalesRatingType sales rating type.
	 * @param aSalesRatingFilterType sales rating filter type.
	 * @param aExpectedSaleRegistrationRatingOverviewItemCount expected number of items.
	 * @param aSaleRegistrationCreationTestParameter sale registration creation test parameter
	 * @param aExpectedSaleRegistrationBrowseViewItemCount expected number of items.
	 * @param aExpectedSaleRegistrationStatisticsItemCount expected number of items returned by the method get sales registration statistics item count.
	 * @param aExpectedSaleRegistrationForceValidationItemCount expected number of items returned by the method get sales registration force validation item count.
	 * @param aCommissionNumber commission number.
	 * @param aCommissionYear commission year.
	 * @param aVin vin.
	 * @param aExpectedExceptions expected exception.
	 * @param aSaleRatingCarBrandFilter sale rating car brand filter
	 */
	public BCcSaleRegistrationTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aSalesmanGroupDefinitionId,
			BCcDataId aDistrictId,
			BCcDataId aRegionId,
			BCcDataId aSaleRegistrationId,
			BCcDataId aCompetitionId,
			BCnSalesRatingType aSalesRatingType,
			BCnSalesRatingFilterType aSalesRatingFilterType,
			Integer aExpectedSaleRegistrationRatingOverviewItemCount,
			BCiSaleRegistrationCreationTestParameter aSaleRegistrationCreationTestParameter,
			Integer aExpectedSaleRegistrationBrowseViewItemCount,
			Integer aExpectedSaleRegistrationStatisticsItemCount,
			Integer aExpectedSaleRegistrationForceValidationItemCount,
			String aCommissionNumber,
			Integer aCommissionYear,
			String aVin,
			BCiSaleRegistrationExpectedExceptions aExpectedExceptions,
			BCnSaleRatingCarBrandFilter aSaleRatingCarBrandFilter) {
		super(aUserTestParameter);
		salesmanGroupDefinitionId = aSalesmanGroupDefinitionId;
		districtId = aDistrictId;
		regionId = aRegionId;
		saleRegistrationId = aSaleRegistrationId;
		competitionId = aCompetitionId;
		salesRatingType = aSalesRatingType;
		salesRatingFilterType = aSalesRatingFilterType;
		expectedSaleRegistrationRatingOverviewItemCount = aExpectedSaleRegistrationRatingOverviewItemCount;
		saleRegistrationCreationTestParameter = aSaleRegistrationCreationTestParameter;
		expectedSaleRegistrationBrowseViewItemCount = aExpectedSaleRegistrationBrowseViewItemCount;
		expectedSaleRegistrationStatisticsItemCount = aExpectedSaleRegistrationStatisticsItemCount;
		expectedSaleRegistrationForceValidationItemCount = aExpectedSaleRegistrationForceValidationItemCount;
		commissionNumber = aCommissionNumber;
		commissionYear = aCommissionYear;
		vin = aVin;
		expectedExceptions = aExpectedExceptions;
		saleRatingCarBrandFilter = aSaleRatingCarBrandFilter;
	}

	@Override
	public BCcDataId getSalesmanGroupDefinitionId() {
		return salesmanGroupDefinitionId;
	}

	@Override
	public BCcDataId getDistrictId() {
		return districtId;
	}

	@Override
	public BCcDataId getRegionId() {
		return regionId;
	}

	@Override
	public BCcDataId getSaleRegistrationId() {
		return saleRegistrationId;
	}

	@Override
	public BCcDataId getCompetitionId() {
		return competitionId;
	}

	@Override
	public BCnSalesRatingType getSalesRatingType() {
		return salesRatingType;
	}

	@Override
	public BCnSalesRatingFilterType getSalesRatingFilterType() {
		return salesRatingFilterType;
	}

	@Override
	public Integer getExpectedSaleRegistrationRatingOverviewItemCount() {
		return expectedSaleRegistrationRatingOverviewItemCount;
	}

	@Override
	public Integer getExpectedSaleRegistrationStatisticsItemCount() {
		return expectedSaleRegistrationStatisticsItemCount;
	}

	@Override
	public BCiSaleRegistrationCreationTestParameter getSaleRegistrationCreationTestParameter() {
		return saleRegistrationCreationTestParameter;
	}

	@Override
	public Integer getExpectedSaleRegistrationBrowseViewItemCount() {
		return expectedSaleRegistrationBrowseViewItemCount;
	}

	@Override
	public Integer getExpectedSaleRegistrationForceValidationItemCount() {
		return expectedSaleRegistrationForceValidationItemCount;
	}

	@Override
	public String getCommissionNumber() {
		return commissionNumber;
	}

	@Override
	public Integer getCommissionYear() {
		return commissionYear;
	}

	@Override
	public String getVin() {
		return vin;
	}


	@Override
	public BCiSaleRegistrationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCnSaleRatingCarBrandFilter getSaleRatingCarBrandFilter() {
		return saleRatingCarBrandFilter;
	}

}
