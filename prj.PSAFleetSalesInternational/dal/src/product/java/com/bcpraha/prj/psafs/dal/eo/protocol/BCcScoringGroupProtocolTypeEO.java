package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringGroupProtocolTypeEO}
 * </p>
 * <p>
 * Description: Scoring group protocol type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 14:37
 */
@Entity
@Table(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcScoringGroupProtocolTypeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId scoringGroupProtocolTypeId;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_GROUP_ID_NULLABLE)
	private BCcScoringGroupEO scoringGroup;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_LEVEL_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_LEVEL_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_LEVEL_NULLABLE)
	private Integer scoringLevel;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	private BCcProtocolTypeEO protocolType;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_FROM_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_FROM_PRECISION, scale = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_FROM_SCALE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_FROM_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_FROM_NULLABLE)
	private BigDecimal pointsFrom;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_TO_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_TO_PRECISION, scale = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_TO_SCALE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_TO_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_TO_NULLABLE)
	private BigDecimal pointsTo;

	@OneToMany(mappedBy = BCcgEntityMetadata.SCORING_GROUP_PROTOCOL_BASE_CONDITION_EO.SCORING_GROUP_PROTOCOL_TYPE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final List<BCcScoringGroupProtocolBaseConditionEO> scoringGroupProtocolBaseConditionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcScoringGroupProtocolTypeEO}
	 */
	public BCcScoringGroupProtocolTypeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getScoringGroupProtocolTypeId();
	}

	/**
	 * Gets scoring group protocol type id.
	 *
	 * @return the scoringGroupProtocolTypeId
	 */
	public BCcDataId getScoringGroupProtocolTypeId() {
		return scoringGroupProtocolTypeId;
	}

	/**
	 * Gets scoring group.
	 *
	 * @return the scoringGroup
	 */
	public BCcScoringGroupEO getScoringGroup() {
		return scoringGroup;
	}

	/**
	 * Sets scoring group.
	 *
	 * @param aScoringGroup the scoringGroup
	 */
	public void setScoringGroup(BCcScoringGroupEO aScoringGroup) {
		scoringGroup = aScoringGroup;
	}

	/**
	 * @return the scoringLevel
	 */
	public Integer getScoringLevel() {
		return scoringLevel;
	}

	/**
	 * @param aScoringLevel the scoringLevel
	 */
	public void setScoringLevel(Integer aScoringLevel) {
		scoringLevel = aScoringLevel;
	}

	/**
	 * @return the protocolType
	 */
	public BCcProtocolTypeEO getProtocolType() {
		return protocolType;
	}

	/**
	 * @param aProtocolType the protocolType
	 */
	public void setProtocolType(BCcProtocolTypeEO aProtocolType) {
		protocolType = aProtocolType;
	}

	/**
	 * @return the pointsFrom
	 */
	public BigDecimal getPointsFrom() {
		return pointsFrom;
	}

	/**
	 * @param aPointsFrom the pointsFrom
	 */
	public void setPointsFrom(BigDecimal aPointsFrom) {
		pointsFrom = aPointsFrom;
	}

	/**
	 * @return the pointsTo
	 */
	public BigDecimal getPointsTo() {
		return pointsTo;
	}

	/**
	 * @param aPointsTo the pointsTo
	 */
	public void setPointsTo(BigDecimal aPointsTo) {
		pointsTo = aPointsTo;
	}

	/**
	 * @return the scoringGroupProtocolBaseConditionCollection
	 */
	public List<BCcScoringGroupProtocolBaseConditionEO> getScoringGroupProtocolBaseConditionCollection() {
		return scoringGroupProtocolBaseConditionCollection;
	}
}
