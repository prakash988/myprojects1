package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcC1stCustomerRelation}
 * </p>
 * <p>
 * Description: c1st customer relation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.10.2022 15:58
 */
public class BCcC1stCustomerRelation implements BCiC1stCustomerRelation{

	private String masterCustomerCode;
	private String slaveCustomerCode;
	private Date createDate;
	private String createdBy;
	private Date validSince;
	private Date validUntil;

	@Override
	public String getMasterCustomerCode() {
		return masterCustomerCode;
	}

	/**
	 * @param aMasterCustomerCode the master customer code
	 */
	public void setMasterCustomerCode(String aMasterCustomerCode) {
		masterCustomerCode = aMasterCustomerCode;
	}

	@Override
	public String getSlaveCustomerCode() {
		return slaveCustomerCode;
	}

	/**
	 * @param aSlaveCustomerCode the slave customer code
	 */
	public void setSlaveCustomerCode(String aSlaveCustomerCode) {
		slaveCustomerCode = aSlaveCustomerCode;
	}

	@Override
	public Date getCreateDate() {
		return createDate;
	}

	/**
	 * @param aCreateDate the created date
	 */
	public void setCreateDate(Date aCreateDate) {
		createDate = aCreateDate;
	}

	@Override
	public String getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the created by
	 */
	public void setCreatedBy(String aCreatedBy) {
		createdBy = aCreatedBy;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	/**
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
	 * @param aValidUntil the valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}
}
