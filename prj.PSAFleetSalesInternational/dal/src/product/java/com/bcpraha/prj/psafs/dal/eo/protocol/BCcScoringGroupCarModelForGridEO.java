package com.bcpraha.prj.psafs.dal.eo.protocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupCarModelState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringGroupCarModelStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringGroupCarModelForGridEO}
 * </p>
 * <p>
 * Description: Scoring group car model for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.11.2023 8:48
 */
@Entity
@Table(name = BCcgMetadata.V_SCORING_GROUP_CAR_MODEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcScoringGroupCarModelForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SCORING_GROUP_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SCORING_GROUP_CAR_MODEL_FOR_GRID_ENTITY.SCORING_GROUP_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId scoringGroupId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SCORING_GROUP_CAR_MODEL_FOR_GRID_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId scoringGroupChangeRequestId;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelSortOrder;

	@Type(type = BCcScoringGroupCarModelStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SCORING_GROUP_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnScoringGroupCarModelState carModelState;

	/**
	 * Constructs {@link BCcScoringGroupCarModelForGridEO}
	 */
	public BCcScoringGroupCarModelForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelId();
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return the scoringGroupId
	 */
	public BCcDataId getScoringGroupId() {
		return scoringGroupId;
	}

	/**
	 * @return the scoringGroupChangeRequestId
	 */
	public BCcDataId getScoringGroupChangeRequestId() {
		return scoringGroupChangeRequestId;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return the carModelSortOrder
	 */
	public Integer getCarModelSortOrder() {
		return carModelSortOrder;
	}

	/**
	 * @return the carModelState
	 */
	public BCnScoringGroupCarModelState getCarModelState() {
		return carModelState;
	}

}
