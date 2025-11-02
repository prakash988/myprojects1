package com.bcpraha.prj.sdbp.dal.eo.customer;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryEO}
 * </p>
 * <p>
 * Description: customer category
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/31/2019 3:50 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCategoryEO extends BCcCommonPersistentEO implements BCiCustomerCategoryInfo {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId customerCategoryId;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_LENGTH)
	private String customerCategoryName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	private String customerCategoryCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.IS_CHANNEL_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.IS_CHANNEL_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.IS_CHANNEL_NULLABLE)
	private boolean isChannel;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.IS_SYSTEM_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.IS_SYSTEM_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.IS_SYSTEM_NULLABLE)
	private boolean isSystem;

	@OneToOne(fetch = FetchType.EAGER, mappedBy = BCcgEntityMetadata.CUSTOMER_CATEGORY_ALIAS_EO.CUSTOMER_CATEGORY)
	private BCcCustomerCategoryAliasEO customerCategoryAlias;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CATEGORY_CONTEXT_EO.CUSTOMER_CATEGORY, fetch = FetchType.LAZY)
	private final Collection<BCcCustomerCategoryContextEO> customerCategoryContextCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerCategoryEO}
	 */
	public BCcCustomerCategoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryId();
	}

	/**
	 * @return the customerCategoryId
	 */
	@Override
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	/**
	 * @return the customerCategoryName
	 */
	@Override
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	/**
	 * @param aCustomerCategoryName the customerCategoryName
	 */
	public void setCustomerCategoryName(String aCustomerCategoryName) {
		customerCategoryName = aCustomerCategoryName;
	}

	/**
	 * @return the customerCategoryCode
	 */
	@Override
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @param aCustomerCategoryCode the customerCategoryCode
	 */
	public void setCustomerCategoryCode(String aCustomerCategoryCode) {
		customerCategoryCode = aCustomerCategoryCode;
	}

	/**
	 * @return the channel
	 */
	public boolean isChannel() {
		return isChannel;
	}

	/**
	 * @param aChannel the channel
	 */
	public void setChannel(boolean aChannel) {
		isChannel = aChannel;
	}

	/**
	 * @return the system
	 */
	public boolean isSystem() {
		return isSystem;
	}

	/**
	 * @param aSystem the system
	 */
	public void setSystem(boolean aSystem) {
		isSystem = aSystem;
	}

	/**
	 * @return the customerCategoryAlias
	 */
	public BCcCustomerCategoryAliasEO getCustomerCategoryAlias() {
		return customerCategoryAlias;
	}

	/**
	 * @param aCustomerCategoryAlias the customerCategoryAlias
	 */
	public void setCustomerCategoryAlias(BCcCustomerCategoryAliasEO aCustomerCategoryAlias) {
		customerCategoryAlias = aCustomerCategoryAlias;
	}

	/**
	 * @return the customerCategoryContextCollection
	 */
	public Collection<BCcCustomerCategoryContextEO> getCustomerCategoryContextCollection() {
		return customerCategoryContextCollection;
	}
}
