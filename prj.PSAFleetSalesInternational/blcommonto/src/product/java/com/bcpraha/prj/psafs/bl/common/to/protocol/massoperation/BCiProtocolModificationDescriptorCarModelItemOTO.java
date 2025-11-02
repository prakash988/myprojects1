package com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;

/**
 * <p>
 * Title: {@link BCiProtocolModificationDescriptorCarModelItemOTO}
 * </p>
 * <p>
 * Description: BCiProtocolModificationDescriptorCarModelItemOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 21.06.2024 10:44
 */
@BlTO
@PlTO(idProperty = "protocolModificationDescriptorCarModelId")
public interface BCiProtocolModificationDescriptorCarModelItemOTO extends BCiOutputDataObject {

	/**
	 *
	 * @return Protocol Modification Descriptor Car Mode lId
	 */
	BCcDataId getProtocolModificationDescriptorCarModelId();

	/**
	 * @return original protocol mass modification car model code
	 */
	String getOriginalCarModelCode();

	/**
	 * @return original protocol mass modification car model name
	 */
	String getOriginalCarModelName();

	/**
	 * @return new protocol mass modification car model code
	 */
	String getReplacingCarModelCode();

	/**
	 * @return new protocol mass modification car model name
	 */
	String getReplacingCarModelName();

	/**
	 * @return protocol mass modification car model rule
	 */
	BCnProtocolMassModificationCarModelUpdateRule getCarModelUpdateRule();

}
