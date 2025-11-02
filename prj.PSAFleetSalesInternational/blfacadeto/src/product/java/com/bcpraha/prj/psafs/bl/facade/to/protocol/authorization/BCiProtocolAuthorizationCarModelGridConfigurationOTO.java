package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationCarModelGridConfigurationOTO}
 * </p>
 * <p>
 * Description: The protocol authorization car model grid configuration OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.10.2021 22:24
 */
@PlTO
public interface BCiProtocolAuthorizationCarModelGridConfigurationOTO extends BCiGridConfigurationOTO {

	/**
	 * @return the dynamic field definition list
	 */
	List<BCiProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO> getPromoCodeGroupFieldDefinitionList();

}
