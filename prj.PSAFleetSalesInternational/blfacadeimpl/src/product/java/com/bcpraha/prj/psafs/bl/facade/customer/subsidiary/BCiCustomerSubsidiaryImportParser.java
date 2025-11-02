package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import java.io.InputStream;

import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportDataITO;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryImportParser}
 * </p>
 * <p>
 * Description: Customer subsidiary import parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2022 12:24
 */
public interface BCiCustomerSubsidiaryImportParser {

	/**
	 * @param aInputStream input stream
	 * @return customer subsidiary import data
	 */
	BCiCustomerSubsidiaryImportDataITO parse(InputStream aInputStream);

}
