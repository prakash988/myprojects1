package com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPaymentTermLeadTimeDetailOTO}
 * </p>
 * <p>
 * Description: Payment term lead time detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 13:45
 */
@PlTO
@BlTO
public interface BCiPaymentTermLeadTimeDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets identifier of the payment term lead time
	 *
	 * @return identifier of the payment term lead time
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE)
	BCcDataId getPaymentTermLeadTimeId();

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
	 * @return restriction list
	 */
	@Valid
	List<BCiPaymentTermLeadTimeRestrictionOTO> getRestrictionList();

	/* Field permission */

	/**
	 * @return permission for the "paymentTermLeadTimeCod" field
	 */
	BCnPermissionLevel getPaymentTermLeadTimeCodeFieldPermissionLevel();

	/**
	 * @return field permission for the "leadTimeInDays"
	 */
	BCnPermissionLevel getLeadTimeInDaysFieldPermissionLevel();

	/**
	 * @return permission for the "isActive" field
	 */
	BCnPermissionLevel getIsActiveFieldPermissionLevel();

	/* Action permissions */

	/**
	 * Indicates whether payment term lead time can be modified or not
	 *
	 * @return permission level for the payment term lead time modification
	 */
	BCnPermissionLevel getPaymentTermLeadTimeModificationPermissionLevel();

	/**
	 * Indicates whether payment term lead time be deleted or not
	 *
	 * @return permission level for the payment term lead time deletion
	 */
	BCnPermissionLevel getPaymentTermLeadTimeDeletionPermissionLevel();
}
