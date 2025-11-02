package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;

/**
 * <p>
 * Title: {@link BCcCarModelSetData}
 * </p>
 * <p>
 * Description: Car Model Set backup
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.07.2021 10:05
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcCarModelSetData implements BCiCommercialPolicyData {

	private Integer year;
	private String carModelSetCode;
	private String carModelSetName;
	private String carModelSetDescription;
	private BCnCarModelType carModelSetType;
	private Boolean active;
	private Boolean isAvailableForDealers;
	private BCnDataOriginType originType;

	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.CAR_MODEL_SET;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnProtocolCommercialPolicyBackupDataType aDataType) {
		/* !!! Do not remove !!! */
	}

	/**
	 * Gets car model set code.
	 *
	 * @return the car model set code
	 */
	@CSVColumnMapping(names = "carModelSetCode", ord = 2)
	public String getCarModelSetCode() {
		return carModelSetCode;
	}

	/**
	 * Sets car model set code.
	 *
	 * @param aCarModelSetCode the a car model set code
	 */
	public void setCarModelSetCode(String aCarModelSetCode) {
		carModelSetCode = aCarModelSetCode;
	}

	/**
	 * Gets car model set name.
	 *
	 * @return the car model set name
	 */
	@CSVColumnMapping(names = "carModelSetName", ord = 3)
	public String getCarModelSetName() {
		return carModelSetName;
	}

	/**
	 * Sets car model set name.
	 *
	 * @param aCarModelSetName the a car model set name
	 */
	public void setCarModelSetName(String aCarModelSetName) {
		carModelSetName = aCarModelSetName;
	}

	/**
	 * Gets car model set description.
	 *
	 * @return the car model set description
	 */
	@CSVColumnMapping(names = "carModelSetDescription", ord = 4)
	public String getCarModelSetDescription() {
		return carModelSetDescription;
	}

	/**
	 * Sets car model set description.
	 *
	 * @param aCarModelSetDescription the a car model set description
	 */
	public void setCarModelSetDescription(String aCarModelSetDescription) {
		carModelSetDescription = aCarModelSetDescription;
	}

	/**
	 * Gets car model set type.
	 *
	 * @return the car model set type
	 */
	@CSVColumnMapping(names = "carModelSetType", ord = 5)
	public BCnCarModelType getCarModelSetType() {
		return carModelSetType;
	}

	/**
	 * Sets car model set type.
	 *
	 * @param aCarModelSetType the a car model set type
	 */
	public void setCarModelSetType(BCnCarModelType aCarModelSetType) {
		carModelSetType = aCarModelSetType;
	}

	/**
	 * Gets active.
	 *
	 * @return the active
	 */
	@CSVColumnMapping(names = "active", ord = 6)
	public Boolean getActive() {
		return active;
	}

	/**
	 * Sets active.
	 *
	 * @param aActive the a active
	 */
	public void setActive(Boolean aActive) {
		active = aActive;
	}

	/**
	 * Gets available for dealers.
	 *
	 * @return the available for dealers
	 */
	@CSVColumnMapping(names = "availableForDealers", ord = 7)
	public Boolean getAvailableForDealers() {
		return isAvailableForDealers;
	}

	/**
	 * Sets available for dealers.
	 *
	 * @param aAvailableForDealers the a available for dealers
	 */
	public void setAvailableForDealers(Boolean aAvailableForDealers) {
		isAvailableForDealers = aAvailableForDealers;
	}

	/**
	 * Gets origin type.
	 *
	 * @return the origin type
	 */
	@CSVColumnMapping(names = "originType", ord = 8)
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * Sets origin type.
	 *
	 * @param aOriginType the a origin type
	 */
	public void setOriginType(BCnDataOriginType aOriginType) {
		originType = aOriginType;
	}

	/**
	 * Gets year.
	 *
	 * @return the year
	 */
	@CSVColumnMapping(names = "year", ord = 9)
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
