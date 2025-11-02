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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerMandantGroupEO}
 * </p>
 * <p>
 * Description: Customer mandant group EO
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
@Table(name = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerMandantGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.CUSTOMER_MANDANT_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.CUSTOMER_MANDANT_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.CUSTOMER_MANDANT_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId customerMandantGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.PEUGEOT_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.PEUGEOT_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.PEUGEOT_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO peugeotCustomer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.CITROEN_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.CITROEN_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.CITROEN_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO citroenCustomer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.DS_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.DS_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_MANDANT_GROUP_ENTITY.DS_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO dsCustomer;

	/**
	 * Constructs {@link BCcCustomerMandantGroupEO}
	 */
	public BCcCustomerMandantGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerMandantGroupId();
	}

	/**
	 * @return the customerMandantGroupId
	 */
	public BCcDataId getCustomerMandantGroupId() {
		return customerMandantGroupId;
	}

	/**
	 * @return the peugeotCustomer
	 */
	public BCcCustomerEO getPeugeotCustomer() {
		return peugeotCustomer;
	}

	/**
	 * @param aPeugeotCustomer the peugeotCustomer to set
	 */
	public void setPeugeotCustomer(BCcCustomerEO aPeugeotCustomer) {
		peugeotCustomer = aPeugeotCustomer;
	}

	/**
	 * @return the citroenCustomer
	 */
	public BCcCustomerEO getCitroenCustomer() {
		return citroenCustomer;
	}

	/**
	 * @param aCitroenCustomer the citroenCustomer to set
	 */
	public void setCitroenCustomer(BCcCustomerEO aCitroenCustomer) {
		citroenCustomer = aCitroenCustomer;
	}

	/**
	 * @return the dsCustomer
	 */
	public BCcCustomerEO getDsCustomer() {
		return dsCustomer;
	}

	/**
	 * @param aDsCustomer the dsCustomer to set
	 */
	public void setDsCustomer(BCcCustomerEO aDsCustomer) {
		dsCustomer = aDsCustomer;
	}

}
