package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationRestrictionHistoryEO}
 * </p>
 * <p>
 * Description: Protocol authorization restriction history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.10.2021 15:14
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolAuthorizationRestrictionHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId protocolAuthorizationRestrictionHistoryId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_NULLABLE)
	private BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestriction;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.RESTRICTION_VALUE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.RESTRICTION_VALUE_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.RESTRICTION_VALUE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.RESTRICTION_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.RESTRICTION_VALUE_NULLABLE)
	private BigDecimal restrictionValue;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * {@link BCcProtocolAuthorizationRestrictionHistoryEO}
	 */
	public BCcProtocolAuthorizationRestrictionHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolAuthorizationRestrictionHistoryId();
	}

	/**
	 * Gets protocol authorization restriction history id.
	 *
	 * @return the protocol authorization restriction history id
	 */
	public BCcDataId getProtocolAuthorizationRestrictionHistoryId() {
		return protocolAuthorizationRestrictionHistoryId;
	}

	/**
	 * @return the protocolAuthorizationRestriction
	 */
	public BCcProtocolAuthorizationRestrictionEO getProtocolAuthorizationRestriction() {
		return protocolAuthorizationRestriction;
	}

	/**
	 * @param aProtocolAuthorizationRestriction the protocolAuthorizationRestriction
	 */
	public void setProtocolAuthorizationRestriction(BCcProtocolAuthorizationRestrictionEO aProtocolAuthorizationRestriction) {
		protocolAuthorizationRestriction = aProtocolAuthorizationRestriction;
	}

	/**
	 * @return the restriction value
	 */
	public BigDecimal getRestrictionValue() {
		return restrictionValue;
	}

	/**
	 * @param aRestrictionValue the restriction value
	 */
	public void setRestrictionValue(BigDecimal aRestrictionValue) {
		restrictionValue = aRestrictionValue;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}
}
