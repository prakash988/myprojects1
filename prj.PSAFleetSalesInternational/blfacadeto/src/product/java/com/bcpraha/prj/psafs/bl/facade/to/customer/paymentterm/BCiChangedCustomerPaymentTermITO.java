package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCustomerPaymentTermITO}
 * </p>
 * <p>
 * Description: New customer payment term ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.03.2023 16:48
 */
@PlTO
public interface BCiChangedCustomerPaymentTermITO extends BCiCustomerPaymentTermITO, BCiVersionable {

	/**
	 * @return customer id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_NULLABLE)
	BCcDataId getCustomerPaymentTermId();

}
