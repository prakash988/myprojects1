package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemDataExportAwareOTO}
 * </p>
 * <p>
 * Description: External system data export aware OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.06.2022 16:28
 */
@PlTO
public interface BCiExternalSystemDataExportAwareOTO extends BCiOutputDataObject {

	/**
	 * @return external system data export statistics
	 */
	@Valid
	BCiExternalSystemDataExportStatisticsOTO getExternalSystemDataExportStatistics();

}
