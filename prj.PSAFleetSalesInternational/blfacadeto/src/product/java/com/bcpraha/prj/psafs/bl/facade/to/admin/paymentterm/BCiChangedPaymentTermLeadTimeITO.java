package com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedPaymentTermLeadTimeITO}
 * </p>
 * <p>
 * Description: Changed payment term lead time ITO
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
public interface BCiChangedPaymentTermLeadTimeITO extends BCiPaymentTermLeadTimeITO, BCiVersionable {

	/**
	 * Gets identifier of the payment term lead time
	 *
	 * @return identifier of the payment term lead time
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE)
	BCcDataId getPaymentTermLeadTimeId();
}
