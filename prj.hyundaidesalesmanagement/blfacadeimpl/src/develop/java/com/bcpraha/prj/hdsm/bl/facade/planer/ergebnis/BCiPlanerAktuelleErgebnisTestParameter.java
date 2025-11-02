package com.bcpraha.prj.hdsm.bl.facade.planer.ergebnis;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerBenutzerTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerDetailTestParameter;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;

/**
 * <p>
 * Title: {@link BCiPlanerAktuelleErgebnisTestParameter}
 * </p>
 * <p>
 * Description: Planer aktuelle ergebnis test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/29/2019 9:40 AM
 */
public interface BCiPlanerAktuelleErgebnisTestParameter extends BCiCommonTestParameter {

	/**
	 * @return User test parameter
	 */
	BCiPlanerBenutzerTestParameter getPlanerBenutzerTestParameter();

	/**
	 * @return LW-Planer detail test parameter
	 */
	BCiPlanerDetailTestParameter getPlanerTestParameter();

	/**
	 * @return test datum
	 */
	Date getTestDatum();

	/**
	 * @return get correct datum for which resources should be available
	 */
	Date getCorrectStichtagDatum();

	/**
	 * @return get wrong datum for which resources should be available
	 */
	Date getWrongStichtagDatum();

	/**
	 * @return aktuelle ergebnis EO
	 */
	BCcPlanerAktuellesErgebnisEO getAktuelleErgebnisEO();

	/**
	 * @return anzahl rot after update
	 */
	Integer getAnzahlRotAfterUpdate();
}
