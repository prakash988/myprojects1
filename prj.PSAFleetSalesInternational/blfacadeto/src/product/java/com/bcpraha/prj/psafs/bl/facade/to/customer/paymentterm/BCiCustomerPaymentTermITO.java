package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermITO}
 * </p>
 * <p>
 * Description: Customer payment term ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.03.2023 16:45
 */
public interface BCiCustomerPaymentTermITO extends BCiInputDataObject {

	/**
	 * @return payment term lead time type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	BCcDataId getPaymentTermLeadTimeTypeId();

	/**
	 * @return payment term lead time
	 */
	@Nullable(value = false/*BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE*/)
	BCcDataId getPaymentTermLeadTimeId();

	/**
	 * @return the valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

}
