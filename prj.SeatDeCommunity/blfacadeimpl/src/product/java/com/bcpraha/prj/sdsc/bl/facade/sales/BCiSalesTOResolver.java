package com.bcpraha.prj.sdsc.bl.facade.sales;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemNotificationOTO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;

/**
 * <p>
 * Title: {@link BCiSalesTOResolver}
 * </p>
 * <p>
 * Description: Sales TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 14:19
 */
public interface BCiSalesTOResolver {

	/**
	 * Gets sales rating overview
	 *
	 * @param aSessionUser the session user
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aDistrictId the identifier of the district
	 * @param aRegionId the identifier of teh region
	 * @param aSalesRatingType the sales rating type
	 * @param aSalesRatingFilterType sales rating filter type
	 * @param aSaleRatingCarBrandFilter sales rating car brand filter
	 * @param aStartDate start date
	 * @param aEndDate end date
	 * @param aCurrentSaleCountResolver sale count resolver
	 * @param aComparableSaleCountResolver sale count resolver previous period.
	 * @return sales rating overview
	 */
	BCiSalesRatingOverviewOTO getSalesRatingOverview(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesmanGroupDefinitionId,
			BCcDataId aDistrictId,
			BCcDataId aRegionId,
			BCnSalesRatingType aSalesRatingType,
			BCnSalesRatingFilterType aSalesRatingFilterType,
			BCnSaleRatingCarBrandFilter aSaleRatingCarBrandFilter, Date aStartDate,
			Date aEndDate,
			BCiSalesRatingOverviewSaleCountResolver aCurrentSaleCountResolver,
			BCiSalesRatingOverviewSaleCountResolver aComparableSaleCountResolver);

	/**
	 * Gets sale registration statistics
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionList list of competition ids
	 * @param aSaleRegistrationId identifier of the sale registration
	 * @return sale registration statistics
	 */
	BCiSaleRegistrationStatisticsOTO getSaleRegistrationStatistics(
			BCiSessionUser aSessionUser,
			List<BCcCompetitionEO> aCompetitionList,
			BCcDataId aSaleRegistrationId);

	/**
	 * Appends notification for invalid sale registrations
	 *
	 * @param aSessionUser the identifier of the session user
	 * @param aSystemNotificationList system notification list
	 */
	void appendInvalidSaleRegistrationNotification(BCiSessionUser aSessionUser, List<BCiSystemNotificationOTO> aSystemNotificationList);

	@FunctionalInterface
	interface BCiSalesRatingOverviewSaleCountResolver {

		/**
		 * Calculates sale count for given time period
		 *
		 * @param aStartDate start date
		 * @param aEndDate end date
		 * @return sale count
		 */
		Long calculateSaleCount(Date aStartDate, Date aEndDate);

	}

}
