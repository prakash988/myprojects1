package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiScoringGroupCarModelTestParameter}
 * </p>
 * <p>
 * Description: BCiScoringGroupCarModelTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 14:45
 */
public interface BCiScoringGroupCarModelTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {


    /**
     * @return scoring group
     */
    BCcDataId getScoringGroupId();

    /**
     * Gets the scoring group filtering condition
     *
     * @return the scoring group filtering condition
     */
    BCcFilterBinaryCondition<?> getScoringGroupFilterCondition();

    /**
     * Gets expected number of found scoring group car model count
     *
     * @return expected number of found scoring group car model count
     */
    Integer getExpectedScoringGroupCarModelCount();

    /**
     *  Gets the ReferenceDate
     * @return ReferenceDate
     */
    Date getReferenceDate();
}
