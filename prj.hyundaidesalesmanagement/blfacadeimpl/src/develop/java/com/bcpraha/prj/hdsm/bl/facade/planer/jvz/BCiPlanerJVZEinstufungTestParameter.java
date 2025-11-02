package com.bcpraha.prj.hdsm.bl.facade.planer.jvz;

/**
 * <p>
 * Title: {@link BCiPlanerJVZEinstufungTestParameter}
 * </p>
 * <p>
 * Description: JVZ einstufung test parameter for JVZ einstufung and JVZ einstufung history
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/22/2019 11:06 AM
 */
public interface BCiPlanerJVZEinstufungTestParameter {

	/**
	 * Gets jahr
	 *
	 * @return jahr
	 */
	Integer getJahr();

	/**
	 * Gets JVZ Einstufung LW
	 *
	 * @return JVZ einstufung LW parameter
	 */
	Integer getJvzEinstufungLw();

	/**
	 * Gets JVZ Einstufung VFW
	 *
	 * @return JVZ einstufung VFW parameter
	 */
	Integer getJvzEinstufungVfw();

	/**
	 * Gets JVZ Einstufung VB
	 *
	 * @return JVZ einstufung VB parameter
	 */
	Integer getJvzEinstufungVb();

	/**
	 * Gets JVZ einstufung begruendung
	 *
	 * @return JVZ einstufung begruendung
	 */
	String getBegruendung();

	/**
	 * Gets expected JVZ history count before insert
	 *
	 * @return JVZ expected JVZ history count before insert
	 */
	int getExpectedJVZEinstufungHistoryCountBeforeInsert();

	/**
	 * Gets expected JVZ history count before insert
	 *
	 * @return JVZ expected JVZ history count before insert
	 */
	int getExpectedJVZEinstufungHistoryCountAfterInsert();

}
