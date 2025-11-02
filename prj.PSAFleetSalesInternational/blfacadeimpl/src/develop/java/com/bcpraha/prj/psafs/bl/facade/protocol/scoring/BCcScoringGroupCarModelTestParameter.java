package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcScoringGroupCarModelTestParameter}
 * </p>
 * <p>
 * Description: Scoring group car model test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 26.07.2023 9:18
 */
public class BCcScoringGroupCarModelTestParameter implements BCiScoringGroupCarModelTestParameter {

	private final BCcDataId scoringGroupId;
	private final BCcFilterBinaryCondition<?> scoringGroupFilterCondition;
	private final Integer expectedScoringGroupCount;

	private final Date referenceDate;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aScoringGroupId ScoringGroupId
	 * @param aScoringGroupFilterCondition ScoringGroupFilterCondition
	 * @param aExpectedScoringGroupCount ExpectedScoringGroupCount
	 * @param aReferenceDate ReferenceDate
	 * @param aExpectedExceptions ExpectedExceptions
	 */
	public BCcScoringGroupCarModelTestParameter(BCcDataId aScoringGroupId, BCcFilterBinaryCondition<?> aScoringGroupFilterCondition, Integer aExpectedScoringGroupCount, Date aReferenceDate, BCiExpectedExceptions aExpectedExceptions) {
		this.scoringGroupId = aScoringGroupId;
		this.scoringGroupFilterCondition = aScoringGroupFilterCondition;
		this.expectedScoringGroupCount = aExpectedScoringGroupCount;
		this.referenceDate = aReferenceDate;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return the expectedExceptions
	 */
	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getScoringGroupId() {
		return scoringGroupId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getScoringGroupFilterCondition() {
		return scoringGroupFilterCondition;
	}

	@Override
	public Integer getExpectedScoringGroupCarModelCount() {
		return expectedScoringGroupCount;
	}

	@Override
	public Date getReferenceDate() {
		return referenceDate;
	}
}
