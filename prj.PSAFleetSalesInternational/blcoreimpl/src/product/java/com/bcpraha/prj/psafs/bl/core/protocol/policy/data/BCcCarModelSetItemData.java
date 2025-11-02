package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCcCarModelSetItemData}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.07.2021 10:19
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcCarModelSetItemData implements BCiCommercialPolicyData {

	private String carModelSetCode;
	private String carModelCode;
	private Integer sortOrder;


	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.CAR_MODEL_SET_ITEM;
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
	 * @return the car model code
	 */
	@CSVColumnMapping(names = "carModelCode", ord = 2)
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
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	@CSVColumnMapping(names = "sortOrder", ord = 3)
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order.
	 *
	 * @param aSortOrder the a sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * Gets car model set code.
	 *
	 * @return the car model set code
	 */
	@CSVColumnMapping(names = "carModelSetCode", ord = 4)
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
}
