package com.bcpraha.prj.sdsc.bl.facade.competition.sales;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;

/**
 * <p>
 * Title: {@link BCiSalesTestParameter}
 * </p>
 * <p>
 * Description: Test parameters sales facade interface.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/10/2019 4:57 PM
 */
public interface BCiSalesTestParameter extends BCiCommonTestParameter {

	/**
	 * @return competition id.
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return salesman group definition id.
	 */
	BCcDataId getSalesmanGroupDefinitionId();

	/**
	 * @return district id.
	 */
	BCcDataId getDistrictId();

	/**
	 * @return region id.
	 */
	BCcDataId getRegionId();

	/**
	 * @return sale registration id.
	 */
	BCcDataId getSaleRegistrationId();

	/**
	 * @return sales rating type.
	 */
	BCnSalesRatingType getSalesRatingType();

	/**
	 * @return sales rating filter type.
	 */
	BCnSalesRatingFilterType getSalesRatingFilterType();

	/**
	 * @return expected compared evaluation period.
	 */
	String getExpectedComparedEvaluationPeriod();

	/**
	 * @return expected current evaluation period.
	 */
	String getExpectedCurrentEvaluationPeriod();

	/**
	 * @return expected number of overview items.
	 */
	Integer getExpectedOverviewItemCount();

	/**
	 * @return expected number of items for the sale registration browse.
	 */
	Integer getExpectedSaleRegistrationBrowseItemCount();

	/**
	 * @return expected widget list.
	 */
	List<BCnWidgetType> getExpectedSalesWidgetList();

	/**
	 * @return expected exceptions.
	 */
	BCiSalesExpectedExceptions getExpectedExceptions();
}
