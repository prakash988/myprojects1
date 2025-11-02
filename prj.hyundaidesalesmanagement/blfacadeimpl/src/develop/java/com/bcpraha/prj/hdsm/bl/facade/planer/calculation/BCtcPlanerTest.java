package com.bcpraha.prj.hdsm.bl.facade.planer.calculation;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Factory;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2020.BCiLwPlaner2020Core;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.job.BCcLwPlanerAktuelleErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2020.BCiLwPlaner2020Facade;

/**
 * <p>
 * Title: {@link BCtcPlanerTest}
 * </p>
 * <p>
 * Description: LW-Facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @version $Rev$
 * @date 27.01.2020 07:16
 */
public class BCtcPlanerTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiLwPlaner2020Facade lwPlanerFacade2020;

	@Autowired
	private BCiLwPlaner2020Core lwPlaner2020Core;

	@Autowired
	private BCcLwPlanerAktuelleErgebnisService lwPlanerAktuelleErgebnisCore;

	private BCiPlanerTestParameter planerTestParameter;


	/**
	 * Constructs {@link BCtcPlanerTest}
	 *
	 * @param aPlanerTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPlanerTestParameterProvider.class)
	public BCtcPlanerTest(BCiPlanerTestParameter aPlanerTestParameter) {
		super();
		planerTestParameter = aPlanerTestParameter;
	}

/*
	@Test
	public void testAllPlanerCalculations() {

		// Portlet data
		BCigdPortletRequestITO portletRequestITO = new BCcgdPortletRequestITO();
		portletRequestITO.setIdHaendler(planerTestParameter.getIdHaendler());
		BCiOutputDataObject portletData = lwPlanerFacade2020.getPortletData(portletRequestITO);

		// Planer data
		BCigdPlanerRequestITO planerRequestITO = new BCcgdPlanerRequestITO();
		planerRequestITO.setJahr(planerTestParameter.getJahr());
		planerRequestITO.setIdHaendler(planerTestParameter.getIdHaendler());
		BCiPlanerResultOTO planerData = lwPlanerFacade2020.getPlanerData(planerRequestITO);

		// Report data
		BCiLwPlanerReportOTO bCiLwPlanerReportOTO = lwPlaner2020Core.calculateLwReportData(
				planerTestParameter.getJahr(),
				planerTestParameter.getCalculationDate());

		// Aktuelle ergebnis
		/*
		lwPlaner2020Core.calculatePlanerErgebnis();

		Integer aJahr,
		Date aDatum,
		List<BCiPlanerBestellungOTO> aBestellungList,
		List<BCcModellSetLwEO> aModellSets,
		BCcHaendlerEO aHaendlerEO,
		Map<Long, BCiPlanerMinAnzahlOTO> aModellSetsMinAnzahlMap,
		List<BCcPlanerStichtagPeriodeErgebnisEO> aStichtagPeriodErgebnis
		* /
	}
*/

	/**
	 * Test get parameter
	 *
	 * @return BCiCommonTestParameter object
	 */
	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.planerTestParameter;
	}

}
