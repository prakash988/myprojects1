package com.bcpraha.prj.sdsc.bl.facade.to.community.member;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiMemberInfoOTO}
 * </p>
 * <p>
 * Description: The community member info OTO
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
 * @date 9. 10. 2016 21:22:35
 */
@PlTO(idProperty = "memberId")
public interface BCiMemberInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the member
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.MEMBER_ID_NULLABLE)
	BCcDataId getMemberId();

	/**
	 * @return the first name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.FIRST_NAME_LENGTH)
	String getFirstName();

	/**
	 * @return the last name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSY_USER_ENTITY.LAST_NAME_LENGTH)
	String getLastName();

	/**
	 * @return the display (formatted) name
	 */
	String getDisplayName();

	/**
	 * @return the identifier of the member image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.IMAGE_ID_NULLABLE)
	BCcDataId getMemberImageId();

	/* Permissions  */

	/**
	 * @return member viewing permission level
	 */
	BCnPermissionLevel getMemberViewingPermissionLevel();

}
