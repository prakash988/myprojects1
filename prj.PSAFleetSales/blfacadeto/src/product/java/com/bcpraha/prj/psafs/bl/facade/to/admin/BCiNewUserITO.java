package com.bcpraha.prj.psafs.bl.facade.to.admin;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewUserITO}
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
 * @version $Rev: 550 $
 */

@PlTO
public interface BCiNewUserITO extends BCiInputDataObject {

	/**
	 * Gets login name of the user
	 * 
	 * @return login name of the user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LOGIN_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LOGIN_NAME_LENGTH)
	String getLoginName();
	
	/**
	 * Gets password of the user
	 * 
	 * @return password of the user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.PASSWORD_NULLABLE)
	@Size(max =  BCcgTOConstraintMetadata.DSY_USER_ENTITY.PASSWORD_LENGTH)
	String getPassword();
	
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
}
