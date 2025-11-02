package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbProtocolAccountingDefinition}
 * </p>
 * <p>
 * Description: IFDB protocol acc
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2023 12:03
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbProtocolAccountingDefinition {

	/**
	 * Gets mandant code
	 *
	 * @return mandant code
	 */
	@CSVColumnMapping(names = "Brand", ord = 1)
	String getMandantCode();

	/**
	 * Gets country code
	 *
	 * @return country code
	 */
	@CSVColumnMapping(names = "Market", ord = 2)
	String getMarketCode();

	/**
	 * Gets promo code.
	 *
	 * @return the promo code
	 */
	@CSVColumnMapping(names = "CodePromo", ord = 3)
	String getPromoCode();

	/**
	 * Gets sub sub channel code.
	 *
	 * @return the sub sub channel code
	 */
	@CSVColumnMapping(names = "SSC", ord = 4)
	String getSubSubChannelName();

	/**
	 * Gets ope code.
	 *
	 * @return the ope code
	 */
	@CSVColumnMapping(names = "CodeOpe", ord = 5)
	String getOpeCode();

	/**
	 * Gets eotp code.
	 *
	 * @return the eotp code
	 */
	@CSVColumnMapping(names = "EOTP", ord = 6)
	String getEotpCode();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "Start date", ord = 7, metadata = "dd/MM/yyyy")
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "End date", ord = 8, metadata = "dd/MM/yyyy")
	Date getValidUntil();

}
