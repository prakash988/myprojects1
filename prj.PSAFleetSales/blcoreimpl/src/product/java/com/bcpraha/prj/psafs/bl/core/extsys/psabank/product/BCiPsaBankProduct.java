package com.bcpraha.prj.psafs.bl.core.extsys.psabank.product;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.excel.mapping.ExcelColumnMapping;
import com.bcpraha.common.util.datamng.parser.excel.mapping.ExcelContainer;

/**
 * <p>
 * Title: {@link BCiPsaBankProduct}
 * </p>
 * <p>
 * Description: PSA bank product data container
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/20/2019 8:53 AM
 */
@ExcelContainer
public interface BCiPsaBankProduct {

	/**
	 * @return bank product number
	 */
	@ExcelColumnMapping(names = "Voranfragenr")
	String getBankProductNumber();

	/**
	 * @return campaign name
	 */
	@ExcelColumnMapping(names = "Kampagne")
	String getCampaignName();

	/**
	 * @return dealer number
	 */
	@ExcelColumnMapping(names = "HHDL_Nr")
	String getDealerNumber();

	/**
	 * @return vin
	 */
	@ExcelColumnMapping(names = "Fahrgestellnummer")
	String getVin();

	/**
	 * @return request date
	 */
	@ExcelColumnMapping(names = "AN_DT_GEN", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getRequestDate();

	/**
	 * @return bank product code
	 */
	@ExcelColumnMapping(names = "Code-Aktion")
	String getBankProductCode();

	/**
	 * @return bank product name
	 */
	@ExcelColumnMapping(names = "Beschreibung")
	String getBankProductName();

	/**
	 * @return customer contract usage types
	 */
	@ExcelColumnMapping(names = "Verwendungstyp")
	String getCustomerContractUsageTypes();

	/**
	 * @return invoice date
	 */
	@ExcelColumnMapping(names = "Abrechnungsdatum", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getInvoiceDate();

	/**
	 * @return amount
	 */
	@ExcelColumnMapping(names = "Vertriebsanteil")
	BigDecimal getAmount();

	/**
	 * @return is deleted
	 */
	boolean isDeleted();
}
