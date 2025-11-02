package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsProtocolAccountingDefinitionFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Protocol accounting definition facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 22.05.2023 10:38
 */
public final class BCsProtocolAccountingDefinitionFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsProtocolAccountingDefinitionFacadeTestParameterProvider}}
	 */
	public BCsProtocolAccountingDefinitionFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		Date validSinceForCreate;
		Date validUntilForCreate;
		try {
			validSinceForCreate = BCsDateTimeUtils.createCurrentDate();
			validUntilForCreate = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		// [0]
		parameterBag.add(new BCcProtocolAccountingDefinitionFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolAccountingDefinitionTestParameter(
						null,
						BCsFacadeTestUtils.createPromoCodeId(1101L),
						BCsFacadeTestUtils.createSubSubChannelId(11L),
						4,
						"protocol_accounting_definition.xlsx",
						validSinceForCreate,
						validUntilForCreate,
						null,
						null,
						new BCcProtocolAccountingDefinitionExpectedExceptions(null))));

		// [1]
		parameterBag.add(new BCcProtocolAccountingDefinitionFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolAccountingDefinitionTestParameter(
						null,
						BCsFacadeTestUtils.createPromoCodeId(1101L),
						BCsFacadeTestUtils.createSubSubChannelId(12L),
						4,
						"protocol_accounting_definition.xlsx",
						validSinceForCreate,
						validUntilForCreate,
						null,
						null,
						new BCcProtocolAccountingDefinitionExpectedExceptions(null))));

		// [2]
		parameterBag.add(new BCcProtocolAccountingDefinitionFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolAccountingDefinitionTestParameter(
						null,
						BCsFacadeTestUtils.createPromoCodeId(1111L),
						BCsFacadeTestUtils.createSubSubChannelId(11L),
						4,
						"protocol_accounting_definition.xlsx",
						validSinceForCreate,
						validUntilForCreate,
						null,
						null,
						new BCcProtocolAccountingDefinitionExpectedExceptions(null))));

		// [3]
		parameterBag.add(new BCcProtocolAccountingDefinitionFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolAccountingDefinitionTestParameter(
						null,
						BCsFacadeTestUtils.createPromoCodeId(1111L),
						BCsFacadeTestUtils.createSubSubChannelId(12L),
						4,
						"protocol_accounting_definition.xlsx",
						validSinceForCreate,
						validUntilForCreate,
						null,
						null,
						new BCcProtocolAccountingDefinitionExpectedExceptions(null))));

		return parameterBag.getData();
	}
}
