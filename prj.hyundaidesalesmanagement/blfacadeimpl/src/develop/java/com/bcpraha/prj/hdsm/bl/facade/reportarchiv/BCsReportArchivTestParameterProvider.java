package com.bcpraha.prj.hdsm.bl.facade.reportarchiv;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;

/**
 * <p>
 * Title: {@link BCsReportArchivTestParameterProvider}
 * </p>
 * <p>
 * Description: Report Archiv Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/29/2019 3:07 PM
 */
public final class BCsReportArchivTestParameterProvider {

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcReportArchivFacadeTestParameter(1L,
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR, new BCcReportArchivBenutzerTestParameter(11008L), 0, 4, 0)
		);

		return parameterBag.getData();
	}
}
