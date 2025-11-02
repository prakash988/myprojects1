package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.common.BCiProtocolBehaviorInfoOTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionBaseDataOTO}
 * </p>
 * <p>
 * Description: Protocol Base Condition Base Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 08.04.2022 13:39
 */
@PlTO
@BlTO
public interface BCiProtocolBaseConditionBaseDataOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiVersionable {

	/**
	 * @return the identifier of the protocol base condition
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return the protocol base condition name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_LENGTH)
	String getProtocolBaseConditionName();

	/**
	 * @return protocol type key value OTO
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getProtocolType();

	/**
	 * @return the protocol level
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_LEVEL_NULLABLE)
	BCnProtocolLevel getProtocolLevel();

	/**
	 * @return the protocol sales type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_SALES_TYPE_NULLABLE)
	BCnProtocolSalesType getProtocolSalesType();

	/**
	 * @return the protocol buyback type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BUYBACK_TYPE_NULLABLE)
	BCnProtocolBuybackType getBuybackType();

	/**
	 * @return car model set key value OTO
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getCarModelSet();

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
	 * @return state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.STATE_NULLABLE)
	BCnProtocolBaseConditionState getState();

	/**
	 * Gets default discount type
	 *
	 * @return default discount type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.DEFAULT_DISCOUNT_TYPE_NULLABLE)
	BCnDiscountType getDefaultDiscountType();

	/**
	 * @return protocol behavior info
	 */
	BCiProtocolBehaviorInfoOTO getProtocolBehaviorInfo();

	/**
	 * @return promo code list (both default and available promo codes in one list)
	 */
	List<BCiProtocolBaseConditionPromoCodeKeyValueOTO> getPromoCodeList();

	/**
	 * @return default promo code list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getDefaultPromoCodeList();

	/**
	 * @return available promo code list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeList();

	/**
	 * @return protocol base condition leaser list
	 */
	@Valid
	List<BCiProtocolBaseConditionLeaserItemOTO> getProtocolBaseConditionLeaserList();

	/**
	 * @return usage type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.TCO_USAGE_TYPE_NULLABLE)
	BCnProtocolBaseConditionTcoUsageType getTcoUsageType();

	/**
	 * @return tco code list
	 */
	List<BCiKeyValueOTO<String, String>> getTcoCodeList();

	/**
	 * @return ccb usage type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CCB_USAGE_TYPE_NULLABLE)
	BCnProtocolBaseConditionCcbUsageType getCcbUsageType();

	/**
	 * @return cash ccb code list
	 */
	List<BCiKeyValueOTO<String, String>> getCashCcbCodeList();

	/**
	 * @return leaser ccb code list
	 */
	List<BCiKeyValueOTO<String, String>> getLeaserCcbCodeList();

	/**
	 * @return true, indicates whether the conditions were already imported
	 */
	boolean isProtocolBaseConditionAvailable();

	/* Validation */

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return the minimal valid until value; NULL represents no limitation
	 */
	Date getMinimalValidUntil();

	/**
	 * @return the maximal valid until value; NULL represents no limitation
	 */
	Date getMaximalValidUntil();

	/**
	 * @return tco code max length
	 */
	Integer getTcoCodeMaxLength();

	/**
	 * @return ccb code max length
	 */
	Integer getCcbCodeMaxLength();


	/* Action securities */

	/**
	 * Indicates whether "protocol type" field can be modified or not
	 *
	 * @return permission level for protocol type field modification
	 */
	BCnPermissionLevel getProtocolTypeFieldPermissionLevel();

	/**
	 * Indicates whether "valid since" field can be modified or not
	 *
	 * @return permission level for valid since field modification
	 */
	BCnPermissionLevel getValidSinceFieldPermissionLevel();

	/**
	 * Indicates whether "valid until" field can be modified or not
	 *
	 * @return permission level for valid until field modification
	 */
	BCnPermissionLevel getValidUntilFieldPermissionLevel();

	/**
	 * Indicates whether "car model set" field can be modified or not
	 *
	 * @return permission level for car model set field modification
	 */
	BCnPermissionLevel getCarModelSetFieldPermissionLevel();

	/**
	 * Gets default discount type field permission level
	 *
	 * @return default discount type field permission level
	 */
	BCnPermissionLevel getDefaultDiscountTypeFieldPermissionLevel();

	/**
	 * Indicates whether "promo codes" field can be modified or not
	 *
	 * @return permission level for promo codes field modification
	 */
	BCnPermissionLevel getPromoCodesFieldPermissionLevel();

	/**
	 * @return field permission level for the "leaser list" fields
	 */
	BCnPermissionLevel getProtocolBaseConditionLeaserListFieldPermissionLevel();

	/**
	 * @return field permission level for the "TCO" fields
	 */
	BCnPermissionLevel getTcoFieldPermissionLevel();

	/**
	 * @return field permission level for the "CCB" field
	 */
	BCnPermissionLevel getCcbFieldPermissionLevel();

	/**
	 * Indicates whether "protocol base condition base data" can be modified or not
	 *
	 * @return permission level for the "protocol base condition base data" modification
	 */
	BCnPermissionLevel getProtocolBaseConditionBaseDataModificationPermissionLevel();

	/**
	 * @return permission level for the "protocol base condition data" export
	 */
	BCnPermissionLevel getProtocolBaseConditionDataExportPermissionLevel();
}
