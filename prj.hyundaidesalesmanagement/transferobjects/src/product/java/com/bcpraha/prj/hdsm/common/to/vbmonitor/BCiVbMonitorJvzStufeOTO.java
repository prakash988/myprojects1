package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiVbMonitorJvzStufeOTO}
 * </p>
 * <p>
 * Description: JVZ Stufe OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/14/2019 10:53 AM
 */
@PlTO
public interface BCiVbMonitorJvzStufeOTO extends BCiOutputDataObject {

	/**
	 * @return List of jvz Stufe
	 */
	List<BCiVbMonitorJvzStufeRowOTO> getVbMonitorJvzStufe();

}
