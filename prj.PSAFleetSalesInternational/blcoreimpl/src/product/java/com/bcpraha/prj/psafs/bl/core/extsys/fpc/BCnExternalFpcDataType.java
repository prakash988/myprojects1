package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalDataType;

/**
 * <p>
 * Title: {@link BCnExternalFpcDataType}
 * </p>
 * <p>
 * Description: External FPC data type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 13:30
 */
public enum BCnExternalFpcDataType implements BCiExternalDataType {
	OPTIONAL_CATEGORY("OptionalCategories ", "02", true),
	TECHNICAL_DATA("Labels of technical datas", "12", true),
	VEHICLE_TYPE("Vehicle type", "13", true),
	COMMERCIAL_VERSION("Commercial versions", "14", true),
	COMMERCIAL_MODEL("Commercial models", "15", true),
	VEHICLE("Vehicles", "16", true),
	VEHICLE_OPT("Vehicle Opt ", "19", true),
	VEHICLE_OPT_PRICE("Vehicle Opt Price", "20", true),
	VEHICLE_TECHNICAL_SHEET_CODE("Vehicle Opt ", "21", true),
	VEHICLE_OPT_LINKED_EXTERIOR_C("OptLinkedExteriorColor ", "25", true),
	VEHICLE_EXTERIOR_COLOR_CODE("VehicleExteriorColorCode ", "30", true),
	EXTERNAL_COLOUR_TYPES("ExternalColourTypes ", "52", true),
	OTHER("Other", null, false);

	private final String typeName;
	private final String dataTypeCode;
	private final boolean supported;

	BCnExternalFpcDataType(String aTypeName, String aDataTypeCode, boolean aSupported) {
		typeName = aTypeName;
		dataTypeCode = aDataTypeCode;
		supported = aSupported;
	}

	/**
	 * @return the typeName
	 */
	public String getTypeName() {
		return typeName;
	}

	/**
	 * @return the dataTypeCode
	 */
	public String getDataTypeCode() {
		return dataTypeCode;
	}

	@Override
	public boolean isSupported() {
		return supported;
	}

	/**
	 * Finds data type
	 *
	 * @param aExternalDataTypeCode code
	 * @return data type
	 */
	public static BCnExternalFpcDataType findDataType(String aExternalDataTypeCode) {
		int separatorIndex = StringUtils.indexOf(aExternalDataTypeCode, "|");
		String code;
		if (separatorIndex > 0) {
			code = StringUtils.substring(aExternalDataTypeCode, 0, separatorIndex);
		}
		else {
			code = aExternalDataTypeCode;
		}

		for (BCnExternalFpcDataType dataType : BCnExternalFpcDataType.values()) {
			if (dataType.getDataTypeCode() != null && StringUtils.equalsIgnoreCase(code, dataType.getDataTypeCode())) {
				return dataType;
			}
		}
		return OTHER;
	}
}
