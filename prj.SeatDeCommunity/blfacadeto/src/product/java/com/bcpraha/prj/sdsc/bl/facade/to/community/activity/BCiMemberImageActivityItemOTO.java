package com.bcpraha.prj.sdsc.bl.facade.to.community.activity;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiMemberImageActivityItemOTO}
 * </p>
 * <p>
 * Description: The member image activity item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 5. 12. 2016 11:50:33
 * @version $Rev$
 */
@PlTO(idProperty = "memberImageId")
public interface BCiMemberImageActivityItemOTO extends BCiCommunityActivityItemOTO {

	/**
	 * @return the identifier of the member image
	 */
	@NotNull
	BCcDataId getMemberImageId();
}
