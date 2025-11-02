package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;

/**
 * <p>
 * Title: {@link BCiDealerPersonBrowseViewOTO}
 * </p>
 * <p>
 * Description: Dealer person browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 5.6.2013 10:26:28
 */
@PlTO
public interface BCiDealerPersonBrowseViewOTO extends BCiBaseDataListOTO<BCiDealerPersonItemOTO> {


	/* Action securities */

	/**
	 * @return permission level for dealer persons modification
	 */
	BCnPermissionLevel getDealerPersonsModificationPermissionLevel();

	/**
	 * @return permission level for dealer person list export
	 */
	BCnPermissionLevel getDealerPersonListExportPermissionLevel();

}
