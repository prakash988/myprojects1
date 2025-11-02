package com.bcpraha.prj.sdsc.bl.facade.competition.trophy;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCcTrophyTestParameter}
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
 * @date 5/28/2019 9:51 AM
 */
public class BCcTrophyTestParameter extends BCcCommonTestParameter implements BCiTrophyTestParameter {

	private final List<BCnWidgetType> expectedTrophyWidgetList;
	private final Integer shelfSize;
	private final Boolean active;
	private final Integer recordCount;
	private final Integer startIndex;
	private final BCcDataId trophyId;
	private final long expectedTotalCount;
	private final BCiTrophyExpectedExceptions trophyExpectedExceptions;

	/**
	 * Constructs {@link BCcTrophyTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aExpectedTrophyWidgetList expected
	 * @param aShelfSize the size of the shelf in the trophy overview
	 * @param aActive active
	 * @param aRecordCount record count
	 * @param aStartIndex start index
	 * @param aTrophyId trophy id
	 * @param aExpectedTotalCount expected total count
	 * @param aTrophyExpectedExceptions trophy expected exceptions
	 */
	public BCcTrophyTestParameter(
			BCiUserTestParameter aUserTestParameter,
			List<BCnWidgetType> aExpectedTrophyWidgetList,
			int aShelfSize,
			Boolean aActive,
			Integer aRecordCount,
			Integer aStartIndex,
			BCcDataId aTrophyId, long aExpectedTotalCount, BCiTrophyExpectedExceptions aTrophyExpectedExceptions) {

		super(aUserTestParameter);
		expectedTrophyWidgetList = aExpectedTrophyWidgetList;
		shelfSize = aShelfSize;
		active = aActive;
		recordCount = aRecordCount;
		startIndex = aStartIndex;
		trophyId = aTrophyId;
		expectedTotalCount = aExpectedTotalCount;
		trophyExpectedExceptions = aTrophyExpectedExceptions;
	}

	@Override
	public BCiTrophyExpectedExceptions getTrophyExpectedExceptions() {
		return trophyExpectedExceptions;
	}

	@Override
	public Integer getShelfSize() {
		return shelfSize;
	}

	@Override
	public List<BCnWidgetType> getExpectedTrophyWidgetList() {
		return expectedTrophyWidgetList;
	}

	@Override
	public Boolean getActive() {
		return active;
	}

	@Override
	public Integer getRecordCount() {
		return recordCount;
	}

	@Override
	public Integer getStartIndex() {
		return startIndex;
	}

	@Override
	public BCcDataId getTrophyId() {
		return trophyId;
	}

	@Override
	public long getExpectedTotalCount() {
		return expectedTotalCount;
	}
}
