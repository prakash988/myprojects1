package com.bcpraha.prj.hdsm.bl.facade.meinefzg;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;

/**
 * <p>
 * Title: {@link BCsMeineFzgFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Meine FZG Data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 11/18/2019 3:52 PM
 */
public final class BCsMeineFzgFacadeTestParameterProvider {
	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiMeineFzgTestParameter fzgTestParameterSysAdm = new BCcMeineFzgTestParameter(BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				627,
				459);
		parameterBag.add(fzgTestParameterSysAdm);

		/* LPTASK Stefan Felber 15.01 10:24:46 HMDSMS-403 Temporally change Meine Fzg to be visisble only for HMD users*/
		/*
		BCiMeineFzgTestParameter fzgTestParameterHaendler = new BCcMeineFzgTestParameter(BCsTestBenutzerHelper.DEALER,
				2,
				1);
		parameterBag.add(fzgTestParameterHaendler);
		*/
		return parameterBag.getData();
	}
}
