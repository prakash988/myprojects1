package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupCarModelItemOTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupCarModelBrowseViewOTO}
 * </p>
 * <p>
 * Description: Scoring group car model browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2023 10:00
 */
@PlTO
public interface BCiScoringGroupCarModelBrowseViewOTO extends BCiBaseDataListOTO<BCiScoringGroupCarModelItemOTO> {

	/**
	 * @return reference date
	 */
	@NotNull
	Date getReferenceDate();

	/**
	 * @return the minimal reference date
	 */
	@NotNull
	Date getMinimalReferenceDate();

	/**
	 * @return the maximal reference date
	 */
	@NotNull
	Date getMaximalReferenceDate();

	/**
	 * @return the permission level for the scoring group car model list exporting
	 */
	BCnPermissionLevel getScoringGroupCarModelListExportPermissionLevel();

}
