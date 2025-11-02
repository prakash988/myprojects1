package com.bcpraha.prj.sdbp.dal.eo.customer;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryAliasEO}
 * </p>
 * <p>
 * Description: customer category alias
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/31/2019 4:06 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CC_ALIAS_ENTITY.ENTITY_NAME)
public class BCcCustomerCategoryAliasEO extends BCcCommonPersistentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_ALIAS_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CC_ALIAS_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_ALIAS_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE, unique = true, insertable = false, updatable = false)
	private BCcDataId customerCategoryId;

	@Nullable(BCcgMetadata.LCU_CC_ALIAS_ENTITY.IS_PARENT_CUSTOMER_CATEGORY_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CC_ALIAS_ENTITY.IS_PARENT_CUSTOMER_CATEGORY_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_ALIAS_ENTITY.IS_PARENT_CUSTOMER_CATEGORY_NULLABLE, unique = true, insertable = false, updatable = false)
	private boolean parentCustomerCategory;

	@Nullable(BCcgMetadata.LCU_CC_ALIAS_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CC_ALIAS_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CC_ALIAS_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CC_ALIAS_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE, insertable = false, updatable = false)
	private BCcCustomerCategoryEO customerCategory;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CATEGORY_ALIAS_ITEM_EO.CUSTOMER_CATEGORY_ALIAS, fetch = FetchType.LAZY)
	private final Collection<BCcCustomerCategoryAliasItemEO> customerCategoryAliasItemCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerCategoryAliasEO}
	 */
	public BCcCustomerCategoryAliasEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryId();
	}

	/**
	 * @return the customerCategoryId
	 */
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	/**
	 * @return the parentCustomerCategory
	 */
	public boolean isParentCustomerCategory() {
		return parentCustomerCategory;
	}

	/**
	 * @return the customerCategory
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @return the customerCategoryAliasItemCollection
	 */
	public Collection<BCcCustomerCategoryAliasItemEO> getCustomerCategoryAliasItemCollection() {
		return customerCategoryAliasItemCollection;
	}
}
