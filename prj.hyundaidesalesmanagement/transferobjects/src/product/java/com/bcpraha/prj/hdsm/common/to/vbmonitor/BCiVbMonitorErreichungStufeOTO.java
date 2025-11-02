package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVbMonitorErreichungStufeOTO}
 * </p>
 * <p>
 * Description: OTO object represent table
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 13.08 15:33:04
 */
@PlTO
public interface BCiVbMonitorErreichungStufeOTO extends BCiOutputDataObject {

	/**
	 * Get list of Erreichung stufe columns
	 *
	 * @return List of Erreichung stufe columns
	 */
	List<BCiVbMonitorErreichungStufeColumnOTO> getVbMonitorErreichungStufeColumnList();

}
