package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;

/**
 * <p>
 * Title: {@link BCiDealerDetailOTO}
 * </p>
 * <p>
 * Description: Dealer detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 14.2.2013 9:43:24
 * @version $Rev$
 */

@PlTO
public interface BCiDealerDetailOTO extends BCiDealerInfoOTO, BCiVersionable {

	/**
	 * @return link to the dealer data of the other mandant
	 */
	@Valid
	BCiOtherMandantDataLinksOTO<BCiDealerInfoOTO> getOtherMandantDealerLinks();

	/* Action securities */

	/**
	 * Indicates whether "dealer" can be modified or not
	 * 
	 * @return permission level for the "dealer" modification
	 */
	BCnPermissionLevel getDealerModificationPermissionLevel();

	/**
	 * @return permission level for accessing dealer contact list
	 */
	BCnPermissionLevel getViewDealerContactListPermissionLevel();

	/**
	 * @return permission level for accessing dealer person list
	 */
	BCnPermissionLevel getViewDealerPersonListPermissionLevel();

	/**
	 * @return permission level for accessing dealer person list
	 */
	BCnPermissionLevel getViewDealerDocumentListPermissionLevel();

	/**
	 * @return permission level for accessing dealer care data
	 */
	BCnPermissionLevel getViewDealerCareDataPermissionLevel();

}
