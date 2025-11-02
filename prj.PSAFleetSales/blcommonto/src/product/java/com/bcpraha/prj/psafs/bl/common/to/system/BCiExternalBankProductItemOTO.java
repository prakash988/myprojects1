package com.bcpraha.prj.psafs.bl.common.to.system;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiExternalBankProductItemOTO}
 * </p>
 * <p>
 * Description: External bank product item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/17/2019 4:50 PM
 */
@PlTO(idProperty = "externalBankProductId")
@BlTO
public interface BCiExternalBankProductItemOTO extends BCiOutputDataObject {

	/**
	 * @return the external bank product id
	 */
	BCcDataId getExternalBankProductId();

	/**
	 * @return the bank product number
	 */
	String getBankProductNumber();

	/**
	 * @return the bank product code
	 */
	String getBankProductCode();

	/**
	 * @return the bank product name
	 */
	String getBankProductName();

	/**
	 * @return the campaign name
	 */
	String getCampaignName();

	/**
	 * @return the dealer number
	 */
	String getDealerNumber();

	/**
	 * @return the customer contract usage types
	 */
	String getCustomerContractUsageTypes();

	/**
	 * @return the vin
	 */
	String getVin();

	/**
	 * @return the request date
	 */
	Date getRequestDate();

	/**
	 * @return the amount
	 */
	BigDecimal getAmount();

	/**
	 * @return the invoice date
	 */
	Date getInvoiceDate();

	/**
	 * @return the deleted
	 */
	boolean isDeleted();
}
