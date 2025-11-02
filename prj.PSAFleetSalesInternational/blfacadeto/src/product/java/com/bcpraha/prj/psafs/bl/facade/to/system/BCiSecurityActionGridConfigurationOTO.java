package com.bcpraha.prj.psafs.bl.facade.to.system;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;

/**
 * <p>
 * Title: {@link BCiSecurityActionGridConfigurationOTO}
 * </p>
 * <p>
 * Description: Security Action Grid Configuration OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18.04.2023 08:49
 */
@PlTO
public interface BCiSecurityActionGridConfigurationOTO extends BCiGridConfigurationOTO {

	/* HPTASK simon.kohout 17.07.2023 14:38 add BCiKeyValue<BCcDataId,String> getApplicationVersion() */

	/**
	 * @return List of GridFieldDefinition
	 */
	List<BCiGridFieldDefinitionOTO> getFieldDefinitionList();

}
