package com.bcpraha.prj.psafs.bl.facade.to.protocol.discount;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelModificationInfoOTO}
 * </p>
 * <p>
 * Description: The protocol car modification info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 08.11.2020 20:27
 */
@PlTO
public interface BCiProtocolCarModelModificationInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the start date of the new modification
	 */
	@Nullable(false)
	Date getNewValidSince();

	/**
	 * @return the name of protocol base condition
	 */
	@Nullable(false)
	String getProtocolBaseConditionName();

	/**
	 * @return the start date of the protocol base condition
	 */
	@Nullable(false)
	Date getProtocolBaseConditionValidSince();

	/**
	 * @return the end date of the protocol base condition
	 */
	@Nullable(false)
	Date getProtocolBaseConditionValidUntil();

	/**
	 * @return the protocol base condition highlight flag
	 */
	boolean isProtocolBaseConditionHighlighted();

	/**
	 * @return the permission level for the start date field
	 */
	@Nullable(false)
	BCnPermissionLevel getNewValidSincePermissionLevel();

}
