package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.document;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiPromoteActionDocumentTestParameter}
 * </p>
 * <p>
 * Description: promote action document facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/5/2019 11:41 AM
 */
public interface BCiPromoteActionDocumentTestParameter
		extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return promote action id
	 */
	BCcDataId getPromoteActionId();

	/**
	 * @return promote action version id
	 */
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return promote action document id
	 */
	BCcDataId getPromoteActionDocumentId();

	/**
	 * @return expected promote action document count
	 */
	Integer getExpectedPromoteActionDocumentCount();

}
