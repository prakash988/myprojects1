package com.bcpraha.prj.hdsm.bl.facade.planer.ergebnis;

import java.util.Date;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;

/**
 * <p>
 * Title: {@link BCsPlanerStichtagPeriodeErgebnisTestProvider}
 * </p>
 * <p>
 * Description: Planer Stichtag Periode Ergebnis Test Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 6/3/2019 7:45 AM
 */
public final class BCsPlanerStichtagPeriodeErgebnisTestProvider {

	/**
	 * Data provider
	 *
	 * @return return data for tests
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();


		Date stichtagDatumLW = BCsCommonUtils.parseShortDate(
				"16.02.2019",
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);

		Date stichtagDatumVfw= BCsCommonUtils.parseShortDate(
				"12.01.2019",
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);
		Long idStichtagPeriodeMessung = 58L; // StichtagPeriod ID 10

		BCiPlanerStichtagErgebnisTestParameter planerStichtagErgebnisTestParameterLw1 = new BCcPlanerStichtagErgebnisTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				stichtagDatumLW,
				2019,
				BCnModellSetGruppe.LW,
				idStichtagPeriodeMessung,
				11008L,
				true);

		BCiPlanerStichtagErgebnisTestParameter planerStichtagErgebnisTestParameterLw2 = new BCcPlanerStichtagErgebnisTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				stichtagDatumLW,
				2019,
				BCnModellSetGruppe.LW,
				idStichtagPeriodeMessung,
				11035L,
				false);

		BCiPlanerStichtagErgebnisTestParameter planerStichtagErgebnisTestParameterVFW1 = new BCcPlanerStichtagErgebnisTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				stichtagDatumVfw,
				2019,
				BCnModellSetGruppe.VFW,
				idStichtagPeriodeMessung,
				11008L,
				true);

		BCiPlanerStichtagErgebnisTestParameter planerStichtagErgebnisTestParameterVFW2 = new BCcPlanerStichtagErgebnisTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				stichtagDatumVfw,
				2019,
				BCnModellSetGruppe.VFW,
				idStichtagPeriodeMessung,
				11895L,
				false);

		parameterBag.add(planerStichtagErgebnisTestParameterLw1);
		parameterBag.add(planerStichtagErgebnisTestParameterLw2);
		parameterBag.add(planerStichtagErgebnisTestParameterVFW1);
		parameterBag.add(planerStichtagErgebnisTestParameterVFW2);

		return parameterBag.getData();
	}
}
