package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolCreationDescriptorItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolCreationDescriptorBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol creation descriptor browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.06.2023 16:24
 */
@PlTO
public interface BCiProtocolCreationDescriptorBrowseViewOTO
		extends BCiProtocolCommonDescriptorBrowseViewOTO<BCiProtocolCreationDescriptorItemOTO> {

	/**
	 * @return protocol mass operation id
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return protocol mass operation document id
	 */
	BCcDataId getProtocolMassOperationDocumentId();

	/**
	 * Gets change timestamp
	 *
	 * @return change timestamp
	 */
	Long getChangeTimestamp();

}
