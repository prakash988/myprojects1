package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionPromoCodeData}
 * </p>
 * <p>
 * Description: Protocol Base Condition Promo Code Backup
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2021 9:00
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcProtocolBaseConditionPromoCodeData implements BCiCommercialPolicyData {

	private String protocolBaseConditionCode;
	private String promoCode;
	private Boolean isDefault;

	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.PROTOCOL_BASE_CONDITION_PROMO_CODE;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnProtocolCommercialPolicyBackupDataType aDataType) {
		/* !!! Do not remove !!! */
	}

	/**
	 * Gets promo code.
	 *
	 * @return the promo code
	 */
	@CSVColumnMapping(names = "promoCode", ord = 2)
	public String getPromoCode() {
		return promoCode;
	}

	/**
	 * Sets promo code.
	 *
	 * @param aPromoCode the a promo code
	 */
	public void setPromoCode(String aPromoCode) {
		promoCode = aPromoCode;
	}

	/**
	 * Gets default.
	 *
	 * @return the default
	 */
	@CSVColumnMapping(names = "default", ord = 3)
	public Boolean getDefault() {
		return isDefault;
	}

	/**
	 * Sets default.
	 *
	 * @param aDefault the a default
	 */
	public void setDefault(Boolean aDefault) {
		isDefault = aDefault;
	}

	/**
	 * Gets protocol base condition code.
	 *
	 * @return the protocol base condition code
	 */
	@CSVColumnMapping(names = "protocolBaseConditionCode", ord = 4)
	public String getProtocolBaseConditionCode() {
		return protocolBaseConditionCode;
	}

	/**
	 * Sets protocol base condition code.
	 *
	 * @param aProtocolBaseConditionCode the a protocol base condition code
	 */
	public void setProtocolBaseConditionCode(String aProtocolBaseConditionCode) {
		protocolBaseConditionCode = aProtocolBaseConditionCode;
	}

}
