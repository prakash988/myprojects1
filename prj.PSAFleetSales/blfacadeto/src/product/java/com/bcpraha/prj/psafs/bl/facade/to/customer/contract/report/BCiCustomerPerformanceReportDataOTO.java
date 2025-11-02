package com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPerformanceItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerPerformanceReportDataOTO}
 * </p>
 * <p>
 * Description: Custome performance report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.12.2017 9:57
 */
public interface BCiCustomerPerformanceReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return report date
	 */
	Integer getReportYear();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets current year
	 *
	 * @return current year
	 */
	Integer getCurrentYear();

	/**
	 * Gets current quarter
	 *
	 * @return current quarter
	 */
	Integer getCurrentQuarter();

	/**
	 * @return customer performance list
	 */
	List<BCiCustomerPerformanceItemOTO> getCustomerPerformanceList();

	/**
	 * @return car bonus application list
	 */
	List<BCiCarBonusApplicationExternalCarItemOTO> getCarBonusApplicationExternalCarList();

}
