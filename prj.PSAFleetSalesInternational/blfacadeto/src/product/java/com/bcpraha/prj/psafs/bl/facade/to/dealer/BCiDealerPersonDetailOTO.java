package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiDealerPersonDetailOTO}
 * </p>
 * <p>
 * Description: Detail of the dealer person
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 6.6.2013 11:06:40
 * @version $Rev$
 */
@PlTO
public interface BCiDealerPersonDetailOTO extends BCiDealerPersonInfoOTO, BCiVersionable {

	/**
	 * Indicates whether dealer person can be modified or not
	 * 
	 * @return permission level for the dealer person modification
	 */
	BCnPermissionLevel getDealerPersonModificationPermissionLevel();
	
}
