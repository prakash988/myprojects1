package com.bcpraha.prj.hdsm.common.to.planer.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiAktuelleReportModellSetDataOTO}
 * </p>
 * <p>
 * Description: Aktuelle report data for LW/VFW report. Calculated for modell sets.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 9/24/2019 11:04 AM
 */
@BlTO
public interface BCiAktuelleReportModellSetDataOTO extends BCiOutputDataObject {

	/**
	 * @return Zusaetzlich zu  ersetzen for all modell set
	 */
	int getZusaetzlichZuErsetzenForAllModellSet();

	/**
	 * @return get haendler report state aktuelle list
	 */
	List<BCiHaendlerReportStateOTO> getAktuelleList();
}
