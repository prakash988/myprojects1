package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerDvlaITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDvlaITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerDvlaITO;

/**
 * <p>
 * Title: {@link BCsCustomerFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Provides data for testing of the customer facade in just the right format
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 28. 11. 2013 19:26:22
 */
public final class BCsCustomerFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsCustomerFacadeTestParameterProvider}
	 */
	private BCsCustomerFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcFilterBinaryCondition<String> customerRrdiNumberCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_RRDI_NUMBERS,
				BCnComparisonOperator.CONTAINS,
				"0");

		BCcFilterBinaryCondition<String> cityCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITY,
				BCnComparisonOperator.STARTS_WITH,
				"P");
		BCcFilterBinaryCondition<String> responsibleZoneManagerCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.RESPONSIBLE_ZONE_MANAGER_USER_NAME,
				BCnComparisonOperator.STARTS_WITH,
				"Karoline");
		BCcFilterBinaryCondition<String> salesAreaCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.SALES_AREA_NAME,
				BCnComparisonOperator.EQUALS,
				"22");

		BCiExpectedExceptions noExpectedExceptions = new BCcExpectedExceptions(null);
		BCiExpectedExceptions accessDeniedExpectedExceptions = new BCcExpectedExceptions(AccessDeniedException.class);

		Map<BCcDataId, Map<String, Integer>> carSegmentIdCarCountMap = Map.of(
				BCsFacadeTestUtils.createCarSegmentId(1L),
				Map.of("AP", 10, "AC", 10, "AD", 10, "OP", 10, "total", 50, "other", 10));
		Map<BCcDataId, Map<String, Integer>> carSegmentIdCarCountMap2 = Map.of(
				BCsFacadeTestUtils.createCarSegmentId(1L),
				Map.of("AP", 10, "AC", 10, "AD", 10, "OP", 10, "total", 40),
				BCsFacadeTestUtils.createCarSegmentId(2L),
				Map.of("AP", 10, "AC", 10, "AD", 10, "OP", 10, "total", 40));
		Map<BCcDataId, Map<String, Integer>> carSegmentIdCarCountMap3 = Map.of(
				BCsFacadeTestUtils.createCarSegmentId(1L),
				Map.of("AP", 10, "AC", 10, "AD", 10, "total", 30));
		Map<BCcDataId, Map<String, Integer>> carSegmentIdCarCountMap4 = Map.of(
				BCsFacadeTestUtils.createCarSegmentId(1L),
				Map.of("total", 30),
				BCsFacadeTestUtils.createCarSegmentId(2L),
				Map.of("total", 50));
		Map<BCcDataId, Map<String, Integer>> carSegmentIdCarCountMap5 = Map.of(
				BCsFacadeTestUtils.createCarSegmentId(1L),
				Map.of("total", 30, "AP", 30),
				BCsFacadeTestUtils.createCarSegmentId(2L),
				Map.of("total", 50));

		List<String> customerDvlaCodeList = List.of("TestCode", "TestCode2", "C123456");

		// kept (for customers 1, 2, 4)
		List<String> customerDvlaCodeListForCustomer1 = new ArrayList<>(customerDvlaCodeList);
		customerDvlaCodeListForCustomer1.add("B123456");
		customerDvlaCodeListForCustomer1.add("A123456");

		List<String> customerDvlaCodeListForCustomer2 = new ArrayList<>(customerDvlaCodeList);
		customerDvlaCodeListForCustomer2.add("B123456");
		customerDvlaCodeListForCustomer2.add("A123456");
		List<String> customerDvlaCodeListForCustomer4 = new ArrayList<>(customerDvlaCodeList);
		customerDvlaCodeListForCustomer4.add("B123456");
		customerDvlaCodeListForCustomer4.add("D123456");
		customerDvlaCodeListForCustomer4.add("A123456");
		List<String> customerDvlaCodeListForCustomer3 = List.of("B123456");
		List<String> customerDvlaCodeListDuplicate = List.of(
				"TestCode",
				"TestCode2",
				"TestCode");
		List<String> customerDvlaCodeEmptyList = List.of(); // delete all

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(2L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				null,
				true,
				10,
				"customer_subsidiary_import_template.xlsx",
				customerDvlaCodeListForCustomer2,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(
						null,
						null,
						0,
						noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(301L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								BCxLocalizableException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								BCxLocalizableException.class,
								null,
								BCxLocalizableException.class
						))));

		// [1]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				null,
				null,
				carSegmentIdCarCountMap2,
				Map.of("other", 10, "total", 90),
				customerRrdiNumberCondition,
				true,
				2,
				null,
				customerDvlaCodeListDuplicate,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						BCxLocalizableException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.CUSTOMER_BASE, BCnCustomerReportPart.PROTOCOL, BCnCustomerReportPart.BONUS),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						List.of(BCsFacadeTestUtils.createProtocolId(101L)),
						List.of(
								BCsFacadeTestUtils.createBonusId(101L),
								BCsFacadeTestUtils.createBonusId(102L),
								BCsFacadeTestUtils.createBonusId(401L)),
						new BCcCustomerReportExpectedExceptions(
								null,
								null,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Mr."),
						2,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(401L),
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						4,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null
						))));

		// [2]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				null,
				null,
				carSegmentIdCarCountMap3,
				Map.of("OP", 10, "other", 10, "total", 50),
				null,
				true,
				10,
				null,
				customerDvlaCodeListForCustomer1,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						List.of(BCsFacadeTestUtils.createProtocolId(102L)),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								null,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(12L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Mr."),
						2,
						true,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(402L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(2L),
						"000806U",
						"000806U",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								BCxLocalizableException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null
						))));

		// [3]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(3L),
				null,
				null,
				carSegmentIdCarCountMap3,
				Map.of("OP", 10, "total", 40),
				null,
				true,
				10,
				null,
				customerDvlaCodeListForCustomer3,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(301L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Mr."),
						1,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(301L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								BCxLocalizableException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								BCxLocalizableException.class,
								null,
								BCxLocalizableException.class
						))));

		// [4]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(4L),
				null,
				null,
				Collections.emptyMap(),
				Map.of("OP", 10, "other", 10, "total", 20),
				null,
				true,
				10,
				null,
				customerDvlaCodeListForCustomer4,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER_LEASER,
						BCsFacadeTestUtils.createCustomerId(1002L),
						BCsFacadeTestUtils.createLanguageId(22L),
						List.of(BCsFacadeTestUtils.createProtocolId(401L), BCsFacadeTestUtils.createProtocolId(402L)),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Mr."),
						1,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						null,
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"GMBH",
						3,
						4,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null
						))));

		// [5]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				null,
				null,
				Collections.emptyMap(),
				Map.of("total", 100),
				salesAreaCondition,
				true,
				2,
				null,
				customerDvlaCodeList,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						List.of(BCsFacadeTestUtils.createProtocolId(10011L)),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								null,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(
						null,
						null,
						0,
						noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						null,
						BCsFacadeTestUtils.createCustomerId(1001L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						0,
						new BCcCustomerRrdiNumberExpectedExceptions(null))));

		// KAM

		// [6]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.KING_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				null,
				null,
				carSegmentIdCarCountMap4,
				Collections.emptyMap(),
				null,
				false,
				10,
				null,
				customerDvlaCodeEmptyList,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						List.of(BCsFacadeTestUtils.createProtocolId(101L)),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								null,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Mrs."),
						0,
						false,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcCustomerDocumentTestParameter(null, null, 0,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(301L),
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						0,
						new BCcCustomerRrdiNumberExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						))));

		// [7]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.KING_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(5L),
				null,
				null,
				carSegmentIdCarCountMap4,
				Collections.emptyMap(),
				null,
				false,
				10,
				null,
				customerDvlaCodeListDuplicate,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						BCxLocalizableException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						List.of(BCsFacadeTestUtils.createProtocolId(501L)),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								null,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(501L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Mrs."),
						0,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(301L),
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						0,
						new BCcCustomerRrdiNumberExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						))));

		// [8]
		parameterBag.add(new BCcCustomerFacadeTestParameter(BCsTestUserHelper.KING_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1002L),
				null,
				null,
				carSegmentIdCarCountMap5,
				Map.of("OP", 10, "other", 10, "total", 100),
				null,
				false,
				10,
				null,
				customerDvlaCodeListDuplicate,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						BCxLocalizableException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(
						null,
						null,
						0,
						noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(401L),
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						4,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null
						))));

		// BACK OFFICE

		// [9]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				null,
				false,
				10,
				null,
				customerDvlaCodeListForCustomer1,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						List.of(BCsFacadeTestUtils.createProtocolId(101L)),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								null,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CITY,
								BCnComparisonOperator.EQUALS,
								"Kronberg"),
						2,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(401L),
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						4,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null
						))));

		// [10]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				salesAreaCondition,
				false,
				2,
				null,
				customerDvlaCodeList,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						List.of(BCsFacadeTestUtils.createProtocolId(10011L)),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								null,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CITY,
								BCnComparisonOperator.EQUALS,
								"DonkersBonkers"),
						0,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(401L),
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						4,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null
						))));

		// HEAD OF KAM

		// [11]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				new BCcCustomerTestParameter(
						BCsFacadeTestUtils.createCustomerId(5L),
						null,
						null,
						carSegmentIdCarCountMap,
						Collections.emptyMap(),
						null,
						false,
						10,
						null,
						customerDvlaCodeEmptyList,
						new BCcCustomerExpectedExceptions(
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
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						List.of(BCsFacadeTestUtils.createProtocolId(501L)),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								null,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(
						null,
						null,
						0,
						noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(401L),
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						4,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null
						))));

		// [12]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.MANNS_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(4L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				null,
				false,
				10,
				null,
				customerDvlaCodeListForCustomer4,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(401L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.EMAIL,
								BCnComparisonOperator.EQUALS,
								"xyzž"),
						0,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(401L),
						BCsFacadeTestUtils.createCustomerId(1001L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						))));

		// HEAD OF B2B

		// [13]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				null,
				false,
				10,
				null,
				customerDvlaCodeList,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						List.of(BCsFacadeTestUtils.createProtocolId(101L)),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								null,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Mr."),
						2,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(402L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						))));

		// [14]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(2L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				null,
				false,
				10,
				null,
				customerDvlaCodeListForCustomer2,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Mr."),
						1,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(301L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						))));

		// B2B

		// [15]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				null,
				false,
				10,
				null,
				customerDvlaCodeEmptyList,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Mr."),
						2,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(301L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						))));

		// [16]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(2L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				null,
				false,
				10,
				null,
				customerDvlaCodeListForCustomer2,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						BCsFacadeTestUtils.createCustomerPersonId(11L),
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION,
								BCnComparisonOperator.EQUALS,
								"Mr."),
						1,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(401L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						))));

		// [17]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				salesAreaCondition,
				false,
				2,
				null,
				customerDvlaCodeList,
				new BCcCustomerExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(402L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						))));

		// [18]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				cityCondition,
				false,
				0,
				null,
				customerDvlaCodeList,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(
						null,
						null,
						0,
						accessDeniedExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(402L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(AccessDeniedException.class))));

		// [19]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(7L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				responsibleZoneManagerCondition,
				false,
				1,
				null,
				customerDvlaCodeList,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						BCxInvalidDataException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						0,
						false,
						noExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, noExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(402L),
						BCsFacadeTestUtils.createCustomerId(7L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						))));

		// SALES MANAGER

		// [20]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.SCHWARZ_PEUGEOT, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				null,
				false,
				2,
				null,
				customerDvlaCodeListForCustomer1,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						2,
						false,
						accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0,
						new BCcExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(301L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						0,
						new BCcCustomerRrdiNumberExpectedExceptions(AccessDeniedException.class))));

		// [21]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.SCHMIT_PEUGEOT,
				new BCcCustomerTestParameter(
						BCsFacadeTestUtils.createCustomerId(2L),
						null,
						null,
						carSegmentIdCarCountMap,
						Collections.emptyMap(),
						null,
						false,
						2,
						null,
						customerDvlaCodeList,
						new BCcCustomerExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, accessDeniedExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(301L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						0,
						new BCcCustomerRrdiNumberExpectedExceptions(AccessDeniedException.class))));

		// SALESMAN

		// [22]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				new BCcCustomerTestParameter(
						BCsFacadeTestUtils.createCustomerId(3L),
						null,
						null,
						carSegmentIdCarCountMap,
						Collections.emptyMap(),
						null,
						false,
						2,
						null,
						customerDvlaCodeList,
						new BCcCustomerExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0, accessDeniedExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(401L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						2,
						new BCcCustomerRrdiNumberExpectedExceptions(AccessDeniedException.class))));

		// [23]
		parameterBag.add(new BCcCustomerFacadeTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN, new BCcCustomerTestParameter(
				BCsFacadeTestUtils.createCustomerId(1001L),
				null,
				null,
				carSegmentIdCarCountMap,
				Collections.emptyMap(),
				null,
				false,
				0,
				null,
				customerDvlaCodeList,
				new BCcCustomerExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)),
				new BCcCustomerReportTestParameter(
						List.of(BCnCustomerReportPart.PROTOCOL),
						BCnCustomerReportType.CUSTOMER,
						null,
						BCsFacadeTestUtils.createLanguageId(25L),
						Collections.emptyList(),
						Collections.emptyList(),
						new BCcCustomerReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPersonTestParameter(
						null,
						null,
						1,
						false,
						accessDeniedExpectedExceptions),
				new BCcCustomerDocumentTestParameter(null, null, 0,
						accessDeniedExpectedExceptions),
				new BCcCustomerRrdiNumberTestParameter(
						BCsFacadeTestUtils.createCustomerRrdiNumberId(402L),
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createMandantId(1L),
						"668280Y",
						"668280Y",
						1,
						0,
						new BCcCustomerRrdiNumberExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class
						))));

		return parameterBag.getData();
	}

	private static BCiCustomerDvlaITO createCustomerDvlaITO(BCcDataId aCustomerDvlaId, String aDvlaCode) {
		BCigdCustomerDvlaITO newCustomerDvlaITO = new BCcgdCustomerDvlaITO();
		newCustomerDvlaITO.setCustomerDvlaId(aCustomerDvlaId);
		newCustomerDvlaITO.setDvlaCode(aDvlaCode);

		return newCustomerDvlaITO;
	}
}
