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
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBusinessCustomerNumberSequenceEO}
 * </p>
 * <p>
 * Description: Business customer number sequence EO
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
@Table(name = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcBusinessCustomerNumberSequenceEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ID_NULLABLE, unique = true)
	private BCcDataId businessCustomerNumberSequenceId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
	@Nullable(BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.NEXT_CUSTOMER_BUSINESS_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.NEXT_CUSTOMER_BUSINESS_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.NEXT_CUSTOMER_BUSINESS_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.NEXT_CUSTOMER_BUSINESS_NUMBER_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_BUSINESS_NUMBER_SEQUENCE_ENTITY.NEXT_CUSTOMER_BUSINESS_NUMBER_LENGTH)
	private String nextBusinessCustomerNumber;

	/**
	 * Constructs {@link BCcBusinessCustomerNumberSequenceEO}
	 */
	public BCcBusinessCustomerNumberSequenceEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getBusinessCustomerNumberSequenceId();
	}

	/**
	 * @return the businessCustomerNumberSequenceId
	 */
	public BCcDataId getBusinessCustomerNumberSequenceId() {
		return businessCustomerNumberSequenceId;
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
	 * @return the nextBusinessCustomerNumber
	 */
	public String getNextBusinessCustomerNumber() {
		return nextBusinessCustomerNumber;
	}

	/**
	 * @param aNextBusinessCustomerNumber the nextBusinessCustomerNumber to set
	 */
	public void setNextBusinessCustomerNumber(String aNextBusinessCustomerNumber) {
		nextBusinessCustomerNumber = aNextBusinessCustomerNumber;
	}

}
