package com.bcpraha.prj.psafs.dal.eo.car;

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
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelVersionEO}
 * </p>
 * <p>
 * Description: Car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.11.2021 9:38
 */
@Entity
@Table(name = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelVersionEO extends BCcCommonPersistentEO implements BCiSortableEO, BCiCarModelDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId carModelVersionId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_TRN_ID_NULLABLE)
	private BCcCarModelTransactionEO carModelTransaction;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcExternalCarModelVersionEO externalCarModelVersion;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_OPTION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Override
	protected Object getBusinessKey() {
		return getCarModelVersionId();
	}

	/**
	 * Gets car model version id.
	 *
	 * @return the car model version id
	 */
	public BCcDataId getCarModelVersionId() {
		return carModelVersionId;
	}

	/**
	 * Gets car model.
	 *
	 * @return the car model
	 */
	@Override
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * Sets car model.
	 *
	 * @param aCarModel the car model
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * Gets car model transaction.
	 *
	 * @return the car model transaction
	 */
	@Override
	public BCcCarModelTransactionEO getCarModelTransaction() {
		return carModelTransaction;
	}

	/**
	 * Sets car model transaction.
	 *
	 * @param aCarModelTransaction the car model transaction
	 */
	public void setCarModelTransaction(BCcCarModelTransactionEO aCarModelTransaction) {
		carModelTransaction = aCarModelTransaction;
	}

	/**
	 * Gets external car model version.
	 *
	 * @return the external car model version
	 */
	public BCcExternalCarModelVersionEO getExternalCarModelVersion() {
		return externalCarModelVersion;
	}

	/**
	 * Sets external car model version.
	 *
	 * @param aExternalCarModelVersion the external car model version
	 */
	public void setExternalCarModelVersion(BCcExternalCarModelVersionEO aExternalCarModelVersion) {
		externalCarModelVersion = aExternalCarModelVersion;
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

	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order.
	 *
	 * @param aSortOrder the sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
}
