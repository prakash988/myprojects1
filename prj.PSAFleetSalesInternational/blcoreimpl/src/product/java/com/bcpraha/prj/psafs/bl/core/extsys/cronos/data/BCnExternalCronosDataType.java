package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalDataType;

/**
 * <p>
 * Title: {@link BCnExternalCronosDataType}
 * </p>
 * <p>
 * Description: External CRONOS data type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 12:00
 */
public enum BCnExternalCronosDataType implements BCiExternalDataType {
	CF1X("CF1X", "CF1X", true),
	CF2X("CF2X", "CF2X", true),
	CF5X("CF5X", "CF5X", true),
	TI1X("TI1X", "TI1X", true),
	AF1X("AF1X", "AF1X", true),
	VE1X("VE1X", "VE1X", true),
	DT1X("DT1X", "DT1X", true),
	EN1X("EN1X", "EN1X", true),
	DP1X("DP1X", "DP1X", true),
	LA1X("LA1X", "LA1X", true),
	LO1X("LO1X", "LO1X", true),
	CR1X("CR1X", "CR1X", true),
	ECDC("ECDC", "ECDC", true),
	OTHER("Other", null, false);

	private final String typeName;
	private final String dataTypeCode;
	private final boolean supported;

	BCnExternalCronosDataType(String aTypeName, String aDataTypeCode, boolean aSupported) {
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
	public static BCnExternalCronosDataType findDataType(String aExternalDataTypeCode) {
		String code = StringUtils.substring(aExternalDataTypeCode, 0, 4);
		for (BCnExternalCronosDataType dataType : BCnExternalCronosDataType.values()) {
			if (dataType.getDataTypeCode() != null && StringUtils.equalsIgnoreCase(code, dataType.getDataTypeCode())) {
				return dataType;
			}
		}
		return OTHER;
	}

}
