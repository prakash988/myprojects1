package com.bcpraha.prj.sdbp.bl.facade.admin.carmodel;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;

/**
 * <p>
 * Title: {@link BCiCarModelSetTestParameter}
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
 * @date 7/19/2023 3:56 PM
 */
public interface BCiCarModelSetTestParameter extends BCiExpectedExceptionsProvider<BCiCarModelSetExpectedExceptions> {

	/**
	 * Gets car model set identifier
	 *
	 * @return car model set identifier
	 */
	BCcDataId getCarModelSetId();

	/**
	 * Gets expected car model set count
	 *
	 * @return expected car model set count
	 */
	Integer getExpectedCarModelSetCount();

	/**
	 * Gets list of car model identifiers
	 *
	 * @return list of car model identifiers
	 */
	List<BCcDataId> getCarModelIdList();

	/**
	 * Gets planning instrument type
	 * @return planning instrument type
	 */
	BCnPlanningInstrumentType getPlanningInstrumentType();

	/**
	 * Gets whether the Car Model Set Member Item List is expected empty
	 * @return true when the list is expected empty
	 */
	boolean isCarModelSetMemberItemListExpectedEmpty();

}
