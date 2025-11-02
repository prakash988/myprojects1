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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSectionCustomerCategoryEO}
 * </p>
 * <p>
 * Description: Potential volume planning section customer category EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.10.2021 12:22
 */
@Entity
@Table(name = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.SEQUENCE_NAME)
})
public class BCcPotentialVolumePlanningSectionCustomerCategoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.PBV_PS_CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.PBV_PS_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.PBV_PS_CUSTOMER_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId potentialVolumePlanningSectionCustomerCategory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.PBV_PLANNING_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	private BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSection;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PS_CC_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	/**
	 * {@link BCcPotentialVolumePlanningSectionCustomerCategoryEO}
	 */
	public BCcPotentialVolumePlanningSectionCustomerCategoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPotentialVolumePlanningSectionCustomerCategory();
	}

	/**
	 * Gets potential volume planning section customer category.
	 *
	 * @return the potential volume planning section customer category
	 */
	public BCcDataId getPotentialVolumePlanningSectionCustomerCategory() {
		return potentialVolumePlanningSectionCustomerCategory;
	}

	/**
	 * Gets potential volume planning section.
	 *
	 * @return the potential volume planning section
	 */
	public BCcPotentialVolumePlanningSectionEO getPotentialVolumePlanningSection() {
		return potentialVolumePlanningSection;
	}

	/**
	 * Sets potential volume planning section.
	 *
	 * @param aPotentialVolumePlanningSection the potential volume planning section
	 */
	public void setPotentialVolumePlanningSection(BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSection) {
		potentialVolumePlanningSection = aPotentialVolumePlanningSection;
	}

	/**
	 * Gets customer category.
	 *
	 * @return the customer category
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * Sets customer category.
	 *
	 * @param aCustomerCategory the customer category
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}
}
