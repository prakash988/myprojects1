package com.bcpraha.prj.psafs.bl.common.to.protocol.authorization;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationCarModelItemOTO}
 * </p>
 * <p>
 * Description: the protocol authorization car model item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.10.2021 16:51:00
 */
@BlTO
@PlTO(idProperty = "protocolAuthorizationCarModelId")
public interface BCiProtocolAuthorizationCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the protocol authorization car model
	 */
	BCcDataId getProtocolAuthorizationCarModelId();

	/**
	 * @return the car model code
	 */
	String getCarModelCode();

	/**
	 * @return the car model name
	 */
	String getCarModelName();

	/**
	 * @return the car line code
	 */
	String getCarLineCode();

	/**
	 * @return the car line name
	 */
	String getCarLineName();

	/**
	 * @return the car utilization
	 */
	String getCarUtilization();

	/**
	 * @return true if there is at least one cell with empty discount
	 */
	boolean isEmptyDiscount();

	/**
	 * @return true if the conflict is indicated at least in one cell
	 */
	boolean isConflict();

	/**
	 * @return true if the last imported ended with an error for at least one cell
	 */
	boolean isImportError();

	/**
	 * @return the map with dynamic restriction values
	 */
	Map<String, BCiProtocolAuthorizationRestrictionCellValueOTO> getRestrictionValueMap();

}
