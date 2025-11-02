package com.bcpraha.prj.psafs.bl.facade.to.contact;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;

/**
 * <p>
 * Title: {@link BCiContactDataCopyingAndLinkingResultOTO}
 * </p>
 * <p>
 * Description: The contact data copying and linking result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 3. 2. 2016 12:10:23
 */
@PlTO
public interface BCiContactDataCopyingAndLinkingResultOTO extends BCiOutputDataObject {

	/**
	 * @return link to the contact data of the other mandant
	 */
	@Valid
	BCiOtherMandantDataLinksOTO<BCiContactInfoOTO> getOtherMandantContactLinks();

}
