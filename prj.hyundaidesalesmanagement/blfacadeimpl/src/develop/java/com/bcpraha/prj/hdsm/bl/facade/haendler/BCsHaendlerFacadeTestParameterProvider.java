package com.bcpraha.prj.hdsm.bl.facade.haendler;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;

/**
 * <p>
 * Title: {@link BCsHaendlerFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 4:02 PM
 */
public final class BCsHaendlerFacadeTestParameterProvider {

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();
		parameterBag.add(new BCcHaendlerTestParameter(BCsTestBenutzerHelper.INTERNAL_DEPARTMENTS_ADMIN, "100", "hen", "gro", "test"));
		return parameterBag.getData();
	}
}
