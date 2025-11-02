package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiExternalCarItemOTO;

/**
 * <p>
 * Title: {@link BCiExternalCarBrowseViewOTO}
 * </p>
 * <p>
 * Description: External car browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/25/2019 6:31 AM
 */
@PlTO
public interface BCiExternalCarBrowseViewOTO extends BCiBaseDataListOTO<BCiExternalCarItemOTO> {
	/* Action permissions */

	/**
	 * Indicates whether a external car list can be exported
	 *
	 * @return permission level for the external car list export
	 */
	BCnPermissionLevel getExternalCarListExportPermissionLevel();
}
