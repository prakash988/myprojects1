package com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.kamdistrict.BCiKamDistrictItemOTO;

/**
 * <p>
 * Title: {@link BCiKamDistrictBrowseViewOTO}
 * </p>
 * <p>
 * Description: KAM district browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2020 16:45
 */
@PlTO
public interface BCiKamDistrictBrowseViewOTO extends BCiBaseDataListOTO<BCiKamDistrictItemOTO> {

	/**
	 * Indicates whether a new kam district can be created or not
	 *
	 * @return permission level for the kam district creation
	 */
	BCnPermissionLevel getKamDistrictCreationPermissionLevel();

	/**
	 * Indicates whether a list of kam districts can be exported
	 *
	 * @return permission level for the kam district list exporting
	 */
	BCnPermissionLevel getKamDistrictListExportPermissionLevel();
}
