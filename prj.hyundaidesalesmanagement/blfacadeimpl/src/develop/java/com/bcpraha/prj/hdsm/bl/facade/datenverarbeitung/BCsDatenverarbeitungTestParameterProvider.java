package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;

/**
 * <p>
 * Title: {@link BCsDatenverarbeitungTestParameterProvider}
 * </p>
 * <p>
 * Description: Datenverarbeitung test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 4/11/2019 1:33 PM
 */
public final class BCsDatenverarbeitungTestParameterProvider {

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcDatenverarbeitungTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				/* Bestellung Nummer List */
				//Arrays.asList("2102656348", "2102656349", "2102656350", "2102656351", "2102656352", "2102656353", "2102656354", "2102656355", "2102656356", "2102656357"),
				Arrays.asList("2102521013"),
				/* Haendler Nummer List */
				Arrays.asList(2008, 1092, 2415, 1006),
				/* In Year */
				2020, //2019
				/* With current time/date */
				new Date(),
				/* Haendler SAP Nummer */
				"C07AB02008"));

		return parameterBag.getData();
	}
}
