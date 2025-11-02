package com.bcpraha.prj.psafs.bl.facade.to.bonus.payment;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentScheduleType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.common.BCiBonusCustomerRecipientKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiBonusPaymentDataOTO}
 * </p>
 * <p>
 * Description: Bonus Payment OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29.07.2021 14:19
 */
@PlTO
@BlTO
public interface BCiBonusPaymentDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets bonus id.
	 *
	 * @return the bonus id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_ID_NULLABLE)
	BCcDataId getBonusId();

	/**
	 * @return the payment schedule type
	 */
	BCnBonusPaymentScheduleType getPaymentScheduleType();

	/**
	 * @return the payment recipient type
	 */
	BCnBonusPaymentRecipientType getPaymentRecipientType();

	/**
	 * @return the customer payment recipient
	 */
	BCiBonusCustomerRecipientKeyValueOTO getCustomerPaymentRecipient();

	/* Security actions */

	/**
	 * Indicates whether "bonus payment" can be modified or not
	 *
	 * @return permission level for the "bonus payment" modification
	 */
	BCnPermissionLevel getBonusPaymentModificationPermissionLevel();
}
