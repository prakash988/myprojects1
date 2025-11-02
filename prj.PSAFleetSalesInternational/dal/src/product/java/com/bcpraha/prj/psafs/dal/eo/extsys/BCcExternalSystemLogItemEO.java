package com.bcpraha.prj.psafs.dal.eo.extsys;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalSystemLogItemEO}
 * </p>
 * <p>
 * Description: External system log item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2020 1:50
 */
@Entity
@Table(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalSystemLogItemEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.EXTERNAL_SYSTEM_LOG_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.EXTERNAL_SYSTEM_LOG_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.EXTERNAL_SYSTEM_LOG_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId externalSystemLogItemId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO externalSystemLog;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.DATA_CONTEXT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.DATA_CONTEXT_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.DATA_CONTEXT_CODE_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.DATA_CONTEXT_CODE_NULLABLE, length = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.DATA_CONTEXT_CODE_LENGTH)
	private String dataContextCode;

	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.PROCESSED_RECORD_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.PROCESSED_RECORD_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.PROCESSED_RECORD_COUNT_NULLABLE)
	private Integer processedRecordCount;

	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.INSERTED_RECORD_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.INSERTED_RECORD_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.INSERTED_RECORD_COUNT_NULLABLE)
	private Integer insertedRecordCount;

	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.UPDATED_RECORD_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.UPDATED_RECORD_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.UPDATED_RECORD_COUNT_NULLABLE)
	private Integer updatedRecordCount;

	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.DELETED_RECORD_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.DELETED_RECORD_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.DELETED_RECORD_COUNT_NULLABLE)
	private Integer deletedRecordCount;

	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.FAILED_RECORD_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.FAILED_RECORD_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.FAILED_RECORD_COUNT_NULLABLE)
	private Integer failedRecordCount;

	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.OPERATION_RESULT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.OPERATION_RESULT_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ITEM_ENTITY.OPERATION_RESULT_NULLABLE)
	private String operationResult;

	/**
	 * {@link BCcExternalSystemLogItemEO}
	 */
	public BCcExternalSystemLogItemEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalSystemLogItemId();
	}

	/**
	 * @return the externalSystemLogItemId
	 */
	public BCcDataId getExternalSystemLogItemId() {
		return externalSystemLogItemId;
	}

	/**
	 * @return the externalSystemLog
	 */
	public BCcExternalSystemLogEO getExternalSystemLog() {
		return externalSystemLog;
	}

	/**
	 * @param aExternalSystemLog the externalSystemLog
	 */
	public void setExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLog) {
		externalSystemLog = aExternalSystemLog;
	}

	/**
	 * @return the market
	 */
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the dataContextCode
	 */
	public String getDataContextCode() {
		return dataContextCode;
	}

	/**
	 * @param aDataContextCode the dataContextCode
	 */
	public void setDataContextCode(String aDataContextCode) {
		dataContextCode = aDataContextCode;
	}

	/**
	 * @return the processedRecordCount
	 */
	public Integer getProcessedRecordCount() {
		return processedRecordCount;
	}

	/**
	 * @param aProcessedRecordCount the processedRecordCount
	 */
	public void setProcessedRecordCount(Integer aProcessedRecordCount) {
		processedRecordCount = aProcessedRecordCount;
	}

	/**
	 * @return the insertedRecordCount
	 */
	public Integer getInsertedRecordCount() {
		return insertedRecordCount;
	}

	/**
	 * @param aInsertedRecordCount the insertedRecordCount
	 */
	public void setInsertedRecordCount(Integer aInsertedRecordCount) {
		insertedRecordCount = aInsertedRecordCount;
	}

	/**
	 * @return the updatedRecordCount
	 */
	public Integer getUpdatedRecordCount() {
		return updatedRecordCount;
	}

	/**
	 * @param aUpdatedRecordCount the updatedRecordCount
	 */
	public void setUpdatedRecordCount(Integer aUpdatedRecordCount) {
		updatedRecordCount = aUpdatedRecordCount;
	}

	/**
	 * @return the deletedRecordCount
	 */
	public Integer getDeletedRecordCount() {
		return deletedRecordCount;
	}

	/**
	 * @param aDeletedRecordCount the deletedRecordCount
	 */
	public void setDeletedRecordCount(Integer aDeletedRecordCount) {
		deletedRecordCount = aDeletedRecordCount;
	}

	/**
	 * @return the failedRecordCount
	 */
	public Integer getFailedRecordCount() {
		return failedRecordCount;
	}

	/**
	 * @param aFailedRecordCount the failedRecordCount
	 */
	public void setFailedRecordCount(Integer aFailedRecordCount) {
		failedRecordCount = aFailedRecordCount;
	}

	/**
	 * @return the operationResult
	 */
	public String getOperationResult() {
		return operationResult;
	}

	/**
	 * @param aOperationResult the operationResult
	 */
	public void setOperationResult(String aOperationResult) {
		operationResult = aOperationResult;
	}
}
