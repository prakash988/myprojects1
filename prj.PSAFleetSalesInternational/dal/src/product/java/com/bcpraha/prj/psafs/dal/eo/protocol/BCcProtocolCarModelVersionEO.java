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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelVersionEO}
 * </p>
 * <p>
 * Description: protocol car model version EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11 /18/2021 1:50 PM
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolCarModelVersionEO extends BCcCommonPersistentEO implements BCiCarModelVersionAssignableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.PROTOCOL_CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.PROTOCOL_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.PROTOCOL_CAR_MODEL_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId protocolCarModelVersionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.PROTOCOL_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolCarModelEO protocolCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_ID_NULLABLE)
	private BCcCarModelVersionEO carModelVersion;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.IS_SELECTED_NULLABLE)
	private Boolean isSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_VERSION_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	/**
	 * Constructs {@link BCcProtocolCarModelVersionEO}
	 */
	public BCcProtocolCarModelVersionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCarModelVersionId();
	}

	/**
	 * Gets protocol car model version id.
	 *
	 * @return protocol car model version id
	 */
	public BCcDataId getProtocolCarModelVersionId() {
		return protocolCarModelVersionId;
	}

	/**
	 * Gets protocol car model.
	 *
	 * @return protocol car model
	 */
	public BCcProtocolCarModelEO getProtocolCarModel() {
		return protocolCarModel;
	}

	/**
	 * Sets protocol car model.
	 *
	 * @param aProtocolCarModel protocol car model
	 */
	public void setProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModel) {
		protocolCarModel = aProtocolCarModel;
	}

	/**
	 * Gets car model version.
	 *
	 * @return car model version
	 */
	public BCcCarModelVersionEO getCarModelVersion() {
		return carModelVersion;
	}

	/**
	 * Sets car model version.
	 *
	 * @param aCarModelVersion car model version
	 */
	public void setCarModelVersion(BCcCarModelVersionEO aCarModelVersion) {
		carModelVersion = aCarModelVersion;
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
}
