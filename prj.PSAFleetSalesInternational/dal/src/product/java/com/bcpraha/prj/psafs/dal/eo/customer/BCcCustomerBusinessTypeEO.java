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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerCareTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiExternalLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerBusinessTypeEO}
 * </p>
 * <p>
 * Description: business type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 12:01 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerBusinessTypeEO extends BCcCommonPersistentEO implements BCiExternalLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId customerBusinessTypeId;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_CODE_LENGTH)
	private String customerBusinessTypeCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_BUSINESS_TYPE_NAME_LENGTH)
	private String customerBusinessTypeName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	@Type(type = BCcCustomerCareTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_CARE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.CUSTOMER_CARE_TYPE_LENGTH)
	private BCnCustomerCareType customerCareType;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.IS_INTERNATIONAL_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.IS_INTERNATIONAL_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.IS_INTERNATIONAL_NULLABLE)
	private boolean isInternational;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.IS_LEASER_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.IS_LEASER_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.IS_LEASER_NULLABLE)
	private boolean isLeaser;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.EXTERNAL_CUSTOMER_BUSINESS_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.EXTERNAL_CUSTOMER_BUSINESS_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.EXTERNAL_CUSTOMER_BUSINESS_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.EXTERNAL_CUSTOMER_BUSINESS_TYPE_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_ENTITY.EXTERNAL_CUSTOMER_BUSINESS_TYPE_CODE_LENGTH)
	private String externalCustomerBusinessTypeCode;

	/**
	 * Constructs {@link BCcCustomerBusinessTypeEO}
	 */
	public BCcCustomerBusinessTypeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerBusinessTypeId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerBusinessTypeId();
	}

	@Override
	public String getItemCode() {
		return getCustomerBusinessTypeCode();
	}

	@Override
	public String getItemName() {
		return getCustomerBusinessTypeName();
	}

	@Override
	public String getExternalItemCode() {
		return getExternalCustomerBusinessTypeCode();
	}

	/**
	 * @return the customerBusinessTypeId
	 */
	public BCcDataId getCustomerBusinessTypeId() {
		return customerBusinessTypeId;
	}

	/**
	 * @return the customerBusinessTypeCode
	 */
	public String getCustomerBusinessTypeCode() {
		return customerBusinessTypeCode;
	}

	/**
	 * @return the customerBusinessTypeName
	 */
	public String getCustomerBusinessTypeName() {
		return customerBusinessTypeName;
	}

	/**
	 * @return the customerCareType
	 */
	public BCnCustomerCareType getCustomerCareType() {
		return customerCareType;
	}

	/**
	 * @return the isInternational
	 */
	public boolean isInternational() {
		return isInternational;
	}

	/**
	 * @return the leaser
	 */
	public boolean isLeaser() {
		return isLeaser;
	}

	/**
	 * @return the externalCustomerBusinessTypeCode
	 */
	public String getExternalCustomerBusinessTypeCode() {
		return externalCustomerBusinessTypeCode;
	}

}
