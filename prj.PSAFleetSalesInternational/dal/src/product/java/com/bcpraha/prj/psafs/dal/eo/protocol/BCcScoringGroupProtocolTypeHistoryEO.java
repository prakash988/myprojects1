package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;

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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringGroupProtocolTypeHistoryEO}
 * </p>
 * <p>
 * Description: Scoring group protocol type history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.12.2023 16:14
 */
@Entity
@Table(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcScoringGroupProtocolTypeHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId scoringGroupProtocolTypeHistoryId;
	
	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SCORING_GROUP_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SCORING_GROUP_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SCORING_GROUP_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SCORING_GROUP_HISTORY_ID_NULLABLE)
	private BCcScoringGroupHistoryEO scoringGroupHistory;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SCORING_LEVEL_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SCORING_LEVEL_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.SCORING_LEVEL_NULLABLE)
	private Integer scoringLevel;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	private BCcProtocolTypeEO protocolType;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.POINTS_FROM_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.POINTS_FROM_PRECISION, scale = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.POINTS_FROM_SCALE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.POINTS_FROM_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.POINTS_FROM_NULLABLE)
	private BigDecimal pointsFrom;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.POINTS_TO_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.POINTS_TO_PRECISION, scale = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.POINTS_TO_SCALE)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.POINTS_TO_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_HISTORY_ENTITY.POINTS_TO_NULLABLE)
	private BigDecimal pointsTo;
	
	@Override
	protected Object getBusinessKey() {
		return getScoringGroupProtocolTypeHistoryId();
	}

	/**
	 * @return the scoringGroupProtocolTypeHistoryId
	 */
	public BCcDataId getScoringGroupProtocolTypeHistoryId() {
		return scoringGroupProtocolTypeHistoryId;
	}

	/**
	 * @return the scoringGroupHistory
	 */
	public BCcScoringGroupHistoryEO getScoringGroupHistory() {
		return scoringGroupHistory;
	}

	/**
	 * @param aScoringGroupHistory the scoringGroupHistory
	 */
	public void setScoringGroupHistory(BCcScoringGroupHistoryEO aScoringGroupHistory) {
		scoringGroupHistory = aScoringGroupHistory;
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
}
