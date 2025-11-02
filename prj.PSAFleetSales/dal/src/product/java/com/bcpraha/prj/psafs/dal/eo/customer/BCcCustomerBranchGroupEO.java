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
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerBranchGroupEO}
 * </p>
 * <p>
 * Description: Customer branch group EO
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
 * @version $Rev: 133 $
 */

@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerBranchGroupEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId customerBranchGroupId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
	@Nullable(BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_CODE_LENGTH)
	private String customerBranchGroupCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_NAME_LENGTH)
	private String customerBranchGroupName;

	/**
	 * Constructs {@link BCcCustomerBranchGroupEO}
	 */
	public BCcCustomerBranchGroupEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerBranchGroupId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerBranchGroupId();
	}
	
	@Override
	public String getItemCode() {
		return getCustomerBranchGroupCode();
	}

	@Override
	public String getItemName() {
		return getCustomerBranchGroupName();
	}

	/**
	 * @return the customerBranchGroupId
	 */
	public BCcDataId getCustomerBranchGroupId() {
		return customerBranchGroupId;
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
	 * @return the customerBranchGroupCode
	 */
	public String getCustomerBranchGroupCode() {
		return customerBranchGroupCode;
	}
	
	/**
	 * @param aCustomerBranchGroupCode the customerBranchGroupCode to set
	 */
	public void setCustomerBranchGroupCode(String aCustomerBranchGroupCode) {
		customerBranchGroupCode = aCustomerBranchGroupCode;
	}

	
	/**
	 * @return the customerBranchGroupName
	 */
	public String getCustomerBranchGroupName() {
		return customerBranchGroupName;
	}

	
	/**
	 * @param aCustomerBranchGroupName the customerBranchGroupName to set
	 */
	public void setCustomerBranchGroupName(String aCustomerBranchGroupName) {
		customerBranchGroupName = aCustomerBranchGroupName;
	}


}
