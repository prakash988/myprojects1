package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryCreationResultOTO}
 * </p>
 * <p>
 * Description: Customer subsidiary creation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.04.2023 16:22
 */
@PlTO
public interface BCiCustomerSubsidiaryCreationResultOTO extends BCiOutputDataObject {

	/**
	 * @return customer relation id
	 */
	BCcDataId getCustomerRelationId();

	/**
	 * @return true if it is possible to reuse customer payment terms
	 */
	boolean isPossibleToReuseCustomerPaymentTerm();

}
