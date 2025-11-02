package com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolDealerAccessItemITO}
 * </p>
 * <p>
 * Description: Protocol dealer access item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.03.2021 10:52
 */
@PlTO
@BlTO
public interface BCiProtocolDealerAccessItemITO extends BCiInputDataObject {

	/**
	 * @return the dealer identifier
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.DEALER_ID_NULLABLE)
	BCcDataId getDealerId();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

}
