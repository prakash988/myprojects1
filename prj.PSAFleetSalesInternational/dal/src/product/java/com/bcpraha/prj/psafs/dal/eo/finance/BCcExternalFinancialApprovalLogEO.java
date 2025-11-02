package com.bcpraha.prj.psafs.dal.eo.finance;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataLogEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFinancialApprovalLogEO}
 * </p>
 * <p>
 * Description: External financial approval log EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 11:56
 */
@Entity
@Table(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalFinancialApprovalLogEO extends BCcCommonPersistentEO implements BCiExternalSystemDataLogEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_FINANCIAL_APPROVAL_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_FINANCIAL_APPROVAL_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_FINANCIAL_APPROVAL_LOG_ID_NULLABLE, unique = true)
	private BCcDataId externalFinancialApprovalLogId;

	@Nullable(BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	@Nullable(BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_LOG_ENTITY.EXTERNAL_FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcExternalFinancialApprovalEO externalFinancialApproval;

	/**
	 * {@link BCcExternalFinancialApprovalLogEO}
	 */
	public BCcExternalFinancialApprovalLogEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalFinancialApprovalLogId();
	}

	/**
	 * Gets external financial approval log id.
	 *
	 * @return the external financial approval log id
	 */
	public BCcDataId getExternalFinancialApprovalLogId() {
		return externalFinancialApprovalLogId;
	}

	@Override
	public BCcExternalSystemLogEO getExternalSystemLog() {
		return externalSystemLog;
	}

	/**
	 * Sets external system log.
	 *
	 * @param aExternalSystemLog the external system log
	 */
	public void setExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLog) {
		externalSystemLog = aExternalSystemLog;
	}

	/**
	 * Gets external financial approval.
	 *
	 * @return the external financial approval
	 */
	public BCcExternalFinancialApprovalEO getExternalFinancialApproval() {
		return externalFinancialApproval;
	}

	/**
	 * Sets external financial approval.
	 *
	 * @param aExternalFinancialApproval the external financial approval
	 */
	public void setExternalFinancialApproval(BCcExternalFinancialApprovalEO aExternalFinancialApproval) {
		externalFinancialApproval = aExternalFinancialApproval;
	}
}
