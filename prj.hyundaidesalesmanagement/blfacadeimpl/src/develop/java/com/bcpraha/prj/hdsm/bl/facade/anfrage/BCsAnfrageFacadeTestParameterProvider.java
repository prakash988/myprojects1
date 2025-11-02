package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;

/**
 * <p>
 * Title: {@link BCsAnfrageFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: AnfrageTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 22-05-2023 10:37
 */
public class BCsAnfrageFacadeTestParameterProvider {

	/**
	 * @return Test parameter
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();
		BCiAnfrageTestParameter anfrageTestParameter = new BCcAnfrageTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				2L);
		parameterBag.add(anfrageTestParameter);
		return parameterBag.getData();
	}
}
