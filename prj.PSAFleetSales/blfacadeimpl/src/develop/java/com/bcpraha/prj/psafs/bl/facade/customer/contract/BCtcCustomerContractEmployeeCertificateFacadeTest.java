package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerContractEmployeeCertificateFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdChangedCustomerContractEmployeeCertificateITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdNewCustomerContractEmployeeCertificateITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractEmployeeCertificateDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdChangedCustomerContractEmployeeCertificateITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdNewCustomerContractEmployeeCertificateITO;

/**
 * <p>
 * Title: {@link BCtcCustomerContractEmployeeCertificateFacadeTest}
 * </p>
 * <p>
 * Description: Customer contract employee certificate facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @version $Rev$
 * @date 5. 12. 2015 12:43:16
 */
public class BCtcCustomerContractEmployeeCertificateFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCustomerContractEmployeeCertificateFacade customerContractEmployeeCertificateFacade;

	private final BCiCustomerContractEmployeeCertificateTestParameter customerContractEmployeeCertificateTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiCustomerContractEmployeeCertificateExpectedExceptions noExpectedExceptions = new BCcCustomerContractEmployeeCertificateExpectedExceptions(
				null);
		BCiCustomerContractEmployeeCertificateExpectedExceptions accessDeniedExpectedExceptions = new BCcCustomerContractEmployeeCertificateExpectedExceptions(
				AccessDeniedException.class);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(402L),
				0,
				accessDeniedExpectedExceptions));
		// [1]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.SUPERVISOR_CITROEN,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(401L),
				0,
				accessDeniedExpectedExceptions));

		// BACK OFFICE

		// [2]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(402L),
				0,
				accessDeniedExpectedExceptions));
		// [3]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(401L),
				0,
				accessDeniedExpectedExceptions));

		//HEAD OF B2B

		// [4]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(402L),
				0,
				accessDeniedExpectedExceptions));
		// [5]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(401L),
				0,
				accessDeniedExpectedExceptions));

		// B2B

		// [6]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(402L),
				0,
				accessDeniedExpectedExceptions));
		// [7]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(401L),
				0,
				accessDeniedExpectedExceptions));

		// KAM

		// [8]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.PFEIFFER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(402L),
				0,
				accessDeniedExpectedExceptions));

		// [9]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(401L),
				0,
				accessDeniedExpectedExceptions));

		// / KAM

		// [10]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.PFEIFFER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(402L),
				0,
				accessDeniedExpectedExceptions));

		// [11]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(401L),
				0,
				accessDeniedExpectedExceptions));

		// CUSTOMER

		// [12]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.BERGMANN_PEUGEOT,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(401L),
				2,
				noExpectedExceptions));

		// [13]
		parameterBag.add(new BCcCustomerContractEmployeeCertificateTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerContractEmployeeCertificateId(402L),
				2,
				noExpectedExceptions));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcCustomerContractEmployeeCertificateFacadeTest}
	 *
	 * @param aCustomerContractEmployeeCertificateTestParameter test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcCustomerContractEmployeeCertificateFacadeTest(
			BCiCustomerContractEmployeeCertificateTestParameter aCustomerContractEmployeeCertificateTestParameter) {
		super();
		customerContractEmployeeCertificateTestParameter = aCustomerContractEmployeeCertificateTestParameter;
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractEmployeeCertificateFacade#getCustomerContractEmployeeCertificateBrowseView(BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerContractEmpoloyeeCertificateBrowseView() {
		final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall(
				() -> assertDataBrowseViewMethodCall(
						() -> customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateBrowseView(dataFilterITO),
						customerContractEmployeeCertificateTestParameter.getExpectedCustomerContractEmployeeCertificateCount()),
				customerContractEmployeeCertificateTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

	}

	/**
	 * Tests
	 * {@link BCiCustomerContractEmployeeCertificateFacade#getCustomerContractEmployeeCertificateDetail(BCcDataId)}
	 *
	 */
	@Test
	public void testGetCustomerContractEmployeeCertificateDetail() {

		BCiMethodCallResult<BCiCustomerContractEmployeeCertificateDetailOTO> customerContractEmployeeCertificateResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractEmployeeCertificateDetailOTO customerContractEmployeeCertificateDetailOTO = customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateDetail(
							customerContractEmployeeCertificateTestParameter.getCustomerContractEmployeeCertificateId());
					return customerContractEmployeeCertificateDetailOTO;
				},
				customerContractEmployeeCertificateTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerContractEmployeeCertificateResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractEmployeeCertificateDetailOTO customerContractEmployeeCertificateDetailOTO = customerContractEmployeeCertificateResult.getResult();

		Assert.assertNotNull(customerContractEmployeeCertificateDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractEmployeeCertificateFacade#createCustomerContractEmployeeCertificate(com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractEmployeeCertificateITO)}
	 *
	 */
	@Test
	public void testCreateCustomerContractEmployeeCertificate() {

		final BCigdNewCustomerContractEmployeeCertificateITO newCustomerContractEmployeeCertificateITO = new BCcgdNewCustomerContractEmployeeCertificateITO();

		newCustomerContractEmployeeCertificateITO.setCity("Prague");
		newCustomerContractEmployeeCertificateITO.setEmployeeCertificateCount(3);
		newCustomerContractEmployeeCertificateITO.setFirstName("John");
		newCustomerContractEmployeeCertificateITO.setLastName("Doe");
		newCustomerContractEmployeeCertificateITO.setStreet("Street");
		newCustomerContractEmployeeCertificateITO.setStreetNumber("23");
		newCustomerContractEmployeeCertificateITO.setZip("12000");

		BCiMethodCallResult<BCcDataId> createNewCustomerContractEmployeeCertificateITO = BCsAssert.assertMethodCall(
				() -> {
					BCcDataId customerContractEmployeeCertificateId = customerContractEmployeeCertificateFacade.createCustomerContractEmployeeCertificate(
							newCustomerContractEmployeeCertificateITO);
					return customerContractEmployeeCertificateId;
				},
				customerContractEmployeeCertificateTestParameter.getExpectedExceptions().getExpectedCreationException());
		if (createNewCustomerContractEmployeeCertificateITO.isTestSkipped()) {
			return;
		}
		BCcDataId newCustomerContractEmployeeCertificateId = createNewCustomerContractEmployeeCertificateITO.getResult();
		Assert.assertNotNull(newCustomerContractEmployeeCertificateId);

		BCiCustomerContractEmployeeCertificateDetailOTO customerContractEmployeeCertificateDetailOTO = customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateDetail(
				newCustomerContractEmployeeCertificateId);
		Assert.assertNotNull(customerContractEmployeeCertificateDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractEmployeeCertificateFacade#modifyCustomerContractEmployeeCertificate(com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiChangedCustomerContractEmployeeCertificateITO)}
	 *
	 */
	@Test
	public void testModifyCustomerContractEmployeeCertificate() {

		BCiMethodCallResult<BCiCustomerContractEmployeeCertificateDetailOTO> customerContractEmployeeCertificateResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractEmployeeCertificateDetailOTO customerContractEmployeeCertificateDetailOTO = customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateDetail(
							customerContractEmployeeCertificateTestParameter.getCustomerContractEmployeeCertificateId());
					return customerContractEmployeeCertificateDetailOTO;
				},
				customerContractEmployeeCertificateTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerContractEmployeeCertificateResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractEmployeeCertificateDetailOTO customerContractEmployeeCertificateDetailOTO = customerContractEmployeeCertificateResult.getResult();

		Assert.assertNotNull(customerContractEmployeeCertificateDetailOTO);

		final BCigdChangedCustomerContractEmployeeCertificateITO changedCustomerContractEmployeeCertificateITO = new BCcgdChangedCustomerContractEmployeeCertificateITO();

		changedCustomerContractEmployeeCertificateITO.setCustomerContractEmployeeCertificateId(customerContractEmployeeCertificateDetailOTO.getCustomerContractEmployeeCertificateId());
		changedCustomerContractEmployeeCertificateITO.setChangeTimestamp(customerContractEmployeeCertificateDetailOTO.getChangeTimestamp());
		changedCustomerContractEmployeeCertificateITO.setCity(customerContractEmployeeCertificateDetailOTO.getCity());
		changedCustomerContractEmployeeCertificateITO.setFirstName(customerContractEmployeeCertificateDetailOTO.getFirstName());
		changedCustomerContractEmployeeCertificateITO.setLastName(customerContractEmployeeCertificateDetailOTO.getLastName());
		changedCustomerContractEmployeeCertificateITO.setStreet(customerContractEmployeeCertificateDetailOTO.getStreet());
		changedCustomerContractEmployeeCertificateITO.setStreetNumber(customerContractEmployeeCertificateDetailOTO.getStreetNumber());
		changedCustomerContractEmployeeCertificateITO.setZip(customerContractEmployeeCertificateDetailOTO.getZip());
		changedCustomerContractEmployeeCertificateITO.setIsUsed(true);

		BCiMethodCallResult<Void> modifyResult = BCsAssert.assertMethodCall(
				() -> customerContractEmployeeCertificateFacade.modifyCustomerContractEmployeeCertificate(
						changedCustomerContractEmployeeCertificateITO),
				customerContractEmployeeCertificateTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyResult.isTestSkipped()) {
			return;
		}

		customerContractEmployeeCertificateDetailOTO = customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateDetail(
				customerContractEmployeeCertificateDetailOTO.getCustomerContractEmployeeCertificateId());
		Assert.assertNotNull(customerContractEmployeeCertificateDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractEmployeeCertificateFacade#deleteCustomerContractEmployeeCertificate(BCcDataId)}
	 *
	 */
	@Test
	public void testDeleteCustomerContractEmployeeCertificate() {
		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerContractEmployeeCertificateFacade.deleteCustomerContractEmployeeCertificate(
						customerContractEmployeeCertificateTestParameter.getCustomerContractEmployeeCertificateId()),
				customerContractEmployeeCertificateTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractEmployeeCertificateDetailOTO customerContractEmployeeCertificateDetailOTO = customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateDetail(
							customerContractEmployeeCertificateTestParameter.getCustomerContractEmployeeCertificateId());
					return customerContractEmployeeCertificateDetailOTO;
				},
				BCxDataNotFoundException.class);
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractEmployeeCertificateFacade#getCustomerContractEmployeeCertificateReport(BCcDataId)}
	 *
	 */
	@Test
	public void testGetCustomerContractReport() {

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> {

					BCcDataId reportDataId = customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateReport(
							customerContractEmployeeCertificateTestParameter.getCustomerContractEmployeeCertificateId());
					return reportDataId;
				}),
				customerContractEmployeeCertificateTestParameter.getExpectedExceptions().getExpectedCustomerContractEmployeeCertificateReportGenerationException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return customerContractEmployeeCertificateTestParameter;
	}

}
