package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerPerformanceReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformaceRelevantDataType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceCustomerType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceOverviewType;

/**
 * <p>
 * Title: {@link BCiCustomerPerformanceTOResolver}
 * </p>
 * <p>
 * Description: The customer performance TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 25. 11. 2016 9:24:06
 */
public interface BCiCustomerPerformanceTOResolver {

	/**
	 * Gets customer performance overview
	 *
	 * @param aSessionUser session user
	 * @param aMandantId mandant
	 * @param aCustomerPerformanceRelevantDataType customer performance relevant data type
	 * @param aCustomerPerformanceCustomerType customer performance customer type
	 * @param aCustomerPerformanceOverviewType overview type
	 * @param aSalesAreaResponsibleUserId Identifier of the sales area responsible user
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aCustomerClassificationId Identifier of the customer classsification
	 * @return customer performance overview
	 */
	BCiCustomerPerformanceOverviewOTO getCustomerPerformanceOverview(
			BCiSessionUser aSessionUser,
			BCcDataId aMandantId,
			BCnCustomerPerformaceRelevantDataType aCustomerPerformanceRelevantDataType,
			BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType,
			BCnCustomerPerformanceOverviewType aCustomerPerformanceOverviewType,
			BCcDataId aSalesAreaResponsibleUserId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractTypeId,
			BCcDataId aCustomerClassificationId);

	/**
	 * Resolves customer sales target list
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId Identifier of the customer
	 * @param aYear year
	 * @return customer sales target list
	 */
	List<BCiCustomerSalesTargetItemOTO> resolveCustomerSalesTargetList(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			Integer aYear);

	/**
	 * Calculates monthly customer sales targets
	 *
	 * @param aSessionUser session user
	 * @param aYearTarget year target
	 * @param aCustomerSalesTargetITO aCustomer sales target ITO
	 * @return calculated customer sales targets
	 */
	List<BCiCustomerSalesTargetItemOTO> calculateMonthlyCustomerSalesTargets(
			BCiSessionUser aSessionUser,
			Integer aYearTarget,
			BCiCustomerSalesTargetITO aCustomerSalesTargetITO);

	/**
	 * Gets customer performance report data
	 *
	 * @param aSessionUser session user
	 * @param aYear date
	 * @return customer performance report data
	 */
	BCiCustomerPerformanceReportDataOTO getCustomerPerformanceReportData(
			BCiSessionUser aSessionUser,
			Integer aYear);

}
