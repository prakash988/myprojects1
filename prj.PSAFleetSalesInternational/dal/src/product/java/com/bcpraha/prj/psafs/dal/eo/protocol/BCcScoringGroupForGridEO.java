package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolValidityTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringGroupStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringGroupForGridEO}
 * </p>
 * <p>
 * Description: Scoring group for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.07.2023 14:29
 */
@Entity
@Table(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcScoringGroupForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.SCORING_GROUP_ID_FIELD_NAME, unique = true)
	private BCcDataId scoringGroupId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.SCORING_GROUP_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String scoringGroupCode;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.SCORING_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String scoringGroupName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId carModelSetId;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.CAR_MODEL_SET_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSetCode;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.CAR_MODEL_SET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSetName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcScoringGroupStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnScoringGroupState state;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.PROTOCOL_TYPE_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer protocolTypeCount;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.IS_AUTOMATIC_SCORING_ALLOWED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isAutomaticScoringAllowed;

	@Type(type = BCcProtocolValidityTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.DEFAULT_PROTOCOL_VALIDITY_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolValidityType defaultProtocolValidityType;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SCORING_GROUP_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcScoringGroupForGridEO}
	 */
	public BCcScoringGroupForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getScoringGroupId();
	}

	/**
	 * @return the scoringGroupId
	 */
	public BCcDataId getScoringGroupId() {
		return scoringGroupId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the scoringGroupCode
	 */
	public String getScoringGroupCode() {
		return scoringGroupCode;
	}

	/**
	 * @return the scoringGroupName
	 */
	public String getScoringGroupName() {
		return scoringGroupName;
	}

	/**
	 * @return the carModelSetId
	 */
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	/**
	 * @return the carModelSetCode
	 */
	public String getCarModelSetCode() {
		return carModelSetCode;
	}

	/**
	 * @return the carModelSetName
	 */
	public String getCarModelSetName() {
		return carModelSetName;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the state
	 */
	public BCnScoringGroupState getState() {
		return state;
	}

	/**
	 * @return the protocolTypeCount
	 */
	public Integer getProtocolTypeCount() {
		return protocolTypeCount;
	}

	/**
	 * @return the automaticScoringAllowed
	 */
	public boolean isAutomaticScoringAllowed() {
		return isAutomaticScoringAllowed;
	}

	/**
	 * @return the defaultProtocolValidityType
	 */
	public BCnProtocolValidityType getDefaultProtocolValidityType() {
		return defaultProtocolValidityType;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
