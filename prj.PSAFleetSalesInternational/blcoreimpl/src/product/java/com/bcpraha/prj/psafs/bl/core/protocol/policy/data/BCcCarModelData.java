package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;

/**
 * <p>
 * Title: {@link BCcCarModelData}
 * </p>
 * <p>
 * Description: Car Model Backup
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.07.2021 10:22
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcCarModelData implements BCiCommercialPolicyData {

	private Integer year;
	private String carModelCode;
	private String carModelName;
	private String carModelDescription;
	private BCnCarModelType carModelType;
	private String carModelVersionCode;
	private String fullCarModelVersionCode;
	private Boolean active;
	private Boolean isSpecificCarModel;
	private BCnCarModelAttributeState state;
	private Boolean significant;
	private Boolean isUpdateEnabled;
	private BCnDataOriginType originType;

	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.CAR_MODEL;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnProtocolCommercialPolicyBackupDataType aDataType) {
		/* !!! Do not remove !!! */
	}

	/**
	 * Gets year.
	 *
	 * @return year
	 */
	@CSVColumnMapping(names = "year", ord = 2)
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
	 * Gets car model code.
	 *
	 * @return car model code
	 */
	@CSVColumnMapping(names = "carModelCode", ord = 3)
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * Sets car model code.
	 *
	 * @param aCarModelCode the a car model code
	 */
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	/**
	 * Gets car model name.
	 *
	 * @return car model name
	 */
	@CSVColumnMapping(names = "carModelName", ord = 4)
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * Sets car model name.
	 *
	 * @param aCarModelName the a car model name
	 */
	public void setCarModelName(String aCarModelName) {
		carModelName = aCarModelName;
	}

	/**
	 * Gets car model description.
	 *
	 * @return car model description
	 */
	@CSVColumnMapping(names = "carModelDescription", ord = 5)
	public String getCarModelDescription() {
		return carModelDescription;
	}

	/**
	 * Sets car model description.
	 *
	 * @param aCarModelDescription the a car model description
	 */
	public void setCarModelDescription(String aCarModelDescription) {
		carModelDescription = aCarModelDescription;
	}

	/**
	 * Gets car model type.
	 *
	 * @return car model type
	 */
	@CSVColumnMapping(names = "carModelType", ord = 6)
	public BCnCarModelType getCarModelType() {
		return carModelType;
	}

	/**
	 * Sets car model type.
	 *
	 * @param aCarModelType car model type
	 */
	public void setCarModelType(BCnCarModelType aCarModelType) {
		carModelType = aCarModelType;
	}

	/**
	 * Gets lcdv code.
	 *
	 * @return lcdv code
	 */
	@CSVColumnMapping(names = "carModelVersionCode", ord = 7)
	public String getCarModelVersionCode() {
		return carModelVersionCode;
	}

	/**
	 * Sets lcdv code.
	 *
	 * @param aCarModelVersionCode lcdv code
	 */
	public void setCarModelVersionCode(String aCarModelVersionCode) {
		carModelVersionCode = aCarModelVersionCode;
	}

	/**
	 * Gets full lcdv code.
	 *
	 * @return full lcdv code
	 */
	@CSVColumnMapping(names = "fullCarModelVersionCode", ord = 8)
	public String getFullCarModelVersionCode() {
		return fullCarModelVersionCode;
	}

	/**
	 * Sets full lcdv code.
	 *
	 * @param aFullCarModelVersionCode full lcdv code
	 */
	public void setFullCarModelVersionCode(String aFullCarModelVersionCode) {
		fullCarModelVersionCode = aFullCarModelVersionCode;
	}

	/**
	 * Gets active.
	 *
	 * @return active active
	 */
	@CSVColumnMapping(names = "active", ord = 9)
	public Boolean getActive() {
		return active;
	}

	/**
	 * Sets active.
	 *
	 * @param aActive active
	 */
	public void setActive(Boolean aActive) {
		active = aActive;
	}

	/**
	 * Gets specific car model.
	 *
	 * @return specific car model
	 */
	@CSVColumnMapping(names = "specificCarModel", ord = 10)
	public Boolean getSpecificCarModel() {
		return isSpecificCarModel;
	}

	/**
	 * Sets specific car model.
	 *
	 * @param aSpecificCarModel specific car model
	 */
	public void setSpecificCarModel(Boolean aSpecificCarModel) {
		isSpecificCarModel = aSpecificCarModel;
	}

	/**
	 * Gets state.
	 *
	 * @return state state
	 */
	@CSVColumnMapping(names = "state", ord = 11)
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Sets state.
	 *
	 * @param aState state
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	/**
	 * Gets significant.
	 *
	 * @return significant significant
	 */
	@CSVColumnMapping(names = "significant", ord = 12)
	public Boolean getSignificant() {
		return significant;
	}

	/**
	 * Sets significant.
	 *
	 * @param aSignificant significant
	 */
	public void setSignificant(Boolean aSignificant) {
		significant = aSignificant;
	}

	/**
	 * Gets update enabled.
	 *
	 * @return update enabled
	 */
	@CSVColumnMapping(names = "updateEnabled", ord = 13)
	public Boolean getUpdateEnabled() {
		return isUpdateEnabled;
	}

	/**
	 * Sets update enabled.
	 *
	 * @param aUpdateEnabled update enabled
	 */
	public void setUpdateEnabled(Boolean aUpdateEnabled) {
		isUpdateEnabled = aUpdateEnabled;
	}

	/**
	 * Gets origin type.
	 *
	 * @return origin type
	 */
	@CSVColumnMapping(names = "originType", ord = 14)
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * Sets origin type.
	 *
	 * @param aOriginType origin type
	 */
	public void setOriginType(BCnDataOriginType aOriginType) {
		originType = aOriginType;
	}

}
