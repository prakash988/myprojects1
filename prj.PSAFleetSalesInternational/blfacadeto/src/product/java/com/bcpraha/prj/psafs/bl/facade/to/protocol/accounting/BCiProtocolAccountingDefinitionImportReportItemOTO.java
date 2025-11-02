package com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionImportReportItemOTO}
 * </p>
 * <p>
 * Description: Protocol accounting definition template report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.05.2023 17:33
 */
public interface BCiProtocolAccountingDefinitionImportReportItemOTO extends BCiInputDataObject, BCiOutputDataObject {

	/**
	 * Gets protocol accounting definition id.
	 *
	 * @return the protocol accounting definition id
	 */
	BCcDataId getProtocolAccountingDefinitionId();

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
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

}
