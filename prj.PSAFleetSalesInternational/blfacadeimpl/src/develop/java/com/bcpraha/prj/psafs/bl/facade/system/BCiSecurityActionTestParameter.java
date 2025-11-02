package com.bcpraha.prj.psafs.bl.facade.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiSecurityActionTestParameter}
 * </p>
 * <p>
 * Description: SecurityActionTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 03-05-2023 10:35
 */
public interface BCiSecurityActionTestParameter extends BCiExpectedExceptionsProvider<BCiSecurityActionExpectedExceptions> {

    /**
     * @return ApplicationVersionId
     */
    BCcDataId getApplicationVersionId();

    /**
     * @return ExpectedSecurityActionCount
     */
    Integer getExpectedSecurityActionCount();

}
