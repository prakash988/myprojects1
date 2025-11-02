package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSalesRatingOverviewOTO}
 * </p>
 * <p>
 * Description: Sales rating overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 10:53
 */
@PlTO
public interface BCiSalesRatingOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return selected salesman group definition
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getSelectedSalesmanGroupDefinition();

	/**
	 * @return the selected district
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getSelectedDistrict();

	/**
	 * @return the selected region
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getSelectedRegion();

	/**
	 * @return sales rating type
	 */
	@NotNull
	BCnSalesRatingType getSalesRatingType();

	/**
	 * @return sales rating filter type
	 */
	@NotNull
	BCnSalesRatingFilterType getSalesRatingFilterType();

	/**
	 * @return car brand filter
	 */
	@NotNull
	BCnSaleRatingCarBrandFilter getSaleRatingCarBrandFilter();

	/**
	 * @return current evaluation period
	 */
	String getCurrentEvaluationPeriod();

	/**
	 * @return compared evaluation period
	 */
	String getComparedEvaluationPeriod();

	/**
	 * @return overview item list
	 */
	@NotNull
	@Valid
	List<BCiSalesRatingOverviewItemOTO> getOverviewItemList();

	/**
	 * @return indicates whether the user can use rating type filter
	 */
	BCnPermissionLevel getViewSalesRatingFilterTypeFilterPermissionLevel();

}
