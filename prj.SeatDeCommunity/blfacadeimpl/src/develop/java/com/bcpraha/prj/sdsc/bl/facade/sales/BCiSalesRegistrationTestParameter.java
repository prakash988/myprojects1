package com.bcpraha.prj.sdsc.bl.facade.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;

/**
 * <p>
 * Title: {@link BCiSalesRegistrationTestParameter}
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
public interface BCiSalesRegistrationTestParameter extends BCiCommonTestParameter {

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
	 * @return competition id
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return sales rating type.
	 */
	BCnSalesRatingType getSalesRatingType();

	/**
	 * @return sales rating filter type.
	 */
	BCnSalesRatingFilterType getSalesRatingFilterType();

	/**
	 * @return expected number of items from the method Sale Registration Facade Sales Rating Overview.
	 */
	Integer getExpectedSaleRegistrationRatingOverviewItemCount();

	/**
	 * @return expected number items of the method get sale registration statistics.
	 */
	Integer getExpectedSaleRegistrationStatisticsItemCount();

	/**
	 * @return sale registration creation test parameter
	 */
	BCiSaleRegistrationCreationTestParameter getSaleRegistrationCreationTestParameter();

	/**
	 * @return expected item count for the sale registration browse view facade method.
	 */
	Integer getExpectedSaleRegistrationBrowseViewItemCount();

	/**
	 * @return expected item count for the sale registration force validation
	 */
	Integer getExpectedSaleRegistrationForceValidationItemCount();

	/**
	 * @return commission number.
	 */
	String getCommissionNumber();

	/**
	 * @return commission year.
	 */
	Integer getCommissionYear();

	/**
	 * @return Vin.
	 */
	String getVin();


	/**
	 * @return expected exceptions.
	 */
	BCiSaleRegistrationExpectedExceptions getExpectedExceptions();

	/**
	 * @return sale rating car brand filter.
	 */
	BCnSaleRatingCarBrandFilter getSaleRatingCarBrandFilter();

}
