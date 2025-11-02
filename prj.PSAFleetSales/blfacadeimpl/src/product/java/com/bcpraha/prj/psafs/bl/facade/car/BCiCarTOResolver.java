package com.bcpraha.prj.psafs.bl.facade.car;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiRetailCarOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCnRetailCarOverviewType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelAttributeEO;

/**
 * <p>
 * Title: {@link BCiCarTOResolver}
 * </p>
 * <p>
 * Description: Car TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 675 $
 * @date 28.2.2014 14:44:54
 */
public interface BCiCarTOResolver {

	/**
	 * Gets retail car overview
	 *
	 * @param aSessionUser Session user
	 * @param aOverviewType Type of the retail car overview
	 * @param aMandantId Identifier of the mandant
	 * @param aRegionId Identifier of the sales area
	 * @param aDealerId Identifier of the dealer
	 * @return retail car overview
	 */
	BCiRetailCarOverviewOTO getRetailCarOverview(
			BCiSessionUser aSessionUser,
			BCnRetailCarOverviewType aOverviewType,
			BCcDataId aMandantId,
			BCcDataId aRegionId,
			BCcDataId aDealerId);

	/**
	 * Gets car statistic periods for the given mandant
	 *
	 * @param aSessionUser Session user
	 * @param aMandantId Identifier of the mandant
	 * @return the car statistic periods
	 */
	BCiCarStatisticPeriods getCarStatisticPeriods(BCiSessionUser aSessionUser, BCcDataId aMandantId);

	/**
	 * Resolves the data for the car bonus application report
	 *
	 * @param aSessionUser Session user
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @return the data for the car bonus application report
	 */
	BCiCarBonusApplicationReportDataOTO resolveCarBonusApplicationReportData(BCiSessionUser aSessionUser, BCcDataId aCarBonusApplicationId);

	/**
	 * Resolve car model attribute data
	 *
	 * @param aCarLineId Identifier of the car line
	 * @param aCarModelAttributeEO car model attribute data
	 * @return car model attribute data
	 */
	BCiCarModelAttributeData resolveCarModelAttributeData(
			BCcDataId aCarLineId,
			BCcCarModelAttributeEO aCarModelAttributeEO);

	/**
	 * Resolves external car model attribute
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCarLineId Identifier of the car line
	 * @param aCarModelAttributeType car model attribute type
	 * @param aAttributeCode attribute code
	 * @return external car model attribute
	 */
	BCiExternalCarModelAttributeEO resolveExternalCarModelAttribute(
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			BCnCarModelAttributeType aCarModelAttributeType,
			String aAttributeCode);

	/**
	 * Gets available car
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aSearchPattern the search pattern
	 * @return the available car lines
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarLineList(BCcDataId aMandantId, String aSearchPattern);

	/**
	 * Gets available car model attribute vale list
	 *
	 * @param aCarModelAttributeType car model attribute type
	 * @param aMandantId Identifier of the mandant
	 * @param aCarLineId Identifier of the car line
	 * @param aSearchPattern the search pattern
	 * @return available car model attribute value list
	 */
	List<BCiKeyValueOTO<String, String>> getAvailableCarModelAttributeValueList(
			BCcDataId aMandantId,
			BCnCarModelAttributeType aCarModelAttributeType,
			BCcDataId aCarLineId,
			String aSearchPattern);

	interface BCiCarStatisticPeriods {

		/**
		 * @return previous year
		 */
		Integer getPreviousYear();

		/**
		 * @return previous month
		 */
		Integer getPreviousMonth();

		/**
		 * @return current year
		 */
		Integer getCurrentYear();

		/**
		 * @return current month
		 */
		Integer getCurrentMonth();

		/**
		 * @return next year
		 */
		Integer getNextYear();

		/**
		 * @return next month
		 */
		Integer getNextMonth();

	}
}
