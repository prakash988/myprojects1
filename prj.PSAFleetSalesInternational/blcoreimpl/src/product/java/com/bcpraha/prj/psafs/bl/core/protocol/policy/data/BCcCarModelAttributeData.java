package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;

/**
 * <p>
 * Title: {@link BCcCarModelAttributeData}
 * </p>
 * <p>
 * Description: Car Model Attribute Data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2021 20:58
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcCarModelAttributeData implements BCiCommercialPolicyData {

	private String carModelCode;
	private BCnCarModelAttributeType attributeType;
	private Boolean included;
	private String value;

	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.CAR_MODEL_ATTRIBUTE;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnProtocolCommercialPolicyBackupDataType aDataType) {
		/* !!! Do not remove !!! */
	}

	/**
	 * Gets car model code.
	 *
	 * @return car model code
	 */
	@CSVColumnMapping(names = "carModelCode", ord = 2)
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * Sets car model code.
	 *
	 * @param aCarModelCode car model code
	 */
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	/**
	 * Gets attribute type.
	 *
	 * @return attribute type
	 */
	@CSVColumnMapping(names = "attributeType", ord = 3)
	public BCnCarModelAttributeType getAttributeType() {
		return attributeType;
	}

	/**
	 * Sets attribute type.
	 *
	 * @param aAttributeType attribute type
	 */
	public void setAttributeType(BCnCarModelAttributeType aAttributeType) {
		attributeType = aAttributeType;
	}

	/**
	 * Gets included.
	 *
	 * @return included included
	 */
	@CSVColumnMapping(names = "included", ord = 4)
	public Boolean getIncluded() {
		return included;
	}

	/**
	 * Sets included.
	 *
	 * @param aIncluded included
	 */
	public void setIncluded(Boolean aIncluded) {
		included = aIncluded;
	}

	/**
	 * Gets value.
	 *
	 * @return value value
	 */
	@CSVColumnMapping(names = "value", ord = 5)
	public String getValue() {
		return value;
	}

	/**
	 * Sets value.
	 *
	 * @param aValue value
	 */
	public void setValue(String aValue) {
		value = aValue;
	}

}
