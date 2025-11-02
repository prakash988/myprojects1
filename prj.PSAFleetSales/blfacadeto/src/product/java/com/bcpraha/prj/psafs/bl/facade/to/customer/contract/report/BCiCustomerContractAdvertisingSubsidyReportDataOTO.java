package com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerContractAdvertisingSubsidyReportDataOTO}
 * </p>
 * <p>
 * Description: The customer contract advertising subsidy report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 21. 10. 2015 9:54:28
 * @version $Rev$
 */
public interface BCiCustomerContractAdvertisingSubsidyReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return the minimal number of applications for reaching the "step"
	 */
	Integer getApplicationFrom();

	/**
	 * @return the list of car models
	 */
	List<BCiCustomerContractCarModelAdvertisingSubsidyReportDataOTO> getCarModelList();

}
