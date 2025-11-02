package com.bcpraha.prj.sdsc.bl.facade.community;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiCommunityActivityBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiActivityFacade}
 * </p>
 * <p>
 * Description: Activity facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 6.12.2016 13:07:50
 * @version $Rev: 1464 $
 */
@Validated
public interface BCiActivityFacade {

	/**
	 * Gets the list of community activities. If the member identifier is passed then the activities
	 * of the given member is returned
	 * 
	 * @param aMemberId the identifier of the member (optional)
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of community activities
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCommunityActivityBrowseViewOTO getActivityBrowseView(
			BCcDataId aMemberId,
			Integer aStartIndex,
			Integer aRecordCount);

}
