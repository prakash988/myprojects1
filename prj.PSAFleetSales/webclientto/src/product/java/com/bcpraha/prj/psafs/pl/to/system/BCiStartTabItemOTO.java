package com.bcpraha.prj.psafs.pl.to.system;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnModuleType;

/**
 * <p>
 * Title: {@link BCiStartTabItemOTO}
 * </p>
 * <p>
 * Description: Start tab item OTO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date Apr 19, 2016 2:30:24 PM
 * @version $Rev: 23 $
 */
@PlTO
public interface BCiStartTabItemOTO extends BCiOutputDataObject {

	/**
	 * @return module type
	 */
	BCnModuleType getModuleType();

	/**
	 * @return identification of this tab (ID for details, grid config code for browses)
	 */
	String getIdent();

	/**
	 * @return other optional params
	 */
	Map<String, String> getParams();
}
