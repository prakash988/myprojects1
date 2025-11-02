package com.bcpraha.prj.hdsm.bl.facade.planer.ergebnis;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcPlanerBenutzerTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcPlanerDetailTestParameter;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;

/**
 * <p>
 * Title: {@link BCsAktuelleErgebnisTestProvider}
 * </p>
 * <p>
 * Description: Aktuelle ergebnis data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/2/2019 7:47 PM
 */
public final class BCsAktuelleErgebnisTestProvider {
	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		Date today = new Date();

		//Long idHaendler = 1008L;
		Long idHaendler = 12100L;

		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

		BCcPlanerAktuellesErgebnisEO planerAktuellesErgebnisEO = new BCcPlanerAktuellesErgebnisEO();
		planerAktuellesErgebnisEO.setIdHaendler(idHaendler);
		planerAktuellesErgebnisEO.setAnzahlGewertet(2);
		planerAktuellesErgebnisEO.setAnzahlGewertetOhneKarenz(3);
		planerAktuellesErgebnisEO.setAnzahlGrau(1);
		planerAktuellesErgebnisEO.setAnzahlRot(0);
		planerAktuellesErgebnisEO.setDatum(today);
		planerAktuellesErgebnisEO.setNutzungTyp(BCnModellSetGruppe.LW.getName());

		try {
			parameterBag.add(new BCcPlanerAktuelleErgebnisTestParameter(
					BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
					new BCcPlanerBenutzerTestParameter(BCsFacadeTestUtils.createUserId(1L), idHaendler, Arrays.asList(BCnBenutzerRolle.SYS_ADM), 2),
					new BCcPlanerDetailTestParameter(2019, 11008),
					planerAktuellesErgebnisEO,
					5,
					today,
					dateFormat.parse("2019-04-15"),
					dateFormat.parse("2019-04-14"))
			);
		} catch (Exception e) {
			// Return empty parameter bag
		}
		return parameterBag.getData();
	}
}
