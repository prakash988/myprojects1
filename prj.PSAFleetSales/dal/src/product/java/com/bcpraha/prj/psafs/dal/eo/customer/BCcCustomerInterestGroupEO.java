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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerInterestTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerInterestGroupEO}
 * </p>
 * <p>
 * Description: Customer interest group EO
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
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerInterestGroupEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId customerInterestGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_CODE_LENGTH)
	private String customerInterestGroupCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_GROUP_NAME_LENGTH)
	private String customerInterestGroupName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_TYPE_NULLABLE)
	@Type(type = BCcCustomerInterestTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_TYPE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_INTEREST_GROUP_ENTITY.CUSTOMER_INTEREST_TYPE_LENGTH)
	private BCnCustomerInterestType customerInterestType;

	/**
	 * Constructs {@link BCcCustomerInterestGroupEO}
	 */
	public BCcCustomerInterestGroupEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerInterestGroupId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerInterestGroupId();
	}

	@Override
	public String getItemCode() {
		return getCustomerInterestGroupCode();
	}

	@Override
	public String getItemName() {
		return getCustomerInterestGroupName();
	}

	/**
	 * @return the customerInterestGroupId
	 */
	public BCcDataId getCustomerInterestGroupId() {
		return customerInterestGroupId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}

	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * @return the customerInterestGroupCode
	 */
	public String getCustomerInterestGroupCode() {
		return customerInterestGroupCode;
	}

	/**
	 * @param aCustomerInterestGroupCode the customerInterestGroupCode to set
	 */
	public void setCustomerInterestGroupCode(String aCustomerInterestGroupCode) {
		customerInterestGroupCode = aCustomerInterestGroupCode;
	}

	/**
	 * @return the customerInterestGroupName
	 */
	public String getCustomerInterestGroupName() {
		return customerInterestGroupName;
	}

	/**
	 * @param aCustomerInterestGroupName the customerInterestGroupName to set
	 */
	public void setCustomerInterestGroupName(String aCustomerInterestGroupName) {
		customerInterestGroupName = aCustomerInterestGroupName;
	}

	/**
	 * @return the customerInterestType
	 */
	public BCnCustomerInterestType getCustomerInterestType() {
		return customerInterestType;
	}

	/**
	 * @param aCustomerInterestType the customerInterestType to set
	 */
	public void setCustomerInterestType(BCnCustomerInterestType aCustomerInterestType) {
		customerInterestType = aCustomerInterestType;
	}

}
