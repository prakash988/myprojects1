package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisKpiEO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis kpi EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.11.2023 12:21
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolSolicitationAnalysisKpiEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_KPI_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_KPI_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_KPI_ID_NULLABLE, unique = true)
	private BCcDataId protocolSolicitationAnalysisKpiId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.SCORING_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.SCORING_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.SCORING_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.SCORING_GROUP_ID_NULLABLE)
	private BCcScoringGroupEO scoringGroup;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.ANALYSIS_PERIOD_IN_DAYS_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.ANALYSIS_PERIOD_IN_DAYS_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_KPI_ENTITY.ANALYSIS_PERIOD_IN_DAYS_NULLABLE)
	private Integer analysisPeriodInDays;

	@Override
	protected Object getBusinessKey() {
		return getProtocolSolicitationAnalysisKpiId();
	}

	/**
	 * Gets protocol solicitation analysis kpi id.
	 *
	 * @return the protocol solicitation analysis kpi id
	 */
	public BCcDataId getProtocolSolicitationAnalysisKpiId() {
		return protocolSolicitationAnalysisKpiId;
	}

	/**
	 * Gets scoring group.
	 *
	 * @return the scoring group
	 */
	public BCcScoringGroupEO getScoringGroup() {
		return scoringGroup;
	}

	/**
	 * Sets scoring group.
	 *
	 * @param aScoringGroup the scoring group
	 */
	public void setScoringGroup(BCcScoringGroupEO aScoringGroup) {
		scoringGroup = aScoringGroup;
	}

	/**
	 * Gets analysis period in days.
	 *
	 * @return the analysis period in days
	 */
	public Integer getAnalysisPeriodInDays() {
		return analysisPeriodInDays;
	}

	/**
	 * Sets analysis period in days.
	 *
	 * @param aAnalysisPeriodInDays the analysis period in days
	 */
	public void setAnalysisPeriodInDays(Integer aAnalysisPeriodInDays) {
		analysisPeriodInDays = aAnalysisPeriodInDays;
	}
}
