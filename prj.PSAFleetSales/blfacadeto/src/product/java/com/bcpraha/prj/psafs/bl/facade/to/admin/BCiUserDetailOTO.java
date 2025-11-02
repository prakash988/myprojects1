package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiUserDetailOTO}
 * </p>
 * <p>
 * Description: User detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 10.6.2013 15:36:12
 * @version $Rev: 526 $
 */

@PlTO
public interface BCiUserDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets identifier of the user
	 * 
	 * @return identifier of the user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.USER_ID_NULLABLE)
	BCcDataId getUserId();

	/**
	 * Gets login name of the user
	 * 
	 * @return login name of the user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LOGIN_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LOGIN_NAME_LENGTH)
	String getLoginName();

	/**
	 * Gets first name of the user
	 * 
	 * @return first name of the user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.FIRST_NAME_LENGTH)
	String getFirstName();

	/**
	 * Gets last name of the user
	 * 
	 * @return first name of the user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LAST_NAME_LENGTH)
	String getLastName();

	/**
	 * Gets email of the user
	 * 
	 * @return email of the user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * Gets phone of the user
	 * 
	 * @return phone of the user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.PHONE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.PHONE_LENGTH)
	String getPhone();

	/**
	 * Gets list of user roles
	 * 
	 * @return list of user roles
	 */
	@Valid
	List<BCiUserRoleOTO> getUserRoleList();

	/**
	 * Gets list of user sales areas
	 * 
	 * @return list of user sales areas
	 */
	@Valid
	List<BCiUserSalesAreaOTO> getUserSalesAreaList();

	/**
	 * Gets active flag
	 * 
	 * @return isActive
	 */
	Boolean getIsActive();

	/**
	 * Gets the additional user info for single mandant
	 * 
	 * @return the additional user info for single mandant
	 */
	@Valid
	List<BCiMandantUserInfoOTO> getMandantUserList();

	/**
	 * Gets creator name
	 * 
	 * @return name
	 */
	String getCreatedByUserName();

	/**
	 * Gets creation date
	 * 
	 * @return date
	 */
	Date getCreatedAt();

	/**
	 * Gets ChangeUser name
	 * 
	 * @return user name
	 */
	String getChangedByUserName();

	/**
	 * Gets date of change
	 * 
	 * @return date
	 */
	Date getChangedAt();

	/* Action permissions */

	/**
	 * Indicates whether user can be modified or not
	 * 
	 * @return permission level for the user modification
	 */
	BCnPermissionLevel getUserModificationPermissionLevel();

	/**
	 * Indicates whether user be deleted or not
	 * 
	 * @return permission level for the user deletion
	 */
	BCnPermissionLevel getUserDeletionPermissionLevel();

	/**
	 * Indicates whether the user can merge users
	 * 
	 * @return permission level for the user merging
	 */
	BCnPermissionLevel getUserMergingPermissionLevel();

}
