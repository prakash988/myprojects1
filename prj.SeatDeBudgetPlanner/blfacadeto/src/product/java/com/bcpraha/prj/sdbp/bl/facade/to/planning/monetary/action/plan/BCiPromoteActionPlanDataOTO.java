package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPromoteActionPlanDataOTO}
 * </p>
 * <p>
 * Description: Promote action approval data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.02.2020 8:55
 */
@PlTO
@BlTO
public interface BCiPromoteActionPlanDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return promote action version id
	 */
	@NotNull
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return version number
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VERSION_NUMBER_NULLABLE)
	Integer getVersionNumber();

	/**
	 * @return promote action version state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_STATE_NULLABLE)
	BCnPromoteActionVersionState getPromoteActionVersionState();


	/* Budget planning */

	/**
	 * @return budget section state
	 */
	BCnPromoteActionSectionState getBudgetSectionState();

	/**
	 * @return available budget action state list
	 */
	List<BCnPromoteActionSectionState> getAvailableBudgetSectionStateList();

	/**
	 * @return budget planning document
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getBudgetPlanDocument();

	/**
	 * @return the name of the user who modified the document
	 */
	String getBudgetPlanDocumentChangedByUserName();

	/**
	 * @return the date when the document was modified
	 */
	Date getBudgetPlanDocumentChangedAt();

	/**
	 * @return the budget
	 */
	@Min(0)
	BigDecimal getSimplePlanBudget();

	/**
	 * @return the volumeValue
	 */
	@Min(0)
	Integer getSimplePlanVolumeValue();

	/**
	 * @return budget section approval list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionApprovalItemOTO> getBudgetSectionApprovalList();

	/* TOC */

	/**
	 * @return budget section state
	 */
	BCnPromoteActionSectionState getTocSectionState();

	/**
	 * @return available TOC action state list
	 */
	List<BCnPromoteActionSectionState> getAvailableTocSectionStateList();

	/**
	 * @return internal document
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getTocInternalDocument();

	/**
	 * @return the name of the user who modified the document
	 */
	String getTocInternalDocumentChangedByUserName();

	/**
	 * @return the date when the document was modified
	 */
	Date getTocInternalDocumentChangedAt();

	/**
	 * @return dealer document
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getTocDealerDocument();

	/**
	 * @return the name of the user who modified the document
	 */
	String getTocDealerDocumentChangedByUserName();

	/**
	 * @return the date when the document was modified
	 */
	Date getTocDealerDocumentChangedAt();

	/**
	 * @return customer document
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getTocCustomerDocument();

	/**
	 * @return the name of the user who modified the document
	 */
	String getTocCustomerDocumentChangedByUserName();

	/**
	 * @return the date when the document was modified
	 */
	Date getTocCustomerDocumentChangedAt();

	/**
	 * @return toc section approval list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionApprovalItemOTO> getTocSectionApprovalList();

	/* Budget field permissions */

	/**
	 * @return permission level for viewing of the budget section data
	 */
	BCnPermissionLevel getBudgetSectionDataViewingPermissionLevel();

	/**
	 * @return permission level for generation of the budget plan template
	 */
	BCnPermissionLevel getBudgetPlanTemplateGenerationPermissionLevel();

	/**
	 * @return permission level for modification of the budget plan document
	 */
	BCnPermissionLevel getBudgetPlanDocumentModificationPermissionLevel();

	/**
	 * @return permission level for modification of "simple" plan modification (budget)
	 */
	BCnPermissionLevel getSimplePlanBudgetModificationPermissionLevel();

	/**
	 * @return permission level for modification of "simple" plan modification (volume value)
	 */
	BCnPermissionLevel getSimplePlanVolumeValueModificationPermissionLevel();

	/* TOC field permissions */

	/**
	 * @return permission level for viewing of the TOC section data
	 */
	BCnPermissionLevel getTocSectionDataViewingPermissionLevel();

	/**
	 * @return permission level for modification of the internal document
	 */
	BCnPermissionLevel getTocInternalDocumentModificationPermissionLevel();

	/**
	 * @return permission level for modification of the dealer document
	 */
	BCnPermissionLevel getTocDealerDocumentModificationPermissionLevel();

	/**
	 * @return permission level for modification of the customer document
	 */
	BCnPermissionLevel getTocCustomerDocumentModificationPermissionLevel();

	/* Action permission */

	/**
	 * Indicates whether "promote action version plan data" can be modified or not
	 *
	 * @return permission level for the "promote action version plan data" modification
	 */
	BCnPermissionLevel getPromoteActionPlanDataModificationPermissionLevel();

}
