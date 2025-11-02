package com.bcpraha.prj.sdbp.bl.facade.to.common;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.common.BCnValueChangeType;

/**
 * <p>
 * Title: {@link BCiValueHistoryOTO}
 * </p>
 * <p>
 * Description: The value history OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 3. 11. 2014 10:44:17
 */
@PlTO
public interface BCiValueHistoryOTO<T> extends BCiOutputDataObject {

	/**
	 * @return the identifier of the value history
	 */
	BCcDataId getValueHistoryId();

	/**
	 * @return the value
	 */
	T getValue();

	/**
	 * @return the description of the value change
	 */
	String getDescription();

	/**
	 * @return the type of value change
	 */
	BCnValueChangeType getValueChangeType();

	/**
	 * @return the name of the user who changed the value
	 */
	String getValueChangedByUserName();

	/**
	 * @return the date/time of the value change
	 */
	Date getValueChangedAt();

}
