package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbCustomerLeaser}
 * </p>
 * <p>
 * Description: Customer leaser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.12.2020 17:42
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbCustomerLeaser {

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "Account1Id", ord = 1, wordLengths = 30)
	String getCustomerCode();

	/**
	 * Gets customer relation code.
	 *
	 * @return the customer relation code
	 */
	@CSVColumnMapping(names = "Rôle1", ord = 2, wordLengths = 30)
	String getCustomerRelationCode();

	/**
	 * Gets leaser customer code.
	 *
	 * @return the leaser customer code
	 */
	@CSVColumnMapping(names = "Account2Id", ord = 3, wordLengths = 30)
	String getLeaserCustomerCode();

	/**
	 * Gets leaser customer relation code.
	 *
	 * @return the leaser customer relation code
	 */
	@CSVColumnMapping(names = "Rôle2", ord = 4, wordLengths = 30)
	String getLeaserCustomerRelationCode();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "ValidStartDate", ord = 5, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "ValidEndDate", ord = 6, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getValidUntil();

}