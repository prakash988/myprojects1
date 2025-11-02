package com.bcpraha.prj.sdsc.bl.facade.competition.trophy;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiTrophyTestParameter}
 * </p>
 * <p>
 * Description: Parameters for the test case
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/28/2019 9:50 AM
 */
public interface BCiTrophyTestParameter extends BCiCommonTestParameter {

	/**
	 * @return Expected exceptions
	 */
	BCiTrophyExpectedExceptions getTrophyExpectedExceptions();

	/**
	 * @return shelf size
	 */
	Integer getShelfSize();

	/**
	 * @return expected trophy widget list
	 */
	List<BCnWidgetType> getExpectedTrophyWidgetList();

	/**
	 * @return active
	 */
	Boolean getActive();

	/**
	 * @return record count
	 */
	Integer getRecordCount();

	/**
	 * @return start index
	 */
	Integer getStartIndex();

	/**
	 * @return trophy id
	 */
	BCcDataId getTrophyId();

	/**
	 * @return expected total count
	 */
	long getExpectedTotalCount();
}
