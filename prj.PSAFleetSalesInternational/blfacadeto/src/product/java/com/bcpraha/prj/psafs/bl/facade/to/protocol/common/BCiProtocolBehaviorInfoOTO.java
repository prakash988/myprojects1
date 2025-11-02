package com.bcpraha.prj.psafs.bl.facade.to.protocol.common;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;

/**
 * <p>
 * Title: {@link BCiProtocolBehaviorInfoOTO}
 * </p>
 * <p>
 * Description: protocol behavior info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/22/2020 10:16 AM
 */
@PlTO
@BlTO
public interface BCiProtocolBehaviorInfoOTO extends BCiOutputDataObject {

	/**
	 * @return car model set type
	 */
	BCnProtocolCarModelSetType getCarModelSetType();

	/**
	 * @return protocol creation strategy
	 */
	BCnProtocolCreationStrategy getProtocolCreationStrategy();

	/**
	 * @return is imported car model supported
	 */
	boolean isImportedCarModelSupported();

	/**
	 * @return is custom car model supported
	 */
	boolean isCustomCarModelSupported();

	/**
	 * @return is car count required
	 */
	boolean isCarCountRequired();

}
