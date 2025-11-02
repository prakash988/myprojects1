package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestStateHistoryEO}
 * </p>
 * <p>
 * Description: Protocol request state history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20.05.2021 12:18
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestStateHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.PROTOCOL_REQUEST_STATE_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.PROTOCOL_REQUEST_STATE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.PROTOCOL_REQUEST_STATE_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestStateHistoryId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.PROTOCOL_REQUEST_STATE_NULLABLE)
	@Type(type = BCcProtocolRequestStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.PROTOCOL_REQUEST_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.PROTOCOL_REQUEST_STATE_NULLABLE)
	private BCnProtocolRequestState protocolRequestState;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.FINANCIAL_APPROVAL_STATE_HISTORY_ID_NULLABLE)
	private BCcFinancialApprovalStateHistoryEO financialApprovalStateHistory;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_STATE_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * {@link BCcProtocolRequestStateHistoryEO}
	 */
	public BCcProtocolRequestStateHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestStateHistoryId();
	}

	/**
	 * Gets protocol request state history id.
	 *
	 * @return the protocol request state history id
	 */
	public BCcDataId getProtocolRequestStateHistoryId() {
		return protocolRequestStateHistoryId;
	}

	/**
	 * @return the protocolRequest
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		return protocolRequest;
	}

	/**
	 * @param aProtocolRequest the protocolRequest
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
	}

	/**
	 * @return the protocolRequestState
	 */
	public BCnProtocolRequestState getProtocolRequestState() {
		return protocolRequestState;
	}

	/**
	 * @param aProtocolRequestState the protocolRequestState
	 */
	public void setProtocolRequestState(BCnProtocolRequestState aProtocolRequestState) {
		protocolRequestState = aProtocolRequestState;
	}

	/**
	 * @return the financialApprovalStateHistory
	 */
	public BCcFinancialApprovalStateHistoryEO getFinancialApprovalStateHistory() {
		return financialApprovalStateHistory;
	}

	/**
	 * @param aFinancialApprovalStateHistory the financialApprovalStateHistory
	 */
	public void setFinancialApprovalStateHistory(BCcFinancialApprovalStateHistoryEO aFinancialApprovalStateHistory) {
		financialApprovalStateHistory = aFinancialApprovalStateHistory;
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
