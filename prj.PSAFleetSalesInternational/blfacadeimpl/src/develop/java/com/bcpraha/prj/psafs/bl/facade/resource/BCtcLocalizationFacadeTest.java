package com.bcpraha.prj.psafs.bl.facade.resource;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCcgdLocalizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCcgdLocalizedValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizationITO;

/**
 * <p>
 * Title: {@link BCtcLocalizationFacadeTest}
 * </p>
 * <p>
 * Description: Localization facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2023 15:12
 */
public class BCtcLocalizationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiLocalizationFacade localizationFacade;

	private final BCiLocalizationTestParameter localizationTestParameter;

	/**
	 * @return data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcLocalizationTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createResourceKeyId(1L),
				BCsFacadeTestUtils.createLocaleId(1022L)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcLocalizationFacadeTest}
	 *
	 * @param aLocalizationTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcLocalizationFacadeTest(BCiLocalizationTestParameter aLocalizationTestParameter) {
		super();
		localizationTestParameter = aLocalizationTestParameter;
	}

	/**
	 * Tests {@link BCiLocalizationFacade#getLocalizationDetail(BCcDataId)}
	 */
	@Test
	public void testGetLocalizationDetail() {
		BCiLocalizationDetailOTO localizationDetailOTO = localizationFacade.getLocalizationDetail(localizationTestParameter.getResourceKeyId());
		Assert.assertNotNull(localizationDetailOTO);
	}

	/**
	 * Tests {@link BCiLocalizationFacade#modifyLocalization(BCiLocalizationITO)} )}
	 */
	@Test
	public void testModifyLocalization() {

		BCcgdLocalizationITO localizationITO = new BCcgdLocalizationITO();
		localizationITO.setResourceKeyId(localizationTestParameter.getResourceKeyId());

		BCcgdLocalizedValueITO localizedValueITO = new BCcgdLocalizedValueITO();
		localizedValueITO.setLocaleId(localizationTestParameter.getLocaleId());
		localizedValueITO.setValue("Test123");

		localizationITO.setLocalizedValueList(List.of(localizedValueITO));
		localizationFacade.modifyLocalization(localizationITO);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return localizationTestParameter;
	}
}
