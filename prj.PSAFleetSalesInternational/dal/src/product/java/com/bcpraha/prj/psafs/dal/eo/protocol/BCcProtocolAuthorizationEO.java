package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBehaviorEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationEO}
 * </p>
 * <p>
 * Description: Protocol authorization EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 131 $
 * @date 7.10.2021 14:51:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolAuthorizationEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_ID_NULLABLE, unique = true)
	private BCcDataId protocolAuthorizationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_TYPE_NULLABLE)
	@Type(type = BCcProtocolAuthorizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_TYPE_LENGTH)
	private BCnProtocolAuthorizationType protocolAuthorizationType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_LEVEL_NULLABLE)
	@Type(type = BCcProtocolAuthorizationLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_LEVEL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_LEVEL_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_LEVEL_LENGTH)
	private BCnProtocolAuthorizationLevel protocolAuthorizationLevel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_BEHAVIOR_NULLABLE)
	@Type(type = BCcProtocolBehaviorEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_BEHAVIOR_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_BEHAVIOR_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_BEHAVIOR_LENGTH)
	private BCnProtocolBehavior protocolBehavior;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_AUTHORIZATION_CAR_MODEL_EO.PROTOCOL_AUTHORIZATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolAuthorizationCarModelEO> protocolAuthorizationCarModelCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolAuthorizationEO}
	 */
	public BCcProtocolAuthorizationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolAuthorizationId();
	}

	/**
	 * @return the protocolAuthorizationId
	 */
	public BCcDataId getProtocolAuthorizationId() {
		return protocolAuthorizationId;
	}

	/**
	 * @return the marketMandant
	 */
	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the protocolAuthorizationType
	 */
	public BCnProtocolAuthorizationType getProtocolAuthorizationType() {
		return protocolAuthorizationType;
	}

	/**
	 * @param aProtocolAuthorizationType the protocolAuthorizationType
	 */
	public void setProtocolAuthorizationType(BCnProtocolAuthorizationType aProtocolAuthorizationType) {
		protocolAuthorizationType = aProtocolAuthorizationType;
	}

	/**
	 * @return the protocolAuthorizationLevel
	 */
	public BCnProtocolAuthorizationLevel getProtocolAuthorizationLevel() {
		return protocolAuthorizationLevel;
	}

	/**
	 * @param aProtocolAuthorizationLevel the protocolAuthorizationLevel
	 */
	public void setProtocolAuthorizationLevel(BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel) {
		protocolAuthorizationLevel = aProtocolAuthorizationLevel;
	}

	/**
	 * @return the protocolBehavior
	 */
	public BCnProtocolBehavior getProtocolBehavior() {
		return protocolBehavior;
	}

	/**
	 * @param aProtocolBehavior the protocolBehavior
	 */
	public void setProtocolBehavior(BCnProtocolBehavior aProtocolBehavior) {
		protocolBehavior = aProtocolBehavior;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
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

	/**
	 * @return the protocolAuthorizationCarModelCollection
	 */
	public Collection<BCcProtocolAuthorizationCarModelEO> getProtocolAuthorizationCarModelCollection() {
		return protocolAuthorizationCarModelCollection;
	}
}
