package com.bcpraha.prj.sdsc.bl.facade.to.community.member;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiMemberViewOTO}
 * </p>
 * <p>
 * Description: The member view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 9. 11. 2016 20:02:45
 * @version $Rev$
 */
@PlTO
public interface BCiMemberViewOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the member
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_MEMBER_ENTITY.MEMBER_ID_NULLABLE)
	BCcDataId getMemberId();

	/**
	 * @return permission level for viewing the member's contact list
	 */
	BCnPermissionLevel getViewMemberContactListPermissionLevel();

	/**
	 * @return permission level for viewing the member detail data
	 */
	BCnPermissionLevel getViewMemberDetailPermissionLevel();

	/**
	 * @return permission level for viewing the member activity list
	 */
	BCnPermissionLevel getViewMemberActivityListPermissionLevel();

}
