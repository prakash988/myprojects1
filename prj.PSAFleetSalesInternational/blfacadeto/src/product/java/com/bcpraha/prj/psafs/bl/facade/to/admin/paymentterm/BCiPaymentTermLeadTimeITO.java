package com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm;

import java.util.List;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPaymentTermLeadTimeITO}
 * </p>
 * <p>
 * Description: Payment term lead time ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 14:08
 */
@PlTO
public interface BCiPaymentTermLeadTimeITO extends BCiInputDataObject {

	/**
	 * @return the payment term lead time code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_CODE_LENGTH)
	String getPaymentTermLeadTimeCode();

	/**
	 * @return the lead time in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.LEAD_TIME_IN_DAYS_NULLABLE)
	Integer getLeadTimeInDays();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return active market id list
	 */
	List<BCcDataId> getActiveMarketIdList();
}
