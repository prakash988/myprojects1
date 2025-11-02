package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationLeaserKeyValueOTO}
 * </p>
 * <p>
 * Description: The protocol mass modification leaser key value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 03.05.2024 11:20
 */
@PlTO
public interface BCiProtocolMassModificationLeaserKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the customer code
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_NULLABLE)
	String getCustomerCode();

}
