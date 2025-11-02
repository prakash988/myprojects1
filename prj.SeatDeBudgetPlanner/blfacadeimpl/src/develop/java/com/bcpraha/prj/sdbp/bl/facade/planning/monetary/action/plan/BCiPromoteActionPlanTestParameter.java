package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiPromoteActionPlanTestParameter}
 * </p>
 * <p>
 * Description: promote action plan test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/23/2019 12:08 PM
 */
public interface BCiPromoteActionPlanTestParameter {

	/**
	 * @return promote action version Id
	 */
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return promote action section approval id
	 */
	BCcDataId getPromoteActionSectionApprovalId();

	/**
	 * @return simple plan budget
	 */
	BigDecimal getSimplePlanBudget();

	/**
	 * @return simple plan volume value
	 */
	Integer getSimplePlanVolumeValue();

	/**
	 * @return budget planning document
	 */
	String getBudgetPlanDocumentPath();

	/**
	 * @return internal document
	 */
	BCcDataId getTocInternalDocumentId();

	/**
	 * @return dealer document
	 */
	BCcDataId getTocDealerDocumentId();

	/**
	 * @return dealer document
	 */
	BCcDataId getTocCustomerDocumentId();

	/**
	 * @return planned budget sum
	 */
	Double getExpectedPlannedBudget();

	/**
	 * @return expected planned volume value
	 */
	Integer getExpectedPlannedVolumeValue();


	/**
	 * @return expected exceptions
	 */
	BCiPromoteActionPlanExpectedExceptions getExpectedExceptions();
}
