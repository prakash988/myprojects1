package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationExportType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationProtocolLevel;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationRestrictionType;

/**
 * <p>
 * Title: {@link BCsProtocolAuthorizationFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Protocol authorization facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/11/2021 10:12 AM
 */
public final class BCsProtocolAuthorizationFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsProtocolAuthorizationFacadeTestParameterProvider}}
	 */
	public BCsProtocolAuthorizationFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		Date referenceDate;
		try {
			referenceDate = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-12-01");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		// [0]
		parameterBag.add(new BCcProtocolAuthorizationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolAuthorizationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(2L),
						BCnProtocolAuthorizationType.DISCOUNT,
						BCnProtocolAuthorizationLevel.SUPERVISOR,
						BCnProtocolBehavior.STANDARD,
						BCnProtocolAuthorizationProtocolLevel.ALL,
						BCnProtocolAuthorizationRestrictionType.PERCENTAGE,
						false,
						false,
						referenceDate,
						BCnProtocolAuthorizationExportType.FILTERED,
						0,
						null,
						null,
						null,
						null,
						null,
						false,
						0,
						0,
						null,
						new BCcProtocolAuthorizationExpectedExceptions(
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
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null
						))));

		// [1]
		parameterBag.add(new BCcProtocolAuthorizationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolAuthorizationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCnProtocolAuthorizationType.MARGIN,
						BCnProtocolAuthorizationLevel.SUPERVISOR,
						BCnProtocolBehavior.STANDARD,
						BCnProtocolAuthorizationProtocolLevel.ALL,
						BCnProtocolAuthorizationRestrictionType.PERCENTAGE,
						false,
						false,
						null,
						BCnProtocolAuthorizationExportType.FILTERED,
						22,
						BCsFacadeTestUtils.createProtocolAuthorizationRestrictionId(213002L),
						null,
						null,
						null,
						BigDecimal.ONE,
						false,
						0,
						0,
						"standard_total_protocol_authorization_data_import_template.xlsm",
						new BCcProtocolAuthorizationExpectedExceptions(null))));

		// [2]
		parameterBag.add(new BCcProtocolAuthorizationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolAuthorizationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCnProtocolAuthorizationType.DISCOUNT,
						BCnProtocolAuthorizationLevel.SUPERVISOR,
						BCnProtocolBehavior.TENDER,
						BCnProtocolAuthorizationProtocolLevel.ALL,
						BCnProtocolAuthorizationRestrictionType.PERCENTAGE,
						false,
						false,
						null,
						BCnProtocolAuthorizationExportType.FILTERED,
						28,
						null,
						BCsFacadeTestUtils.createProtocolAuthorizationCarModelId(21201L),
						BCsFacadeTestUtils.createPromoCodeId(1001L),
						BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE,
						BigDecimal.valueOf(50),
						true,
						0,
						0,
						"tender_protocol_authorization_data_import_template.xlsm",
						new BCcProtocolAuthorizationExpectedExceptions(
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
								null,
								AccessDeniedException.class,
								null,
								null,
								null))));

		// [3]
		parameterBag.add(new BCcProtocolAuthorizationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolAuthorizationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCnProtocolAuthorizationType.DISCOUNT,
						BCnProtocolAuthorizationLevel.SUPERVISOR,
						BCnProtocolBehavior.TENDER,
						BCnProtocolAuthorizationProtocolLevel.ALL,
						BCnProtocolAuthorizationRestrictionType.PERCENTAGE,
						false,
						true,
						null,
						BCnProtocolAuthorizationExportType.ALL,
						28,
						null,
						BCsFacadeTestUtils.createProtocolAuthorizationCarModelId(21201L),
						BCsFacadeTestUtils.createPromoCodeId(1001L),
						BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE,
						BigDecimal.TEN,
						true,
						0,
						0,
						"tender_protocol_authorization_data_import_template.xlsm",
						new BCcProtocolAuthorizationExpectedExceptions(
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
								null,
								AccessDeniedException.class,
								null,
								null,
								null))));

		// [4]
		parameterBag.add(new BCcProtocolAuthorizationFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcProtocolAuthorizationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCnProtocolAuthorizationType.DISCOUNT,
						BCnProtocolAuthorizationLevel.SUPERVISOR,
						BCnProtocolBehavior.TENDER,
						BCnProtocolAuthorizationProtocolLevel.ALL,
						BCnProtocolAuthorizationRestrictionType.PERCENTAGE,
						false,
						true,
						referenceDate,
						BCnProtocolAuthorizationExportType.ALL,
						28,
						null,
						BCsFacadeTestUtils.createProtocolAuthorizationCarModelId(21201L),
						BCsFacadeTestUtils.createPromoCodeId(1001L),
						BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE,
						BigDecimal.TEN,
						true,
						0,
						0,
						"tender_protocol_authorization_data_import_template.xlsm",
						new BCcProtocolAuthorizationExpectedExceptions(AccessDeniedException.class))));

		// [5]
		parameterBag.add(new BCcProtocolAuthorizationFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcProtocolAuthorizationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCnProtocolAuthorizationType.DISCOUNT,
						BCnProtocolAuthorizationLevel.SUPERVISOR,
						BCnProtocolBehavior.TENDER,
						BCnProtocolAuthorizationProtocolLevel.ALL,
						BCnProtocolAuthorizationRestrictionType.PERCENTAGE,
						false,
						true,
						null,
						BCnProtocolAuthorizationExportType.ALL,
						28,
						null,
						BCsFacadeTestUtils.createProtocolAuthorizationCarModelId(21201L),
						BCsFacadeTestUtils.createPromoCodeId(1001L),
						BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE,
						BigDecimal.TEN,
						true,
						0,
						0,
						"tender_protocol_authorization_data_import_template.xlsm",
						new BCcProtocolAuthorizationExpectedExceptions(AccessDeniedException.class))));

		// [6]
		parameterBag.add(new BCcProtocolAuthorizationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolAuthorizationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCnProtocolAuthorizationType.DISCOUNT,
						BCnProtocolAuthorizationLevel.BACK_OFFICE,
						BCnProtocolBehavior.TENDER,
						BCnProtocolAuthorizationProtocolLevel.ALL,
						BCnProtocolAuthorizationRestrictionType.PERCENTAGE,
						false,
						true,
						null,
						BCnProtocolAuthorizationExportType.ALL,
						28,
						null,
						BCsFacadeTestUtils.createProtocolAuthorizationCarModelId(21201L),
						BCsFacadeTestUtils.createPromoCodeId(1001L),
						BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE,
						BigDecimal.TEN,
						true,
						0,
						0,
						"tender_protocol_authorization_data_import_template.xlsm",
						new BCcProtocolAuthorizationExpectedExceptions(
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
								null,
								IllegalStateException.class,
								null,
								AccessDeniedException.class,
								null,
								null,
								null))));

		// [7]
		parameterBag.add(new BCcProtocolAuthorizationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolAuthorizationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createMandantId(1L),
						BCnProtocolAuthorizationType.MARGIN,
						BCnProtocolAuthorizationLevel.BACK_OFFICE,
						BCnProtocolBehavior.STANDARD,
						BCnProtocolAuthorizationProtocolLevel.ALL,
						BCnProtocolAuthorizationRestrictionType.PERCENTAGE,
						false,
						true,
						null,
						BCnProtocolAuthorizationExportType.ALL,
						28,
						null,
						BCsFacadeTestUtils.createProtocolAuthorizationCarModelId(21201L),
						BCsFacadeTestUtils.createPromoCodeId(1001L),
						BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE,
						BigDecimal.TEN,
						true,
						0,
						0,
						"tender_protocol_authorization_data_import_template.xlsm",
						new BCcProtocolAuthorizationExpectedExceptions(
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
								null,
								IllegalStateException.class,
								null,
								AccessDeniedException.class,
								null,
								null,
								null))));

		return parameterBag.getData();
	}

}
