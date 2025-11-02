package com.bcpraha.prj.psafs.bl.facade.to.common;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiModificationResultOTO}
 * </p>
 * <p>
 * Description: Common modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 6.12.2020 22:15:00
 */
@PlTO
public interface BCiModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return message
	 */
	BCiMessageOTO getMessage();
}
