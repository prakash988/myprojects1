package com.bcpraha.prj.hdsm.bl.core.haendler;

import java.util.List;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungEO;

/**
 * <p>
 * Title: {@link BCiHaendlerBasicInfoData}
 * </p>
 * <p>
 * Description: Haendler Basic info data interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/19/2019 1:36 PM
 */
public interface BCiHaendlerBasicInfoData {

	/**
	 * @return Jahr for which it is requested to calculate basic info
	 */
	Integer getJahr();

	/**
	 * @return the jvzViewHistoryPermissionLevel
	 */
	BCnPermissionLevel getJvzViewHistoryPermissionLevel();

	/**
	 * @return the aHaendlerEO
	 */
	BCcHaendlerEO getHaendlerEO();

	/**
	 * @return the haendlerGruppeEOList
	 */
	List<BCcHaendlerInHaendlerGruppeEO> getHaendlerGruppeEOList() ;

	/**
	 * @return the jvzHaendlerEO
	 */
	BCcHaendlerJvzEO getJvzHaendlerEO();

	/**
	 * @return the jvzEinstufungEO
	 */
   BCcHaendlerJvzEinstufungEO getJvzEinstufungEO();

	/**
	 * @return the hauptHaendler
	 */
	BCcHaendlerEO getHauptHaendler();

	/**
	 * @return if haendler has vertrag for elektro fahrzeuge then it returns a period, otherwise returns {@code null}
	 */
	BCiDatePeriod getElektroVertragPeriod();

	/**
 	 * @return flag whether PL should display symbol of Elektro Vertrag
	 */
	Boolean getElektroVertragSymbol();

	/**
	 * @return jvz pooling
	 */
	Integer getJvzPooling();
}
