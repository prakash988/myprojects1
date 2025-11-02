package com.bcpraha.prj.psafs.dal.eo.finance;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalFinancialApprovalEO}
 * </p>
 * <p>
 * Description: External financial approval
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
@Table(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalFinancialApprovalEO extends BCcCommonPersistentEO
		implements BCiExternalSystemExportableDataEO<BCcExternalFinancialApprovalLogEO>, BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_FINANCIAL_APPROVAL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_FINANCIAL_APPROVAL_ID_NULLABLE, unique = true)
	private BCcDataId externalFinancialApprovalId;

	@Nullable(BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO financialApproval;

	@Nullable(BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@Nullable(BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.IS_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	private boolean isExportRequired;

	@Nullable(BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EFA_EXTERNAL_FINANCIAL_APPROVAL_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalFinancialApprovalLogEO lastExternalExportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_FINANCIAL_APPROVAL_LOG_EO.EXTERNAL_FINANCIAL_APPROVAL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalFinancialApprovalLogEO> externalLogCollection = new ArrayList<>();

	/**
	 * {@link BCcExternalFinancialApprovalEO}
	 */
	public BCcExternalFinancialApprovalEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalFinancialApprovalId();
	}

	/**
	 * Gets external financial approval id.
	 *
	 * @return the external financial approval id
	 */
	public BCcDataId getExternalFinancialApprovalId() {
		return externalFinancialApprovalId;
	}

	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
	}

	/**
	 * Gets financial approval.
	 *
	 * @return the financial approval
	 */
	public BCcFinancialApprovalEO getFinancialApproval() {
		return financialApproval;
	}

	/**
	 * Sets financial approval.
	 *
	 * @param aFinancialApproval the financial approval
	 */
	public void setFinancialApproval(BCcFinancialApprovalEO aFinancialApproval) {
		financialApproval = aFinancialApproval;
	}

	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets external data ident.
	 *
	 * @return the external data ident
	 */
	public String getExternalDataIdent() {
		return externalDataIdent;
	}

	/**
	 * Sets external data ident.
	 *
	 * @param aExternalDataIdent the external data ident
	 */
	public void setExternalDataIdent(String aExternalDataIdent) {
		externalDataIdent = aExternalDataIdent;
	}

	/**
	 * Gets external data changed at.
	 *
	 * @return the external data changed at
	 */
	public Date getExternalDataChangedAt() {
		return externalDataChangedAt;
	}

	/**
	 * Sets external data changed at.
	 *
	 * @param aExternalDataChangedAt the external data changed at
	 */
	public void setExternalDataChangedAt(Date aExternalDataChangedAt) {
		externalDataChangedAt = aExternalDataChangedAt;
	}

	@Override
	public boolean isExportRequired() {
		return isExportRequired;
	}

	public void setExportRequired(boolean aExportRequired) {
		isExportRequired = aExportRequired;
	}

	@Override
	public BCcExternalFinancialApprovalLogEO getLastExternalExportLog() {
		return lastExternalExportLog;
	}

	@Override
	public void setLastExternalExportLog(BCcExternalFinancialApprovalLogEO aLastExternalExportLog) {
		lastExternalExportLog = aLastExternalExportLog;
	}

	@Override
	public Collection<BCcExternalFinancialApprovalLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
