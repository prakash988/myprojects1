package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCreationDataOTO}
 * </p>
 * <p>
 * Description: Protocol mass modification creation data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.04.2024 12:31
 */
@PlTO
public interface BCiProtocolMassModificationCreationDataOTO extends BCiOutputDataObject {

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return confirmation required
	 */
	boolean isConfirmationRequired();

	/**
	 * @return modification type
	 */
	BCiAvailableProtocolMassModificationTypeOTO getModificationType();

	/**
	 * @return available modification type list
	 */
	@Valid
	List<BCiAvailableProtocolMassModificationTypeOTO> getAvailableModificationTypeList();

}
