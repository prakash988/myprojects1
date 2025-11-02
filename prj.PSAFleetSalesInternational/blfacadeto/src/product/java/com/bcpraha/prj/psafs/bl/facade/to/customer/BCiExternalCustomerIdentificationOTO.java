package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiExternalCustomerIdentificationOTO}
 * </p>
 * <p>
 * Description: Information about the customer identification in an external system in the context of given mandant
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 4. 2. 2020 11:14:32
 * @version $Rev$
 */
@PlTO
public interface BCiExternalCustomerIdentificationOTO extends BCiOutputDataObject {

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
