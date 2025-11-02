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
 * Title: {@link BCcProtocolRequestSolicitationScoringKpiValueEO}
 * </p>
 * <p>
 * Description: Protocol request solicitation scoring kpi value EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2023 10:50
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestSolicitationScoringKpiValueEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestSolicitationScoringKpiValueId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestSolicitationEO protocolRequestSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VALUE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VALUE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VALUE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VALUE_ID_NULLABLE)
	private BCcScoringKpiValueEO scoringKpiValue;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.VOLUME_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.VOLUME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_ENTITY.VOLUME_NULLABLE)
	private Integer volume;

	/**
	 * {@link BCcProtocolRequestSolicitationScoringKpiValueEO}
	 */
	public BCcProtocolRequestSolicitationScoringKpiValueEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestSolicitationScoringKpiValueId();
	}

	/**
	 * Gets protocol request solicitation scoring kpi value id.
	 *
	 * @return the protocol request solicitation scoring kpi value id
	 */
	public BCcDataId getProtocolRequestSolicitationScoringKpiValueId() {
		return protocolRequestSolicitationScoringKpiValueId;
	}

	/**
	 * Gets protocol request solicitation.
	 *
	 * @return the protocol request solicitation
	 */
	public BCcProtocolRequestSolicitationEO getProtocolRequestSolicitation() {
		return protocolRequestSolicitation;
	}

	/**
	 * Sets protocol request solicitation.
	 *
	 * @param aProtocolRequestSolicitation the protocol request solicitation
	 */
	public void setProtocolRequestSolicitation(BCcProtocolRequestSolicitationEO aProtocolRequestSolicitation) {
		protocolRequestSolicitation = aProtocolRequestSolicitation;
	}

	/**
	 * Gets scoring kpi value.
	 *
	 * @return the scoring kpi value
	 */
	public BCcScoringKpiValueEO getScoringKpiValue() {
		return scoringKpiValue;
	}

	/**
	 * Sets scoring kpi value.
	 *
	 * @param aScoringKpiValue the scoring kpi value
	 */
	public void setScoringKpiValue(BCcScoringKpiValueEO aScoringKpiValue) {
		scoringKpiValue = aScoringKpiValue;
	}

	/**
	 * Gets volume.
	 *
	 * @return the volume
	 */
	public Integer getVolume() {
		return volume;
	}

	/**
	 * Sets volume.
	 *
	 * @param aVolume the volume
	 */
	public void setVolume(Integer aVolume) {
		volume = aVolume;
	}
}
