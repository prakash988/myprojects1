package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionImportItemITO}
 * </p>
 * <p>
 * Description: Protocol accounting definition import item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2023 14:31
 */
public interface BCiProtocolAccountingDefinitionImportItemITO extends BCiInputDataObject {

	/**
	 * Gets protocol accounting definition id.
	 *
	 * @return the protocol accounting definition id
	 */
	BCcDataId getProtocolAccountingDefinitionId();

	/**
	 * Gets promo code id.
	 *
	 * @return the promo code id
	 */
	BCcDataId getPromoCodeId();

	/**
	 * Gets sub sub channel id.
	 *
	 * @return the sub sub channel id
	 */
	BCcDataId getSubSubChannelId();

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

}
