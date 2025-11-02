package com.bcpraha.prj.sdsc.bl.facade.to.community.activity;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;

/**
 * <p>
 * Title: {@link BCiCommunityActivityItemOTO}
 * </p>
 * <p>
 * Description: The community activity item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 21. 10. 2016 15:59:33
 * @version $Rev$
 */
@PlTO
public interface BCiCommunityActivityItemOTO extends BCiOutputDataObject {

	/**
	 * @return the type of the activity
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_TYPE_NULLABLE)
	BCnCommunityActivityType getActivityType();

	/**
	 * @return the member
	 */
	@Valid
	@NotNull
	BCiMemberInfoOTO getMember();

	/**
	 * @return the activity text
	 */
	@NotNull
	String getText();

	/**
	 * @return the date/time of the activity
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_AT_NULLABLE)
	Date getActivityAt();

}
