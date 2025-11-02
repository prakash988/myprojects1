package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAccountingDefinitionState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionItemOTO}
 * </p>
 * <p>
 * Description: Protocol accounting item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2023 13:16
 */
@PlTO(idProperty = "protocolAccountingDefinitionIdent")
@BlTO
public interface BCiProtocolAccountingDefinitionItemOTO extends BCiOutputDataObject {

	/**
	 * @return ident
	 */
	String getProtocolAccountingDefinitionIdent();

	/**
	 * Gets protocol accounting definition id.
	 *
	 * @return the protocol accounting definition id
	 */
	BCcDataId getProtocolAccountingDefinitionId();

	/**
	 * Gets market name.
	 *
	 * @return market name
	 */
	String getMarketName();

	/**
	 * Gets mandant.
	 *
	 * @return mandant mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets promo code id.
	 *
	 * @return the promo code id
	 */
	BCcDataId getPromoCodeId();

	/**
	 * Gets promo code.
	 *
	 * @return the promo code
	 */
	String getPromoCode();

	/**
	 * Gets sub sub channel id.
	 *
	 * @return the sub sub channel id
	 */
	BCcDataId getSubSubChannelId();

	/**
	 * Gets sub sub channel name.
	 *
	 * @return the sub sub channel name
	 */
	String getSubSubChannelName();

	/**
	 * Gets ope code.
	 *
	 * @return the ope code
	 */
	String getOpeCode();

	/**
	 * Gets eotp code.
	 *
	 * @return the eotp code
	 */
	String getEotpCode();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * Gets state.
	 *
	 * @return the state
	 */
	BCnProtocolAccountingDefinitionState getState();

	/**
	 * Is inconsistent boolean.
	 *
	 * @return the boolean
	 */
	boolean isInconsistent();

	/* Action permissions */

	/**
	 * @return protocol accounting definition viewing permission level
	 */
	BCnPermissionLevel getProtocolAccountingDefinitionViewingPermissionLevel();

	/**
	 * @return protocol accounting definition creation permission level
	 */
	BCnPermissionLevel getProtocolAccountingDefinitionCreationPermissionLevel();

	/**
	 * @return protocol accounting definition splitting permission level
	 */
	BCnPermissionLevel getProtocolAccountingDefinitionSplittingPermissionLevel();

}
