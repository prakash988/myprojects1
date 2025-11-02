package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>Title: {@link BCiUserRoleOTO}</p>
 * <p>Description: User role OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 553 $
 * @date 4.2.2013 17:38:40
 */
@PlTO
@BlTO
public interface BCiUserRoleOTO extends BCiOutputDataObject {

	/**
	 * @return the user role identifier
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ROLE_ENTITY.USER_ID_NULLABLE)
	BCcDataId getUserRoleId();

	/**
	 * @return market name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ROLE_ENTITY.MARKET_ID_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_MARKET_ENTITY.MARKET_CODE_LENGTH)
	String getMarketName();

	/**
	 * @return user role
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ROLE_ENTITY.USER_ROLE_DEF_ID_NULLABLE)
	BCnUserRole getUserRole();

	/**
	 * @return text
	 */
	String getText();

	/**
	 * @return is confidential data access allowed
	 */
	boolean isConfidentialDataAccessible();

	/**
	 * @return user sales area list
	 */
	@Valid
	List<BCiUserSalesAreaOTO> getUserSalesAreaList();

	/**
	 * @return is kam district supported
	 */
	boolean isKamDistrictSupported();

	/**
	 * @return kam portfolio id list
	 */
	@Valid
	List<BCiUserKamDistrictKeyValueOTO> getKamDistrictList();

	/* Field permissions */

	/**
	 * @return is confidential data access allowed field permission level
	 */
	BCnPermissionLevel getIsConfidentialDataAccessibleFieldPermissionLevel();

}
