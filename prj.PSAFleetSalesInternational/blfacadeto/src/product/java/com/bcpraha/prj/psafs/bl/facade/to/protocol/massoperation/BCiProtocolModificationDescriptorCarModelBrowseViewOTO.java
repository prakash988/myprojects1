package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorCarModelItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolModificationDescriptorCarModelBrowseViewOTO}
 * </p>
 * <p>
 * Description: BCiProtocolModificationDescriptorCarModelBrowseViewOTO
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
@PlTO
public interface BCiProtocolModificationDescriptorCarModelBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolModificationDescriptorCarModelItemOTO> {

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * @return Protocol Modification Descriptor Car Model List Export Permission Level
	 */
	BCnPermissionLevel getProtocolModificationDescriptorCarModelListExportPermissionLevel();

}
