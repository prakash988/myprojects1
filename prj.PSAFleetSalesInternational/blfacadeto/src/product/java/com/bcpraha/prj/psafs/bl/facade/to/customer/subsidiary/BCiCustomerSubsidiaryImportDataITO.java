package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryImportDataITO}
 * </p>
 * <p>
 * Description: Customer subsidiary import data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2022 12:26
 */
public interface BCiCustomerSubsidiaryImportDataITO extends BCiInputDataObject {

	/**
	 * @return customer national ident
	 */
	String getCustomerNationalIdent();

	/**
	 * @return customer subsidiary list
	 */
	List<BCiCustomerSubsidiaryImportItemTO> getCustomerSubsidiaryList();

}
