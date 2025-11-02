package com.bcpraha.prj.psafs.bl.facade.to.customer.performance;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiCustomerPerformanceOverviewOTO}
 * </p>
 * <p>
 * Description: Customer performance overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14. 11. 2016 15:51:36
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerPerformanceOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return customer performance relevant data type
	 */
	BCnCustomerPerformaceRelevantDataType getCustomerPerformanceRelevantDataType();

	/**
	 * @return customer performance customer type
	 */
	BCnCustomerPerformanceCustomerType getCustomerPerformanceCustomerType();

	/**
	 * @return customer performance overview type
	 */
	BCnCustomerPerformanceOverviewType getCustomerPerformanceOverviewType();

	/**
	 * @return <code>not null</code> if {@link #getCustomerPerformanceOverviewType()} is set to
	 *         {@link BCnCustomerPerformanceOverviewType#KAM}, otherwise <code>null</code>
	 */
	BCiKeyValueOTO<BCcDataId, String> getSelectedSalesAreaResponsibleKamUser();

	/**
	 * @return <code>not null</code> if {@link #getCustomerPerformanceOverviewType()} is set to
	 *         {@link BCnCustomerPerformanceOverviewType#CUSTOMER}, otherwise <code>null</code>
	 */
	@Valid
	BCiCustomerKeyValueOTO getSelectedCustomer();

	/**
	 * @return <code>not null</code> if {@link #getCustomerPerformanceOverviewType()} is set to
	 *         {@link BCnCustomerPerformanceOverviewType#CUSTOMER_CONTRACT_TYPE}, otherwise
	 *         <code>null</code>
	 */
	BCiKeyValueOTO<BCcDataId, String> getSelectedCustomerContractType();

	/**
	 * @return chart value list
	 */
	@Valid
	List<BCiCustomerPerformanceChartValueOTO> getChartValueList();

	/**
	 * @return current quarter chart value list
	 */
	@Valid
	List<BCiCustomerPerformanceChartValueOTO> getQuarterChartValueList();

	/**
	 * @return current year chart value list
	 */
	@Valid
	List<BCiCustomerPerformanceChartValueOTO> getYearChartValueList();

}
