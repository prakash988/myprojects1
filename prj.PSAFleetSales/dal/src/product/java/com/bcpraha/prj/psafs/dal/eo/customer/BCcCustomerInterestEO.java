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
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerInterestEO}
 * </p>
 * <p>
 * Description: Customer interest EO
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
@Table(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerInterestEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_NULLABLE, unique = true)
	private BCcDataId customerInterestId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_GROUP_ID_NULLABLE)
	private BCcCustomerInterestGroupEO customerInterestGroup;
	
	@Nullable(BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_CODE_LENGTH)
	private String customerInterestCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_NAME_LENGTH)
	private String customerInterestName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.ACTIVE_NULLABLE)
	private boolean active;
	
	/**
	 * Constructs {@link BCcCustomerInterestEO}
	 */
	public BCcCustomerInterestEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerInterestId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerInterestId();
	}
	
	@Override
	public String getItemCode() {
		return getCustomerInterestCode();
	}

	@Override
	public String getItemName() {
		return getCustomerInterestName();
	}

	/**
	 * @return the customerInterestId
	 */
	public BCcDataId getCustomerInterestId() {
		return customerInterestId;
	}
	
	/**
	 * @return the customerInterestGroup
	 */
	public BCcCustomerInterestGroupEO getCustomerInterestGroup() {
		return customerInterestGroup;
	}
	
	/**
	 * @param aCustomerInterestGroup the customerInterestGroup to set
	 */
	public void setCustomerInterestGroup(BCcCustomerInterestGroupEO aCustomerInterestGroup) {
		customerInterestGroup = aCustomerInterestGroup;
	}

	/**
	 * @return the customerInterestCode
	 */
	public String getCustomerInterestCode() {
		return customerInterestCode;
	}
	
	/**
	 * @param aCustomerInterestCode the customerInterestCode to set
	 */
	public void setCustomerInterestCode(String aCustomerInterestCode) {
		customerInterestCode = aCustomerInterestCode;
	}

	/**
	 * @return the customerInterestName
	 */
	public String getCustomerInterestName() {
		return customerInterestName;
	}

	/**
	 * @param aCustomerInterestName the customerInterestName to set
	 */
	public void setCustomerInterestName(String aCustomerInterestName) {
		customerInterestName = aCustomerInterestName;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}


}
