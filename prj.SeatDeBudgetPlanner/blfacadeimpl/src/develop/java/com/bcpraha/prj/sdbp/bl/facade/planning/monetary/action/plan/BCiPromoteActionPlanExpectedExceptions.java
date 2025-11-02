package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan;

/**
 * <p>
 * Title: {@link BCiPromoteActionPlanExpectedExceptions}
 * </p>
 * <p>
 * Description: Promote action version expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/21/2020 12:56 PM
 */
public interface BCiPromoteActionPlanExpectedExceptions {

	/**
	 * @return expected promote action plan data exception
	 */
	Class<?> getExpectedViewPromoteActionPlanDataException();

	/**
	 * @return expected promote action plan data modification exception
	 */
	Class<?> getExpectedPromoteActionPlanDataModificationException();

	/**
	 * @return expected promote action plan template generation exception
	 */
	Class<?> getExpectedPromoteActionPlanTemplateGenerationException();

	/**
	 * Gets expected promote action toc document generation exception
	 *
	 * @return expected promote action toc document generation exception
	 */
	Class<?> getExpectedPromoteActionTocDocumentGenerationException();

	/**
	 * @return expected promote action approval state modification exception
	 */
	Class<?> getExpectedPromoteActionApprovalStateModificationException();

	/**
	 * @return expected available promote action version state list exception
	 */
	Class<?> getExpectedAvailablePromoteActionVersionStateListException();
}
