package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;

/**
 * <p>
 * Title: {@link BCiPlanningSheetKeyValueOTO}
 * </p>
 * <p>
 * Description: The planning sheet key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 18.05.2023 14:10
 */
@PlTO
public interface BCiPlanningSheetKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the data source type
	 */
	BCnDataSourceType getDataSourceType();

}
