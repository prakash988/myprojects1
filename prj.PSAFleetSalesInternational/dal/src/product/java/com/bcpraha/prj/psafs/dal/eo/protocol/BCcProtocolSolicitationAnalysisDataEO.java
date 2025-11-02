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
 * Title: {@link BCcProtocolSolicitationAnalysisDataEO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis data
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
@Table(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolSolicitationAnalysisDataEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_DATA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_DATA_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_DATA_ID_NULLABLE, unique = true)
	private BCcDataId protocolSolicitationAnalysisDataId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_KPI_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_KPI_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_KPI_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_KPI_ID_NULLABLE)
	private BCcProtocolSolicitationAnalysisKpiEO protocolSolicitationAnalysisKpi;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolSolicitationAnalysisCarModelEO protocolSolicitationAnalysisCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.PROTOCOL_SOLICITATION_COUNT_NULLABLE)
	private Integer protocolSolicitationCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.MANUAL_PROTOCOL_SOLICITATION_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.MANUAL_PROTOCOL_SOLICITATION_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.MANUAL_PROTOCOL_SOLICITATION_COUNT_NULLABLE)
	private Integer manualProtocolSolicitationCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.AVERAGE_REQUESTED_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.AVERAGE_REQUESTED_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.AVERAGE_REQUESTED_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.AVERAGE_REQUESTED_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.AVERAGE_REQUESTED_DISCOUNT_NULLABLE)
	private BigDecimal averageRequestedDiscount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.AVERAGE_APPROVED_DISCOUNT_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.AVERAGE_APPROVED_DISCOUNT_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.AVERAGE_APPROVED_DISCOUNT_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.AVERAGE_APPROVED_DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_DATA_ENTITY.AVERAGE_APPROVED_DISCOUNT_NULLABLE)
	private BigDecimal averageApprovedDiscount;

	@Override
	protected Object getBusinessKey() {
		return getProtocolSolicitationAnalysisDataId();
	}

	/**
	 * Gets protocol solicitation analysis data id.
	 *
	 * @return the protocol solicitation analysis data id
	 */
	public BCcDataId getProtocolSolicitationAnalysisDataId() {
		return protocolSolicitationAnalysisDataId;
	}

	/**
	 * Gets protocol solicitation analysis kpi.
	 *
	 * @return the protocol solicitation analysis kpi
	 */
	public BCcProtocolSolicitationAnalysisKpiEO getProtocolSolicitationAnalysisKpi() {
		return protocolSolicitationAnalysisKpi;
	}

	/**
	 * Sets protocol solicitation analysis kpi.
	 *
	 * @param aProtocolSolicitationAnalysisKpi the protocol solicitation analysis kpi
	 */
	public void setProtocolSolicitationAnalysisKpi(BCcProtocolSolicitationAnalysisKpiEO aProtocolSolicitationAnalysisKpi) {
		protocolSolicitationAnalysisKpi = aProtocolSolicitationAnalysisKpi;
	}

	/**
	 * Gets protocol solicitation analysis car model.
	 *
	 * @return the protocol solicitation analysis car model
	 */
	public BCcProtocolSolicitationAnalysisCarModelEO getProtocolSolicitationAnalysisCarModel() {
		return protocolSolicitationAnalysisCarModel;
	}

	/**
	 * Sets protocol solicitation analysis car model.
	 *
	 * @param aProtocolSolicitationAnalysisCarModel the protocol solicitation analysis car model
	 */
	public void setProtocolSolicitationAnalysisCarModel(BCcProtocolSolicitationAnalysisCarModelEO aProtocolSolicitationAnalysisCarModel) {
		protocolSolicitationAnalysisCarModel = aProtocolSolicitationAnalysisCarModel;
	}

	/**
	 * Gets protocol solicitation count.
	 *
	 * @return the protocol solicitation count
	 */
	public Integer getProtocolSolicitationCount() {
		return protocolSolicitationCount;
	}

	/**
	 * Sets protocol solicitation count.
	 *
	 * @param aProtocolSolicitationCount the protocol solicitation count
	 */
	public void setProtocolSolicitationCount(Integer aProtocolSolicitationCount) {
		protocolSolicitationCount = aProtocolSolicitationCount;
	}

	/**
	 * Gets manual protocol solicitation count.
	 *
	 * @return the manual protocol solicitation count
	 */
	public Integer getManualProtocolSolicitationCount() {
		return manualProtocolSolicitationCount;
	}

	/**
	 * Sets manual protocol solicitation count.
	 *
	 * @param aManualProtocolSolicitationCount the manual protocol solicitation count
	 */
	public void setManualProtocolSolicitationCount(Integer aManualProtocolSolicitationCount) {
		manualProtocolSolicitationCount = aManualProtocolSolicitationCount;
	}

	/**
	 * Gets average requested discount.
	 *
	 * @return theverage requested discount
	 */
	public BigDecimal getAverageRequestedDiscount() {
		return averageRequestedDiscount;
	}

	/**
	 * Sets average requested discount.
	 *
	 * @param aAverageRequestedDiscount the average requested discount
	 */
	public void setAverageRequestedDiscount(BigDecimal aAverageRequestedDiscount) {
		averageRequestedDiscount = aAverageRequestedDiscount;
	}

	/**
	 * Gets average approved discount.
	 *
	 * @return theverage approved discount
	 */
	public BigDecimal getAverageApprovedDiscount() {
		return averageApprovedDiscount;
	}

	/**
	 * Sets average approved discount.
	 *
	 * @param aAverageApprovedDiscount the average approved discount
	 */
	public void setAverageApprovedDiscount(BigDecimal aAverageApprovedDiscount) {
		averageApprovedDiscount = aAverageApprovedDiscount;
	}
}
