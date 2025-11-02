package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;

/**
 * <p>
 * Title: {@link BCsAnfrageAnlassFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Anfrage Anlass Data Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author d.priyanka
 * @date 05-05-2023 12:14
 */
public final class BCsAnfrageAnlassFacadeTestParameterProvider {
	/**
	 * @return Test parameters
	 */

	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();
		BCiAnfrageAnlassTestParameter anfrageAnlassTestParameter = new BCcAnfrageAnlassTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				1L);
		parameterBag.add(anfrageAnlassTestParameter);
		return parameterBag.getData();
	}
}