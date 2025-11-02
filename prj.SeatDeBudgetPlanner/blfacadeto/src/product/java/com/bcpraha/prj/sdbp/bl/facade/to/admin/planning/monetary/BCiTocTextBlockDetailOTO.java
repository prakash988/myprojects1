package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiTocTextBlockDetailOTO}
 * </p>
 * <p>
 * Description: TOC text block detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2022 12:32
 */
@PlTO
@BlTO
public interface BCiTocTextBlockDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets toc text block id.
	 *
	 * @return the toc text block id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_NULLABLE)
	BCcDataId getTocTextBlockId();

	/**
	 * Gets toc text block code.
	 *
	 * @return the toc text block code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_CODE_NULLABLE)
	String getTocTextBlockCode();

	/**
	 * Gets toc category name.
	 *
	 * @return the toc category name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_CATEGORY_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getTocCategory();

	/**
	 * Gets keyword.
	 *
	 * @return the keyword
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.KEYWORD_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.KEYWORD_LENGTH)
	String getKeyword();

	/**
	 * Is active boolean.
	 *
	 * @return the boolean
	 */
	boolean isActive();

	/**
	 * @return is used
	 */
	boolean isUsed();

	/**
	 * Is for internal boolean.
	 *
	 * @return the boolean
	 */
	boolean isForInternal();

	/**
	 * Is for dealer boolean.
	 *
	 * @return the boolean
	 */
	boolean isForDealer();

	/**
	 * Is for customer boolean.
	 *
	 * @return the boolean
	 */
	boolean isForCustomer();

	/**
	 * Gets formatted text.
	 *
	 * @return the formatted text
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.FORMATTED_TEXT_NULLABLE)
	String getFormattedText();

	/**
	 * Is for important boolean.
	 *
	 * @return the boolean
	 */
	boolean isImportant();

	/**
	 * Gets created by user name.
	 *
	 * @return the name of the user who created the action
	 */
	String getCreatedByUserName();

	/**
	 * Gets created at.
	 *
	 * @return the date when the action was created
	 */
	Date getCreatedAt();

	/**
	 * Gets changed by user name.
	 *
	 * @return the name of the user who modified the action
	 */
	String getChangedByUserName();

	/**
	 * Gets changed at.
	 *
	 * @return the date when the action was modified
	 */
	Date getChangedAt();

	/* Validation data */

	/**
	 * @return max toc text block size
	 */
	Integer getMaxTocTextBlockSize();

	/* Activity permissions */

	/**
	 * @return permission level for toc text block creation
	 */
	BCnPermissionLevel getTocTextBlockCreationPermissionLevel();

	/**
	 * @return permission level for toc text block copying
	 */
	BCnPermissionLevel getTocTextBlockCopyingPermissionLevel();

	/**
	 * Indicates whether "toc text block" can be modified or not
	 *
	 * @return permission level for the "toc text block" modification
	 */
	BCnPermissionLevel getTocTextBlockModificationPermissionLevel();

	/**
	 * Indicates whether "toc text block" can be deleted or not
	 *
	 * @return permission level for the "toc text block" deletion
	 */
	BCnPermissionLevel getTocTextBlockDeletionPermissionLevel();

	/**
	 * Indicates whether "toc text block promote action list" can be seen or not
	 *
	 * @return permission level for the "toc text block promote action list" view
	 */
	BCnPermissionLevel getViewTocTextBlockPromoteActionListPermissionLevel();

	/**
	 * Gets toc category field permission level
	 *
	 * @return toc category field permission level
	 */
	BCnPermissionLevel getTocCategoryFieldPermissionLevel();

	/**
	 * Gets is for internal field permission level
	 *
	 * @return is for internal field permission level
	 */
	BCnPermissionLevel getIsForInternalFieldPermissionLevel();

	/**
	 * Gets is for dealer field permission level
	 *
	 * @return is for dealer field permission level
	 */
	BCnPermissionLevel getIsForDealerFieldPermissionLevel();

	/**
	 * Gets is for customer field permission level
	 *
	 * @return is for customer field permission level
	 */
	BCnPermissionLevel getIsForCustomerFieldPermissionLevel();

	/**
	 * Gets formatted text field permission level
	 *
	 * @return formatted text field permission level
	 */
	BCnPermissionLevel getFormattedTextFieldPermissionLevel();

	/**
	 * Gets is important field permission level
	 *
	 * @return is important field permission level
	 */
	BCnPermissionLevel getIsImportantFieldPermissionLevel();
}
