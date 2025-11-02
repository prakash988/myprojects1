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
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisCarModelEO}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis car model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.11.2023 12:20
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolSolicitationAnalysisCarModelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId protocolSolicitationAnalysisCarModelId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.SCORING_GROUP_PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.SCORING_GROUP_PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.SCORING_GROUP_PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.SCORING_GROUP_PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.ZM_SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.ZM_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.ZM_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.ZM_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO zoneManagerSalesArea;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO dealerSalesArea;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_PERSON_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ENTITY.DEALER_PERSON_ID_NULLABLE)
	private BCcDealerPersonEO dealerPerson;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_SOLICITATION_ANALYSIS_DATA_EO.PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolSolicitationAnalysisDataEO> protocolSolicitationAnalysisDataCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getProtocolSolicitationAnalysisCarModelId();
	}

	/**
	 * Gets protocol solicitation analysis car model id.
	 *
	 * @return protocol solicitation analysis car model
	 */
	public BCcDataId getProtocolSolicitationAnalysisCarModelId() {
		return protocolSolicitationAnalysisCarModelId;
	}

	/**
	 * Gets scoring group protocol base condition.
	 *
	 * @return the scoring group protocol base condition
	 */
	public BCcScoringGroupProtocolBaseConditionEO getScoringGroupProtocolBaseCondition() {
		return scoringGroupProtocolBaseCondition;
	}

	/**
	 * Sets scoring group protocol base condition.
	 *
	 * @param aScoringGroupProtocolBaseCondition the scoring group protocol base condition
	 */
	public void setScoringGroupProtocolBaseCondition(BCcScoringGroupProtocolBaseConditionEO aScoringGroupProtocolBaseCondition) {
		scoringGroupProtocolBaseCondition = aScoringGroupProtocolBaseCondition;
	}

	/**
	 * Gets protocol base condition car model.
	 *
	 * @return the protocol base condition car model
	 */
	public BCcProtocolBaseConditionCarModelEO getProtocolBaseConditionCarModel() {
		return protocolBaseConditionCarModel;
	}

	/**
	 * Sets protocol base condition car model.
	 *
	 * @param aProtocolBaseConditionCarModel the protocol base condition car model
	 */
	public void setProtocolBaseConditionCarModel(BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModel) {
		protocolBaseConditionCarModel = aProtocolBaseConditionCarModel;
	}

	/**
	 * Gets zone manager sales area.
	 *
	 * @return the zone manager sales area
	 */
	public BCcSalesAreaEO getZoneManagerSalesArea() {
		return zoneManagerSalesArea;
	}

	/**
	 * Sets zone manager sales area.
	 *
	 * @param aZoneManagerSalesArea the zone manager sales area
	 */
	public void setZoneManagerSalesArea(BCcSalesAreaEO aZoneManagerSalesArea) {
		zoneManagerSalesArea = aZoneManagerSalesArea;
	}

	/**
	 * Gets dealer sales area.
	 *
	 * @return the dealer sales area
	 */
	public BCcSalesAreaEO getDealerSalesArea() {
		return dealerSalesArea;
	}

	/**
	 * Sets dealer sales area.
	 *
	 * @param aDealerSalesArea the dealer sales area
	 */
	public void setDealerSalesArea(BCcSalesAreaEO aDealerSalesArea) {
		dealerSalesArea = aDealerSalesArea;
	}

	/**
	 * Gets dealer eo.
	 *
	 * @return the dealer eo
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * Sets dealer eo.
	 *
	 * @param aDealerEO the dealer eo
	 */
	public void setDealer(BCcDealerEO aDealerEO) {
		dealer = aDealerEO;
	}

	/**
	 * Gets dealer person.
	 *
	 * @return the dealer person
	 */
	public BCcDealerPersonEO getDealerPerson() {
		return dealerPerson;
	}

	/**
	 * Sets dealer person.
	 *
	 * @param aDealerPerson the dealer person
	 */
	public void setDealerPerson(BCcDealerPersonEO aDealerPerson) {
		dealerPerson = aDealerPerson;
	}

	/**
	 * @return protocol solicitation analysis data collection
	 */
	public Collection<BCcProtocolSolicitationAnalysisDataEO> getProtocolSolicitationAnalysisDataCollection() {
		return protocolSolicitationAnalysisDataCollection;
	}
}
