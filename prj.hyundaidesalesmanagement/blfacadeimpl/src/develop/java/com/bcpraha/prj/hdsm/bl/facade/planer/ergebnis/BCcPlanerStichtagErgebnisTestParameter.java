package com.bcpraha.prj.hdsm.bl.facade.planer.ergebnis;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcPlanerStichtagErgebnisTestParameter}
 * </p>
 * <p>
 * Description: Planer Stichtag Ergebnis test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 6/3/2019 7:47 AM
 */
public class BCcPlanerStichtagErgebnisTestParameter extends BCcCommonTestParameter implements BCiPlanerStichtagErgebnisTestParameter {

	private Date stichtagDatum;

	private int jahr;

	private BCnModellSetGruppe modellSetGruppe;

	private Long stichtagPeriodId;

	private Long idHaendler;

	private boolean sindBasisBedingungenErfuellt;

	/**
	 * Constructor
	 *
	 * @param aUserTestParameter {@link BCiBenutzerTestParameter}
	 * @param aModellSetGruppe {@link BCnModellSetGruppe}
	 * @param aJahr Jahr
	 * @param aStichtagDatum Stichtag datum
	 * @param aStichtagPeriodId Id Stichtag Periode
	 * @param aIdHaendler Id Haendler
	 * @param aSindBasisBedingungenErfuellt Sind Basis Bedingung Erfuellt
	 */
	public BCcPlanerStichtagErgebnisTestParameter(
			BCiBenutzerTestParameter aUserTestParameter,
			Date aStichtagDatum,
			int aJahr,
			BCnModellSetGruppe aModellSetGruppe, Long aStichtagPeriodId, Long aIdHaendler, boolean aSindBasisBedingungenErfuellt) {
		super(aUserTestParameter);
		stichtagDatum = aStichtagDatum;
		jahr = aJahr;
		modellSetGruppe = aModellSetGruppe;
		stichtagPeriodId = aStichtagPeriodId;
		idHaendler = aIdHaendler;
		sindBasisBedingungenErfuellt = aSindBasisBedingungenErfuellt;
	}

	@Override
	public Date getStichtagDatum() {
		return stichtagDatum;
	}

	@Override
	public int getJahr() {
		return jahr;
	}

	@Override
	public BCnModellSetGruppe getModellSetGruppe() {
		return modellSetGruppe;
	}

	@Override
	public Long getStichtagPeriodeMessungId() {
		return stichtagPeriodId;
	}

	@Override
	public Long getIdHaendler() {
		return idHaendler;
	}

	@Override
	public boolean getSindBasisBedingungenErfuellt() {
		return sindBasisBedingungenErfuellt;
	}
}
