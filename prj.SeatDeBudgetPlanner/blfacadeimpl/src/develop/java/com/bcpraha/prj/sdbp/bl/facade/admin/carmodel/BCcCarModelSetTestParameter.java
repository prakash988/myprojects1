package com.bcpraha.prj.sdbp.bl.facade.admin.carmodel;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;

/**
 * <p>
 * Title: {@link BCcCarModelSetTestParameter}
 * </p>
 * <p>
 * Description: Car model set test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/19/2023 3:55 PM
 */
public class BCcCarModelSetTestParameter implements BCiCarModelSetTestParameter {

	private final BCcDataId carModelSetId;
	private final Integer expectedCarModelSetCount;
	private final List<BCcDataId> carModelIdList;
	private final BCnPlanningInstrumentType planningInstrumentType;
	private final boolean isCarModelSetMemberItemListExpectedEmpty;
	private final BCiCarModelSetExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarModelFacadeTestParameter}
	 * @param aCarModelSetId car model set id
	 * @param aExpectedCarModelSetCount expected car model set count
	 * @param aCarModelIdList car model id list
	 * @param aPlanningInstrumentType planning instrument type
	 * @param aIsCarModelSetMemberItemListExpectedEmpty whether CarModelSetMemberItemList is expected to be empty
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarModelSetTestParameter(
			BCcDataId aCarModelSetId,
			Integer aExpectedCarModelSetCount,
			List<BCcDataId> aCarModelIdList,
			BCnPlanningInstrumentType aPlanningInstrumentType,
			boolean aIsCarModelSetMemberItemListExpectedEmpty,
			BCiCarModelSetExpectedExceptions aExpectedExceptions) {
		carModelSetId = aCarModelSetId;
		expectedCarModelSetCount = aExpectedCarModelSetCount;
		carModelIdList = aCarModelIdList;
		planningInstrumentType = aPlanningInstrumentType;
		isCarModelSetMemberItemListExpectedEmpty = aIsCarModelSetMemberItemListExpectedEmpty;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	@Override
	public Integer getExpectedCarModelSetCount() {
		return expectedCarModelSetCount;
	}

	@Override
	public List<BCcDataId> getCarModelIdList() {
		return carModelIdList;
	}

	@Override
	public BCnPlanningInstrumentType getPlanningInstrumentType() {
		return planningInstrumentType;
	}

	@Override
	public boolean isCarModelSetMemberItemListExpectedEmpty() {
		return isCarModelSetMemberItemListExpectedEmpty;
	}

	@Override
	public BCiCarModelSetExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
