package com.bcpraha.prj.psafs.bl.facade.to.bonus.base;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;

/**
 * <p>
 * Title: {@link BCiBonusBaseDataOTO}
 * </p>
 * <p>
 * Description: Bonus base data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20/07/2021 14:59
 */
@PlTO
@BlTO
public interface BCiBonusBaseDataOTO extends BCiMarketMandantContextAwareOTO, BCiVersionable {

	/**
	 * Gets bonus id.
	 *
	 * @return the bonus id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_ID_NULLABLE)
	BCcDataId getBonusId();

	/**
	 * @return the bonus code
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_NAME_LENGTH)
	String getBonusName();

	/**
	 * @return the bonus short name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_SHORT_NAME_LENGTH)
	String getBonusShortName();

	/**
	 * @return the bonus owner area (and responsible user)
	 */
	@Nullable(false)
	BCiAreaAssigmentOTO getBonusOwnerArea();

	/**
	 * @return the bonus perimeter type
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_PERIMETER_NULLABLE)
	BCnBonusPerimeter getBonusPerimeter();

	/**
	 * @return the valid since
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return the bonus short name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_TYPE_NULLABLE)
	BCnBonusType getBonusType();

	/**
	 * @return bonus state
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_STATE_NULLABLE)
	BCnBonusState getBonusState();

	/**
	 * @return the bonus short name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_RECIPIENT_TYPE_NULLABLE)
	BCnBonusRecipientType getBonusRecipientType();

	/**
	 * @return reference date type
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.REFERENCE_DATE_TYPE_NULLABLE)
	BCnReferenceDateType getReferenceDateType();

	/**
	 * @return payment date
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.PAYMENT_DATE_NULLABLE)
	Date getPaymentDate();

	/**
	 * @return total payment
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.TOTAL_AMOUNT_NULLABLE)
	BigDecimal getTotalAmount();

	/**
	 * @return the currency symbol
	 */
	@NotNull
	String getCurrencySymbol();

	/**
	 * @return the comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return the internal comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.INTERNAL_COMMENT_NULLABLE)
	String getInternalComment();

	/**
	 * @return name of the user who created the bonus
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return name of the user who created the bonus
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return name of the user who changed the bonus
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return name of the user who changed the bonus
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/* Available data */

	/**
	 * @return available recipeint bonus type list
	 */
	List<BCnBonusRecipientType> getAvailableBonusRecipientBonusTypeList();

	/* Field securities */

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
	 * Indicates whether "bonus recipient type" field can be modified or not
	 *
	 * @return permission level for bonus recipient type field modification
	 */
	BCnPermissionLevel getBonusRecipientTypeFieldPermissionLevel();

	/**
	 * Indicates whether "reference date type" field can be modified or not
	 *
	 * @return permission level for "reference date type" field modification
	 */
	BCnPermissionLevel getReferenceDateTypeFieldPermissionLevel();

	/**
	 * @return permission level for payment date field
	 */
	BCnPermissionLevel getPaymentDateFieldPermissionLevel();

	/**
	 * @return permission level for total amount field
	 */
	BCnPermissionLevel getTotalAmountFieldPermissionLevel();

	/* Security actions */

	/**
	 * Indicates whether "bonus base data" can be modified or not
	 *
	 * @return permission level for the "bonus base data" modification
	 */
	BCnPermissionLevel getBonusBaseDataModificationPermissionLevel();

}
