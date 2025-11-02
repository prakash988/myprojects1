package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCcPromoCodeGroupData}
 * </p>
 * <p>
 * Description: Promo Code Group Backup
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2021 9:01
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcPromoCodeGroupData implements BCiCommercialPolicyData {

	private String promoCodeGroupName;
	private Boolean active;


	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.PROMO_CODE_GROUP;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnProtocolCommercialPolicyBackupDataType aDataType) {
		/* !!! Do not remove !!! */
	}

	/**
	 * Gets active.
	 *
	 * @return the active
	 */
	@CSVColumnMapping(names = "active", ord = 2)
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
	 * Gets promo code group name.
	 *
	 * @return the promo code group name
	 */
	@CSVColumnMapping(names = "promoCodeGroupName", ord = 3)
	public String getPromoCodeGroupName() {
		return promoCodeGroupName;
	}

	/**
	 * Sets promo code group name.
	 *
	 * @param aPromoCodeGroupName the a promo code group name
	 */
	public void setPromoCodeGroupName(String aPromoCodeGroupName) {
		promoCodeGroupName = aPromoCodeGroupName;
	}

}
