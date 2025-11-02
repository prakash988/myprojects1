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
 * Title: {@link BCiPaymentTermLeadTimeTypeITO}
 * </p>
 * <p>
 * Description: Payment term lead time type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 14:09
 */
@PlTO
public interface BCiPaymentTermLeadTimeTypeITO extends BCiInputDataObject {

	/**
	 * @return the payment term lead time type code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_CODE_LENGTH)
	String getPaymentTermLeadTimeTypeCode();

	/**
	 * @return the payment term lead time type name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_LENGTH)
	String getPaymentTermLeadTimeTypeName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return active market id list
	 */
	List<BCcDataId> getActiveMarketIdList();

}
