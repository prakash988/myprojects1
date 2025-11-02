package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolRequestSolicitationCarPoolTotalCountDataOTO}
 * </p>
 * <p>
 * Description: Protocol request solicitation car pool total count data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.10.2023 16:14
 */
@PlTO
public interface BCiProtocolRequestSolicitationCarPoolTotalCountDataOTO extends BCiOutputDataObject {

	/**
	 * @return original car pool total count
	 */
	Integer getOriginalCarPoolTotalCount();

	/**
	 * @return car pool total count
	 */
	Integer getCarPoolTotalCount();

	/**
	 * @return protocol request solicitation car pool total count modification permission level
	 */
	BCnPermissionLevel getProtocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel();

}
