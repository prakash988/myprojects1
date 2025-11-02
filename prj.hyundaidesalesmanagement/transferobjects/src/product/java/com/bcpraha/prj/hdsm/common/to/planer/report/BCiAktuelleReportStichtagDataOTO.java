package com.bcpraha.prj.hdsm.common.to.planer.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiAktuelleReportStichtagDataOTO}
 * </p>
 * <p>
 * Description: Aktuelle report data for LW/VFW report. Calculated for stichtags.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 9/24/2019 2:53 PM
 */
@BlTO
public interface BCiAktuelleReportStichtagDataOTO extends BCiOutputDataObject {

	/**
	 * @return Lagerwagen per stichtag data
	 */
	List<BCiHaendlerReportStateOTO> getLagerwagenPerStichtag();

	/**
	 * @return get anzahl monat erfuellt
	 */
	int getAnzahlMonatErfuellt();

	/**
	 * @return get anzahl monat nicht erfuellt
	 */
	int getAnzahlMonatNichtErfuellt();

	/**
	 * @return get mindestbestand
	 */
	int getMindestbestand();
}
