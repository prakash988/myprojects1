package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelVersionData}
 * </p>
 * <p>
 * Description: Protocol request car model version data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.12.2021 13:21
 */
public interface BCiProtocolRequestCarModelVersionData {

	/**
	 * Gets car model version id.
	 *
	 * @return the car model version id
	 */
	BCcDataId getCarModelVersionId();

	/**
	 * Gets current selected.
	 *
	 * @return the current selected
	 */
	Boolean getCurrentSelected();

	/**
	 * Gets current selected amount.
	 *
	 * @return the current selected amount
	 */
	Integer getCurrentCarCount();

	/**
	 * Gets selected.
	 *
	 * @return the selected
	 */
	Boolean getSelected();

	/**
	 * Gets selected amount.
	 *
	 * @return the selected amount
	 */
	Integer getCarCount();

	/**
	 * Is deleted boolean.
	 *
	 * @return the boolean
	 */
	Boolean getDeleted();

}
