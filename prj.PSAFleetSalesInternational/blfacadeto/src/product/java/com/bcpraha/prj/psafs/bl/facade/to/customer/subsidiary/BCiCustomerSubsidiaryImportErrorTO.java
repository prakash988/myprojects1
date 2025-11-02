package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryImportErrorTO}
 * </p>
 * <p>
 * Description: Customer subsidiary import error TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2022 11:54
 */
public interface BCiCustomerSubsidiaryImportErrorTO extends BCiInputDataObject, BCiOutputDataObject {

	/**
	 * @return error type list
	 */
	List<BCnCustomerSubsidiaryImportErrorType> getErrorTypeList();

	/**
	 * @return field name list
	 */
	List<String> getFieldNameList();

}
