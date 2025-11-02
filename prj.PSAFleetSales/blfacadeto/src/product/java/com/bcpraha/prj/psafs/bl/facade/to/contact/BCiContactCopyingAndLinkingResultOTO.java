package com.bcpraha.prj.psafs.bl.facade.to.contact;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;

/**
 * <p>Title: {@link BCiContactCopyingAndLinkingResultOTO}</p>
 * <p>Description: The contact copying and linking result OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 30. 7. 2014 15:34:57
 * @version $Rev$
 *
 */
@PlTO
public interface BCiContactCopyingAndLinkingResultOTO extends BCiOutputDataObject {

	/**
	 * @return link to the contact data of the other mandant
	 */
	@Valid
	BCiOtherMandantDataLinksOTO<BCiContactInfoOTO> getOtherMandantContactLinks();
	
}
