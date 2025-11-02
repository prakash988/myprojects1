package com.bcpraha.prj.sdsc.bl.facade.competition.sales;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;

/**
 * <p>
 * Title: {@link BCcSalesTestParameter}
 * </p>
 * <p>
 * Description: Test Parameters for Sales Facade.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/10/2019 4:58 PM
 */
public class BCcSalesTestParameter extends BCcCommonTestParameter implements BCiSalesTestParameter {

	private final BCcDataId competitionId;
	private final BCcDataId salesmanGroupDefinitionId;
	private final BCcDataId districtId;
	private final BCcDataId regionId;
	private final BCcDataId saleRegistrationId;
	private final BCnSalesRatingType salesRatingType;
	private final BCnSalesRatingFilterType salesRatingFilterType;
	private final String expectedComparedEvaluationPeriod;
	private final String expectedCurrentEvaluationPeriod;
	private final Integer expectedOverviewListItemCount;
	private final Integer expectedSaleRegistrationBrowseItemCount;
	private final List<BCnWidgetType> expectedSalesWidgetList;
	private final BCiSalesExpectedExceptions salesExpectedExceptions;

	/**
	 * @param aUserTestParameter user test parameter.
	 * @param aCompetitionId competition id.
	 * @param aSalesmanGroupDefinitionId salesman group definition id.
	 * @param aDistrictId district id.
	 * @param aRegionId region id.
	 * @param aSaleRegistrationId sale registration id.
	 * @param aSalesRatingType sales rating type.
	 * @param aSalesRatingFilterType sales rating filter type.
	 * @param aExpectedComparedEvaluationPeriod expected compared evaluation period.
	 * @param aExpectedCurrentEvaluationPeriod expected current evaluation period.
	 * @param aOverviewItemsReturned expected number of overview items.
	 * @param aExpectedSaleRegistrationBrowseItemCount expected sale registration browse item count.
	 * @param aExpectedSalesWidgetList list of expected widgets for the sales facade.
	 * @param aSalesExpectedExceptions expected exceptions.
	 */
	public BCcSalesTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCcDataId aDistrictId,
			BCcDataId aRegionId,
			BCcDataId aSaleRegistrationId,
			BCnSalesRatingType aSalesRatingType,
			BCnSalesRatingFilterType aSalesRatingFilterType,
			String aExpectedComparedEvaluationPeriod,
			String aExpectedCurrentEvaluationPeriod,
			Integer aOverviewItemsReturned,
			Integer aExpectedSaleRegistrationBrowseItemCount,
			List<BCnWidgetType> aExpectedSalesWidgetList,
			BCiSalesExpectedExceptions aSalesExpectedExceptions) {

		super(aUserTestParameter);
		this.competitionId = aCompetitionId;
		this.salesmanGroupDefinitionId = aSalesmanGroupDefinitionId;
		this.districtId = aDistrictId;
		this.regionId = aRegionId;
		this.saleRegistrationId = aSaleRegistrationId;
		this.salesRatingType = aSalesRatingType;
		this.salesRatingFilterType = aSalesRatingFilterType;
		this.expectedComparedEvaluationPeriod = aExpectedComparedEvaluationPeriod;
		this.expectedCurrentEvaluationPeriod = aExpectedCurrentEvaluationPeriod;
		this.expectedOverviewListItemCount = aOverviewItemsReturned;
		this.expectedSaleRegistrationBrowseItemCount = aExpectedSaleRegistrationBrowseItemCount;
		this.expectedSalesWidgetList = aExpectedSalesWidgetList;
		this.salesExpectedExceptions = aSalesExpectedExceptions;
	}

	@Override
	public BCcDataId getCompetitionId() {
		return competitionId;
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
	public BCnSalesRatingType getSalesRatingType() {
		return salesRatingType;
	}

	@Override
	public BCnSalesRatingFilterType getSalesRatingFilterType() {
		return salesRatingFilterType;
	}

	@Override
	public String getExpectedComparedEvaluationPeriod() {
		return expectedComparedEvaluationPeriod;
	}

	@Override
	public String getExpectedCurrentEvaluationPeriod() {
		return expectedCurrentEvaluationPeriod;
	}

	@Override
	public Integer getExpectedOverviewItemCount() {
		return expectedOverviewListItemCount;
	}

	@Override
	public Integer getExpectedSaleRegistrationBrowseItemCount() {
		return expectedSaleRegistrationBrowseItemCount;
	}

	@Override
	public List<BCnWidgetType> getExpectedSalesWidgetList() {
		return expectedSalesWidgetList;
	}

	@Override
	public BCiSalesExpectedExceptions getExpectedExceptions() {
		return salesExpectedExceptions;
	}
}
