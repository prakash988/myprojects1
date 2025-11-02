package com.bcpraha.prj.sdsc.bl.facade.to.community.member;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiMemberDetailOTO}
 * </p>
 * <p>
 * Description: The member detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 9. 11. 2016 20:53:20
 */
@PlTO
public interface BCiMemberDetailOTO extends BCiMemberInfoOTO, BCiVersionable {

	/**
	 * @return the name of the dealer
	 */
	String getDealerName();

	/**
	 * @return the dealer's street
	 */
	String getDealerStreet();

	/**
	 * @return the dealer's zip and city
	 */
	String getDealerZipAndCity();

	/**
	 * @return the email
	 */
	@Nullable(BCcgTOConstraintMetadata.DSY_USER_ENTITY.SC_EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.SC_EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return the hobby description
	 */
	@Nullable(BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.HOBBY_DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.HOBBY_DESCRIPTION_LENGTH)
	String getHobbyDescription();

	/**
	 * @return the (email) signature
	 */
	@Nullable(BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.SIGNATURE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.SIGNATURE_LENGTH)
	String getSignature();

	/**
	 * @return the email notification type
	 */
	@Nullable(BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.EMAIL_NOTIFICATION_TYPE_NULLABLE)
	BCnEmailNotificationType getEmailNotificationType();

	/* Activity permissions */

	/**
	 * Indicates whether the "signature" can be shown
	 *
	 * @return permission level for the "signature" showing
	 */
	BCnPermissionLevel getViewSignaturePermissionLevel();

	/**
	 * Indicates whether the "email notification type" can be shown
	 *
	 * @return permission level for the "email notification type" showing
	 */
	BCnPermissionLevel getViewEmailNotificationTypePermissionLevel();

	/**
	 * Indicates whether the "member image" can be modified or not
	 *
	 * @return permission level for the "member image" modification
	 */
	BCnPermissionLevel getMemberImageModificationPermissionLevel();

	/**
	 * Indicates whether the "member hobby" can be modified or not
	 *
	 * @return permission level for the "member hobby" modification
	 */
	BCnPermissionLevel getMemberHobbyDescriptionModificationPermissionLevel();

	/**
	 * Indicates whether the "member signature" can be modified or not
	 *
	 * @return permission level for the "member signature" modification
	 */
	BCnPermissionLevel getMemberSignatureModificationPermissionLevel();

	/**
	 * Indicates whether the "member email notification type" can be modified or not
	 *
	 * @return permission level for the "member email notification type" modification
	 */
	BCnPermissionLevel getMemberEmailNotificationTypeModificationPermissionLevel();

	/**
	 * Indicates whether the email can be sent to the member
	 *
	 * @return permission level for the email sending
	 */
	BCnPermissionLevel getMemberEmailSendingPermissionLevel();

	/**
	 * Indicates whether the contact request can be sent to the member
	 *
	 * @return permission level for the contact request sending
	 */
	BCnPermissionLevel getMemberContactRequestSendingPermissionLevel();

	/**
	 * Indicates whether the member contact can be deleted
	 *
	 * @return permission level for the contact deletion
	 */
	BCnPermissionLevel getMemberContactDeletionPermissionLevel();

}
