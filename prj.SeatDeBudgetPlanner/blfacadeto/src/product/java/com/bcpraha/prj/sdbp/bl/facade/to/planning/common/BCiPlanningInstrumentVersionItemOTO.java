package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanningInstrumentVersionItemOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.08.2021 11:44
 */
@PlTO
public interface BCiPlanningInstrumentVersionItemOTO {

	/**
	 * Gets version comment
	 *
	 * @return version comment
	 */
	String getVersionComment();

	/**
	 * Indicates if the version is final or not
	 *
	 * @return <code>true</code> if the version is final
	 */
	boolean isFinal();
}
