package com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerContractCarModelAdvertisingSubsidyReportDataOTO}
 * </p>
 * <p>
 * Description: The customer contract car model advertising subsidy report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 21. 10. 2015 10:02:04
 * @version $Rev$
 */
public interface BCiCustomerContractCarModelAdvertisingSubsidyReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return the name of the car model
	 */
	String getCarModelName();
	
	/**
	 * @return the advertising subsidy 
	 */
	BigDecimal getAdvertisingSubsidy();
	
}
