package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.prj.psafs.bl.core.extsys.fpc.BCnExternalFpcDataType;

/**
 * <p>
 * Title: {@link BCcCommonFpcData}
 * </p>
 * <p>
 * Description: Common fpc data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 17:44
 */
public class BCcCommonFpcData implements BCiCommonFpcData {

	private BCnExternalFpcDataType dataType;
	private String marketCode;

	@Override
	public BCnExternalFpcDataType getDataType() {
		return dataType;
	}

	/**
	 * Sets data type.
	 *
	 * @param aDataType the data type
	 */
	public void setDataType(BCnExternalFpcDataType aDataType) {
		dataType = aDataType;
	}

	@Override
	public String getMarketCode() {
		return marketCode;
	}

	/**
	 * Sets market code.
	 *
	 * @param aMarketCode the market code
	 */
	public void setMarketCode(String aMarketCode) {
		marketCode = aMarketCode;
	}

}
