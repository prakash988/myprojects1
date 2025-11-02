package com.bcpraha.prj.sdbp.dal.eo.car;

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
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarModelContextEO}
 * </p>
 * <p>
 * Description: car model context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/31/2019 2:12 PM
 */
@Entity
@Table(name = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.SEQUENCE_NAME)
})
public class BCcCarModelContextEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_CONTEXT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_CONTEXT_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_CONTEXT_ID_NULLABLE, unique = true)
	private BCcDataId carModelContextId;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	private BCcCarModelSetEO carModelSet;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.ACTIVE_NULLABLE)
	private Boolean active;

	@Nullable(BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_MODEL_CONTEXT_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcCarModelContextEO}
	 */
	public BCcCarModelContextEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelContextId();
	}

	/**
	 * @return the carModelContextId
	 */
	public BCcDataId getCarModelContextId() {
		return carModelContextId;
	}

	/**
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getCarModelId() {
		if (carModel == null) {
			return null;
		}
		else {
			return carModel.getCarModelId();
		}
	}

	/**
	 * @param aCarModel the carModel to set
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return the carModelSet
	 */
	public BCcCarModelSetEO getCarModelSet() {
		return carModelSet;
	}

	/**
	 * @param aCarModelSet the carModelSet to set
	 */
	public void setCarModelSet(BCcCarModelSetEO aCarModelSet) {
		carModelSet = aCarModelSet;
	}

	/**
	 * @return year
	 */
	public Integer getYear() {
		if (carModelSet == null) {
			return null;
		}
		else {
			return carModelSet.getYear();
		}
	}

	/**
	 * @return Planning instrument type
	 */
	public BCnPlanningInstrumentType getPlanningInstrumentType() {
		if (carModelSet == null) {
			return null;
		}
		else {
			return carModelSet.getPlanningInstrumentType();
		}
	}

	/**
	 * @return Data source type
	 */
	public BCnDataSourceType getDataSourceType() {
		if (carModelSet == null) {
			return null;
		}
		else {
			return carModelSet.getDataSourceType();
		}
	}

	/**
	 * @return the active
	 */
	public Boolean getActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(Boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
}
