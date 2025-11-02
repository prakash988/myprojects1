package com.bcpraha.prj.psafs.bl.facade.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserManualType;

/**
 * <p>
 * Title: {@link BCiUserManualInfoOTO}
 * </p>
 * <p>
 * Description: The user manual info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 11. 1. 2016 12:50:41
 * @version $Rev$
 */
@PlTO
public interface BCiUserManualInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the type of the user manual
	 */
	BCnUserManualType getUserManualType();

}
