package com.bcpraha.prj.psafs.dal.eo.customer;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiExternalLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryEO}
 * </p>
 * <p>
 * Description: customer category
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 12:39 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCategoryEO extends BCcCommonPersistentEO implements BCiExternalLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId customerCategoryId;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_CODE_LENGTH)
	private String customerCategoryCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_NAME_LENGTH)
	private String customerCategoryName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.EXTERNAL_CUSTOMER_CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.EXTERNAL_CUSTOMER_CATEGORY_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.EXTERNAL_CUSTOMER_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.EXTERNAL_CUSTOMER_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.EXTERNAL_CUSTOMER_CATEGORY_CODE_LENGTH)
	private String externalCustomerCategoryCode;

	/**
	 * Constructs {@link BCcCustomerCategoryEO}
	 */
	public BCcCustomerCategoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCategoryId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerCategoryId();
	}

	@Override
	public String getItemCode() {
		return getCustomerCategoryCode();
	}

	@Override
	public String getItemName() {
		return getCustomerCategoryName();
	}

	@Override
	public String getExternalItemCode() {
		return getExternalCustomerCategoryCode();
	}

	/**
	 * @return the customerCategoryId
	 */
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	/**
	 * @return the customerCategoryCode
	 */
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @return the customerCategoryName
	 */
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	/**
	 * @return the externalCustomerCategoryCode
	 */
	public String getExternalCustomerCategoryCode() {
		return externalCustomerCategoryCode;
	}
}
