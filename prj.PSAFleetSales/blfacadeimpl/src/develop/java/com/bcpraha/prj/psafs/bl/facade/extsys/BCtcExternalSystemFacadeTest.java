package com.bcpraha.prj.psafs.bl.facade.extsys;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;

/**
 * <p>
 * Title: {@link BCtcExternalSystemFacadeTest}
 * </p>
 * <p>
 * Description: External System Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.10.2019 10:24
 */
public class BCtcExternalSystemFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	private final BCiExternalSystemTestParameter externalSystemTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcExternalSystemTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcExternalSystemExpectedExceptions(null)));
		// [1]
		parameterBag.add(new BCcExternalSystemTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				new BCcExternalSystemExpectedExceptions(AccessDeniedException.class)));
		// [2]
		parameterBag.add(new BCcExternalSystemTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				new BCcExternalSystemExpectedExceptions(AccessDeniedException.class)));
		// [3]
		parameterBag.add(new BCcExternalSystemTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				new BCcExternalSystemExpectedExceptions(AccessDeniedException.class)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcExternalSystemFacadeTest}
	 *
	 * @param aExternalSystemTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcExternalSystemFacadeTest(BCiExternalSystemTestParameter aExternalSystemTestParameter) {
		super();
		externalSystemTestParameter = aExternalSystemTestParameter;
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalPsaSsoData()}
	 *
	 */
	@Test
	public void importExternalPsaSsoData() {
		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalPsaSsoData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalPsaSsoDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalPsaBankData()}
	 *
	 */
	@Test
	public void importExternalPsaBankData() {
		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalPsaBankData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalPsaBankDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#exportExternalProfleetsData()}
	 *
	 */
	@Test
	public void exportExternalProfleetsData() {
		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.exportExternalProfleetsData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalProfleetsDataExportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalEssorData()}
	 *
	 */
	@Test
	public void importExternalEssorData() {
		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalEssorData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalEssorDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalDialogData()}
	 *
	 */
	@Test
	public void importExternalDialogData() {
		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalDialogData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalDialogDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalArcadData()}
	 *
	 */
	@Test
	public void importExternalArcadData() {
		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalArcadData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalArcadDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalAOData()}
	 *
	 */
	@Test
	public void importExternalAOData() {
		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalAOData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalAODataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalAOData()}
	 *
	 */
	@Test
	public void testCheckExternalImportDataReception() {
		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.checkExternalImportDataReception(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalImportDataReceptionCheckingException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return externalSystemTestParameter;
	}
}
