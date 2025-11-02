package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;

/**
 * <p>
 * Title: {@link BCiAvailableProtocolMassModificationTypeOTO}
 * </p>
 * <p>
 * Description: Available protocol mass modification type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.04.2024 12:34
 */

@PlTO
public interface BCiAvailableProtocolMassModificationTypeOTO extends BCiOutputDataObject {

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return modification type
	 */
	@NotNull
	BCnProtocolMassOperationType getModificationType();

}
