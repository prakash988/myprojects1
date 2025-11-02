package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;

/**
 * <p>
 * Title: {@link BCiAvailableProtocolTypeItemOTO}
 * </p>
 * <p>
 * Description: Available protocol type item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2023 16:39
 */
@PlTO(idProperty = "protocolBaseConditionId")
public interface BCiAvailableProtocolTypeItemOTO extends BCiOutputDataObject {

	/**
	 * Gets protocol base condition id.
	 *
	 * @return the protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * Gets protocol type name.
	 *
	 * @return the protocol type name
	 */
	String getProtocolTypeName();

	/**
	 * Gets protocol base condition name.
	 *
	 * @return the protocol base condition name
	 */
	String getProtocolBaseConditionName();

	/**
	 * Gets car model set name.
	 *
	 * @return car model set name
	 */
	String getCarModelSetName();

	/**
	 * Gets promo codes.
	 *
	 * @return the promo codes
	 */
	String getPromoCodes();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * Gets protocol base condition state.
	 *
	 * @return the protocol base condition state
	 */
	BCnProtocolBaseConditionState getProtocolBaseConditionState();

}
