package com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;

/**
 * <p>
 * Title: {@link BCiCarModelVersionAssignmentDetailOTO}
 * </p>
 * <p>
 * Description: Car model version assignment detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.11.2021 15:31
 */
@PlTO
public interface BCiCarModelVersionAssignmentDetailOTO extends BCiOutputDataObject {

	/**
	 * @return car model version assignment transaction id
	 */
	BCcDataId getCarModelVersionAssignmentTransactionId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car model definition type
	 */
	BCnCarModelDefinitionType getCarModelDefinitionType();

	/**
	 * @return car model version count
	 */
	Integer getCarModelVersionCount();

	/**
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * @return car line
	 */
	String getCarLineName();

	/**
	 * @return summary data
	 */
	@Valid
	BCiCarModelVersionAssignmentSummaryDataOTO getSummaryData();

	/**
	 * @return the permission level for showing the protocol car model version list
	 */
	BCnPermissionLevel getViewCarModelVersionAssignmentListPermissionLevel();

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getCarModelVersionAssignmentModificationPermissionLevel();

}
