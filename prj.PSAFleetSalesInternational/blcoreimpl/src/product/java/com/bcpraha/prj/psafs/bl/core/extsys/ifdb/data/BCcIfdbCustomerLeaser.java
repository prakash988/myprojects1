package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcIfdbCustomerLeaser}
 * </p>
 * <p>
 * Description: Ifdb customer leaser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.12.2020 17:43
 */
public class BCcIfdbCustomerLeaser implements BCiIfdbCustomerLeaser {

	private String customerCode;
	private String customerRelationCode;
	private String leaserCustomerCode;
	private String leaserCustomerRelationCode;
	private Date validSince;
	private Date validUntil;

	/**
	 * @return the customerCode
	 */
	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @param aCustomerCode the customerCode
	 */
	public void setCustomerCode(String aCustomerCode) {
		customerCode = aCustomerCode;
	}

	/**
	 * @return the customerRelationCode
	 */
	@Override
	public String getCustomerRelationCode() {
		return customerRelationCode;
	}

	/**
	 * @param aCustomerRelationCode the customerRelationCode
	 */
	public void setCustomerRelationCode(String aCustomerRelationCode) {
		customerRelationCode = aCustomerRelationCode;
	}

	/**
	 * @return the leaserCustomerCode
	 */
	@Override
	public String getLeaserCustomerCode() {
		return leaserCustomerCode;
	}

	/**
	 * @param aLeaserCustomerCode the leaserCustomerCode
	 */
	public void setLeaserCustomerCode(String aLeaserCustomerCode) {
		leaserCustomerCode = aLeaserCustomerCode;
	}

	/**
	 * @return the leaserCustomerRelationCode
	 */
	@Override
	public String getLeaserCustomerRelationCode() {
		return leaserCustomerRelationCode;
	}

	/**
	 * @param aLeaserCustomerRelationCode the leaserCustomerRelationCode
	 */
	public void setLeaserCustomerRelationCode(String aLeaserCustomerRelationCode) {
		leaserCustomerRelationCode = aLeaserCustomerRelationCode;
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
}
