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
 * Title: {@link BCcScoringKpiValueEO}
 * </p>
 * <p>
 * Description: Scoring kpi point
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 24.07.2023 9:12
 */
@Entity
@Table(name = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SEQUENCE_NAME)
})
public class BCcScoringKpiValueEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VALUE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VALUE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VALUE_ID_NULLABLE, unique = true)
	private BCcDataId scoringKpiValueId;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VERSION_ID_NULLABLE)
	private BCcScoringKpiVersionEO scoringKpiVersion;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.VOLUME_FROM_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.VOLUME_FROM_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.VOLUME_FROM_NULLABLE)
	private Integer volumeFrom;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.VOLUME_TO_NULLABLE)
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.VOLUME_TO_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.VOLUME_TO_NULLABLE)
	private Integer volumeTo;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.POINTS_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.POINTS_PRECISION, scale = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.POINTS_SCALE)
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.POINTS_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VALUE_ENTITY.POINTS_NULLABLE)
	private BigDecimal points;

	/**
	 * Constructs {@link BCcScoringKpiValueEO}
	 */
	public BCcScoringKpiValueEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getScoringKpiValueId();
	}

	/**
	 * @return the scoringKpiPointId
	 */
	public BCcDataId getScoringKpiValueId() {
		return scoringKpiValueId;
	}

	/**
	 * @return the scoringKpiVersionEO
	 */
	public BCcScoringKpiVersionEO getScoringKpiVersion() {
		return scoringKpiVersion;
	}

	/**
	 * @param aScoringKpiVersionEO the scoringKpiVersionEO
	 */
	public void setScoringKpiVersion(BCcScoringKpiVersionEO aScoringKpiVersionEO) {
		scoringKpiVersion = aScoringKpiVersionEO;
	}

	/**
	 * @return the volumeFrom
	 */
	public Integer getVolumeFrom() {
		return volumeFrom;
	}

	/**
	 * @param aVolumeFrom the volumeFrom
	 */
	public void setVolumeFrom(Integer aVolumeFrom) {
		volumeFrom = aVolumeFrom;
	}

	/**
	 * @return the volumeTo
	 */
	public Integer getVolumeTo() {
		return volumeTo;
	}

	/**
	 * @param aVolumeTo the volumeTo
	 */
	public void setVolumeTo(Integer aVolumeTo) {
		volumeTo = aVolumeTo;
	}

	/**
	 * @return the points
	 */
	public BigDecimal getPoints() {
		return points;
	}

	/**
	 * @param aPoints the points
	 */
	public void setPoints(BigDecimal aPoints) {
		points = aPoints;
	}
}
