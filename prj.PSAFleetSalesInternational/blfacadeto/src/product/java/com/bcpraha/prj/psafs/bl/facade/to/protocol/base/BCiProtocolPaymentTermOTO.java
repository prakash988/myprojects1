package com.bcpraha.prj.psafs.bl.facade.to.protocol.base;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolPaymentTermOTO}
 * </p>
 * <p>
 * Description: protocol payment term OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.05.2023 9:55
 */
@PlTO
public interface BCiProtocolPaymentTermOTO extends BCiOutputDataObject {

	/**
	 * @return the payment term lead time type
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	String getPaymentTermLeadTimeType();

	/**
	 * @return the payment term lead time
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE)
	Integer getPaymentTermLeadTime();

	/**
	 * @return the valid since
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();
}
