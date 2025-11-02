package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCapReferenceTestParameter}
 * </p>
 * <p>
 * Description: Cap Reference Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.02.2022 16:53
 */
public interface BCiCapReferenceTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return expected CAP reference count
	 */
	Integer getExpectedCapReferenceCount();

	/**
	 * @return external car model version ID
	 */
	BCcDataId getExternalCarModelVersionId();
}
