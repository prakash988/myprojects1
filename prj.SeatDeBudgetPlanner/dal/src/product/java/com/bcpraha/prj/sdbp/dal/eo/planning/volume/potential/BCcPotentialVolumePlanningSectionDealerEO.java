package com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential;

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
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionDealerType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.volume.potential.BCcPotentialVolumePlanningSectionDealerTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcDealerEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSectionDealerEO}
 * </p>
 * <p>
 * Description: Potential volume planning section dealer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.10.2023 11:29
 */
@Entity
@Table(name = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.SEQUENCE_NAME)
})
public class BCcPotentialVolumePlanningSectionDealerEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.PBV_PS_DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.PBV_PS_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.PBV_PS_DEALER_ID_NULLABLE, unique = true)
	private BCcDataId potentialVolumePlanningSectionDealerId;

	@Nullable(BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.PBV_PLANNING_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	private BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSection;

	@Nullable(BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.DEALER_TYPE_NULLABLE)
	@Type(type = BCcPotentialVolumePlanningSectionDealerTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.DEALER_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.DEALER_TYPE_NULLABLE, length = BCcgMetadata.DPL_PBV_PS_DEALER_ENTITY.DEALER_TYPE_LENGTH)
	private BCnPotentialVolumePlanningSectionDealerType dealerType;

	/**
	 * {@link BCcPotentialVolumePlanningSectionDealerEO}
	 */
	public BCcPotentialVolumePlanningSectionDealerEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPotentialVolumePlanningSectionDealerId();
	}

	/**
	 * @return the potentialVolumePlanningSectionDealerId
	 */
	public BCcDataId getPotentialVolumePlanningSectionDealerId() {
		return potentialVolumePlanningSectionDealerId;
	}

	/**
	 * @return the potentialVolumePlanningSection
	 */
	public BCcPotentialVolumePlanningSectionEO getPotentialVolumePlanningSection() {
		return potentialVolumePlanningSection;
	}

	/**
	 * @param aPotentialVolumePlanningSection the potentialVolumePlanningSection
	 */
	public void setPotentialVolumePlanningSection(BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSection) {
		potentialVolumePlanningSection = aPotentialVolumePlanningSection;
	}

	/**
	 * @return the dealerEO
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @param aDealerEO the dealerEO
	 */
	public void setDealer(BCcDealerEO aDealerEO) {
		dealer = aDealerEO;
	}

	/**
	 * @return the dealerType
	 */
	public BCnPotentialVolumePlanningSectionDealerType getDealerType() {
		return dealerType;
	}

	/**
	 * @param aDealerType the dealerType
	 */
	public void setDealerType(BCnPotentialVolumePlanningSectionDealerType aDealerType) {
		dealerType = aDealerType;
	}
}
