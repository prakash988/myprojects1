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

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryAliasItemEO}
 * </p>
 * <p>
 * Description: customer category alias item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/31/2019 4:31 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCategoryAliasItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CC_ALIAS_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CC_ALIAS_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CC_ALIAS_ITEM_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private Long customerCategoryAliasItemId;

	@Nullable(BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CUSTOMER_CATEGORY_ALIAS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CUSTOMER_CATEGORY_ALIAS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CUSTOMER_CATEGORY_ALIAS_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CUSTOMER_CATEGORY_ALIAS_ID_NULLABLE, insertable = false, updatable = false)
	private BCcCustomerCategoryAliasEO customerCategoryAlias;

	@Nullable(BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_ALIAS_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE, insertable = false, updatable = false)
	private BCcCustomerCategoryEO customerCategory;

	/**
	 * Constructs {@link BCcCustomerCategoryAliasItemEO}
	 */
	public BCcCustomerCategoryAliasItemEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryAliasItemId();
	}

	/**
	 * @return the customerCategoryAliasItemId
	 */
	public Long getCustomerCategoryAliasItemId() {
		return customerCategoryAliasItemId;
	}

	/**
	 * @return the customerCategoryAlias
	 */
	public BCcCustomerCategoryAliasEO getCustomerCategoryAlias() {
		return customerCategoryAlias;
	}

	/**
	 * @return the customerCategory
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}
}
