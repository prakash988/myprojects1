package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.text.ParseException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsProtocolFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: protocol facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:33 AM
 */
public final class BCsProtocolFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsProtocolFacadeTestParameterProvider}}
	 */
	public BCsProtocolFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		Date newValidSince;
		Date newValidUntil;
		try {
			newValidSince = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-12-01");
			newValidUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		BCcFilterBinaryCondition<Date> validSinceCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.VALID_SINCE,
				BCnComparisonOperator.GREATER_THAN_OR_EQUALS,
				newValidSince);

		String bulkScheduleExternalSystemProtocolDataExportFileName = "bulk_schedule_external_system_protocol_data_export_data.xlsx";

		// [0]
		parameterBag.add(new BCcProtocolFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						null,
						BCsFacadeTestUtils.createProtocolId(101L),
						bulkScheduleExternalSystemProtocolDataExportFileName,
						BCsFacadeTestUtils.createCustomerId(5L),
						BCsFacadeTestUtils.createKamDistrictId(402L),
						newValidSince,
						newValidUntil,
						BCsFacadeTestUtils.createProtocolTypeId(5001L),
						Collections.singletonList(BCsFacadeTestUtils.createPromoCodeId(1001L)),
						BCnProtocolState.IN_PROCESS,
						BCnProtocolResponsibleUserGroup.MANAGER,
						Arrays.asList(BCsFacadeTestUtils.createDealerId(1001L), BCsFacadeTestUtils.createDealerId(1002L)),
						Arrays.asList(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						null,
						14,
						new BCcProtocolExpectedExceptions(null)),
				new BCcProtocolHistoryTestParameter(
						BCsFacadeTestUtils.createProtocolId(101L),
						null,
						0,
						new BCcExpectedExceptions(null))));

		// [1]
		parameterBag.add(new BCcProtocolFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						null,
						BCsFacadeTestUtils.createProtocolId(402L),
						bulkScheduleExternalSystemProtocolDataExportFileName,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						Arrays.asList(BCsFacadeTestUtils.createDealerId(1001L), BCsFacadeTestUtils.createDealerId(1002L)),
						Arrays.asList(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						null,
						14,
						new BCcProtocolExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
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
								null)),
				new BCcProtocolHistoryTestParameter(
						BCsFacadeTestUtils.createProtocolId(401L),
						null,
						0,
						new BCcExpectedExceptions(null))));

		// [2]
		parameterBag.add(new BCcProtocolFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createProtocolId(402L),
						bulkScheduleExternalSystemProtocolDataExportFileName,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						Arrays.asList(BCsFacadeTestUtils.createDealerId(1001L), BCsFacadeTestUtils.createDealerId(1002L)),
						Arrays.asList(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						validSinceCondition,
						5,
						new BCcProtocolExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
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
								null)),
				new BCcProtocolHistoryTestParameter(
						BCsFacadeTestUtils.createProtocolId(401L),
						null,
						0,
						new BCcExpectedExceptions(null))));

		// [3]
		parameterBag.add(new BCcProtocolFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createProtocolId(402L),
						bulkScheduleExternalSystemProtocolDataExportFileName,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						Arrays.asList(BCsFacadeTestUtils.createDealerId(1001L), BCsFacadeTestUtils.createDealerId(1002L)),
						Arrays.asList(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						validSinceCondition,
						5,
						new BCcProtocolExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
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
								null)),
				new BCcProtocolHistoryTestParameter(
						BCsFacadeTestUtils.createProtocolId(401L),
						null,
						0,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null))));

		// [4]
		parameterBag.add(new BCcProtocolFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createCustomerId(1L),
						BCsFacadeTestUtils.createProtocolId(402L),
						bulkScheduleExternalSystemProtocolDataExportFileName,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						Arrays.asList(BCsFacadeTestUtils.createDealerId(1001L), BCsFacadeTestUtils.createDealerId(1002L)),
						Arrays.asList(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						validSinceCondition,
						5,
						new BCcProtocolExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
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
								null)),
				new BCcProtocolHistoryTestParameter(
						BCsFacadeTestUtils.createProtocolId(401L),
						null,
						0,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null))));

		return parameterBag.getData();
	}
}
