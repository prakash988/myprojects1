package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerCareTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerBusinessTypeConversionEO}
 * </p>
 * <p>
 * Description: Customer business type conversion EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2021 9:29
 */
@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerBusinessTypeConversionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.CUSTOMER_BUSINESS_TYPE_CONVERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.CUSTOMER_BUSINESS_TYPE_CONVERSION_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.CUSTOMER_BUSINESS_TYPE_CONVERSION_ID_NULLABLE, unique = true)
	private BCcDataId customerBusinessTypeConversionId;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SOURCE_CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SOURCE_CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SOURCE_CUSTOMER_BUSINESS_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SOURCE_CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	private BCcCustomerBusinessTypeEO sourceCustomerBusinessType;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SOURCE_CUSTOMER_CARE_TYPE_NULLABLE)
	@Type(type = BCcCustomerCareTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SOURCE_CUSTOMER_CARE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SOURCE_CUSTOMER_CARE_TYPE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.SOURCE_CUSTOMER_CARE_TYPE_LENGTH)
	private BCnCustomerCareType sourceCustomerCareType;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.TARGET_CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.TARGET_CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.TARGET_CUSTOMER_BUSINESS_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.TARGET_CUSTOMER_BUSINESS_TYPE_ID_NULLABLE)
	private BCcCustomerBusinessTypeEO targetCustomerBusinessType;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.TARGET_CUSTOMER_CARE_TYPE_NULLABLE)
	@Type(type = BCcCustomerCareTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.TARGET_CUSTOMER_CARE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.TARGET_CUSTOMER_CARE_TYPE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BUSINESS_TYPE_CONVERSION_ENTITY.TARGET_CUSTOMER_CARE_TYPE_LENGTH)
	private BCnCustomerCareType targetCustomerCareType;

	/**
	 * {@link BCcCustomerBusinessTypeConversionEO}
	 */
	public BCcCustomerBusinessTypeConversionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerBusinessTypeConversionId();
	}

	/**
	 * Gets customer business type conversion id.
	 *
	 * @return the customer business type conversion id
	 */
	public BCcDataId getCustomerBusinessTypeConversionId() {
		return customerBusinessTypeConversionId;
	}

	/**
	 * Gets source customer business type.
	 *
	 * @return the source customer business type
	 */
	public BCcCustomerBusinessTypeEO getSourceCustomerBusinessType() {
		return sourceCustomerBusinessType;
	}

	/**
	 * Sets source customer business type.
	 *
	 * @param aSourceCustomerBusinessType the source customer business type
	 */
	public void setSourceCustomerBusinessType(BCcCustomerBusinessTypeEO aSourceCustomerBusinessType) {
		sourceCustomerBusinessType = aSourceCustomerBusinessType;
	}

	/**
	 * Gets source customer care type.
	 *
	 * @return the source customer care type
	 */
	public BCnCustomerCareType getSourceCustomerCareType() {
		return sourceCustomerCareType;
	}

	/**
	 * Sets source customer care type.
	 *
	 * @param aSourceCustomerCareType the source customer care type
	 */
	public void setSourceCustomerCareType(BCnCustomerCareType aSourceCustomerCareType) {
		sourceCustomerCareType = aSourceCustomerCareType;
	}

	/**
	 * Gets target customer business type.
	 *
	 * @return the target customer business type
	 */
	public BCcCustomerBusinessTypeEO getTargetCustomerBusinessType() {
		return targetCustomerBusinessType;
	}

	/**
	 * Sets target customer business type.
	 *
	 * @param aTargetCustomerBusinessType the target customer business type
	 */
	public void setTargetCustomerBusinessType(BCcCustomerBusinessTypeEO aTargetCustomerBusinessType) {
		targetCustomerBusinessType = aTargetCustomerBusinessType;
	}

	/**
	 * Gets target customer care type.
	 *
	 * @return the target customer care type
	 */
	public BCnCustomerCareType getTargetCustomerCareType() {
		return targetCustomerCareType;
	}

	/**
	 * Sets target customer care type.
	 *
	 * @param aTargetCustomerCareType the target customer care type
	 */
	public void setTargetCustomerCareType(BCnCustomerCareType aTargetCustomerCareType) {
		targetCustomerCareType = aTargetCustomerCareType;
	}
}
