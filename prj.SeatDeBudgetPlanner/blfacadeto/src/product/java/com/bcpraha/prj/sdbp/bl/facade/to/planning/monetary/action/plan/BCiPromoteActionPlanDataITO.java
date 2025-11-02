package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPromoteActionPlanDataITO}
 * </p>
 * <p>
 * Description: Promote action plan ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.02.2020 10:51
 */
@PlTO
public interface BCiPromoteActionPlanDataITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return promote action version id
	 */
	@NotNull
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return promote action version state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_STATE_NULLABLE)
	BCnPromoteActionVersionState getPromoteActionVersionState();

	/* Budget section */

	/**
	 * @return budget section state
	 */
	BCnPromoteActionSectionState getBudgetSectionState();

	/**
	 * @return budget planning document
	 */
	BCcDataId getBudgetPlanDocumentId();

	/**
	 * @return the budget
	 */
	BigDecimal getSimplePlanBudget();

	/**
	 * @return the volumeValue
	 */
	Integer getSimplePlanVolumeValue();

	/* TOC section */

	/**
	 * @return budget section state
	 */
	BCnPromoteActionSectionState getTocSectionState();

	/**
	 * @return internal document
	 */
	BCcDataId getTocInternalDocumentId();

	/**
	 * @return dealer document
	 */
	BCcDataId getTocDealerDocumentId();

	/**
	 * @return customer document
	 */
	BCcDataId getTocCustomerDocumentId();

	/**
	 * @return is reset of all promote action approvals enabled
	 */
	boolean isResetOfAllPromoteActionApprovalsEnabled();

}
