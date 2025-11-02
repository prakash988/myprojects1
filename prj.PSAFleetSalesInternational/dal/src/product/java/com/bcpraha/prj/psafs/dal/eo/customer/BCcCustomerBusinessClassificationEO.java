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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiExternalLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerBusinessClassificationEO}
 * </p>
 * <p>
 * Description: customer business type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 11:30 PM
 */
@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerBusinessClassificationEO extends BCcCommonPersistentEO implements BCiExternalLibraryItemEO, BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_ID_NULLABLE, unique = true)
	private BCcDataId customerBusinessClassificationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_CODE_LENGTH)
	private String customerBusinessClassificationCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.CUSTOMER_BUSINESS_CLASSIFICATION_NAME_LENGTH)
	private String customerBusinessClassificationName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.EXTERNAL_CUSTOMER_BUSINESS_CLASSIFICATION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.EXTERNAL_CUSTOMER_BUSINESS_CLASSIFICATION_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.EXTERNAL_CUSTOMER_BUSINESS_CLASSIFICATION_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.EXTERNAL_CUSTOMER_BUSINESS_CLASSIFICATION_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BUSINESS_CLASSIFICATION_ENTITY.EXTERNAL_CUSTOMER_BUSINESS_CLASSIFICATION_CODE_LENGTH)
	private String externalCustomerBusinessClassificationCode;

	/**
	 * Constructs {@link BCcCustomerBusinessClassificationEO}
	 */
	public BCcCustomerBusinessClassificationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerBusinessClassificationId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerBusinessClassificationId();
	}

	@Override
	public String getItemCode() {
		return getCustomerBusinessClassificationCode();
	}

	@Override
	public String getItemName() {
		return getCustomerBusinessClassificationName();
	}

	@Override
	public String getExternalItemCode() {
		return getExternalItemCodeOrDefault();
	}

	/**
	 * @return the customerBusinessClassificationId
	 */
	public BCcDataId getCustomerBusinessClassificationId() {
		return customerBusinessClassificationId;
	}

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @return the customerBusinessClassificationCode
	 */
	public String getCustomerBusinessClassificationCode() {
		return customerBusinessClassificationCode;
	}

	/**
	 * @return the customerBusinessClassificationName
	 */
	public String getCustomerBusinessClassificationName() {
		return customerBusinessClassificationName;
	}

	/**
	 * @return the externalCustomerBusinessClassificationCode
	 */
	public String getExternalCustomerBusinessClassificationCode() {
		return externalCustomerBusinessClassificationCode;
	}

}
