package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;

/**
 * <p>Title: {@link BCiCustomerCopyingAndLinkingResultOTO}</p>
 * <p>Description: The customer copying and linking result OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 30. 7. 2014 15:34:57
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCustomerCopyingAndLinkingResultOTO extends BCiOutputDataObject {

	/**
	 * @return links to the customer data of the other mandants
	 */
	@Valid
	BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> getOtherMandantCustomerLinks();
	
}
