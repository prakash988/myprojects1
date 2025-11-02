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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalCancellationReasonEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalStateHistoryEO}
 * </p>
 * <p>
 * Description: Financial approval state history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.03.2024 11:42
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalStateHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalStateHistoryId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO financialApproval;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_NULLABLE)
	@Type(type = BCcFinancialApprovalStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_NULLABLE)
	private BCnFinancialApprovalState financialApprovalState;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.CANCELLATION_REASON_NULLABLE)
	@Type(type = BCcFinancialApprovalCancellationReasonEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.CANCELLATION_REASON_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.CANCELLATION_REASON_NULLABLE)
	private BCnFinancialApprovalCancellationReason cancellationReason;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_STATE_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * {@link BCcFinancialApprovalStateHistoryEO}
	 */
	public BCcFinancialApprovalStateHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalStateHistoryId();
	}

	/**
	 * Gets financial approval state history id.
	 *
	 * @return the financial approval state history id
	 */
	public BCcDataId getFinancialApprovalStateHistoryId() {
		return financialApprovalStateHistoryId;
	}

	/**
	 * @return the financialApproval
	 */
	public BCcFinancialApprovalEO getFinancialApproval() {
		return financialApproval;
	}

	/**
	 * @param aFinancialApproval the financialApproval
	 */
	public void setFinancialApproval(BCcFinancialApprovalEO aFinancialApproval) {
		financialApproval = aFinancialApproval;
	}

	/**
	 * @return the financialApprovalState
	 */
	public BCnFinancialApprovalState getFinancialApprovalState() {
		return financialApprovalState;
	}

	/**
	 * @param aFinancialApprovalState the financialApprovalState
	 */
	public void setFinancialApprovalState(BCnFinancialApprovalState aFinancialApprovalState) {
		financialApprovalState = aFinancialApprovalState;
	}

	/**
	 * @return the cancellationReason
	 */
	public BCnFinancialApprovalCancellationReason getCancellationReason() {
		return cancellationReason;
	}

	/**
	 * @param aCancellationReason the cancellationReason
	 */
	public void setCancellationReason(BCnFinancialApprovalCancellationReason aCancellationReason) {
		cancellationReason = aCancellationReason;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}
}
