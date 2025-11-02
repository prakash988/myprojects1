package com.bcpraha.prj.hdsm.bl.facade.planer.ergebnis;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.BCiLwPlanerAktuelleErgebnisService;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;

/**
 * <p>
 * Title: {@link BCtcLwPlanerAktuelleErgebnisServiceTest}
 * </p>
 * <p>
 * Description: Testing of LW pre-calculation of Aktuelle Ergebnis (for Browse UC)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Ladislav Nagy
 * @date 05.04.2021 21:34
 */
public class BCtcLwPlanerAktuelleErgebnisServiceTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiLwPlanerAktuelleErgebnisService lwPlanerAktuelleErgebnisCore;

	private BCiPlanerAktuelleErgebnisTestParameter aktuelleErgebnisTestParameter;

	/**
	 * Constructs {@link BCtcLwPlanerAktuelleErgebnisServiceTest}
	 *
	 * @param aAktuelleErgebnisTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsAktuelleErgebnisTestProvider.class)
	public BCtcLwPlanerAktuelleErgebnisServiceTest(BCiPlanerAktuelleErgebnisTestParameter aAktuelleErgebnisTestParameter) {
		super();
		aktuelleErgebnisTestParameter = aAktuelleErgebnisTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return aktuelleErgebnisTestParameter;
	}

	/**
	 * Test calculation of aktuelle ergebnis for one Haendler.
	 */
	@Test
	public void testCalculationOfLwPlanerAktuelleErgebnis() {

		Long idHaendler = aktuelleErgebnisTestParameter.getPlanerBenutzerTestParameter().getIdHaendler();
		BCcgdDatenverarbeitungProgressInfoOTO progressInfo = new BCcgdDatenverarbeitungProgressInfoOTO();

		daoManager.getPlanerDAO().deleteAllAktuelleErgebnis(BCnModellSetGruppe.LW);

		//Date dateToBeTested = BCsCommonUtils.parseDate("18.07.2019 08:35", "dd.MM.yyyy HH:mm", BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
		Date dateToBeTested = BCsHMDDateUtils.getCurrentDateWithoutTime();
		lwPlanerAktuelleErgebnisCore.calculateAndInsertAktuelleErgebnis(dateToBeTested, idHaendler, progressInfo);

		BCcPlanerAktuellesErgebnisEO aktuellesErgebnis = daoManager.getPlanerDAO().getAktuellesErgebnisEO(idHaendler, BCnModellSetGruppe.LW);
		Assert.assertNotNull(aktuellesErgebnis);
	}
}

