package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryImportReportDataOTO}
 * </p>
 * <p>
 * Description: Customer subsidiary import data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2022 11:41
 */
public interface BCiCustomerSubsidiaryImportReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return customer code
	 */
	String getCustomerCode();

	/**
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return customer legal name
	 */
	String getCustomerLegalName();

	/**
	 * @return import date
	 */
	Date getImportDate();

	/**
	 * @return render errors
	 */
	boolean isErrorDataSupported();

	/**
	 * @return customer subsidiary list
	 */
	List<BCiCustomerSubsidiaryImportItemTO> getCustomerSubsidiaryList();

}
