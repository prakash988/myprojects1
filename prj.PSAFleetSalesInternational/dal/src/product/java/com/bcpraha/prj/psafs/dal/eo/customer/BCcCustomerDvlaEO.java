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
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerDvlaEO}
 * </p>
 * <p>
 * Description: Customer DVLA EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29.11.2021 14:37
 */
@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerDvlaEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.CUSTOMER_DVLA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.CUSTOMER_DVLA_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.CUSTOMER_DVLA_ID_NULLABLE, unique = true)
	private BCcDataId customerDvlaId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.DVLA_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.DVLA_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.DVLA_CODE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.DVLA_CODE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_DVLA_ENTITY.DVLA_CODE_LENGTH)
	private String dvlaCode;

	/**
	 * Constructs {@link BCcCustomerDvlaEO}
	 */
	public BCcCustomerDvlaEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerDvlaId();
	}

	/**
	 * @return the customer DVLA ID
	 */
	public BCcDataId getCustomerDvlaId() {
		return customerDvlaId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the DVLA Code
	 */
	public String getDvlaCode() {
		return dvlaCode;
	}

	/**
	 * @param aDvlaCode the DVLA Code
	 */
	public void setDvlaCode(String aDvlaCode) {
		dvlaCode = aDvlaCode;
	}
}
