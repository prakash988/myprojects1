package com.bcpraha.prj.hdsm.bl.facade.admin;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.test.BCiMethodCall;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdChangedBenutzerITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerDetailOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCigdChangedBenutzerITO;

/**
 * <p>
 * Title: {@link BCtcAdminFacadeTest}
 * </p>
 * <p>
 * Description: Admin facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @version $Rev$
 * @date 15.01.2019 07:16
 */
public class BCtcAdminFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiAdminFacade adminFacade;

	private BCiAdminFacadeTestParameter adminFacadeTestParameter;


	/**
	 * Constructs {@link BCtcAdminFacadeTest}
	 *
	 * @param aAdminFacadeTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsAdminFacadeTestParameterProvider.class)
	public BCtcAdminFacadeTest(BCiAdminFacadeTestParameter aAdminFacadeTestParameter) {
		super();
		adminFacadeTestParameter = aAdminFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiAdminFacade#getBenutzerBrowseView(BCiDataFilterITO)}
	 *
	 * @throws Exception Exception
	 */
	@Test
	public void testGetUserBrowseView() throws Exception {
		BCsAssert.assertMethodCall((BCiMethodCall<Void>) () -> {

			final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

			assertDataBrowseViewMethodCall(() -> {
				BCiBenutzerBrowseViewOTO userBrowseViewOTO = adminFacade.getBenutzerBrowseView(dataFilterITO);
				Assert.assertNotNull(userBrowseViewOTO);

				return userBrowseViewOTO;
			}, adminFacadeTestParameter.getAdminBenutzerTestParameter().getExpectedUserCount());

			return null;

		});
	}

	@Test
	public void testGetAvailableLists() {
		List<BCiKeyValueOTO<String, String>> rolleList = adminFacade.getVisibleBenutzerRolleList(3L);
		List<BCiDistriktOTO> distriktList = adminFacade.getAvailableDistrictList(3l);
		List<BCiRegionOTO> regionList = adminFacade.getAvailableRegionList(3l);

		Assert.assertNotNull(rolleList);
		Assert.assertTrue(!rolleList.isEmpty());

		Assert.assertNotNull(distriktList);
		Assert.assertTrue(!distriktList.isEmpty());

		Assert.assertNotNull(regionList);
		Assert.assertTrue(!regionList.isEmpty());
	}

	@Test
	public void testGetBenutzerViewPermissionLevel() {
		BCiAdminManagementPermissionOTO permissionLevel = adminFacade.getAdminViewsPermissionLevel();
		Assert.assertEquals(permissionLevel.getViewBenutzerBrowsePermissionLevel(), BCnPermissionLevel.ENABLED);
	}

	@Test
	public void testGetUserDetail() {
		BCiBenutzerDetailOTO userDetailOTO = adminFacade.getBenutzerDetail(adminFacadeTestParameter.getBenutzer().getIdBenutzer());
		Assert.assertNotNull(userDetailOTO);
	}

	@Test
	public void testModifyUser() {
		BCiBenutzerTestParameter benutzerTestparameter = adminFacadeTestParameter.getBenutzer();
		BCigdChangedBenutzerITO benutzerITO = new BCcgdChangedBenutzerITO();
		benutzerITO.setIdBenutzer(benutzerTestparameter.getIdBenutzer());
		benutzerITO.setChangeTimestamp(new Date().getTime());
		benutzerITO.setBenutzerDistriktList(Collections.emptyList());
		benutzerITO.setBenutzerRegionList(Collections.emptyList());
		benutzerITO.setBenutzerRolleList(Collections.emptyList());
		adminFacade.modifyBenutzer(benutzerITO);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.adminFacadeTestParameter;
	}
}
