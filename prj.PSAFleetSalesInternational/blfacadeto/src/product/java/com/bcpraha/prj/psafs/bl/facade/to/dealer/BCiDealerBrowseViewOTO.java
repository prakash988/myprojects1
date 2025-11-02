package com.bcpraha.prj.psafs.bl.facade.to.dealer;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;

/**
 * <p>
 * Title: {@link BCiDealerBrowseViewOTO}
 * </p>
 * <p>
 * Description: Dealer browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 11.2.2013 14:04:34
 */
@PlTO
public interface BCiDealerBrowseViewOTO extends BCiBaseDataListOTO<BCiDealerItemOTO> {

	/**
	 * @return permission level for dealer list export
	 */
	BCnPermissionLevel getDealerListExportPermissionLevel();
}
