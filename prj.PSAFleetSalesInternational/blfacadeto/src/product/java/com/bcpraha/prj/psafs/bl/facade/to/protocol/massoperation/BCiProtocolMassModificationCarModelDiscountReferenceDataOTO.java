package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelDiscountReferenceDataOTO}
 * </p>
 * <p>
 * Description: Protocol mass modification car model discount reference data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.09.2024 16:25
 */
@PlTO
public interface BCiProtocolMassModificationCarModelDiscountReferenceDataOTO extends BCiOutputDataObject {

	/**
	 * @return car model id
	 */
	@NotNull
	BCcDataId getProtocolMassModificationCarModelId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getProtocolMassModificationCarModelDiscountReferenceDataModificationPermissionLevel();

}
