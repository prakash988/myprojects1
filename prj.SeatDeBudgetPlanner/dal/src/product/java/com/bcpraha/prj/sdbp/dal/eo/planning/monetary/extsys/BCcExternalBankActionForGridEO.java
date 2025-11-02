package com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalBankActionForGridEO}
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
 * @author sergio kriz
 * @date 4/27/2020 8:05 AM
 */

@Entity
@Table(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcExternalBankActionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_EXTERNAL_BANK_ACTION_ENTITY.EXTERNAL_BANK_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.EXTERNAL_BANK_ACTION_ID_FIELD_NAME)
	private BCcDataId externalBankActionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId promoteActionId;

	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.ACTION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String actionName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.RESPONSIBLE_USER_ROLE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleUserRoleName;

	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.INVOICE_RECIPIENT_UR_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String invoiceRecipientUrName;

	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.INVOICE_ISSUER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String invoiceIssuerName;

	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carCount;

	@Column(name = BCcgMetadata.V_EXT_BANK_ACTION_FOR_GRID_ENTITY.AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal amount;

	@Override
	protected Object getBusinessKey() {
		return getExternalBankActionId();
	}

	/**
	 * @return the externalBankActionId
	 */
	public BCcDataId getExternalBankActionId() {
		return externalBankActionId;
	}

	/**
	 * @return the promoteActionId
	 */
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	/**
	 * @return the actionName
	 */
	public String getActionName() {
		return actionName;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the responsibleUserRoleName
	 */
	public String getResponsibleUserRoleName() {
		return responsibleUserRoleName;
	}

	/**
	 * @return the invoiceRecipientUrName
	 */
	public String getInvoiceRecipientUrName() {
		return invoiceRecipientUrName;
	}

	/**
	 * @return the invoiceIssuerName
	 */
	public String getInvoiceIssuerName() {
		return invoiceIssuerName;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the carCount
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}
}
