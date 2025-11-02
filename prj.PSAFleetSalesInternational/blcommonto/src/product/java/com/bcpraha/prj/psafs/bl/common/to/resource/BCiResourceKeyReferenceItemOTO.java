package com.bcpraha.prj.psafs.bl.common.to.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiResourceKeyReferenceItemOTO}
 * </p>
 * <p>
 * Description: Resource key reference item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 13:03
 */
@BlTO
public interface BCiResourceKeyReferenceItemOTO extends BCiOutputDataObject {

	/**
	 * @return resource key id
	 */
	BCcDataId getResourceKeyId();

	/**
	 * @return payment term lead time type id
	 */
	BCcDataId getPaymentTermLeadTimeTypeId();

}
