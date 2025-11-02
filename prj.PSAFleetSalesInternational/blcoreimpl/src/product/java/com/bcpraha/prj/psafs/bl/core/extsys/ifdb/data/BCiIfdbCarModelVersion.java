package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbCarModelVersion}
 * </p>
 * <p>
 * Description: Ifdb car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.11.2020 16:07
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbCarModelVersion {

	/**
	 * Gets lcdv code.
	 *
	 * @return the lcdv code
	 */
	@CSVColumnMapping(names = "codeLCDV", ord = 1, wordLengths = 16)
	String getCarModelVersionCode();

	/**
	 * Gets car model code.
	 *
	 * @return the car model code
	 */
	@CSVColumnMapping(names = "idCarFamily", ord = 2, wordLengths = 30)
	String getCarModelCode();

	/**
	 * Gets car model name.
	 *
	 * @return the car model name
	 */
	@CSVColumnMapping(names = "libCarFamily", ord = 3, wordLengths = 30)
	String getCarModelName();

	/**
	 * Gets car model description.
	 *
	 * @return the car model description
	 */
	@CSVColumnMapping(names = "libLongCarFamily", ord = 4, wordLengths = 100)
	String getCarModelLongName();

	/**
	 * Gets country code.
	 *
	 * @return the country code
	 */
	@CSVColumnMapping(names = "CountryCF", ord = 5, wordLengths = 2)
	String getCountryCode();

	/**
	 * Gets mandant code.
	 *
	 * @return the mandant code
	 */
	@CSVColumnMapping(names = "Brand", ord = 6, wordLengths = 2)
	String getMandantCode();

	/**
	 * Gets car line state code.
	 *
	 * @return the car line state code
	 */
	@CSVColumnMapping(names = "status", ord = 7, wordLengths = 30)
	String getCarModelVersionStateCode();

	/**
	 * Gets is available.
	 *
	 * @return the is available
	 */
	@CSVColumnMapping(names = "orderable", ord = 8, wordLengths = 1)
	Boolean getAvailable();

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	@CSVColumnMapping(names = "displayOrder", ord = 9, wordLengths = 10)
	Integer getSortOrder();

	/**
	 * Gets is available for dealers.
	 *
	 * @return the is available for dealers
	 */
	@CSVColumnMapping(names = "DisplayToDealer", ord = 10, wordLengths = 1)
	Boolean getAvailableForDealer();

	/**
	 * Gets parent car line code.
	 *
	 * @return the parent car line code
	 */
	@CSVColumnMapping(names = "IDParentProduct", ord = 11, wordLengths = 30)
	String getParentCarLineCode();

}
