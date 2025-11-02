package com.bcpraha.prj.psafs.bl.facade.resource;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;

/**
 * <p>
 * Title: {@link BCsDocumentFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: document facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2021 11:26 AM
 */
public class BCsDocumentFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcDocumentTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new byte[] {
				1, 2, 3, 4, 5
		}, "test1"));

		return parameterBag.getData();
	}
}
