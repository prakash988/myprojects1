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
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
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
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerClassificationEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.CUSTOMER_CLASSIFICATION_ID_NULLABLE, unique = true)
	private BCcDataId customerClassificationId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_CLASSIFICATION_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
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
	
	/**
	 * Constructs {@link BCcCustomerClassificationEO}
	 */
	public BCcCustomerClassificationEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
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

	/**
	 * @return the customerClassificationId
	 */
	public BCcDataId getCustomerClassificationId() {
		return customerClassificationId;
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
	 * @return the customerClassificationCode
	 */
	public String getCustomerClassificationCode() {
		return customerClassificationCode;
	}
	
	/**
	 * @param aCustomerClassificationCode the customerClassificationCode to set
	 */
	public void setCustomerClassificationCode(String aCustomerClassificationCode) {
		customerClassificationCode = aCustomerClassificationCode;
	}

	
	/**
	 * @return the customerClassificationName
	 */
	public String getCustomerClassificationName() {
		return customerClassificationName;
	}

	
	/**
	 * @param aCustomerClassificationName the customerClassificationName to set
	 */
	public void setCustomerClassificationName(String aCustomerClassificationName) {
		customerClassificationName = aCustomerClassificationName;
	}

	
	/**
	 * @return the customerCareType
	 */
	public BCnCustomerCareType getCustomerCareType() {
		return customerCareType;
	}
	
	/**
	 * @param aCustomerCareType the customerCareType to set
	 */
	public void setCustomerCareType(BCnCustomerCareType aCustomerCareType) {
		customerCareType = aCustomerCareType;
	}


}
