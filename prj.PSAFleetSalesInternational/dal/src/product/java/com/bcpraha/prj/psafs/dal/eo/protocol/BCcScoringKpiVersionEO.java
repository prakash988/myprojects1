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
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringKpiVersionEO}
 * </p>
 * <p>
 * Description: BCcScoringKpiVersionEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 15:02
 */
@Entity
@Table(name = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcScoringKpiVersionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.SCORING_KPI_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.SCORING_KPI_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.SCORING_KPI_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId scoringKpiVersionId;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.SCORING_KPI_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.SCORING_KPI_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.SCORING_KPI_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.SCORING_KPI_ID_NULLABLE)
	private BCcScoringKpiEO scoringKpi;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_KPI_VERSION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.SCORING_KPI_VALUE_EO.SCORING_KPI_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.SCORING_KPI_VALUE_EO.VOLUME_FROM)
	private final Collection<BCcScoringKpiValueEO> scoringKpiValueCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcScoringKpiVersionEO}
	 */
	public BCcScoringKpiVersionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getScoringKpiVersionId();
	}

	/**
	 * @return the scoringKpiVersionId
	 */
	public BCcDataId getScoringKpiVersionId() {
		return scoringKpiVersionId;
	}

	/**
	 * @return the scoringKpi
	 */
	public BCcScoringKpiEO getScoringKpi() {
		return scoringKpi;
	}

	/**
	 * @param aScoringKpi the scoringKpi
	 */
	public void setScoringKpi(BCcScoringKpiEO aScoringKpi) {
		scoringKpi = aScoringKpi;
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
	 * @return scoring kpi value collection
	 */
	public Collection<BCcScoringKpiValueEO> getScoringKpiValueCollection() {
		return scoringKpiValueCollection;
	}
}
