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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringKpiTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringKpiEO}
 * </p>
 * <p>
 * Description: BCcScoringKpiEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 14:54
 */
@Entity
@Table(name = BCcgMetadata.DPR_SCORING_KPI_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SCORING_KPI_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SCORING_KPI_ENTITY.SEQUENCE_NAME)
})
public class BCcScoringKpiEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SCORING_KPI_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_KPI_ENTITY.SCORING_KPI_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_ENTITY.SCORING_KPI_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_ENTITY.SCORING_KPI_ID_NULLABLE, unique = true)
	private BCcDataId scoringKpiId;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_KPI_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_KPI_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_ENTITY.SCORING_KPI_TYPE_NULLABLE)
	@Type(type = BCcScoringKpiTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_ENTITY.SCORING_KPI_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_ENTITY.SCORING_KPI_TYPE_NULLABLE)
	private BCnScoringKpiType scoringKpiType;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_ENTITY.CURRENT_SCORING_KPI_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CURRENT_SCORING_KPI_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CURRENT_SCORING_KPI_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CURRENT_SCORING_KPI_VERSION_ID_NULLABLE)
	private BCcScoringKpiVersionEO currentScoringKpiVersion;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.SCORING_KPI_VERSION_EO.SCORING_KPI, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcScoringKpiVersionEO> scoringKpiVersionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcScoringKpiEO}
	 */
	public BCcScoringKpiEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getScoringKpiId();
	}

	/**
	 * @return the scoringKpiId
	 */
	public BCcDataId getScoringKpiId() {
		return scoringKpiId;
	}

	/**
	 * @return the market
	 */
	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the scoringKpiType
	 */
	public BCnScoringKpiType getScoringKpiType() {
		return scoringKpiType;
	}

	/**
	 * @param aScoringKpiType the scoringKpiType
	 */
	public void setScoringKpiType(BCnScoringKpiType aScoringKpiType) {
		scoringKpiType = aScoringKpiType;
	}

	/**
	 * @return the currentScoringKpiVersion
	 */
	public BCcScoringKpiVersionEO getCurrentScoringKpiVersion() {
		return currentScoringKpiVersion;
	}

	/**
	 * @param aCurrentScoringKpiVersion the currentScoringKpiVersion
	 */
	public void setCurrentScoringKpiVersion(BCcScoringKpiVersionEO aCurrentScoringKpiVersion) {
		currentScoringKpiVersion = aCurrentScoringKpiVersion;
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
	 * @return scoring kpi version
	 */
	public Collection<BCcScoringKpiVersionEO> getScoringKpiVersionCollection() {
		return scoringKpiVersionCollection;
	}
}
