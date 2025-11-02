package com.bcpraha.prj.psafs.bl.core.extsys.isis.data;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalDataType;

/**
 * <p>
 * Title: {@link BCnExternalIsisDataType}
 * </p>
 * <p>
 * Description: external isis data type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/30/2022 1:56 PM
 */
public enum BCnExternalIsisDataType implements BCiExternalDataType {

	COFT("COFT", "COFT", true),
	EFFT("EFFT", "EFFT", true),
	OTHER("Other", null, false);

	private final String typeName;
	private final String dataTypeCode;
	private final boolean supported;

	BCnExternalIsisDataType(String aTypeName, String aDataTypeCode, boolean aSupported) {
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
	public static BCnExternalIsisDataType findDataType(String aExternalDataTypeCode) {
		String code = StringUtils.substring(aExternalDataTypeCode, 0, 4);
		for (BCnExternalIsisDataType dataType : BCnExternalIsisDataType.values()) {
			if (dataType.getDataTypeCode() != null && StringUtils.equalsIgnoreCase(code, dataType.getDataTypeCode())) {
				return dataType;
			}
		}
		return OTHER;
	}
}
