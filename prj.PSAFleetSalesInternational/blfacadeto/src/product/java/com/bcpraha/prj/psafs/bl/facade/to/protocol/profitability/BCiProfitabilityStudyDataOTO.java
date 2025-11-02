package com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolProfitabilityStudyState;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyDataOTO}
 * </p>
 * <p>
 * Description: Profitability study data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.06.2021 9:54
 */
@PlTO
public interface BCiProfitabilityStudyDataOTO extends BCiOutputDataObject {

	/**
	 * @return current profitability study
	 */
	@Nullable(true)
	BCiProfitabilityStudyInfoOTO getCurrentProfitabilityStudy();

	/**
	 * @return protocol study expired at
	 */
	Date getProtocolStudyExpiredAt();

	/**
	 * @return protocol profitability study state
	 */
	BCnProtocolProfitabilityStudyState getProtocolProfitabilityStudyState();

	/**
	 * @return profitability study list
	 */
	@Valid
	List<BCiProfitabilityStudyItemOTO> getProfitabilityStudyList();

	/* FA approval */

	/**
	 * @return financial approval id
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * @return financial approval state
	 */
	BCnProtocolFinancialApprovalState getProtocolFinancialApprovalState();

	/* Permissions */

	/**
	 * Indicates "profitability study" view
	 *
	 * @return permission level for the "profitability study" view
	 */
	BCnPermissionLevel getViewProfitabilityStudyDataPermissionLevel();

	/**
	 * Indicates whether "profitability study" can be created or not
	 *
	 * @return permission level for the "profitability study" creation
	 */
	BCnPermissionLevel getProfitabilityStudyCreationPermissionLevel();

	/**
	 * Indicates whether "profitability study" can be created or not
	 *
	 * @return permission level for the "profitability study" creation
	 */
	BCnPermissionLevel getProfitabilityStudyManualCreationPermissionLevel();

	/**
	 * Indicates whether "profitability study" can be created or not
	 *
	 * @return permission level for the "profitability study" creation
	 */
	BCnPermissionLevel getProfitabilityStudyAutomaticCreationPermissionLevel();

	/**
	 * Indicates whether "profitability study" can be updated or not
	 *
	 * @return permission level for the "profitability study" updated
	 */
	BCnPermissionLevel getProfitabilityStudyDataUpdateSchedulingPermissionLevel();

	/**
	 * Indicates whether "profitability study" can be created or not
	 *
	 * @return permission level for the "profitability study" creation
	 */
	BCnPermissionLevel getExternalProfitabilityStudyViewingPermissionLevel();

	/**
	 * Indicates whether "profitability study message" can be viewed or not
	 *
	 * @return permission level for the "profitability study message" viewing
	 */
	BCnPermissionLevel getProfitabilityStudyMessageListViewingPermissionLevel();

	/**
	 * @return protocol financial approval state field viewing permission level
	 */
	BCnPermissionLevel getProtocolFinancialApprovalStateFieldViewingPermissionLevel();

	/**
	 * @return profitability approval creation permission level
	 */
	BCnPermissionLevel getFinancialApprovalCreationPermissionLevel();

	/**
	 * @return financial approval viewing permission level
	 */
	BCnPermissionLevel getFinancialApprovalViewingPermissionLevel();
}
