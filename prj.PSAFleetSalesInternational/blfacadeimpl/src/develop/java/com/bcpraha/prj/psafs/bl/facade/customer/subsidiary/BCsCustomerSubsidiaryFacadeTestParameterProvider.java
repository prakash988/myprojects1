package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCustomerSubsidiaryFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: The customer subsidiary facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/8/2022 6:17 PM
 */
public class BCsCustomerSubsidiaryFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcFilterBinaryCondition<String> customerSubsidiaryCondition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				BCnComparisonOperator.CONTAINS,
				"a");

		Date newValidSince;
		Date newValidUntil;
		try {
			newValidSince = BCsDateTimeUtils.parseDateStringInDefaultFormat("2021-12-01");
			newValidUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2022-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcCustomerSubsidiaryFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCustomerSubsidiaryTestParameter(
						null,
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createCustomerId(2L),
						customerSubsidiaryCondition,
						newValidSince,
						newValidUntil,
						"customer_subsidiary_import_template_new.xlsx",
						0,
						new BCcCustomerSubsidiaryExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null))));

		// [1]
		parameterBag.add(new BCcCustomerSubsidiaryFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCustomerSubsidiaryTestParameter(
						null,
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createCustomerId(5L),
						customerSubsidiaryCondition,
						newValidSince,
						newValidUntil,
						"customer_subsidiary_import_template_new.xlsx",
						0,
						new BCcCustomerSubsidiaryExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null))));

		return parameterBag.getData();
	}
}
