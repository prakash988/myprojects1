package com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractCarModelBonusReportDataOTO}
 * </p>
 * <p>
 * Description: Customer contract car model bonus report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @date 16. 9. 2015 10:30:48
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerContractCarModelBonusReportDataOTO extends BCiCustomerContractCarModelBonusOTO {

	/**
	 * @return the string discount value
	 */
	String getDiscountValue();

}
