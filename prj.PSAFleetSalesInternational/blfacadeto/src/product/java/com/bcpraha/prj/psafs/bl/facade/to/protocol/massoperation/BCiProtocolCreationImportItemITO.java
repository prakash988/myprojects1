package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;

/**
 * <p>
 * Title: {@link BCiProtocolCreationImportItemITO}
 * </p>
 * <p>
 * Description: Protocol creation import item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 10:39
 */
public interface BCiProtocolCreationImportItemITO extends BCiOutputDataObject {

	/**
	 * Gets customer national id.
	 *
	 * @return the customer national id
	 */
	String getCustomerNationalIdent();

	/**
	 * Gets customer name.
	 *
	 * @return the customer name
	 */
	String getCustomerName();

	/**
	 * Gets promo code list.
	 *
	 * @return the promo code list
	 */
	List<String> getPromoCodeList();

	/**
	 * Gets tco code.
	 *
	 * @return the tco code
	 */
	String getTcoCode();

	/**
	 * Gets ccb code.
	 *
	 * @return the ccb code
	 */
	String getCashCcbCode();

	/**
	 * Gets leaser ccb code.
	 *
	 * @return the leaser ccb code
	 */
	String getLeaserCcbCode();

	/**
	 * Gets owner area name.
	 *
	 * @return the owner area name
	 */
	String getOwnerAreaName();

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
	 * Gets protocol state.
	 *
	 * @return the protocol state
	 */
	BCnProtocolState getProtocolState();

	/**
	 * Gets dealer access type.
	 *
	 * @return the dealer access type
	 */
	BCnProtocolDealerAccessType getDealerAccessType();

	/**
	 * Gets dealer rrdi code list.
	 *
	 * @return the dealer rrdi code list
	 */
	List<String> getDealerRrdiCodeList();

	/**
	 * Gets customer leaser national id list.
	 *
	 * @return the customer leaser national id list
	 */
	List<String> getLeaserCustomerNationalIdentList();

}
