package com.bcpraha.prj.sdbp.bl.facade.budget.baseline;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetTestParameter}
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
 * @date 8/5/2019 11:29 AM
 */
public class BCcBaselineBudgetTestParameter extends BCcCommonTestParameter
		implements BCiBaselineBudgetTestParameter {

	private final BCcDataId baselineBudgetId;
	private final BCcDataId sourceBaselineBudgetId;
	private final Integer expectedBaselineBudgetCount;
	private final String baselineBudgetPlanDocumentPath;
	private final BCiBaselineBudgetExpectedExceptions expectedExceptions;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aBaselineBudgetId identifier of the baseline budget
	 * @param aSourceBaselineBudgetId identifier of the source baseline budget
	 * @param aExpectedBaselineBudgetCount expected baseline budget count
	 * @param aBaselineBudgetPlanDocumentPath baseline budget plan document path
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcBaselineBudgetTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aBaselineBudgetId,
			BCcDataId aSourceBaselineBudgetId,
			Integer aExpectedBaselineBudgetCount,
			String aBaselineBudgetPlanDocumentPath,
			BCiBaselineBudgetExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		baselineBudgetId = aBaselineBudgetId;
		sourceBaselineBudgetId = aSourceBaselineBudgetId;
		expectedBaselineBudgetCount = aExpectedBaselineBudgetCount;
		baselineBudgetPlanDocumentPath = aBaselineBudgetPlanDocumentPath;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getBaselineBudgetId() {
		return baselineBudgetId;
	}

	@Override
	public BCcDataId getSourceBaselineBudgetId() {
		return sourceBaselineBudgetId;
	}

	@Override
	public Integer getExpectedBaselineBudgetCount() {
		return expectedBaselineBudgetCount;
	}

	@Override
	public String getBaselineBudgetPlanDocumentPath() {
		return baselineBudgetPlanDocumentPath;
	}

	@Override
	public BCiBaselineBudgetExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
