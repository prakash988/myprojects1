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
 * Title: {@link BCcCustomerOriginGroupEO}
 * </p>
 * <p>
 * Description: Customer origin group EO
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
@Table(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerOriginGroupEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId customerOriginGroupId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
	@Nullable(BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_CODE_LENGTH)
	private String customerOriginGroupCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_ORIGIN_GROUP_NAME_LENGTH)
	private String customerOriginGroupName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.IS_DEALER_GROUP_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.IS_DEALER_GROUP_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.IS_DEALER_GROUP_NULLABLE)
	private boolean dealerGroup;
	
	/**
	 * Constructs {@link BCcCustomerOriginGroupEO}
	 */
	public BCcCustomerOriginGroupEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerOriginGroupId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerOriginGroupId();
	}
	
	@Override
	public String getItemCode() {
		return getCustomerOriginGroupCode();
	}

	@Override
	public String getItemName() {
		return getCustomerOriginGroupName();
	}

	/**
	 * @return the customerOriginGroupId
	 */
	public BCcDataId getCustomerOriginGroupId() {
		return customerOriginGroupId;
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
	 * @return the customerOriginGroupCode
	 */
	public String getCustomerOriginGroupCode() {
		return customerOriginGroupCode;
	}
	
	/**
	 * @param aCustomerOriginGroupCode the customerOriginGroupCode to set
	 */
	public void setCustomerOriginGroupCode(String aCustomerOriginGroupCode) {
		customerOriginGroupCode = aCustomerOriginGroupCode;
	}

	
	/**
	 * @return the customerOriginGroupName
	 */
	public String getCustomerOriginGroupName() {
		return customerOriginGroupName;
	}

	
	/**
	 * @param aCustomerOriginGroupName the customerOriginGroupName to set
	 */
	public void setCustomerOriginGroupName(String aCustomerOriginGroupName) {
		customerOriginGroupName = aCustomerOriginGroupName;
	}

	/**
	 * @return the dealerGroup
	 */
	public boolean isDealerGroup() {
		return dealerGroup;
	}

	/**
	 * @param aDealerGroup the dealerGroup to set
	 */
	public void setDealerGroup(boolean aDealerGroup) {
		dealerGroup = aDealerGroup;
	}

}
