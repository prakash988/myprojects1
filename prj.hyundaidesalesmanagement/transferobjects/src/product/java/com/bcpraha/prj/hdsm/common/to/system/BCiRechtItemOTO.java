package com.bcpraha.prj.hdsm.common.to.system;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiRechtItemOTO}
 * </p>
 * <p>
 * Description: Structure of output transfer object fields necessary to describe (Rechte)
 * permissions to a system component of functionality.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/8/2019 10:09 AM
 */
@PlTO
public interface BCiRechtItemOTO extends BCiOutputDataObject {

	/**
	 * @return the (Recht) permission level
	 */
	BCnPermissionLevel getPermissionLevel();

}
