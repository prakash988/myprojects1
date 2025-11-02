package com.bcpraha.prj.psafs.bl.core.extsys.arcad.data;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalDataType;

/**
 * <p>
 * Title: {@link BCnExternalArcadAssignmentDataType}
 * </p>
 * <p>
 * Description: External arcad data type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.10.2020 18:58
 */
public enum BCnExternalArcadAssignmentDataType implements BCiExternalDataType {
	ZONE("Arcad zone", "SC01", true),
	REGION("Arcad region", "DR01", true),
	ACTOR_ZONE("CO01", "CO01", true),
	OTHER("Other", null, false);

	private final String typeName;
	private final String dataTypeCode;
	private final boolean supported;

	BCnExternalArcadAssignmentDataType(String aTypeName, String aDataTypeCode, boolean aSupported) {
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
	public static BCnExternalArcadAssignmentDataType findDataType(String aExternalDataTypeCode) {
		String code = StringUtils.substring(aExternalDataTypeCode, 0, 4);
		for (BCnExternalArcadAssignmentDataType dataType : BCnExternalArcadAssignmentDataType.values()) {
			if (dataType.getDataTypeCode() != null && StringUtils.equalsIgnoreCase(code, dataType.getDataTypeCode())) {
				return dataType;
			}
		}
		return OTHER;
	}

}
