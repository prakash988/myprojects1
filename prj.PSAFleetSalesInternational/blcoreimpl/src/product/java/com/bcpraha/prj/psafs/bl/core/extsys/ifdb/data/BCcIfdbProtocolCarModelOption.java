package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * Title: {@link BCcIfdbProtocolCarModelOption}
 * </p>
 * <p>
 * Description: IFDB Protocol Car Model Option
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 15.12.2021 11:29
 */
public class BCcIfdbProtocolCarModelOption implements BCiIfdbProtocolCarModelOption {

	private String protocolCarModelCode;
	private String protocolCarModelOptionCode;
	private String carModelOptionCode;
	private Date validSince;
	private Date validUntil;
	private BigDecimal discount;
	private BigDecimal discountAmount;

	/**
	 * @return the protocolCarModelCode
	 */
	@Override
	public String getProtocolCarModelCode() {
		return protocolCarModelCode;
	}

	/**
	 * @param aProtocolCarModelCode the protocolCarModelCode
	 */
	public void setProtocolCarModelCode(String aProtocolCarModelCode) {
		protocolCarModelCode = aProtocolCarModelCode;
	}

	/**
	 * @return the protocolCarModelOptionCode
	 */
	@Override
	public String getProtocolCarModelOptionCode() {
		return protocolCarModelOptionCode;
	}

	/**
	 * @param aProtocolCarModelOptionCode the protocolCarModelOptionCode
	 */
	public void setProtocolCarModelOptionCode(String aProtocolCarModelOptionCode) {
		protocolCarModelOptionCode = aProtocolCarModelOptionCode;
	}

	/**
	 * @return the carModelOptionCode
	 */
	@Override
	public String getCarModelOptionCode() {
		return carModelOptionCode;
	}

	/**
	 * @param aCarModelOptionCode the carModelOptionCode
	 */
	public void setCarModelOptionCode(String aCarModelOptionCode) {
		carModelOptionCode = aCarModelOptionCode;
	}

	/**
	 * @return the validSince
	 */
	@Override
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the discount
	 */
	@Override
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aDiscount the discount
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}

	/**
	 * @return the discountAmount
	 */
	@Override
	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	/**
	 * @param aDiscountAmount the discountAmount
	 */
	public void setDiscountAmount(BigDecimal aDiscountAmount) {
		discountAmount = aDiscountAmount;
	}
}
