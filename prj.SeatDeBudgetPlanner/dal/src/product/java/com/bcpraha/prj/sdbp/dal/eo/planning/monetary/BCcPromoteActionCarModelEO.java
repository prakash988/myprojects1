package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionCarModelEO}
 * </p>
 * <p>
 * Description: Promote action - car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/7/2019 2:03 PM
 */

@Entity
@Table(name = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionCarModelEO extends BCcCommonPersistentEO implements BCiPromoteActionConditionEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.PA_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.PA_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.PA_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionCarModelId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.PROMOTE_ACTION_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	private BCcPromoteActionVersionEO promoteActionVersion;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	/**
	 * Constructs {@link BCcPromoteActionCarModelEO}
	 */
	public BCcPromoteActionCarModelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionCarModelId();
	}

	/**
	 * @return promote action car model id
	 */
	public BCcDataId getPromoteActionCarModelId() {
		return promoteActionCarModelId;
	}

	/**
	 * @return the promoteActionVersion
	 */
	public BCcPromoteActionVersionEO getPromoteActionVersion() {
		return promoteActionVersion;
	}

	/**
	 * @param aPromoteActionVersion the promoteActionVersion
	 */
	public void setPromoteActionVersion(BCcPromoteActionVersionEO aPromoteActionVersion) {
		promoteActionVersion = aPromoteActionVersion;
	}

	/**
	 * @return car model
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @return the identifier of the car model
	 */
	public BCcDataId getCarModelId() {
		return carModel == null ? null : carModel.getCarModelId();
	}

	/**
	 * @param aCarModel car model
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	@Override
	public BCcDataId getConditionBaseEntityId() {
		return getCarModelId();
	}

}
