package com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalBankActionEO}
 * </p>
 * <p>
 * Description: External bank action EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.02.2020 23:43
 */
@Entity
@Table(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalBankActionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.EXTERNAL_BANK_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.EXTERNAL_BANK_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.EXTERNAL_BANK_ACTION_ID_NULLABLE, unique = true)
	private BCcDataId externalBankActionId;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	private BCcPromoteActionEO promoteAction;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.VKF_BANK_ACTION_GROUP_ID_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.VKF_BANK_ACTION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.VKF_BANK_ACTION_GROUP_ID_NULLABLE)
	private Long vkfBankActionGroupIdent;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.ACTION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.ACTION_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.ACTION_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.ACTION_NAME_NULLABLE, length = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.ACTION_NAME_LENGTH)
	private String actionName;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.RESPONSIBLE_USER_ROLE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.RESPONSIBLE_USER_ROLE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.RESPONSIBLE_USER_ROLE_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.RESPONSIBLE_USER_ROLE_NAME_NULLABLE, length = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.RESPONSIBLE_USER_ROLE_NAME_LENGTH)
	private String responsibleUserRoleName;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.INVOICE_RECIPIENT_UR_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.INVOICE_RECIPIENT_UR_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.INVOICE_RECIPIENT_UR_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.INVOICE_RECIPIENT_UR_NAME_NULLABLE, length = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.INVOICE_RECIPIENT_UR_NAME_LENGTH)
	private String invoiceRecipientUserRoleName;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.INVOICE_ISSUER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.INVOICE_ISSUER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.INVOICE_ISSUER_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.INVOICE_ISSUER_NAME_NULLABLE, length = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.INVOICE_ISSUER_NAME_LENGTH)
	private String invoiceIssuerName;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CREATED_BY_USER_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CREATED_BY_USER_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CREATED_BY_USER_NAME_NULLABLE, length = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CREATED_BY_USER_NAME_LENGTH)
	private String createdByUserName;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	@Nullable(BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.AMOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.AMOUNT_FIELD_NAME, nullable = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.AMOUNT_NULLABLE)
	private BigDecimal amount;

	/**
	 * Constructs {@link BCcExternalBankActionEO}
	 */
	public BCcExternalBankActionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalBankActionId();
	}

	/**
	 * Gets externalBankActionId
	 *
	 * @return externalBankActionId
	 */
	public BCcDataId getExternalBankActionId() {
		return externalBankActionId;
	}

	/**
	 * @return the promoteAction
	 */
	public BCcPromoteActionEO getPromoteAction() {
		return promoteAction;
	}

	/**
	 * @param aPromoteAction the promoteAction
	 */
	public void setPromoteAction(BCcPromoteActionEO aPromoteAction) {
		promoteAction = aPromoteAction;
	}

	/**
	 * @return the vkfBankActionGroupIdent
	 */
	public Long getVkfBankActionGroupIdent() {
		return vkfBankActionGroupIdent;
	}

	/**
	 * @param aVkfBankActionGroupIdent the vkfBankActionGroupId
	 */
	public void setVkfBankActionGroupIdent(Long aVkfBankActionGroupIdent) {
		vkfBankActionGroupIdent = aVkfBankActionGroupIdent;
	}

	/**
	 * @return the actionName
	 */
	public String getActionName() {
		return actionName;
	}

	/**
	 * @param aActionName the actionName
	 */
	public void setActionName(String aActionName) {
		actionName = aActionName;
	}

	/**
	 * @return the validSince
	 */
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
	 * @return the responsibleUserRoleName
	 */
	public String getResponsibleUserRoleName() {
		return responsibleUserRoleName;
	}

	/**
	 * @param aResponsibleUserRoleName the responsibleUserRoleName
	 */
	public void setResponsibleUserRoleName(String aResponsibleUserRoleName) {
		responsibleUserRoleName = aResponsibleUserRoleName;
	}

	/**
	 * @return the invoiceRecipientUserRoleName
	 */
	public String getInvoiceRecipientUserRoleName() {
		return invoiceRecipientUserRoleName;
	}

	/**
	 * @param aInvoiceRecipientUserRoleName the invoiceRecipientUserRoleName
	 */
	public void setInvoiceRecipientUserRoleName(String aInvoiceRecipientUserRoleName) {
		invoiceRecipientUserRoleName = aInvoiceRecipientUserRoleName;
	}

	/**
	 * @return the invoiceIssuerName
	 */
	public String getInvoiceIssuerName() {
		return invoiceIssuerName;
	}

	/**
	 * @param aInvoiceIssuerName the invoiceIssuerName
	 */
	public void setInvoiceIssuerName(String aInvoiceIssuerName) {
		invoiceIssuerName = aInvoiceIssuerName;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @param aCreatedByUserName the createdByUserName
	 */
	public void setCreatedByUserName(String aCreatedByUserName) {
		createdByUserName = aCreatedByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the carCount
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @param aCarCount the carCount
	 */
	public void setCarCount(Integer aCarCount) {
		carCount = aCarCount;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param aAmount the amount
	 */
	public void setAmount(BigDecimal aAmount) {
		amount = aAmount;
	}
}
