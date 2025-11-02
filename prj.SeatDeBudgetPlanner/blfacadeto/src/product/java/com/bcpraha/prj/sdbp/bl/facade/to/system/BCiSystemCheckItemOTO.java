package com.bcpraha.prj.sdbp.bl.facade.to.system;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiSystemCheckItemOTO}
 * </p>
 * <p>
 * Description: The system check item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.07.2022 21:57
 */
public interface BCiSystemCheckItemOTO extends BCiOutputDataObject {

	/**
	 * @return the system check type
	 */
	BCnSystemCheckType getSystemCheckType();

	/**
	 * @return state
	 */
	BCnSystemCheckState getState();

	/**
	 * @return value
	 */
	String getValue();

	/**
	 * @return comment
	 */
	String getComment();

}
