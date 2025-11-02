package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiExternalSystemDataExportStatisticsOTO}
 * </p>
 * <p>
 * Description: Exterbak system data export statistics OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.06.2022 16:33
 */
@PlTO
public interface BCiExternalSystemDataExportStatisticsOTO extends BCiOutputDataObject {

	/**
	 * @return external system data export info list
	 */
	@Valid
	List<BCiExternalSystemDataExportStatisticsItemOTO> getStatisticsItemList();

	/**
	 * @return permission level for scheduling the external export
	 */
	BCnPermissionLevel getScheduleExternalSystemDataExportPermissionLevel();

}
