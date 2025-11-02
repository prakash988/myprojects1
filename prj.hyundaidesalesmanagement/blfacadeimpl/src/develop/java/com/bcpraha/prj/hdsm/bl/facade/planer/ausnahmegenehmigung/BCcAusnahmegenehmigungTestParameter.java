package com.bcpraha.prj.hdsm.bl.facade.planer.ausnahmegenehmigung;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;

/**
 * <p>
 * Title: {@link BCcAusnahmegenehmigungTestParameter}
 * </p>
 * <p>
 * Description: Ausnahmegenehmigung test parameter class
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 05/03/2019 15:36
 */
public class BCcAusnahmegenehmigungTestParameter implements  BCiAusnahmegenehmigungTestParameter {

	private final Long idAusnahmegenehmigung;
	private final Long idHaendler;
	private final Long idStichtagPeriode;
	private final BCnAusnahmegenehmigungType ausnahmegenehmigungType;
	private final Long idModellSet;
	private final Date modellSetDatumVon;
	private final Date modellSetDatumBis;
	private final Integer modellSetAnzahlFahrzeuge;
	private final String begruendung;
	private final Long idStichtagmessungVon;
	private final Long idStichtagmessungBis;
	private final Long idStichtagmessungInclude;
	private final Date year;

	public BCcAusnahmegenehmigungTestParameter(
			Long aIdAusnahmegenehmigung,
			Long aIdHaendler,
			Long aIdStichtagPeriode,
			BCnAusnahmegenehmigungType aAusnahmegenehmigungType,
			Long aIdModellSet,
			Date aModellSetDatumVon,
			Date aModellSetDatumBis,
			Integer aModellSetAnzahlFahrzeuge,
			String aBegruendung,
			Long aIdStichtagmessungVon,
			Long aIdStichtagmessungBis,
			Long aIdStichtagmessungInclude,
			Date aYear) {

		idAusnahmegenehmigung = aIdAusnahmegenehmigung;
		idHaendler = aIdHaendler;
		idStichtagPeriode = aIdStichtagPeriode;
		ausnahmegenehmigungType = aAusnahmegenehmigungType;
		idModellSet = aIdModellSet;
		modellSetDatumVon = aModellSetDatumVon;
		modellSetDatumBis = aModellSetDatumBis;
		modellSetAnzahlFahrzeuge = aModellSetAnzahlFahrzeuge;
		begruendung = aBegruendung;
		idStichtagmessungVon = aIdStichtagmessungVon;
		idStichtagmessungBis = aIdStichtagmessungBis;
		idStichtagmessungInclude = aIdStichtagmessungInclude;
		year = aYear;
	}

	@Override
	public Long getIdAusnahmegenehmigung() {
		return idAusnahmegenehmigung;
	}

	@Override
	public Long getIdHaendler() {
		return idHaendler;
	}

	@Override
	public Long getIdPlanerStichtagPeriode() {
		return idStichtagPeriode;
	}

	@Override
	public BCnAusnahmegenehmigungType getAusnahmegenehmigungType() {
		return ausnahmegenehmigungType;
	}

	@Override
	public Long getIdModellSet() {
		return idModellSet;
	}

	@Override
	public Date getModellSetDatumVon() {
		return modellSetDatumVon;
	}

	@Override
	public Date getModellSetDatumBis() {
		return modellSetDatumBis;
	}

	@Override
	public Integer getModellSetAnzahlFahrzeuge() {
		return modellSetAnzahlFahrzeuge;
	}

	@Override
	public String getBegruendung() {
		return begruendung;
	}

	@Override
	public Long getIdStichtagmessungVon() {
		return idStichtagmessungVon;
	}

	@Override
	public Long getIdStichtagmessungBis() {
		return idStichtagmessungBis;
	}

	@Override
	public Long getIdStichtagmessungToInclude() {
		return idStichtagmessungInclude;
	}

	@Override
	public Date getYear() {
		return year;
	}

}
