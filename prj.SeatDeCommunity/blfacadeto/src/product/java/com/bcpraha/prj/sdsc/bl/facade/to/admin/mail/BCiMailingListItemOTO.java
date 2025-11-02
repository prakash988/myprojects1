package com.bcpraha.prj.sdsc.bl.facade.to.admin.mail;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiMailingListItemOTO}
 * </p>
 * <p>
 * Description: Mailing list item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.03.2024 12:14
 */
@PlTO(idProperty = "mailingListItemId")
@BlTO
public interface BCiMailingListItemOTO extends BCiOutputDataObject {

	/**
	 * @return mailing
	 */
	BCcDataId getMailingListItemId();

	/**
	 * @return email
	 */
	@Nullable(BCcgTOConstraintMetadata.DSY_MAILING_LIST_ITEM_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_MAILING_LIST_ITEM_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return change timestamp
	 */
	Long getChangeTimestamp();

	/**
	 * @return mailing list item modification permission level
	 */
	BCnPermissionLevel getMailingListItemModificationPermissionLevel();

	/**
	 * @return mailing list item deletion permission level
	 */
	BCnPermissionLevel getMailingListItemDeletionPermissionLevel();

}
