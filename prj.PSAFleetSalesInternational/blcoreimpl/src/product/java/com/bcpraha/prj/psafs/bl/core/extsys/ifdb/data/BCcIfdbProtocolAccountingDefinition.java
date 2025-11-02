package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcIfdbProtocolAccountingDefinition}
 * </p>
 * <p>
 * Description: IFDB protocol accounting definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2023 12:20
 */
public class BCcIfdbProtocolAccountingDefinition implements BCiIfdbProtocolAccountingDefinition {

	private String mandantCode;
	private String marketCode;
	private String promoCode;
	private String subSubChannelName;
	private String opeCode;
	private String eotpCode;
	private Date validSince;
	private Date validUntil;

	@Override
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * Sets mandant code.
	 *
	 * @param aMandantCode the mandant code
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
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

	@Override
	public String getPromoCode() {
		return promoCode;
	}

	/**
	 * Sets promo code.
	 *
	 * @param aPromoCode the promo code
	 */
	public void setPromoCode(String aPromoCode) {
		promoCode = aPromoCode;
	}

	@Override
	public String getSubSubChannelName() {
		return subSubChannelName;
	}

	/**
	 * Sets sub sub channel code.
	 *
	 * @param aSubSubChannelName the sub sub channel code
	 */
	public void setSubSubChannelName(String aSubSubChannelName) {
		subSubChannelName = aSubSubChannelName;
	}

	@Override
	public String getOpeCode() {
		return opeCode;
	}

	/**
	 * Sets ope code.
	 *
	 * @param aOpeCode the ope code
	 */
	public void setOpeCode(String aOpeCode) {
		opeCode = aOpeCode;
	}

	@Override
	public String getEotpCode() {
		return eotpCode;
	}

	/**
	 * Sets eotp code.
	 *
	 * @param aEotpCode the eotp code
	 */
	public void setEotpCode(String aEotpCode) {
		eotpCode = aEotpCode;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Sets valid since.
	 *
	 * @param aValidSince the valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Sets valid until.
	 *
	 * @param aValidUntil the valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}
}
