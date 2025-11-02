package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcC1stProtocol}
 * </p>
 * <p>
 * Description: c1st protocol
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.10.2022 15:59
 */
public class BCcC1stProtocol implements BCiC1stProtocol{

	private String customerCode;
	private String customerNationalIdent;
	private String protocolCode;
	private String externalMandantCode;
	private String protocolLevel;
	private String protocolSalesType;
	private String promoCodes;
	private String protocolTypeName;
	private String protocolBuybackType;
	private Date validSince;
	private Date validUntil;
	private String protocolState;
	private String protocolBehaviorType;
	private Integer targetCarCount;
	private String comment;
	private String internalComment;
	private String ownerAreaName;
	private String responsibleUserIdent;
	private String protocolRequestCode;
	private String protocolRequestState;
	private String protocolRequestType;
	private String protocolRequestDealer;

	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @param aCustomerCode the customer code
	 */
	public void setCustomerCode(String aCustomerCode) {
		customerCode = aCustomerCode;
	}

	@Override
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @param aCustomerNationalIdent the customer national ident
	 */
	public void setCustomerNationalIdent(String aCustomerNationalIdent) {
		customerNationalIdent = aCustomerNationalIdent;
	}

	@Override
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @param aProtocolCode the protocol code
	 */
	public void setProtocolCode(String aProtocolCode) {
		protocolCode = aProtocolCode;
	}

	@Override
	public String getExternalMandantCode() {
		return externalMandantCode;
	}

	/**
	 * @param aExternalMandantCode the external mandant code
	 */
	public void setExternalMandantCode(String aExternalMandantCode) {
		externalMandantCode = aExternalMandantCode;
	}

	@Override
	public String getProtocolLevel() {
		return protocolLevel;
	}

	/**
	 * @param aProtocolLevel the protocol level
	 */
	public void setProtocolLevel(String aProtocolLevel) {
		protocolLevel = aProtocolLevel;
	}

	@Override
	public String getProtocolSalesType() {
		return protocolSalesType;
	}

	/**
	 * @param aProtocolSalesType the protocol sales type
	 */
	public void setProtocolSalesType(String aProtocolSalesType) {
		protocolSalesType = aProtocolSalesType;
	}

	@Override
	public String getPromoCodes() {
		return promoCodes;
	}

	/**
	 * @param aPromoCodes the promo codes
	 */
	public void setPromoCodes(String aPromoCodes) {
		promoCodes = aPromoCodes;
	}

	@Override
	public String getProtocolTypeName() {
		return protocolTypeName;
	}

	/**
	 * @param aProtocolTypeName the protocol type name
	 */
	public void setProtocolTypeName(String aProtocolTypeName) {
		protocolTypeName = aProtocolTypeName;
	}

	@Override
	public String getProtocolBuybackType() {
		return protocolBuybackType;
	}

	/**
	 * @param aProtocolBuybackType the protocol buyback type
	 */
	public void setProtocolBuybackType(String aProtocolBuybackType) {
		protocolBuybackType = aProtocolBuybackType;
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

	@Override
	public String getProtocolState() {
		return protocolState;
	}

	/**
	 * @param aProtocolState the protocol state
	 */
	public void setProtocolState(String aProtocolState) {
		protocolState = aProtocolState;
	}

	@Override
	public String getProtocolBehaviorType() {
		return protocolBehaviorType;
	}

	/**
	 * @param aProtocolBehaviorType the protocol behavior type
	 */
	public void setProtocolBehaviorType(String aProtocolBehaviorType) {
		protocolBehaviorType = aProtocolBehaviorType;
	}

	@Override
	public Integer getTargetCarCount() {
		return targetCarCount;
	}

	/**
	 * @param aTargetCarCount the target car count
	 */
	public void setTargetCarCount(Integer aTargetCarCount) {
		targetCarCount = aTargetCarCount;
	}

	@Override
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	@Override
	public String getInternalComment() {
		return internalComment;
	}

	/**
	 * @param aInternalComment the internal comment
	 */
	public void setInternalComment(String aInternalComment) {
		internalComment = aInternalComment;
	}

	@Override
	public String getOwnerAreaName() {
		return ownerAreaName;
	}

	/**
	 * @param aOwnerAreaName the owner area name
	 */
	public void setOwnerAreaName(String aOwnerAreaName) {
		ownerAreaName = aOwnerAreaName;
	}

	@Override
	public String getResponsibleUserIdent() {
		return responsibleUserIdent;
	}

	/**
	 * @param aResponsibleUserIdent the responsible user ident
	 */
	public void setResponsibleUserIdent(String aResponsibleUserIdent) {
		responsibleUserIdent = aResponsibleUserIdent;
	}

	@Override
	public String getProtocolRequestCode() {
		return protocolRequestCode;
	}

	/**
	 * @param aProtocolRequestCode the protocol request code
	 */
	public void setProtocolRequestCode(String aProtocolRequestCode) {
		protocolRequestCode = aProtocolRequestCode;
	}

	@Override
	public String getProtocolRequestState() {
		return protocolRequestState;
	}

	/**
	 * @param aProtocolRequestState the protocol request state
	 */
	public void setProtocolRequestState(String aProtocolRequestState) {
		protocolRequestState = aProtocolRequestState;
	}

	@Override
	public String getProtocolRequestType() {
		return protocolRequestType;
	}

	/**
	 * @param aProtocolRequestType the protocol request type
	 */
	public void setProtocolRequestType(String aProtocolRequestType) {
		protocolRequestType = aProtocolRequestType;
	}

	@Override
	public String getProtocolRequestDealer() {
		return protocolRequestDealer;
	}

	/**
	 * @param aProtocolRequestDealer the protocol request dealer
	 */
	public void setProtocolRequestDealer(String aProtocolRequestDealer) {
		protocolRequestDealer = aProtocolRequestDealer;
	}
}
