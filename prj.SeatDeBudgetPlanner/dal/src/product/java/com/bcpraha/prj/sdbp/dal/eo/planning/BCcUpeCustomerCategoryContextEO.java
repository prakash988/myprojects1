package com.bcpraha.prj.sdbp.dal.eo.planning;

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
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUpeCustomerCategoryContextEO}
 * </p>
 * <p>
 * Description: UPE customer category context EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.06.2020 11:28
 */
@Entity
@Table(name = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.SEQUENCE_NAME)
})
public class BCcUpeCustomerCategoryContextEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.UPE_CC_CONTEXT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.UPE_CC_CONTEXT_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.UPE_CC_CONTEXT_ID_NULLABLE, unique = true)
	private BCcDataId upeCustomerCategoryContextId;

	@Nullable(BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	private BCcCustomerCategoryStructureEO customerCategoryStructure;

	@Nullable(BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	@Nullable(BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_CC_CONTEXT_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;

	/**
	 * Constructs {@link BCcUpeCustomerCategoryContextEO}
	 */
	public BCcUpeCustomerCategoryContextEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getUpeCustomerCategoryContextId();
	}

	/**
	 * @return the identifier of the upe customer category context id
	 */
	public BCcDataId getUpeCustomerCategoryContextId() {
		return upeCustomerCategoryContextId;
	}

	/**
	 * @return customer category structure
	 */
	public BCcCustomerCategoryStructureEO getCustomerCategoryStructure() {
		return customerCategoryStructure;
	}

	/**
	 * @param aCustomerCategoryStructure customer category structure
	 */
	public void setCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructure) {
		customerCategoryStructure = aCustomerCategoryStructure;
	}

	/**
	 * @return customer category
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @param aCustomerCategory customer category
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}

	/**
	 * @return active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return is default
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * @param aDefault is default
	 */
	public void setDefault(boolean aDefault) {
		isDefault = aDefault;
	}
}
