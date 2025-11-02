package com.bcpraha.prj.hdsm.common.to.planer.detail;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.scheduler.BCiGroupDataOTO;
import com.bcpraha.common.common.scheduler.BCiResourceOTO;

/**
 * <p>
 * Title: {@link BCiPlanerUebersichtGroupDataOTO}
 * </p>
 * <p>
 * Description: Transfer object representing Uebersicht sub tab in LW planer detail.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/12/2019 9:34 AM
 */
@PlTO
public interface BCiPlanerUebersichtGroupDataOTO extends BCiGroupDataOTO {

	/**
	 * @return data for Stichtagsmessung row from LW planer detail table.
	 */
	BCiResourceOTO getStichtagsmessung();

	/**
	 * @return data for Aktuelle Messung Gesamt row from LW planer detail table.
	 */
	BCiPlanerUebersichtResourceOTO getAktuelleMessungGesamt();

}
