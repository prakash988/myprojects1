package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemDataExportStatisticsItemOTO}
 * </p>
 * <p>
 * Description: External system data export statistics item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.06.2022 9:53
 */
@PlTO
public interface BCiExternalSystemDataExportStatisticsItemOTO extends BCiOutputDataObject {

	/**
	 * @return export data type
	 */
	@NotNull
	BCnExternalSystemExportType getExportType();

	/**
	 * @return is export needed
	 */
	boolean isExportRequired();

	/**
	 * @return item list
	 */
	@Valid
	List<BCiExternalSystemDataExportInfoOTO> getExternalSystemDataExportInfoList();

}
