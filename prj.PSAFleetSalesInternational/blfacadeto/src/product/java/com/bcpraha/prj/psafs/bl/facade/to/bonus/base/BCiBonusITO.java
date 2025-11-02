package com.bcpraha.prj.psafs.bl.facade.to.bonus.base;

import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBonusITO}
 * </p>
 * <p>
 * Description: Bonus ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20/07/2021 15:27
 */
@PlTO
public interface BCiBonusITO extends BCiInputDataObject {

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
	 * @return the identifier of the bonus owner area
	 */
	@Nullable(false)
	BCcDataId getBonusOwnerAreaId();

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
	 * @return the comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return the internal comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.INTERNAL_COMMENT_NULLABLE)
	String getInternalComment();

}
