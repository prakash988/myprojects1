package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiC1stProtocolDealerAccess}
 * </p>
 * <p>
 * Description: c1st protocol dealer access
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.10.2022 15:59
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiC1stProtocolDealerAccess {

	/**
	 * Gets protocol code.
	 *
	 * @return the protocol code
	 */
	@CSVColumnMapping(names = "Protocol_id", ord = 1)
	String getProtocolCode();

	/**
	 * Gets dealer number.
	 *
	 * @return the dealer number
	 */
	@CSVColumnMapping(names = "Dealer_Code", ord = 2)
	String getDealerNumber();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "Start date", ord = 3, metadata = "dd.MM.yyyy")
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "end date", ord = 4, metadata = "dd.MM.yyyy")
	Date getValidUntil();
}
