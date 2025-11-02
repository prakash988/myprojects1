package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationRestrictionValueTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationRestrictionHistoryForGridEO}
 * </p>
 * <p>
 * Description: protocol authorization restriction history for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/15/2021 6:34 AM
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolAuthorizationRestrictionHistoryForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_FOR_GRID_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolAuthorizationRestrictionHistoryId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_FOR_GRID_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolAuthorizationRestrictionId;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_FOR_GRID_ENTITY.RESTRICTION_VALUE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal restrictionValue;

	@Type(type = BCcProtocolAuthorizationRestrictionValueTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_FOR_GRID_ENTITY.RESTRICTION_VALUE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolAuthorizationRestrictionValueType restrictionValueType;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_HISTORY_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcProtocolAuthorizationRestrictionHistoryForGridEO}
	 */
	public BCcProtocolAuthorizationRestrictionHistoryForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolAuthorizationRestrictionHistoryId();
	}

	/**
	 * @return the protocolAuthorizationRestrictionHistoryId
	 */
	public BCcDataId getProtocolAuthorizationRestrictionHistoryId() {
		return protocolAuthorizationRestrictionHistoryId;
	}

	/**
	 * @return the protocolAuthorizationRestrictionId
	 */
	public BCcDataId getProtocolAuthorizationRestrictionId() {
		return protocolAuthorizationRestrictionId;
	}

	/**
	 * @return the restriction value
	 */
	public BigDecimal getRestrictionValue() {
		return restrictionValue;
	}

	/**
	 * @return the restriction value type
	 */
	public BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType() {
		return restrictionValueType;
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
