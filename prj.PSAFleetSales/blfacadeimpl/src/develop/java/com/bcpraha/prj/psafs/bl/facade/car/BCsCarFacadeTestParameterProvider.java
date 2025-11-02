package com.bcpraha.prj.psafs.bl.facade.car;

import java.text.ParseException;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationAdvertisingSubsidyGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationOpvDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOpvDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationOpvDataITO;

/**
 * <p>
 * Title: {@link BCsCarFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: The car facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Apr 3, 2015 10:38:40 AM
 */
public class BCsCarFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag paramBag = new BCcTestParameterBag();

		BCiCarExpectedExceptions noCarExpectedExceptions = new BCcCarExpectedExceptions(
				null,
				null,
				null,
				null,
				null,
				null,
				AccessDeniedException.class,
				null);
		BCiCarExpectedExceptions accessDeniedCarExpectedExceptions = new BCcCarExpectedExceptions(AccessDeniedException.class);

		BCiCarBonusApplicationExpectedExceptions noCarBonusApplicationExpectedExceptions = new BCcCarBonusApplicationExpectedExceptions(null);
		BCiCarBonusApplicationExpectedExceptions accessDeniedCarBonusApplicationExpectedExceptions = new BCcCarBonusApplicationExpectedExceptions(
				AccessDeniedException.class);
		BCiCarBonusApplicationExpectedExceptions dealerCarBonusApplicationExpectedExceptions = BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED
				? new BCcCarBonusApplicationExpectedExceptions(
				null,
				AccessDeniedException.class,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				AccessDeniedException.class)
				: new BCcCarBonusApplicationExpectedExceptions(AccessDeniedException.class);

		BCiCarBonusApplicationExpectedExceptions modificationCarBonusApplicationExpectedExceptions = new BCcCarBonusApplicationExpectedExceptions(
				null,
				null,
				null,
				null,
				AccessDeniedException.class,
				null,
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				AccessDeniedException.class);

		// SUPERVISOR

		// [0]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createDealerId(1001L),
						BCsFacadeTestUtils.createCarBonusApplicationId(1L),
						null,
						2,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.CITROEN,
						10,
						false,
						0,
						4,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null))));

		// [1]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(5L),
						BCsFacadeTestUtils.createDealerId(1002L),
						BCsFacadeTestUtils.createCarBonusApplicationId(3L),
						null,
						2,
						"999919",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.CITROEN,
						10,
						true,
						0,
						4,
						noCarBonusApplicationExpectedExceptions)));

		// [2]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(5L),
						null,
						BCsFacadeTestUtils.createCarBonusApplicationId(4L),
						null,
						2,
						"999919",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.CITROEN,
						10,
						true,
						0,
						4,
						noCarBonusApplicationExpectedExceptions)));

		// [3]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(5L),
						null,
						null,
						null,
						2,
						null,
						createOpvData("999000", "2019-01-05", "1PI4SYHBMKB0A0C0", "C"),
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.DS,
						10,
						true,
						0,
						4,
						noCarBonusApplicationExpectedExceptions)));

		// [4]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(5L),
						BCsFacadeTestUtils.createDealerId(1002L),
						null,
						null,
						2,
						null,
						createOpvData("999000", "2019-01-05", "1PI4SYHBMKB0A0C0", "C"),
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.DS,
						10,
						true,
						0,
						4,
						noCarBonusApplicationExpectedExceptions)));

		// [5]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(5L),
						null,
						null,
						null,
						2,
						null,
						createOpvData("999919", "2019-01-10", "1PI4SYHBMKB0A0C0", "C"),
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.DS,
						24,
						true,
						0,
						4,
						noCarBonusApplicationExpectedExceptions)));
		// [6]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_CITROEN,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1001L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.DS,
						24,
						false,
						0,
						0,
						noCarBonusApplicationExpectedExceptions)));

		// KAM

		// [7]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createDealerId(1001L),
						BCsFacadeTestUtils.createCarBonusApplicationId(2L),
						null,
						2,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.DS,
						24,
						false,
						2,
						0,
						modificationCarBonusApplicationExpectedExceptions)));

		// [8]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1001L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.PEUGEOT,
						24,
						false,
						0,
						0,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))));

		// MANAGEMENT

		// [9]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.TEKEDERELI_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createDealerId(1001L),
						BCsFacadeTestUtils.createCarBonusApplicationId(1L),
						null,
						2,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.PEUGEOT,
						5,
						false,
						0,
						0,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))));

		// [10]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.TEKEDERELI_CITROEN,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1001L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.PEUGEOT,
						5,
						false,
						0,
						0,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))));

		// BACK OFFICE

		// [11]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createDealerId(1001L),
						BCsFacadeTestUtils.createCarBonusApplicationId(2L),
						null,
						2,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.PEUGEOT,
						5,
						false,
						0,
						0,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))));

		// [12]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1001L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.PEUGEOT,
						5,
						false,
						0,
						0,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))));

		// HEAD OF KAM

		// [13]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createDealerId(1001L),
						BCsFacadeTestUtils.createCarBonusApplicationId(2L),
						null,
						2,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.PEUGEOT,
						5,
						false,
						2,
						0,
						modificationCarBonusApplicationExpectedExceptions)));

		// [14]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.MANNS_CITROEN,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1001L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.PEUGEOT,
						5,
						false,
						0,
						0,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))));

		// HEAD_OF_B2B_SMALL_FLEET

		// [15]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(2L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.PEUGEOT,
						5,
						false,
						0,
						0,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))));

		// [16]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1001L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.CITROEN,
						10,
						false,
						0,
						0,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))));

		// B2B

		// [17]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(2L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.CITROEN,
						10,
						false,
						0,
						0,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))));

		// [18]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				new BCcCarTestParameter(noCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1001L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.CITROEN,
						10,
						false,
						0,
						0,
						new BCcCarBonusApplicationExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class))));

		// DEALER

		// [19]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				new BCcCarTestParameter(accessDeniedCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(2L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.CITROEN,
						10,
						false,
						0,
						0,
						dealerCarBonusApplicationExpectedExceptions)));

		// [20]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.SCHMIT_PEUGEOT,
				new BCcCarTestParameter(accessDeniedCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(5L),
						null,
						null,
						null,
						2,
						"999919",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.CITROEN,
						10,
						true,
						2,
						0,
						dealerCarBonusApplicationExpectedExceptions)));

		// [21]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				new BCcCarTestParameter(accessDeniedCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1001L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.DS,
						10,
						false,
						0,
						0,
						dealerCarBonusApplicationExpectedExceptions)));

		// CUSTOMER

		// [22]
		paramBag.add(new BCcCarFacadeTestParameter(BCsTestUserHelper.BERGMANN_PEUGEOT, new BCcCarTestParameter(
				accessDeniedCarExpectedExceptions), new BCcCarBonusApplicationTestParameter(
				BCsFacadeTestUtils.createCustomerId(2L),
				null,
				null,
				null,
				0,
				"137703",
				null,
				BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
				BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
				BCnMandant.DS,
				7,
				false,
				0,
				0,
				accessDeniedCarBonusApplicationExpectedExceptions)));

		// [23]
		paramBag.add(new BCcCarFacadeTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT,
				new BCcCarTestParameter(accessDeniedCarExpectedExceptions),
				new BCcCarBonusApplicationTestParameter(
						BCsFacadeTestUtils.createCustomerId(1001L),
						null,
						null,
						null,
						0,
						"137703",
						null,
						BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT,
						BCnCarBonusApplicationPaymentType.CUSTOMER_CONTRACT,
						BCnMandant.DS,
						7,
						false,
						0,
						0,
						accessDeniedCarBonusApplicationExpectedExceptions)));

		return paramBag.getData();
	}

	/**
	 * Creates the OPV data
	 *
	 * @param aOrderNumber the order number
	 * @param aSalesContractDateValue the sales contract date
	 * @param aLcdvCode the LCDV code
	 * @param aCustomerContractUsageType the customer contract usage type
	 * @return the OPV data
	 */
	private static BCiCarBonusApplicationOpvDataITO createOpvData(
			String aOrderNumber,
			String aSalesContractDateValue,
			String aLcdvCode,
			String aCustomerContractUsageType) {

		try {
			BCigdCarBonusApplicationOpvDataITO opvDataOTO = new BCcgdCarBonusApplicationOpvDataITO();
			opvDataOTO.setOrderNumber(aOrderNumber);
			opvDataOTO.setSalesContractDate(BCsDateTimeUtils.parseDateStringInDefaultFormat(aSalesContractDateValue));
			opvDataOTO.setLcdvCode(aLcdvCode);
			opvDataOTO.setCustomerContractUsageType(aCustomerContractUsageType);

			return opvDataOTO;
		}
		catch (ParseException ex) {
			throw new IllegalArgumentException("Wrong date value", ex);
		}
	}

}
