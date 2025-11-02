package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCcCronosCf5x}
 * </p>
 * <p>
 * Description: cronos cf5x
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/2/2022 9:19 AM
 */
public class BCcCronosCf5x extends BCcCommonCronosC39Data implements BCiCronosCf5x{

	private String ccf;
	private String ccfType;
	private String lcdvCode;
	private BigDecimal discountPercentage;
	private BigDecimal discountAmountWithVat;
	private BigDecimal discountAmountWithoutVat;
	private BigDecimal originalPriceWithVat;
	private BigDecimal originalPriceWithoutVat;

	@Override
	public String getCcf() {
		return ccf;
	}

	/**
	 * @param aCcf ccf
	 */
	public void setCcf(String aCcf) {
		ccf = aCcf;
	}

	@Override
	public String getCcfType() {
		return ccfType;
	}

	/**
	 * @param aCcfType ccf type
	 */
	public void setCcfType(String aCcfType) {
		ccfType = aCcfType;
	}

	@Override
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * @param aLcdvCode lcdv code
	 */
	public void setLcdvCode(String aLcdvCode) {
		lcdvCode = aLcdvCode;
	}

	@Override
	public BigDecimal getDiscountPercentage() {
		return discountPercentage;
	}

	/**
	 * @param aDiscountPercentage discount percentage
	 */
	public void setDiscountPercentage(BigDecimal aDiscountPercentage) {
		discountPercentage = aDiscountPercentage;
	}

	@Override
	public BigDecimal getDiscountAmountWithVat() {
		return discountAmountWithVat;
	}

	/**
	 * @param aDiscountAmountWithVat discount amount with vat
	 */
	public void setDiscountAmountWithVat(BigDecimal aDiscountAmountWithVat) {
		discountAmountWithVat = aDiscountAmountWithVat;
	}

	@Override
	public BigDecimal getDiscountAmountWithoutVat() {
		return discountAmountWithoutVat;
	}

	/**
	 * @param aDiscountAmountWithoutVat discount amount without vat
	 */
	public void setDiscountAmountWithoutVat(BigDecimal aDiscountAmountWithoutVat) {
		discountAmountWithoutVat = aDiscountAmountWithoutVat;
	}

	@Override
	public BigDecimal getOriginalPriceWithVat() {
		return originalPriceWithVat;
	}

	/**
	 * @param aOriginalPriceWithVat original price with vat
	 */
	public void setOriginalPriceWithVat(BigDecimal aOriginalPriceWithVat) {
		originalPriceWithVat = aOriginalPriceWithVat;
	}

	@Override
	public BigDecimal getOriginalPriceWithoutVat() {
		return originalPriceWithoutVat;
	}

	/**
	 * @param aOriginalPriceWithoutVat original price without vat
	 */
	public void setOriginalPriceWithoutVat(BigDecimal aOriginalPriceWithoutVat) {
		originalPriceWithoutVat = aOriginalPriceWithoutVat;
	}
}
