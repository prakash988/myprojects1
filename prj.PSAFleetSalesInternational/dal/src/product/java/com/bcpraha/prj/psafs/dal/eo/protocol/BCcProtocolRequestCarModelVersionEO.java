package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelVersionData;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelVersionEO}
 * </p>
 * <p>
 * Description: Protocol Request Car Model Version EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.11.2021 15:57
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestCarModelVersionEO extends BCcCommonPersistentEO
		implements BCiProtocolRequestCarModelVersionData, BCiCarModelVersionAssignableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestCarModelVersionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.PROTOCOL_REQUEST_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolRequestCarModelEO protocolRequestCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcCarModelVersionEO carModelVersion;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.IS_CURRENT_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.IS_CURRENT_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.IS_CURRENT_SELECTED_NULLABLE)
	private Boolean isCurrentSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.CURRENT_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.CURRENT_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.CURRENT_CAR_COUNT_NULLABLE)
	private Integer currentCarCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.IS_SELECTED_NULLABLE)
	private Boolean isSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_CAR_MODEL_VERSION_ENTITY.IS_DELETED_NULLABLE)
	private Boolean isDeleted;

	/**
	 * Constructs {@link BCcProtocolRequestCarModelVersionEO}
	 */
	public BCcProtocolRequestCarModelVersionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestCarModelVersionId();
	}

	/**
	 * @return the protocolRequestCarModelVersionId
	 */
	public BCcDataId getProtocolRequestCarModelVersionId() {
		return protocolRequestCarModelVersionId;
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

	@Override
	public BCcDataId getCarModelVersionId() {
		BCcCarModelVersionEO carModelVersionEO = getCarModelVersion();
		return carModelVersionEO != null ? carModelVersionEO.getCarModelVersionId() : null;
	}

	/**
	 * @return the identifier of the external car model version
	 */
	public BCcDataId getExternalCarModelVersionId() {

		BCcCarModelVersionEO carModelVersionEO = getCarModelVersion();
		if (carModelVersionEO == null) {
			return null;
		}

		BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelVersionEO.getExternalCarModelVersion();
		return externalCarModelVersionEO != null ? externalCarModelVersionEO.getExternalCarModelVersionId() : null;
	}

	/**
	 * @return the currentSelected
	 */
	public Boolean getCurrentSelected() {
		return isCurrentSelected;
	}

	/**
	 * @param aCurrentSelected the currentSelected
	 */
	public void setCurrentSelected(Boolean aCurrentSelected) {
		isCurrentSelected = aCurrentSelected;
	}

	/**
	 * @return the currentCarCount
	 */
	public Integer getCurrentCarCount() {
		return currentCarCount;
	}

	/**
	 * @param aCurrentCarCount the currentCarCount
	 */
	public void setCurrentCarCount(Integer aCurrentCarCount) {
		currentCarCount = aCurrentCarCount;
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
	 * @param aIsSelected the selected
	 */
	public void setSelected(Boolean aIsSelected) {
		isSelected = aIsSelected;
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
	public Boolean getDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(Boolean aDeleted) {
		isDeleted = aDeleted;
	}
}
