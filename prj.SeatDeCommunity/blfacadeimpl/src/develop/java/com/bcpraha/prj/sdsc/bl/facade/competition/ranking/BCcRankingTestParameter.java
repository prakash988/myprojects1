package com.bcpraha.prj.sdsc.bl.facade.competition.ranking;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCcRankingTestParameter}
 * </p>
 * <p>
 * Description: Parameters for the test case.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/19/2018 11:49 AM
 */
public class BCcRankingTestParameter extends BCcCommonTestParameter implements BCiRankingTestParameter {

	private final BCcDataId competitionId;
	private final BCcDataId salesmanGroupDefinitionId;
	private final Integer expectedSalesmanRankingItemCount;
	private final Integer expectedRegionRankingBrowseViewCount;
	private final Integer expectedDistrictRankingBrowseViewCount;
	private final List<BCnWidgetType> expectedRankingWidgetList;
	private final BCiRankingExpectedExceptions rankingExpectedExceptions;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *  @param aUserTestParameter user test parameter
	 * @param aCompetitionId competition id.
	 * @param aSalesmanGroupDefinitionId salesman group definition id.
	 * @param aExpectedSalesmanRankingItemCount number of expected items.
	 * @param aExpectedDistrictRankingBrowseViewCount number of expected items.
	 * @param aExpectedRegionRankingBrowseViewCount number of expected items.
	 * @param aExpectedRankingWidgetList list of expected widgets for the ranking facade.
	 * @param aRankingExpectedExceptions expected exceptions.
	 */
	public BCcRankingTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			Integer aExpectedSalesmanRankingItemCount,
			Integer aExpectedDistrictRankingBrowseViewCount,
			Integer aExpectedRegionRankingBrowseViewCount,
			List<BCnWidgetType> aExpectedRankingWidgetList,
			BCiRankingExpectedExceptions aRankingExpectedExceptions) {

		super(aUserTestParameter);
		this.competitionId = aCompetitionId;
		this.salesmanGroupDefinitionId = aSalesmanGroupDefinitionId;
		this.expectedSalesmanRankingItemCount = aExpectedSalesmanRankingItemCount;
		this.expectedRegionRankingBrowseViewCount = aExpectedRegionRankingBrowseViewCount;
		this.expectedDistrictRankingBrowseViewCount = aExpectedDistrictRankingBrowseViewCount;
		this.expectedRankingWidgetList = aExpectedRankingWidgetList;
		this.rankingExpectedExceptions = aRankingExpectedExceptions;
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
	public Integer getExpectedSalesmanRankingItemCount() {
		return expectedSalesmanRankingItemCount;
	}

	@Override
	public Integer getExpectedDistrictRankingBrowseViewCount() {
		return expectedDistrictRankingBrowseViewCount;
	}

	@Override
	public Integer getExpectedRegionRankingBrowseViewCount() {
		return expectedRegionRankingBrowseViewCount;
	}

	@Override
	public List<BCnWidgetType> getExpectedRankingWidgetList() {
		return expectedRankingWidgetList;
	}

	@Override
	public BCiRankingExpectedExceptions getExpectedExceptions() {
		return rankingExpectedExceptions;
	}

}
