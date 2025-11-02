package com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel;

import com.bcpraha.common.common.datalist.BCiSummarizableDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCarModelVersionAssignmentBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol common car model version browse view OTO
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
public interface BCiCarModelVersionAssignmentBrowseViewOTO extends BCiSummarizableDataListOTO<BCiCarModelVersionAssignmentItemOTO> {

	/**
	 * @return the permission level for the car model version list exporting
	 */
	BCnPermissionLevel getCarModelVersionListExportPermissionLevel();

}
