package com.bcpraha.prj.sdbp.dal.eo.customer;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureCompatibilityEO}
 * </p>
 * <p>
 * Description: Customer category structure compatibility EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.6.2021 16:28:00
 */
@Entity
@Table(name = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCategoryStructureCompatibilityEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.CC_STRUCTURE_COMPATIBILITY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.CC_STRUCTURE_COMPATIBILITY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.CC_STRUCTURE_COMPATIBILITY_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureCompatibilityId;

	@Nullable(BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	private BCcCustomerCategoryStructureEO customerCategoryStructure;

	@Nullable(BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.COMPATIBLE_CC_STRUCTURE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.COMPATIBLE_CC_STRUCTURE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.COMPATIBLE_CC_STRUCTURE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CCS_COMPATIBILITY_ENTITY.COMPATIBLE_CC_STRUCTURE_ID_NULLABLE)
	private BCcCustomerCategoryStructureEO compatibleCustomerCategoryStructure;

	/**
	 * Constructs {@link BCcCustomerCategoryStructureCompatibilityEO}
	 */
	public BCcCustomerCategoryStructureCompatibilityEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryStructureCompatibilityId();
	}

	/**
	 * @return the customerCategoryStructureCompatibilityId
	 */
	public BCcDataId getCustomerCategoryStructureCompatibilityId() {
		return customerCategoryStructureCompatibilityId;
	}

	/**
	 * @return the customerCategoryStructure
	 */
	public BCcCustomerCategoryStructureEO getCustomerCategoryStructure() {
		return customerCategoryStructure;
	}

	/**
	 * @param aCustomerCategoryStructure the customerCategoryStructure
	 */
	public void setCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructure) {
		customerCategoryStructure = aCustomerCategoryStructure;
	}

	/**
	 * @return the compatibleCustomerCategoryStructure
	 */
	public BCcCustomerCategoryStructureEO getCompatibleCustomerCategoryStructure() {
		return compatibleCustomerCategoryStructure;
	}

	/**
	 * @param aCompatibleCustomerCategoryStructure the compatibleCustomerCategoryStructure
	 */
	public void setCompatibleCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCompatibleCustomerCategoryStructure) {
		compatibleCustomerCategoryStructure = aCompatibleCustomerCategoryStructure;
	}
}
