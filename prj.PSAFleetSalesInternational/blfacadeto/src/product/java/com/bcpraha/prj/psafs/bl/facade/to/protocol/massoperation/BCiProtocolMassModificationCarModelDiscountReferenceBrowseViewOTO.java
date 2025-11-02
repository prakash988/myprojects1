package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelDiscountReferenceBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol mass modification car model discount reference browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.09.2024 10:22
 */
@PlTO
public interface BCiProtocolMassModificationCarModelDiscountReferenceBrowseViewOTO
		extends BCiBaseDataListOTO<BCiProtocolMassModificationCarModelDiscountReferenceItemOTO> {

	/**
	 * @return export permission
	 */
	BCnPermissionLevel getProtocolMassModificationCarModelDiscountReferenceListExportPermissionLevel();

}
