package com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedPaymentTermLeadTimeTypeITO}
 * </p>
 * <p>
 * Description: Changed payment term lead time type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 14:15
 */
@PlTO
public interface BCiChangedPaymentTermLeadTimeTypeITO extends BCiPaymentTermLeadTimeTypeITO, BCiVersionable {

	/**
	 * Gets identifier of the payment term lead time type
	 *
	 * @return identifier of the payment term lead time type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	BCcDataId getPaymentTermLeadTimeTypeId();
}
