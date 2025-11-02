package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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
 * Title: {@link BCcPromoteActionCustomerCategoryEO}
 * </p>
 * <p>
 * Description: promote action - customer category
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/7/2019 2:17 PM
 */
@Entity
@Table(name = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionCustomerCategoryEO extends BCcCommonPersistentEO implements BCiPromoteActionConditionEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.PA_CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.PA_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.PA_CUSTOMER_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionCustomerCategoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.PROMOTE_ACTION_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	private BCcPromoteActionVersionEO promoteActionVersion;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	/**
	 * Constructs {@link BCcPromoteActionCustomerCategoryEO}
	 */
	public BCcPromoteActionCustomerCategoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionCustomerCategoryId();
	}

	/**
	 * @return promote action customer category id
	 */
	public BCcDataId getPromoteActionCustomerCategoryId() {
		return promoteActionCustomerCategoryId;
	}

	/**
	 * @return the promoteActionVersion
	 */
	public BCcPromoteActionVersionEO getPromoteActionVersion() {
		return promoteActionVersion;
	}

	/**
	 * @param aPromoteActionVersion the promoteActionVersion
	 */
	public void setPromoteActionVersion(BCcPromoteActionVersionEO aPromoteActionVersion) {
		promoteActionVersion = aPromoteActionVersion;
	}

	/**
	 * @return customer category
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @return the identifier of the customer category
	 */
	public BCcDataId getCustomerCategoryId() {
		return customerCategory == null ? null : customerCategory.getCustomerCategoryId();
	}

	/**
	 * @param aCustomerCategory customer category
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}

	@Override
	public BCcDataId getConditionBaseEntityId() {
		return getCustomerCategoryId();
	}
}
