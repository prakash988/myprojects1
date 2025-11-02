package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelAttributeCellValueOTO}
 * </p>
 * <p>
 * Description: Car model attribute cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.06.2018 11:06
 */
@PlTO
public interface BCiCarModelAttributeCellValueOTO extends BCiOutputDataObject {

	/**
	 * @return value
	 */
	String getValue();

	/**
	 * @return is included
	 */
	boolean isIncluded();

}
