package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiProfleetsConditionPeriodModelData}
 * </p>
 * <p>
 * Description: Profleets condition period model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 17.05.2018 12:02
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiProfleetsConditionPeriodModelData {

	/**
	 * @return country code
	 */
	@CSVColumnMapping(names = "Country", ord = 1, wordLengths = 2)
	String getCountryCode();

	/**
	 * @return brand code
	 */
	@CSVColumnMapping(names = "Brand", ord = 2, wordLengths = 2)
	String getBrandCode();

	/**
	 * @return movement code
	 */
	@CSVColumnMapping(names = "Movement", ord = 3, wordLengths = 4)
	String getMovementCode();

	/**
	 * @return discount id
	 */
	@CSVColumnMapping(names = "DiscountId", ord = 4, wordLengths = 30)
	BCcDataId getDiscountId();

	/**
	 * @return contract id
	 */
	@CSVColumnMapping(names = "ContractId", ord = 5, wordLengths = 30)
	BCcDataId getContractId();

	/**
	 * @return model set id
	 */
	@CSVColumnMapping(names = "ModelSetId", ord = 6, wordLengths = 30)
	BCcDataId getModelSetId();

	/**
	 * @return valid start date
	 */
	@CSVColumnMapping(names = "ValidStartDate", ord = 7, wordLengths = 8, metadata = "dd/MM/yy")
	Date getValidStartDate();

	/**
	 * @return valid start date
	 */
	@CSVColumnMapping(names = "ValidEndDate", ord = 8, wordLengths = 8, metadata = "dd/MM/yy")
	Date getValidEndDate();

	/**
	 * @return discount percentage
	 */
	@CSVColumnMapping(names = "Discount", ord = 9, wordLengths = 5, metadata = "#0.##")
	BigDecimal getDiscountPercentage();

	/**
	 * @return rest margin
	 */
	@CSVColumnMapping(names = "RestMargin", ord = 10, wordLengths = 5, metadata = "#0.##")
	BigDecimal getRestMargin();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "Filler", ord = 11, wordLengths = 876)
	String getFiller();

}
