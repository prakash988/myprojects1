package com.bcpraha.prj.psafs.dal.eo.customer.contract;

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
 * Title: {@link BCcCustomerContractTypeGroupEO}
 * </p>
 * <p>
 * Description: Customer contract type group EO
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
 * @version $Rev: 231 $
 */

@Entity
@Table(name = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractTypeGroupEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId customerContractTypeGroupId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_CODE_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_CODE_LENGTH)
	private String customerContractTypeGroupCode;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_NAME_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_TYPE_GROUP_ENTITY.CONTRACT_TYPE_GROUP_NAME_LENGTH)
	private String customerContractTypeGroupName;

	/**
	 * Constructs {@link BCcCustomerContractTypeGroupEO}
	 */
	public BCcCustomerContractTypeGroupEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerContractTypeGroupId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerContractTypeGroupId();
	}
	
	@Override
	public String getItemCode() {
		return getCustomerContractTypeGroupCode();
	}

	@Override
	public String getItemName() {
		return getCustomerContractTypeGroupName();
	}

	/**
	 * @return the customerContractTypeGroupId
	 */
	public BCcDataId getCustomerContractTypeGroupId() {
		return customerContractTypeGroupId;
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
	 * @return the customerContractTypeGroupCode
	 */
	public String getCustomerContractTypeGroupCode() {
		return customerContractTypeGroupCode;
	}
	
	/**
	 * @param aCustomerContractTypeGroupCode the customerContractTypeGroupCode to set
	 */
	public void setCustomerContractTypeGroupCode(String aCustomerContractTypeGroupCode) {
		customerContractTypeGroupCode = aCustomerContractTypeGroupCode;
	}

	
	/**
	 * @return the customerContractTypeGroupName
	 */
	public String getCustomerContractTypeGroupName() {
		return customerContractTypeGroupName;
	}

	
	/**
	 * @param aCustomerContractTypeGroupName the customerContractTypeGroupName to set
	 */
	public void setCustomerContractTypeGroupName(String aCustomerContractTypeGroupName) {
		customerContractTypeGroupName = aCustomerContractTypeGroupName;
	}


}
