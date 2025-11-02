package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedUserITO}
 * </p>
 * <p>
 * Description: User detail ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev: 526 $
 * @date 10.6.2013 15:36:12
 */

@PlTO
public interface BCiChangedUserITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	@NotNull
	BCcDataId getUserId();

	/**
	 * @return email
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.EMAIL_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.EMAIL_LENGTH)
	String getEmail();

	/**
	 * @return phone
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
	List<BCiUserRoleITO> getUserRoleList();

}
