package com.bcpraha.prj.hdsm.bl.facade.planer.ergebnis;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerBenutzerTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerDetailTestParameter;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;

/**
 * <p>
 * Title: {@link BCcPlanerAktuelleErgebnisTestParameter}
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
 * @date 3/29/2019 9:54 AM
 */
public class BCcPlanerAktuelleErgebnisTestParameter extends BCcCommonTestParameter implements BCiPlanerAktuelleErgebnisTestParameter {

	/**
	 * LW-Planer benutzer test parameter
	 */
	private BCiPlanerBenutzerTestParameter planerBenutzerTestParameter;

	/**
	 * LW-Planer detail test parameter
	 */
	private BCiPlanerDetailTestParameter planerDetailTestParameter;

	/**
	 * Aktuelle ergebnis EO
	 */
	private BCcPlanerAktuellesErgebnisEO aktuellesErgebnisEO;

	/**
	 * Date for testing
	 */
	private Date datum;

	/**
	 * Correct stichtag datum datum for testing
	 */
	private Date correctStichtagDatum;

	/**
	 * Wrong stichtag datum datum for testing
	 */
	private Date wrongStichtagDatum;

	/**
	 * Anzahl rot after update
	 */
	private Integer anzahlRotAfterUpdate;

	/**
	 * Constructs {@link BCcPlanerAktuelleErgebnisTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aPlanerBenutzerTestParameter LW-Planer benutzer test parameter
	 * @param aPlanerDetailTestParameter LW-Planer detail test parameter
	 */
	public BCcPlanerAktuelleErgebnisTestParameter(
			BCiBenutzerTestParameter aUserTestParameter,
			BCiPlanerBenutzerTestParameter aPlanerBenutzerTestParameter,
			BCiPlanerDetailTestParameter aPlanerDetailTestParameter,
			BCcPlanerAktuellesErgebnisEO aAktuellesErgebnisEO,
			Integer aAnzahlRotAfterUpdate,
			Date aDatum,
			Date aCorrectStichtagDatum,
			Date aWrongStichtagDatum) {
		super(aUserTestParameter);
		planerBenutzerTestParameter = aPlanerBenutzerTestParameter;
		planerDetailTestParameter = aPlanerDetailTestParameter;
		aktuellesErgebnisEO = aAktuellesErgebnisEO;
		anzahlRotAfterUpdate = aAnzahlRotAfterUpdate;
		datum = aDatum;
		correctStichtagDatum = aCorrectStichtagDatum;
		wrongStichtagDatum = aWrongStichtagDatum;
	}

	@Override
	public BCiPlanerBenutzerTestParameter getPlanerBenutzerTestParameter() {
		return planerBenutzerTestParameter;
	}

	@Override
	public BCiPlanerDetailTestParameter getPlanerTestParameter() {
		return planerDetailTestParameter;
	}

	@Override
	public Date getTestDatum() {
		return datum;
	}

	@Override
	public Date getCorrectStichtagDatum() {
		return correctStichtagDatum;
	}

	@Override
	public Date getWrongStichtagDatum() {
		return wrongStichtagDatum;
	}

	@Override
	public BCcPlanerAktuellesErgebnisEO getAktuelleErgebnisEO() {
		return aktuellesErgebnisEO;
	}

	@Override
	public Integer getAnzahlRotAfterUpdate() {
		return anzahlRotAfterUpdate;
	}

}
