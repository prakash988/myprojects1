package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCcProtocolNumberSequenceData}
 * </p>
 * <p>
 * Description: Protocol Number Sequence Backup
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2021 10:02
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcProtocolNumberSequenceData implements BCiCommercialPolicyData {

	private Integer year;
	private Integer nextProtocolNumber;
	private Integer nextProtocolCarModelNumber;
	private Integer nextProtocolRequestNumber;
	private Integer nextProtocolRequestCarModelNumber;
	private Integer nextProtocolTypeNumber;
	private Integer nextProtocolBaseConditionNumber;

	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.PROTOCOL_NUMBER_SEQUENCE;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnProtocolCommercialPolicyBackupDataType aDataType) {
		/* !!! Do not remove !!! */
	}

	/**
	 * Gets next protocol number.
	 *
	 * @return the next protocol number
	 */
	@CSVColumnMapping(names = "nextProtocolNumber", ord = 2)
	public Integer getNextProtocolNumber() {
		return nextProtocolNumber;
	}

	/**
	 * Sets next protocol number.
	 *
	 * @param aNextProtocolNumber the a next protocol number
	 */
	public void setNextProtocolNumber(Integer aNextProtocolNumber) {
		nextProtocolNumber = aNextProtocolNumber;
	}

	/**
	 * Gets next protocol car model number.
	 *
	 * @return the next protocol car model number
	 */
	@CSVColumnMapping(names = "nextProtocolCarModelNumber", ord = 3)
	public Integer getNextProtocolCarModelNumber() {
		return nextProtocolCarModelNumber;
	}

	/**
	 * Sets next protocol car model number.
	 *
	 * @param aNextProtocolCarModelNumber the a next protocol car model number
	 */
	public void setNextProtocolCarModelNumber(Integer aNextProtocolCarModelNumber) {
		nextProtocolCarModelNumber = aNextProtocolCarModelNumber;
	}

	/**
	 * Gets next protocol request number.
	 *
	 * @return the next protocol request number
	 */
	@CSVColumnMapping(names = "nextProtocolRequestNumber", ord = 4)
	public Integer getNextProtocolRequestNumber() {
		return nextProtocolRequestNumber;
	}

	/**
	 * Sets next protocol request number.
	 *
	 * @param aNextProtocolRequestNumber the a next protocol request number
	 */
	public void setNextProtocolRequestNumber(Integer aNextProtocolRequestNumber) {
		nextProtocolRequestNumber = aNextProtocolRequestNumber;
	}

	/**
	 * Gets next protocol request car model number.
	 *
	 * @return the next protocol request car model number
	 */
	@CSVColumnMapping(names = "nextProtocolRequsetCarModelNumber", ord = 5)
	public Integer getNextProtocolRequestCarModelNumber() {
		return nextProtocolRequestCarModelNumber;
	}

	/**
	 * Sets next protocol request car model number.
	 *
	 * @param aNextProtocolRequestCarModelNumber the a next protocol request car model number
	 */
	public void setNextProtocolRequestCarModelNumber(Integer aNextProtocolRequestCarModelNumber) {
		nextProtocolRequestCarModelNumber = aNextProtocolRequestCarModelNumber;
	}

	/**
	 * Gets next protocol type number.
	 *
	 * @return the next protocol type number
	 */
	@CSVColumnMapping(names = "nextProtocolTypeNumber", ord = 6)
	public Integer getNextProtocolTypeNumber() {
		return nextProtocolTypeNumber;
	}

	/**
	 * Sets next protocol type number.
	 *
	 * @param aNextProtocolTypeNumber the a next protocol type number
	 */
	public void setNextProtocolTypeNumber(Integer aNextProtocolTypeNumber) {
		nextProtocolTypeNumber = aNextProtocolTypeNumber;
	}

	/**
	 * Gets next protocol base condition number.
	 *
	 * @return the next protocol base condition number
	 */
	@CSVColumnMapping(names = "nextProtocolBaseConditionNumber", ord = 7)
	public Integer getNextProtocolBaseConditionNumber() {
		return nextProtocolBaseConditionNumber;
	}

	/**
	 * Sets next protocol base condition number.
	 *
	 * @param aNextProtocolBaseConditionNumber the a next protocol base condition number
	 */
	public void setNextProtocolBaseConditionNumber(Integer aNextProtocolBaseConditionNumber) {
		nextProtocolBaseConditionNumber = aNextProtocolBaseConditionNumber;
	}

	/**
	 * Gets year.
	 *
	 * @return the year
	 */
	@CSVColumnMapping(names = "year", ord = 8)
	public Integer getYear() {
		return year;
	}

	/**
	 * Sets year.
	 *
	 * @param aYear the a year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

}
