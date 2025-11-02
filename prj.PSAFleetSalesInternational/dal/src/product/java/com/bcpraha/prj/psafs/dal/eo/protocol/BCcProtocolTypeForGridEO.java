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
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcDataLifecycleStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBehaviorEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBuybackTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolTypeForGridEO}
 * </p>
 * <p>
 * Description: protocol type for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 3.9.2020 8:50:52
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolTypeForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.PROTOCOL_TYPE_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolTypeId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnDataOriginType originType;

	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.PROTOCOL_TYPE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolTypeCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolTypeName;

	@Type(type = BCcProtocolLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.PROTOCOL_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolLevel protocolLevel;

	@Type(type = BCcProtocolSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.PROTOCOL_SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolSalesType protocolSalesType;

	@Type(type = BCcProtocolBuybackTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.PROTOCOL_BUYBACK_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolBuybackType protocolBuybackType;

	@Type(type = BCcProtocolBehaviorEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.PROTOCOL_BEHAVIOR_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolBehavior protocolBehavior;

	@Type(type = BCcDataLifecycleStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDataLifecycleState state;

	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_TYPE_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcProtocolTypeForGridEO}
	 */
	public BCcProtocolTypeForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolTypeId();
	}

	/**
	 * @return the protocol type id
	 */
	public BCcDataId getProtocolTypeId() {
		return protocolTypeId;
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
	 * @return the protocolTypeCode
	 */
	public String getProtocolTypeCode() {
		return protocolTypeCode;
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
	 * @return the protocolBuybackType
	 */
	public BCnProtocolBuybackType getProtocolBuybackType() {
		return protocolBuybackType;
	}

	/**
	 * @return protocol behavior
	 */
	public BCnProtocolBehavior getProtocolBehavior() {
		return protocolBehavior;
	}

	/**
	 * @return the state
	 */
	public BCnDataLifecycleState getState() {
		return state;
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
