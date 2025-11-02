package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiExternalCustomerIdentificationITO}
 * </p>
 * <p>
 * Description: external customer identification ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.04.2023 11:49
 */
@PlTO
public interface BCiExternalCustomerIdentificationITO extends BCiInputDataObject {

	/**
	 * @return the mandant
	 */
	@NotNull
	BCnMandant getMandant();

	/**
	 * @return the identification of the customer in the external system
	 */
	String getExternalCustomerIdent();
}
