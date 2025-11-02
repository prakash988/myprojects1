package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.Date;
import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcDatenverarbeitungTestParameter}
 * </p>
 * <p>
 * Description: Datenverarbeitung test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 4/11/2019 1:28 PM
 */
public class BCcDatenverarbeitungTestParameter extends BCcCommonTestParameter implements BCiDatenverarbeitungTestParameter {

	private final List<String> bestellungNummerList;

	private final List<Integer> haendlerNummerList;

	private final Date zulassungDatum;

	private final int jahr;

	private final String haendlerSapNummer;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 * @param aUserTestParameter user test parameter
	 * @param aJahr jahr
	 * @param aZulassungDatum bestellung datum
	 * @param aHaendlerSapNummer sap nummer for haendler vertrag tests
	 */
	public BCcDatenverarbeitungTestParameter(
			BCiBenutzerTestParameter aUserTestParameter,
			List<String> aBestellungNummerList,
			List<Integer> aHaendlerNummerList,
			int aJahr,
			Date aZulassungDatum, String aHaendlerSapNummer) {
		super(aUserTestParameter);
		bestellungNummerList = aBestellungNummerList;
		haendlerNummerList = aHaendlerNummerList;
		jahr = aJahr;
		zulassungDatum = aZulassungDatum;
		haendlerSapNummer = aHaendlerSapNummer;
	}

	@Override
	public List<String> getBestellungNummerList() {
		return bestellungNummerList;
	}

	@Override
	public Date getZulassungDatumToUpdate() {
		return zulassungDatum;
	}

	@Override
	public List<Integer> getHaendlerNummerList() {
		return haendlerNummerList;
	}

	@Override
	public int getJahr() {
		return jahr;
	}

	@Override
	public String getHaendlerSapNummer() {
		return haendlerSapNummer;
	}
}
