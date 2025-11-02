package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;

/**
 * <p>
 * Title: {@link BCiCarModelVersionBrowseViewOTO}
 * </p>
 * <p>
 * Description: Car model version browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.11.2021 15:32
 */
@PlTO
public interface BCiCarModelVersionBrowseViewOTO extends BCiBaseDataListOTO<BCiCarModelVersionItemOTO> {

	/**
	 * @return the permission level for the car model option list exporting
	 */
	BCnPermissionLevel getCarModelVersionListExportPermissionLevel();

}
