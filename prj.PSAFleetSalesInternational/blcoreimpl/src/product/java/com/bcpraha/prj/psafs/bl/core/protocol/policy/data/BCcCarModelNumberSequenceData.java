package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;

/**
 * <p>
 * Title: {@link BCcCarModelNumberSequenceData}
 * </p>
 * <p>
 * Description: Car Model Number Sequence Backup
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2021 9:53
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcCarModelNumberSequenceData implements BCiCommercialPolicyData {

	private BCnCarModelType carModelType;
	private Integer year;
	private Integer nextCarModelNumber;
	private Integer nextCarModelSetNumber;

	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.CAR_MODEL_NUMBER_SEQUENCE;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnProtocolCommercialPolicyBackupDataType aDataType) {
		/* !!! Do not remove !!! */
	}

	/**
	 * Gets car model type.
	 *
	 * @return the car model type
	 */
	@CSVColumnMapping(names = "carModelType", ord = 2)
	public BCnCarModelType getCarModelType() {
		return carModelType;
	}

	/**
	 * Sets car model type.
	 *
	 * @param aCarModelType the a car model type
	 */
	public void setCarModelType(BCnCarModelType aCarModelType) {
		carModelType = aCarModelType;
	}

	/**
	 * Gets year.
	 *
	 * @return the year
	 */
	@CSVColumnMapping(names = "year", ord = 3)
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

	/**
	 * Gets next car model number.
	 *
	 * @return the next car model number
	 */
	@CSVColumnMapping(names = "nextCarModelNumber", ord = 4)
	public Integer getNextCarModelNumber() {
		return nextCarModelNumber;
	}

	/**
	 * Sets next car model number.
	 *
	 * @param aNextCarModelNumber the a next car model number
	 */
	public void setNextCarModelNumber(Integer aNextCarModelNumber) {
		nextCarModelNumber = aNextCarModelNumber;
	}

	/**
	 * Gets next car model set number.
	 *
	 * @return the next car model set number
	 */
	@CSVColumnMapping(names = "nextCarModelSetNumber", ord = 5)
	public Integer getNextCarModelSetNumber() {
		return nextCarModelSetNumber;
	}

	/**
	 * Sets next car model set number.
	 *
	 * @param aNextCarModelSetNumber the a next car model set number
	 */
	public void setNextCarModelSetNumber(Integer aNextCarModelSetNumber) {
		nextCarModelSetNumber = aNextCarModelSetNumber;
	}

}
