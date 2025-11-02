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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerCareTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiExternalLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerClassificationEO}
 * </p>
 * <p>
 * Description: Customer classification EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerClassificationEO extends BCcCommonPersistentEO implements BCiExternalLibraryItemEO, BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE, unique = true)
	private BCcDataId customerClassificationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_CODE_LENGTH)
	private String customerClassificationCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_NAME_LENGTH)
	private String customerClassificationName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE)
	@Type(type = BCcCustomerCareTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CARE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CARE_TYPE_LENGTH)
	private BCnCustomerCareType customerCareType;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.EXTERNAL_CUSTOMER_CLASSIFICATION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.EXTERNAL_CUSTOMER_CLASSIFICATION_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.EXTERNAL_CUSTOMER_CLASSIFICATION_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.EXTERNAL_CUSTOMER_CLASSIFICATION_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.EXTERNAL_CUSTOMER_CLASSIFICATION_CODE_LENGTH)
	private String externalCustomerClassificationCode;

	/**
	 * Constructs {@link BCcCustomerClassificationEO}
	 */
	public BCcCustomerClassificationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerClassificationId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerClassificationId();
	}

	@Override
	public String getItemCode() {
		return getCustomerClassificationCode();
	}

	@Override
	public String getItemName() {
		return getCustomerClassificationName();
	}

	@Override
	public String getExternalItemCode() {
		return getExternalCustomerClassificationCode();
	}

	/**
	 * @return the customerClassificationId
	 */
	public BCcDataId getCustomerClassificationId() {
		return customerClassificationId;
	}

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @return the customerClassificationCode
	 */
	public String getCustomerClassificationCode() {
		return customerClassificationCode;
	}

	/**
	 * @return the customerClassificationName
	 */
	public String getCustomerClassificationName() {
		return customerClassificationName;
	}

	/**
	 * @return the customerCareType
	 */
	public BCnCustomerCareType getCustomerCareType() {
		return customerCareType;
	}

	/**
	 * @return the externalCustomerClassificationCode
	 */
	public String getExternalCustomerClassificationCode() {
		return externalCustomerClassificationCode;
	}
}
