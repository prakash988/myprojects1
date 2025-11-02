package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupCarModelGridConfigurationOTO}
 * </p>
 * <p>
 * Description: Scoring group car model grid configuration OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2023 10:49
 */
@PlTO
public interface BCiScoringGroupCarModelGridConfigurationOTO extends BCiGridConfigurationOTO {

	/**
	 * @return field definition list
	 */
	List<BCiGridFieldDefinitionOTO> getFieldDefinitionList();

}
