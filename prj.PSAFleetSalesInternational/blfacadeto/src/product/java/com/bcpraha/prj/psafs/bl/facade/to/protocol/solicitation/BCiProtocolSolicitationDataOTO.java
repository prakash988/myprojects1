package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationDataOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 11:29
 */
@PlTO
public interface BCiProtocolSolicitationDataOTO extends BCiOutputDataObject {

	/**
	 * @return protocol solicitation
	 */
	@Nullable(false)
	BCcDataId getProtocolSolicitationId();

	/**
	 * @return transaction id
	 */
	@Nullable(false)
	BCcDataId getTransactionId();

	/**
	 * @return the protocol type (type or group are mandatory)
	 */
	@Nullable(true)
	BCiKeyValueOTO<BCcDataId, String> getProtocolType();

	/**
	 * @return the scoring group (type or group are mandatory)
	 */
	@Nullable(true)
	BCiScoringGroupKeyValueOTO getScoringGroup();

	/**
	 * @return promo code
	 */
	@Nullable(true)
	BCiKeyValueOTO<BCcDataId, String> getPromoCode();

	/**
	 * @return customer info
	 */
	@Valid
	BCiCustomerInfoOTO getCustomerInfo();

	/**
	 * @return protocol info
	 */
	@Valid
	BCiProtocolSolicitationProtocolInfoOTO getProtocolInfo();

	/**
	 * @return car pool data
	 */
	@Valid
	BCiProtocolSolicitationCarPoolDataOTO getCarPoolData();

	/**
	 * @return comment data
	 */
	@Valid
	BCiProtocolSolicitationCommentDataOTO getCommentData();


	/* Field permissions */

	/**
	 * @return protocol type field permission level
	 */
	BCnPermissionLevel getProtocolTypeFieldPermissionLevel();

	/**
	 * @return scoring group field permission level
	 */
	BCnPermissionLevel getScoringGroupFieldPermissionLevel();


	/* Action permission */

	/**
	 * @return protocol solicitation selection applying permission level
	 */
	BCnPermissionLevel getProtocolSolicitationSelectionApplyingPermissionLevel();

	/**
	 * @return protocol solicitation car pool applying permission level
	 */
	BCnPermissionLevel getProtocolSolicitationCarPoolApplyingPermissionLevel();

	/**
	 * @return protocol solicitation car pool applying permission level
	 */
	BCnPermissionLevel getProtocolSolicitationCarModelApplyingPermissionLevel();

	/**
	 * @return protocol solicitation submitting permission level
	 */
	BCnPermissionLevel getProtocolSolicitationSubmittingPermissionLevel();

}
