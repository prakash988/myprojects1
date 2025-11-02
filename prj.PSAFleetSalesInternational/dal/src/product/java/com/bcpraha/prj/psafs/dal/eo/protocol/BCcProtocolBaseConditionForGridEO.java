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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBehaviorEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionForGridEO}
 * </p>
 * <p>
 * Description: protocol base condition for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/20/2019 1:24 PM
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolBaseConditionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolBaseConditionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnDataOriginType originType;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolBaseConditionCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolBaseConditionName;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolTypeName;

	@Type(type = BCcProtocolLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.PROTOCOL_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolLevel protocolLevel;

	@Type(type = BCcProtocolSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.PROTOCOL_SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolSalesType protocolSalesType;

	@Type(type = BCcProtocolBehaviorEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.PROTOCOL_BEHAVIOR_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolBehavior protocolBehavior;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId carModelSetId;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.CAR_MODEL_SET_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSetCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.CAR_MODEL_SET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSetName;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.DEFAULT_PROMO_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String defaultPromoCodes;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.AVAILABLE_PROMO_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String availablePromoCodes;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcProtocolBaseConditionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolBaseConditionState state;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.CAR_MODEL_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelCount;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.SCORING_GROUP_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId scoringGroupId;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.SCORING_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String scoringGroupName;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.SCORING_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private Integer scoringLevel;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.DOCUMENT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId documentId;

	@Column(name = BCcgMetadata.V_PROTOCOL_BASE_CONDITION_FOR_GRID_ENTITY.DOCUMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String documentName;

	/**
	 * Constructs {@link BCcProtocolBaseConditionForGridEO}
	 */
	public BCcProtocolBaseConditionForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionId();
	}

	/**
	 * @return the protocol base condition id
	 */
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandant id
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
	 * @return the mandant code
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the originType
	 */
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * @return the protocolBaseConditionCode
	 */
	public String getProtocolBaseConditionCode() {
		return protocolBaseConditionCode;
	}

	/**
	 * @return the protocolBaseConditionName
	 */
	public String getProtocolBaseConditionName() {
		return protocolBaseConditionName;
	}

	/**
	 * @return the protocol type name
	 */
	public String getProtocolTypeName() {
		return protocolTypeName;
	}

	/**
	 * @return the protocolLevel
	 */
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	/**
	 * @return the protocolSalesType
	 */
	public BCnProtocolSalesType getProtocolSalesType() {
		return protocolSalesType;
	}

	/**
	 * @return protocol behavior
	 */
	public BCnProtocolBehavior getProtocolBehavior() {
		return protocolBehavior;
	}

	/**
	 * @return the car model set id
	 */
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	/**
	 * @return the car model set code
	 */
	public String getCarModelSetCode() {
		return carModelSetCode;
	}

	/**
	 * @return the car model set name
	 */
	public String getCarModelSetName() {
		return carModelSetName;
	}

	/**
	 * @return the defaultPromoCodes
	 */
	public String getDefaultPromoCodes() {
		return defaultPromoCodes;
	}

	/**
	 * @return the availablePromoCodes
	 */
	public String getAvailablePromoCodes() {
		return availablePromoCodes;
	}

	/**
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the state
	 */
	public BCnProtocolBaseConditionState getState() {
		return state;
	}

	/**
	 * @return the car model count
	 */
	public Integer getCarModelCount() {
		return carModelCount;
	}

	/**
	 * @return the scoringGroupId
	 */
	public BCcDataId getScoringGroupId() {
		return scoringGroupId;
	}

	/**
	 * @return the scoringGroupName
	 */
	public String getScoringGroupName() {
		return scoringGroupName;
	}

	/**
	 * @return the scoringLevel
	 */
	public Integer getScoringLevel() {
		return scoringLevel;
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

	/**
	 * @return the document
	 */
	public BCcDataId getDocumentId() {
		return documentId;
	}

	/**
	 * @return the document name
	 */
	public String getDocumentName() {
		return documentName;
	}

}
