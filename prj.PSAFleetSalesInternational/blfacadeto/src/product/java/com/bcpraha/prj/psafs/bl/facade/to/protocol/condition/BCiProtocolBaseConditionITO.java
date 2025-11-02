package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionITO}
 * </p>
 * <p>
 * Description: protocol base condition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/15/2020 3:35 PM
 */
public interface BCiProtocolBaseConditionITO extends BCiInputDataObject {

	/**
	 * @return the protocol base condition name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_LENGTH)
	String getProtocolBaseConditionName();

	/**
	 * @return protocol type id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	BCcDataId getProtocolTypeId();

	/**
	 * @return car model set id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	BCcDataId getCarModelSetId();

	/**
	 * @return the valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * Gets default discount type
	 *
	 * @return default discount type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.DEFAULT_DISCOUNT_TYPE_NULLABLE)
	BCnDiscountType getDefaultDiscountType();

	/**
	 * @return default promo code list
	 */
	List<BCcDataId> getDefaultPromoCodeList();

	/**
	 * @return available promo code list
	 */
	List<BCcDataId> getAvailablePromoCodeList();

	/**
	 * @return protocol base condition leaser id (customer id) list
	 */
	@Valid
	List<BCcDataId> getProtocolBaseConditionLeaserIdList();

	/**
	 * @return usage type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.TCO_USAGE_TYPE_NULLABLE)
	BCnProtocolBaseConditionTcoUsageType getTcoUsageType();

	/**
	 * @return tco code list
	 */
	List<String> getTcoCodeList();

	/**
	 * @return ccb usage type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_USAGE_TYPE_NULLABLE)
	BCnProtocolBaseConditionCcbUsageType getCcbUsageType();

	/**
	 * @return ccb code list
	 */
	List<String> getCashCcbCodeList();

	/**
	 * @return ccb code list
	 */
	List<String> getLeaserCcbCodeList();

}
