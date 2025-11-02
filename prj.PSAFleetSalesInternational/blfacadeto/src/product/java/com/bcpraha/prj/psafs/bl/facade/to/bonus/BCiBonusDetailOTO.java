package com.bcpraha.prj.psafs.bl.facade.to.bonus;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiBonusDetailOTO}
 * </p>
 * <p>
 * Description: Bonus detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20/07/2021 14:36
 */
@PlTO
public interface BCiBonusDetailOTO extends BCiVersionable, BCiMarketMandantContextAwareOTO, BCiOutputDataObject {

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
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_CODE_NULLABLE)
	String getBonusCode();

	/**
	 * @return the bonus code
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_NAME_NULLABLE)
	String getBonusName();

	/**
	 * @return the bonus short name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_NAME_NULLABLE)
	String getBonusShortName();

	/**
	 * @return owner info
	 */
	@Nullable(value = true)
	String getOwnerInfo();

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
	 * @return the bonus short name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_STATE_NULLABLE)
	BCnBonusState getBonusState();

	/**
	 * @return the bonus short name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_RECIPIENT_TYPE_NULLABLE)
	BCnBonusRecipientType getBonusRecipientType();

	/**
	 * @return bonus customer info list
	 */
	@Valid
	List<BCiBonusCustomerInfoOTO> getBonusCustomerInfoList();

	/* Action securities */

	/**
	 * Gets bonus deletion permission level.
	 *
	 * @return the bonus deletion permission level
	 */
	BCnPermissionLevel getBonusDeletionPermissionLevel();

	/**
	 * @return permission level for accessing bonus base data
	 */
	BCnPermissionLevel getViewBonusBaseDataPermissionLevel();

	/**
	 * @return permission level for accessing bonus customer recipient data
	 */
	BCnPermissionLevel getViewBonusCustomerRecipientDataPermissionLevel();

	/**
	 * @return permission level for accessing bonus configuration data
	 */
	BCnPermissionLevel getViewBonusConfigurationDataPermissionLevel();

	/**
	 * @return permission level for accessing bonus exclusions data
	 */
	BCnPermissionLevel getViewBonusExclusionsDataPermissionLevel();

	/**
	 * @return permission level for accessing bonus payment data
	 */
	BCnPermissionLevel getViewBonusPaymentDataPermissionLevel();

	/**
	 * @return permission level for accessing the bonus payment list
	 */
	BCnPermissionLevel getViewBonusPaymentListPermissionLevel();

}
