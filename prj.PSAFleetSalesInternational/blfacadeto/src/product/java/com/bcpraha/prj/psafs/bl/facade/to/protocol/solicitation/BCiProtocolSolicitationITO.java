package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationITO}
 * </p>
 * <p>
 * Description: Protocol solicitation ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 15:49
 */
@PlTO
public interface BCiProtocolSolicitationITO extends BCiInputDataObject {

	/**
	 * @return customer id
	 */
	@Nullable(false)
	BCcDataId getProtocolSolicitationId();

	/**
	 * @return transaction id
	 */
	@Nullable(false)
	BCcDataId getTransactionId();

	/**
	 * @return the protocol type
	 */
	BCcDataId getProtocolTypeId();

	/**
	 * @return scoring group id
	 */
	BCcDataId getScoringGroupId();

	/**
	 * @return promo code
	 */
	BCcDataId getPromoCodeId();

}
