package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiC1stCustomerRelation}
 * </p>
 * <p>
 * Description: c1st customer relation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.10.2022 15:58
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiC1stCustomerRelation {

	/**
	 * Gets master customer code.
	 *
	 * @return the master customer code
	 */
	@CSVColumnMapping(names = "Account_ID Mother", ord = 1)
	String getMasterCustomerCode();

	/**
	 * Gets slave customer code.
	 *
	 * @return the slave customer code
	 */
	@CSVColumnMapping(names = "Account_ID Subsidiary", ord = 2)
	String getSlaveCustomerCode();

	/**
	 * Gets created date.
	 *
	 * @return the created date
	 */
	@CSVColumnMapping(names = "Create date", ord = 3, metadata = "dd.MM.yyyy")
	Date getCreateDate();

	/**
	 * Gets created by.
	 *
	 * @return the created by
	 */
	@CSVColumnMapping(names = "Create user", ord = 4)
	String getCreatedBy();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "Start date", ord = 5, metadata = "dd.MM.yyyy")
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "End date", ord = 6, metadata = "dd.MM.yyyy")
	Date getValidUntil();
}
