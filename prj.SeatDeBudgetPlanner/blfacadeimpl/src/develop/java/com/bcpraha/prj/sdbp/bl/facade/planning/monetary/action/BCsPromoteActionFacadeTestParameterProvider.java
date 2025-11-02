package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan.BCcPromoteActionPlanExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan.BCcPromoteActionPlanTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.toc.BCcPromoteActionTocTextBlockExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.toc.BCcPromoteActionTocTextBlockTestParameter;

/**
 * <p>
 * Title: {@link BCsPromoteActionFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: promote action facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/22/2020 3:07 PM
 */
public final class BCsPromoteActionFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcDataId carModelId = BCsFacadeTestUtils.createCarModelId(11L);
		ArrayList<BCcDataId> carModelIdList = new ArrayList<>();
		carModelIdList.add(carModelId);

		BCcDataId customerCategoryId = BCsFacadeTestUtils.createCustomerCategoryId(49L);
		List<BCcDataId> customerCategoryIdList = new ArrayList<>();
		customerCategoryIdList.add(customerCategoryId);

		List<String> externalActionCodeList = List.of("181020TestAction1", "1805TestAction2");

		Date validSince;
		Date validUntil;
		Date validSince7;
		Date validUntil7;
		Date publishedSince1;
		Date publishedSince2;
		Date publishedSince3;
		Date publishedUntil;
		try {
			validSince = BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-07-01");
			validUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-07-31");
			validSince7 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-09-01");
			validUntil7 = BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-12-31");
			publishedSince1 = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-08-05"));
			publishedSince2 = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-09-05"));
			publishedSince3 = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-09-06"));
			publishedUntil = BCsCommonUtils.normalizeValidUntil(BCsDateTimeUtils.parseDateStringInDefaultFormat("2019-09-06"));
		}
		catch (ParseException aE) {
			throw new IllegalStateException("Wrong date value", aE);
		}

		BCcPromoteActionExpectedExceptions noExpectedExceptions = new BCcPromoteActionExpectedExceptions(
				null,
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
				null,
				null,
				null,
				null,
				null);
		BCcPromoteActionExpectedExceptions readOnlyExpectedExceptions = new BCcPromoteActionExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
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
				null);

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();
		// [0]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince1,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								Arrays.asList(
										BCsFacadeTestUtils.createCarModelId(3L),
										BCsFacadeTestUtils.createCarModelId(5L)),
								Arrays.asList(
										BCsFacadeTestUtils.createCustomerCategoryId(2L),
										BCsFacadeTestUtils.createCustomerCategoryId(53L),
										BCsFacadeTestUtils.createCustomerCategoryId(3L),
										BCsFacadeTestUtils.createCustomerCategoryId(58L),
										BCsFacadeTestUtils.createCustomerCategoryId(6L),
										BCsFacadeTestUtils.createCustomerCategoryId(11L),
										BCsFacadeTestUtils.createCustomerCategoryId(10L),
										BCsFacadeTestUtils.createCustomerCategoryId(23L),
										BCsFacadeTestUtils.createCustomerCategoryId(34L),
										BCsFacadeTestUtils.createCustomerCategoryId(38L),
										BCsFacadeTestUtils.createCustomerCategoryId(49L)),
								Collections.emptyList(),
								Collections.emptyList(),
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince7,
								validUntil7
						),
						new BCcPromoteActionVersionModificationTestParameter(
								Collections.singletonList(BCsFacadeTestUtils.createCarModelId(3L)),
								Collections.singletonList(BCsFacadeTestUtils.createCustomerCategoryId(2L)),
								Collections.emptyList(),
								Collections.emptyList(),
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince7,
								validUntil7
						),
						7,
						2,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						noExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(71101L),
						null,
						null,
						"promoteActionBudgetPlanTemplateReportForVersion11.xlsm",
						BCsFacadeTestUtils.createDocumentId(2L),
						BCsFacadeTestUtils.createDocumentId(1L),
						null,
						45204d,
						334,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [1]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince2,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						1,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						noExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(11101L),
						BigDecimal.valueOf(45000),
						1500,
						null,
						BCsFacadeTestUtils.createDocumentId(2L),
						BCsFacadeTestUtils.createDocumentId(1L),
						null,
						0d,
						0,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								BCxInvalidDataException.class,
								null,
								AccessDeniedException.class,
								null,
								null
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null)))
		);

		// [2]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						noExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(61L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(61101L),
						null,
						null,
						"promoteActionBudgetPlanTemplateReportForVersion61.xlsm",
						BCsFacadeTestUtils.createDocumentId(2L),
						BCsFacadeTestUtils.createDocumentId(1L),
						null,
						42501d,
						959,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(61L),
						BCsFacadeTestUtils.createTocTextBlockId(201L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2102L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null)))
		);

		// [3]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						null,
						null,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						noExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d,
						1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [4]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						1,
						1,
						3,
						3,
						11,
						2,
						12,
						noExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d,
						1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [5]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.PROMOTION_NOVAK,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						1,
						1,
						3,
						3,
						11,
						2,
						12,
						noExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(61L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						null,
						null,
						"promoteActionBudgetPlanTemplateReportForVersion61.xlsm",
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						42501d,
						959,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(61L),
						BCsFacadeTestUtils.createTocTextBlockId(301L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null)))
		);

		// [6]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						1,
						1,
						3,
						3,
						11,
						2,
						12,
						noExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d,
						1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [7]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.PREMIUM_HEINS,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						readOnlyExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d, 1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [8]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.FINANCE_MANAGER_BUCHTEL,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						readOnlyExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d,
						1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [9]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.FINANCE_HINRICHS,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						readOnlyExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d,
						1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [10]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.SALES_MANAGER_PREIS,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						readOnlyExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d,
						1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [11]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.RETAIL_SALES_SCHWEINSTEIGER,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						readOnlyExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d,
						1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [12]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.SALES_MANAGER_PREIS,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						readOnlyExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d,
						1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [13]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.WHOLESALE_MANAGER_DRACHE,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						readOnlyExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d,
						1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		// [14]
		parameterBag.add(new BCcPromoteActionFacadeTestParameter(
				BCsTestUserHelper.WHOLESALE_LAUBE,
				new BCcPromoteActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCsFacadeTestUtils.createPlanningYearId(19L),
						BCsFacadeTestUtils.createBaselineBudgetId(191L),
						BCsFacadeTestUtils.createPromoteActionTypeId(11L),
						BCnDataSourceType.DELIVERY_TO_CUSTOMER,
						BCnPromoteActionSalesType.DEALER,
						BCnPromoteActionCarBrand.SEAT_CUPRA,
						publishedSince3,
						publishedUntil,
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						new BCcPromoteActionVersionModificationTestParameter(
								carModelIdList,
								customerCategoryIdList,
								Collections.emptyList(),
								externalActionCodeList,
								BCsFacadeTestUtils.createPlanningInstrumentVersionId(193011L),
								validSince,
								validUntil),
						7,
						0,
						5,
						0,
						0,
						1,
						3,
						3,
						11,
						2,
						12,
						readOnlyExpectedExceptions),
				new BCcPromoteActionPlanTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(51L),
						BCsFacadeTestUtils.createPromoteActionSectionApprovalId(21101L),
						BigDecimal.valueOf(45000),
						1400,
						null,
						BCsFacadeTestUtils.createDocumentId(4L),
						BCsFacadeTestUtils.createDocumentId(3L),
						null,
						45000d,
						1400,
						new BCcPromoteActionPlanExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						)),
				new BCcPromoteActionTocTextBlockTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(71L),
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createPromoteActionTocTextBlockId(2101L),
						new BCcPromoteActionTocTextBlockExpectedExceptions(
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)))
		);

		return parameterBag.getData();
	}
}
