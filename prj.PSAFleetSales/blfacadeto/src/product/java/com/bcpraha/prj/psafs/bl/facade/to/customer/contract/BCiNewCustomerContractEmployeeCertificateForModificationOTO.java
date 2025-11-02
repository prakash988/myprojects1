package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewCustomerContractEmployeeCertificateForModificationOTO}
 * </p>
 * <p>
 * Description: The new customer contract employee certificate for modification OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 4. 12. 2015 11:47:29
 * @version $Rev: $
 */
@PlTO
public interface BCiNewCustomerContractEmployeeCertificateForModificationOTO extends BCiOutputDataObject {

	/**
	 * @return the number of maximal employee certificates that can be created (including already created ones)
	 */
	@Nullable(true)
	Integer getMaximalEmployCertificateCount();

	/**
	 * @return the number of already created employee certificates 
	 */
	@Nullable(true)
	Integer getCurrentEmployCertificateCount();

}
