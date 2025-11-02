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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSubSubChannelForGridEO}
 * </p>
 * <p>
 * Description: sub sub channel for grid eo
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 15:56
 */
@Entity
@Table(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcSubSubChannelForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.SUB_SUB_CHANNEL_ID_FIELD_NAME, unique = true)
	private BCcDataId subSubChannelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.SUB_SUB_CHANNEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String subSubChannelCode;

	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.SUB_SUB_CHANNEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String subSubChannelName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_SUB_SUB_CHANNEL_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcSubSubChannelForGridEO}
	 */
	public BCcSubSubChannelForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSubSubChannelId();
	}

	/**
	 * @return the subSubChannelId
	 */
	public BCcDataId getSubSubChannelId() {
		return subSubChannelId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the subSubChannelCode
	 */
	public String getSubSubChannelCode() {
		return subSubChannelCode;
	}

	/**
	 * @return the subSubChannelName
	 */
	public String getSubSubChannelName() {
		return subSubChannelName;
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
	 * @return the active
	 */
	public boolean isActive() {
		return active;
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
