package com.bcpraha.prj.hdsm.common.to.haendler;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiModifyJvzITO}
 * </p>
 * <p>
 * Description: Modify JVZ ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/20/2019 11:02 AM
 */
@PlTO
public interface BCiModifyJvzITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * Gets benutzer id
	 *
	 * @return benutzer id
	 */
	Long getIdBenutzer();

	/**
	 * Gets id haendler
	 *
	 * @return id haendler
	 */
	Long getIdHaendler();

	/**
	 * Gets JVZ einstufung LW
	 *
	 * @return JVZ einstufung LW
	 */
	Long getJvzEinstufungLw();

	/**
	 * Gets JVZ einstufung VFW
	 *
	 * @return JVZ einstufung VFW
	 */
	Long getJvzEinstufungVfw();

	/**
	 * Gets JVZ einstufung VB
	 *
	 * @return JVZ einstufung VB
	 */
	Long getJvzEinstufungVb();

	/**
	 * Gets JVZ jahr
	 *
	 * @return JVZ jahr
	 */
	Integer getJahr();

	/**
	 * Gets Begründung
	 *
	 * @return begründung
	 */
	String getBegruendung();

}
