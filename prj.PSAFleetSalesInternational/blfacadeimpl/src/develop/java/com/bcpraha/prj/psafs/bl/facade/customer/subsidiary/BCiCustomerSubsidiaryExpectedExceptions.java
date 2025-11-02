package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer subsidiary expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/8/2022 6:02 PM
 */
public interface BCiCustomerSubsidiaryExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected generation customer subsidiary data import template exception
	 */
	Class<?> getExpectedGenerationCustomerSubsidiaryDataImportTemplateException();

	/**
	 * @return expected importing customer subsidiary data exception
	 */
	Class<?> getExpectedImportingCustomerSubsidiaryDataException();
}
