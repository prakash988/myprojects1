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
 * Title: {@link BCcExternalCustomerPersonEO}
 * </p>
 * <p>
 * Description: External customer person EO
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
@Table(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCustomerPersonEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_CUSTOMER_PERSON_ID_NULLABLE, unique = true)
	private BCcDataId externalCustomerPersonId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	private BCcCustomerPersonEO customerPerson;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_CUSTOMER_PERSON_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_CUSTOMER_PERSON_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_CUSTOMER_PERSON_IDENT_FIELD_NAME, nullable = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_CUSTOMER_PERSON_IDENT_NULLABLE, length = BCcgMetadata.ECU_EXTERNAL_CUSTOMER_PERSON_ENTITY.EXTERNAL_CUSTOMER_PERSON_IDENT_LENGTH)
	private String externalCustomerPersonIdent;

	/**
	 * Constructs {@link BCcExternalCustomerPersonEO}
	 */
	public BCcExternalCustomerPersonEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCustomerPersonId();
	}

	/**
	 * @return the externalCustomerPersonId
	 */
	public BCcDataId getExternalCustomerPersonId() {
		return externalCustomerPersonId;
	}

	/**
	 * @return the customerPerson
	 */
	public BCcCustomerPersonEO getCustomerPerson() {
		return customerPerson;
	}

	/**
	 * @param aCustomerPerson the customerPerson to set
	 */
	public void setCustomerPerson(BCcCustomerPersonEO aCustomerPerson) {
		customerPerson = aCustomerPerson;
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
	 * @return the externalCustomerPersonIdent
	 */
	public String getExternalCustomerPersonIdent() {
		return externalCustomerPersonIdent;
	}

	/**
	 * @param aExternalCustomerPersonIdent the externalCustomerPersonIdent to set
	 */
	public void setExternalCustomerPersonIdent(String aExternalCustomerPersonIdent) {
		externalCustomerPersonIdent = aExternalCustomerPersonIdent;
	}


}
