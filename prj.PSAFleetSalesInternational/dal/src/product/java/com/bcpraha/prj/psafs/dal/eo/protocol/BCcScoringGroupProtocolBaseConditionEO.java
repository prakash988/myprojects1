package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;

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
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringGroupProtocolBaseConditionEO}
 * </p>
 * <p>
 * Description: BCcScoringGroupProtocolBaseConditionEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 14:49
 */
@Entity
@Table(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.SEQUENCE_NAME)
})
public class BCcScoringGroupProtocolBaseConditionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.SCORING_GROUP_PROTOCOL_BASE_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.SCORING_GROUP_PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.SCORING_GROUP_PROTOCOL_BASE_CONDITION_ID_NULLABLE, unique = true)
	private BCcDataId scoringGroupProtocolBaseConditionId;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.SCORING_GROUP_PROTOCOL_TYPE_ID_NULLABLE)
	private BCcScoringGroupProtocolTypeEO scoringGroupProtocolType;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_EO.SCORING_GROUP_PROTOCOL_BASE_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolSolicitationAnalysisCarModelEO> protocolSolicitationAnalysisCarModelCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcScoringGroupProtocolBaseConditionEO}
	 */
	public BCcScoringGroupProtocolBaseConditionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getScoringGroupProtocolBaseConditionId();
	}

	/**
	 * @return the scoringGroupProtocolBaseConditionId
	 */
	public BCcDataId getScoringGroupProtocolBaseConditionId() {
		return scoringGroupProtocolBaseConditionId;
	}

	/**
	 * @return the scoringGroupProtocolType
	 */
	public BCcScoringGroupProtocolTypeEO getScoringGroupProtocolType() {
		return scoringGroupProtocolType;
	}

	/**
	 * @param aScoringGroupProtocolType the scoringGroupProtocolType
	 */
	public void setScoringGroupProtocolType(BCcScoringGroupProtocolTypeEO aScoringGroupProtocolType) {
		scoringGroupProtocolType = aScoringGroupProtocolType;
	}

	/**
	 * @return the protocolBaseCondition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * @param aProtocolBaseCondition the protocolBaseCondition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * @return protocol solicitation analysis car model collection
	 */
	public Collection<BCcProtocolSolicitationAnalysisCarModelEO> getProtocolSolicitationAnalysisCarModelCollection() {
		return protocolSolicitationAnalysisCarModelCollection;
	}
}
