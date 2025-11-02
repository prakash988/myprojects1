package com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryImportResultOTO}
 * </p>
 * <p>
 * Description: Customer subsidiary import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2022 11:59
 */
@PlTO
public interface BCiCustomerSubsidiaryImportResultOTO extends BCiOutputDataObject {

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return error list
	 */
	List<String> getErrorList();

	/**
	 * @return document id (log)
	 */
	BCcDataId getDocumentId();

}
