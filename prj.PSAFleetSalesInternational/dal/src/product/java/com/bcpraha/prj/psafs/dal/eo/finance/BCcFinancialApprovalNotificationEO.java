package com.bcpraha.prj.psafs.dal.eo.finance;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalNotificationEO}
 * </p>
 * <p>
 * Description: financial approval notification
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.09.2022 12:34
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalNotificationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_NOTIFICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_NOTIFICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_NOTIFICATION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalAuthorizationNotificationId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO financialApproval;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.EMAIL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.EMAIL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.EMAIL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.EMAIL_ID_NULLABLE)
	private BCcEmailEO email;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.SENT_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.SENT_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NOTIFICATION_ENTITY.SENT_AT_NULLABLE)
	private Date sentAt;

	/**
	 * Constructs {@link BCcFinancialApprovalNotificationEO}
	 */
	public BCcFinancialApprovalNotificationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationNotificationId();
	}

	/**
	 * @return financial approval authorization notification id
	 */
	public BCcDataId getFinancialApprovalAuthorizationNotificationId() {
		return financialApprovalAuthorizationNotificationId;
	}

	/**
	 * @return financial approval
	 */
	public BCcFinancialApprovalEO getFinancialApproval() {
		return financialApproval;
	}

	/**
	 * @param aFinancialApproval financial approval
	 */
	public void setFinancialApproval(BCcFinancialApprovalEO aFinancialApproval) {
		financialApproval = aFinancialApproval;
	}

	/**
	 * @return email
	 */
	public BCcEmailEO getEmail() {
		return email;
	}

	/**
	 * @param aEmail email
	 */
	public void setEmail(BCcEmailEO aEmail) {
		email = aEmail;
	}

	/**
	 * @return sent at
	 */
	public Date getSentAt() {
		return sentAt;
	}

	/**
	 * @param aSentAt sent at
	 */
	public void setSentAt(Date aSentAt) {
		sentAt = aSentAt;
	}
}
