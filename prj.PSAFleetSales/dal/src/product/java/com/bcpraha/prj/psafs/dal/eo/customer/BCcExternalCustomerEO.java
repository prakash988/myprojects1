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
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCustomerEO}
 * </p>
 * <p>
 * Description: External customer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev: 158 $
 */

@Entity
@Table(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCustomerEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_ID_NULLABLE, unique = true)
	private BCcDataId externalCustomerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_IDENT_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_IDENT_NULLABLE, length = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.EXTERNAL_CUSTOMER_IDENT_LENGTH)
	private String externalCustomerIdent;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_NULLABLE, length = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_ENTITY.BUSINESS_CUSTOMER_NUMBER_LENGTH)
	private String businessCustomerNumber;
	
	/**
	 * Constructs {@link BCcExternalCustomerEO}
	 */
	public BCcExternalCustomerEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCustomerId();
	}

	/**
	 * @return the externalCustomerId
	 */
	public BCcDataId getExternalCustomerId() {
		return externalCustomerId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the externalSystem
	 */
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	/**
	 * @param aExternalSystem the externalSystem to set
	 */
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
	}

	/**
	 * @return the externalCustomerIdent
	 */
	public String getExternalCustomerIdent() {
		return externalCustomerIdent;
	}

	/**
	 * @param aExternalCustomerIdent the externalCustomerIdent to set
	 */
	public void setExternalCustomerIdent(String aExternalCustomerIdent) {
		externalCustomerIdent = aExternalCustomerIdent;
	}

	/**
	 * @return the businessCustomerNumber
	 */
	public String getBusinessCustomerNumber() {
		return businessCustomerNumber;
	}

	/**
	 * @param aBusinessCustomerNumber the businessCustomerNumber to set
	 */
	public void setBusinessCustomerNumber(String aBusinessCustomerNumber) {
		businessCustomerNumber = aBusinessCustomerNumber;
	}


}
