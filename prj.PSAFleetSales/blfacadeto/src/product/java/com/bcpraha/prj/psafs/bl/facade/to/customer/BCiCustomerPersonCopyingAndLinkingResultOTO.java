package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;

/**
 * <p>
 * Title: {@link BCiCustomerPersonCopyingAndLinkingResultOTO}
 * </p>
 * <p>
 * Description: The customer person copying and linking result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 1. 2. 2016 9:50:10
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerPersonCopyingAndLinkingResultOTO extends BCiOutputDataObject {

	/**
	 * @return link to the customer data of the other mandant
	 */
	@Valid
	BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> getOtherMandantCustomerLinks();

}
