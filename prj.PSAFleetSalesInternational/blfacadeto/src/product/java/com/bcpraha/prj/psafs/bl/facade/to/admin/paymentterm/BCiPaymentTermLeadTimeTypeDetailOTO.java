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
 * Title: {@link BCiPaymentTermLeadTimeTypeDetailOTO}
 * </p>
 * <p>
 * Description: Payment term lead time type detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 13:53
 */
@PlTO
@BlTO
public interface BCiPaymentTermLeadTimeTypeDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets identifier of the payment term lead time type
	 *
	 * @return identifier of the payment term lead time type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	BCcDataId getPaymentTermLeadTimeTypeId();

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
	 * @return resource key
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.RESOURCE_KEY_ID_NULLABLE)
	BCcDataId getResourceKeyId();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return restriction list
	 */
	@Valid
	List<BCiPaymentTermLeadTimeTypeRestrictionOTO> getRestrictionList();

	/* Field permission */

	/**
	 * @return permission for the "paymentTermLeadTimeCod" field
	 */
	BCnPermissionLevel getPaymentTermLeadTimeTypeCodeFieldPermissionLevel();

	/**
	 * @return field permission for the "paymentTermLeadTimeTypeName"
	 */
	BCnPermissionLevel getPaymentTermLeadTimeTypeNameFieldPermissionLevel();

	/**
	 * @return permission for the "isActive" field
	 */
	BCnPermissionLevel getIsActiveFieldPermissionLevel();

	/* Action permissions */

	/**
	 * Indicates whether payment term lead time type can be modified or not
	 *
	 * @return permission level for the payment term lead time type modification
	 */
	BCnPermissionLevel getPaymentTermLeadTimeTypeModificationPermissionLevel();

	/**
	 * Indicates whether payment term lead time type be deleted or not
	 *
	 * @return permission level for the payment term lead time type deletion
	 */
	BCnPermissionLevel getPaymentTermLeadTimeTypeDeletionPermissionLevel();

	/**
	 * @return localization modification permission level
	 */
	BCnPermissionLevel getLocalizationViewingPermissionLevel();
}
