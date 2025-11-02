package com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalVkfBankActionGroupEO}
 * </p>
 * <p>
 * Description: External VKF bank action group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 14:41
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.ENTITY_NAME)
public class BCcExternalVkfBankActionGroupEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.VKF_BANK_ACTION_GROUP_ID_FIELD_NAME, insertable = false, updatable = false)
	private Long vkfBankActionGroupIdent;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcPromoteActionEO promoteAction;

	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.ACTION_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String actionGroupName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.PROMOTION_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionTypeName;

	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.RESPONSIBLE_USER_ROLE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleUserRoleName;

	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.INVOICE_RECIPIENT_UR_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String invoiceRecipientUserRoleName;

	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.INVOICE_ISSUER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String invoiceIssuerName;

	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ESR_VKF_BANK_ACTION_GROUP_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_VKF_BANK_SUBVENTION_EO.EXTERNAL_VKF_BANK_ACTION_GROUP, fetch = FetchType.LAZY)
	@Immutable
	private final Collection<BCcExternalVkfBankSubventionEO> externalVkfBankSubventionCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getVkfBankActionGroupIdent();
	}

	/**
	 * @return the vkfBankActionGroupIdent
	 */
	public Long getVkfBankActionGroupIdent() {
		return vkfBankActionGroupIdent;
	}

	/**
	 * @return the promoteAction
	 */
	public BCcPromoteActionEO getPromoteAction() {
		return promoteAction;
	}

	/**
	 * @return the actionGroupName
	 */
	public String getActionGroupName() {
		return actionGroupName;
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
	 * @return the promoteActionTypeName
	 */
	public String getPromoteActionTypeName() {
		return promoteActionTypeName;
	}

	/**
	 * @return the responsibleUserRoleName
	 */
	public String getResponsibleUserRoleName() {
		return responsibleUserRoleName;
	}

	/**
	 * @return the invoiceRecipientUserRoleName
	 */
	public String getInvoiceRecipientUserRoleName() {
		return invoiceRecipientUserRoleName;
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
	 * @return the externalVkfBankSubventionCollection
	 */
	public Collection<BCcExternalVkfBankSubventionEO> getExternalVkfBankSubventionCollection() {
		return externalVkfBankSubventionCollection;
	}
}
