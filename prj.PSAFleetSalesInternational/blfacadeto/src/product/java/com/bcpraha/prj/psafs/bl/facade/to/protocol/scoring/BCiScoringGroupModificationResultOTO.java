package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupModificationResultOTO}
 * </p>
 * <p>
 * Description: Scoring group modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.01.2024 10:27
 */
@PlTO
public interface BCiScoringGroupModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is success
	 */
	boolean isSuccess();

	/**
	 * @return scoring group id
	 */
	BCcDataId getScoringGroupId();

	/**
	 * @return chained message list
	 */
	List<BCiSkippableMessageOTO> getSkippableMessageList();

}
