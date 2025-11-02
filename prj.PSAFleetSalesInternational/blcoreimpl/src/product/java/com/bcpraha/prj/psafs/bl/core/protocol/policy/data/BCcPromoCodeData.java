package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;

/**
 * <p>
 * Title: {@link BCcPromoCodeData}
 * </p>
 * <p>
 * Description: Promo Code Backup
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.07.2021 9:20
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcPromoCodeData implements BCiCommercialPolicyData {

	private String promoCodeGroupName;
	private String promoCode;
	private String promoCodeName;
	private Date validSince;
	private Date validUntil;
	private BCnDataLifecycleState state;
	private BCnDataOriginType originType;


	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.PROMO_CODE;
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
	 * Gets promo code name.
	 *
	 * @return the promo code name
	 */
	@CSVColumnMapping(names = "promoCodeName", ord = 3)
	public String getPromoCodeName() {
		return promoCodeName;
	}

	/**
	 * Sets promo code name.
	 *
	 * @param aPromoCodeName the a promo code name
	 */
	public void setPromoCodeName(String aPromoCodeName) {
		promoCodeName = aPromoCodeName;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "validSince", metadata = "dd-M-yyyy hh:mm:ss", ord = 4)
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Sets valid since.
	 *
	 * @param aValidSince the a valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "validUntil", metadata = "dd-M-yyyy hh:mm:ss", ord = 5)
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Sets valid until.
	 *
	 * @param aValidUntil the a valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * Gets state.
	 *
	 * @return the state
	 */
	@CSVColumnMapping(names = "state", ord = 6)
	public BCnDataLifecycleState getState() {
		return state;
	}

	/**
	 * Sets state.
	 *
	 * @param aState the a state
	 */
	public void setState(BCnDataLifecycleState aState) {
		state = aState;
	}

	/**
	 * Gets origin type.
	 *
	 * @return the origin type
	 */
	@CSVColumnMapping(names = "dataOriginType", ord = 7)
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * Sets origin type.
	 *
	 * @param aOriginType the a origin type
	 */
	public void setOriginType(BCnDataOriginType aOriginType) {
		originType = aOriginType;
	}

	/**
	 * Gets promo code group name.
	 *
	 * @return the promo code group name
	 */
	@CSVColumnMapping(names = "promoCodeGroup", ord = 8)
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
