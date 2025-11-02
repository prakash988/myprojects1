package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationCarModelItemITO}
 * </p>
 * <p>
 * Description: protocol authorization car model template report data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/21/2021 1:09 PM
 */
public interface BCiProtocolAuthorizationCarModelItemITO extends BCiOutputDataObject {

	/**
	 * @return the protocol authorization car model id
	 */
	BCcDataId getProtocolAuthorizationCarModelId();

	/**
	 * @return the car model identification
	 */
	String getCarModelIdentification();

	/**
	 * @return the list with restriction values
	 */
	List<BCiProtocolAuthorizationRestrictionItemITO> getRestrictionValueList();
}
