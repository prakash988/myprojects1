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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiTransactionalDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelVersionTransactionEO}
 * </p>
 * <p>
 * Description: Protocol Request Car Model Version Transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.11.2021 16:21
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestCarModelVersionTransactionEO extends BCcCommonPersistentEO
		implements BCiTransactionalDataEO, BCiCarModelVersionAssignableTransactionEO<BCcProtocolRequestCarModelVersionEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestCarModelVersionTransactionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolRequestCarModelEO protocolRequestCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.CAR_MODEL_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcCarModelVersionEO carModelVersion;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcProtocolRequestCarModelVersionEO protocolRequestCarModelVersion;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.IS_SELECTED_NULLABLE)
	private Boolean isSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * Constructs {@link BCcProtocolCarModelVersionTransactionEO}
	 */
	public BCcProtocolRequestCarModelVersionTransactionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestCarModelVersionTransactionId();
	}

	/**
	 * @return the protocolRequestCarModelVersionTransactionId
	 */
	public BCcDataId getProtocolRequestCarModelVersionTransactionId() {
		return protocolRequestCarModelVersionTransactionId;
	}

	/**
	 * @return the protocolRequestCarModel
	 */
	public BCcProtocolRequestCarModelEO getProtocolRequestCarModel() {
		return protocolRequestCarModel;
	}

	/**
	 * @param aProtocolRequestCarModel the protocolRequestCarModel
	 */
	public void setProtocolRequestCarModel(BCcProtocolRequestCarModelEO aProtocolRequestCarModel) {
		protocolRequestCarModel = aProtocolRequestCarModel;
	}

	/**
	 * @return the carModelVersion
	 */
	public BCcCarModelVersionEO getCarModelVersion() {
		return carModelVersion;
	}

	/**
	 * @param aCarModelVersion the carModelVersion
	 */
	public void setCarModelVersion(BCcCarModelVersionEO aCarModelVersion) {
		carModelVersion = aCarModelVersion;
	}

	/**
	 * @return the protocolRequestCarModelVersion
	 */
	public BCcProtocolRequestCarModelVersionEO getProtocolRequestCarModelVersion() {
		return protocolRequestCarModelVersion;
	}

	/**
	 * @param aProtocolRequestCarModelVersion the protocolRequestCarModelVersion
	 */
	public void setProtocolRequestCarModelVersion(BCcProtocolRequestCarModelVersionEO aProtocolRequestCarModelVersion) {
		protocolRequestCarModelVersion = aProtocolRequestCarModelVersion;
	}

	@Override
	public BCcProtocolRequestCarModelVersionEO getCarModelVersionAssignableEntity() {
		return getProtocolRequestCarModelVersion();
	}

	@Override
	public void setCarModelVersionAssignableEntity(BCcProtocolRequestCarModelVersionEO aCarModelVersionAssignableEntity) {
		setProtocolRequestCarModelVersion(aCarModelVersionAssignableEntity);
	}

	/**
	 * @return the transaction
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * @param aTransaction the transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
	}

	/**
	 * Is selected boolean.
	 *
	 * @return the boolean
	 */
	public Boolean getSelected() {
		return isSelected;
	}

	/**
	 * Sets selected.
	 *
	 * @param aSelected the selected
	 */
	public void setSelected(Boolean aSelected) {
		isSelected = aSelected;
	}

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * Sets discount amount.
	 *
	 * @param aDiscountAmount the discount amount
	 */
	public void setCarCount(Integer aDiscountAmount) {
		carCount = aDiscountAmount;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * @return the originalChangeDate
	 */
	@Override
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	/**
	 * @param aOriginalChangeDate the originalChangeDate
	 */
	@Override
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}
}
