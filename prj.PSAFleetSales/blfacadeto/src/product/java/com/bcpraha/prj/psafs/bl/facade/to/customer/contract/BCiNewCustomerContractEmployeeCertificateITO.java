package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewCustomerContractEmployeeCertificateITO}
 * </p>
 * <p>
 * Description: New customer contract employee certificate ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 4. 12. 2015 7:41:33
 * @version $Rev$
 */
@PlTO
public interface BCiNewCustomerContractEmployeeCertificateITO extends BCiCustomerContractEmployeeCertificateITO {

	/**
	 * @return the number of certificates to be created
	 */
	@NotNull
	@Min(value = 1)
	Integer getEmployeeCertificateCount();

}
