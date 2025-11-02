package com.bcpraha.prj.hdsm.bl.facade.admin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdDistriktITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdRegionITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCigdDistriktITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCigdRegionITO;

/**
 * <p>
 * Title: {@link BCsAdminFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Admin facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/18/2019 9:17 AM
 */
public final class BCsAdminFacadeTestParameterProvider {

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		/*1st benutzer*/

		List<BCigdDistriktITO> distriktList = new ArrayList<>();
		BCigdDistriktITO distriktITO = new BCcgdDistriktITO();
		distriktITO.setCode("1");
		distriktITO.setIdDistrikt(1L);
		distriktITO.setRegionId(1L);

		List<BCigdRegionITO> regionList = new ArrayList<>();
		BCcgdRegionITO regionITO = new BCcgdRegionITO();
		regionITO.setIdRegion(1L);
		regionITO.setName("ODN");

		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				new BCcAdminBenutzerTestParameter(1L, 27, Arrays.asList(BCnBenutzerRolle.SYS_ADM),
						distriktList, regionList))
		);

		/*2st benutzer*/

		List<BCigdDistriktITO> distriktList2 = new ArrayList<>();
		BCigdDistriktITO distriktITO2 = new BCcgdDistriktITO();
		distriktITO.setCode("1");
		distriktITO.setIdDistrikt(2L);
		distriktITO.setRegionId(2L);

		List<BCigdRegionITO> regionList2 = new ArrayList<>();
		BCcgdRegionITO benutzerRegionITO2 = new BCcgdRegionITO();
		regionITO.setIdRegion(2L);
		regionITO.setName("ODN");

		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				new BCcAdminBenutzerTestParameter(1L, 27, Arrays.asList(BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY),
						distriktList2, regionList2))
		);

		return parameterBag.getData();
	}
}
