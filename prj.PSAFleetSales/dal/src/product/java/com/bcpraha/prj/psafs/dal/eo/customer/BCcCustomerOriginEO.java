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
 * Title: {@link BCcCustomerOriginEO}
 * </p>
 * <p>
 * Description: Customer origin EO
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
@Table(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerOriginEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE, unique = true)
	private BCcDataId customerOriginId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_GROUP_ID_NULLABLE)
	private BCcCustomerOriginGroupEO customerOriginGroup;
	
	@Nullable(BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_CODE_LENGTH)
	private String customerOriginCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_NAME_LENGTH)
	private String customerOriginName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.ACTIVE_NULLABLE)
	private boolean active;
	
	/**
	 * Constructs {@link BCcCustomerOriginEO}
	 */
	public BCcCustomerOriginEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerOriginId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerOriginId();
	}
	
	@Override
	public String getItemCode() {
		return getCustomerOriginCode();
	}

	@Override
	public String getItemName() {
		return getCustomerOriginName();
	}

	/**
	 * @return the customerOriginId
	 */
	public BCcDataId getCustomerOriginId() {
		return customerOriginId;
	}
	
	/**
	 * @return the customerOriginGroup
	 */
	public BCcCustomerOriginGroupEO getCustomerOriginGroup() {
		return customerOriginGroup;
	}
	
	/**
	 * @return the customerOriginCode
	 */
	public String getCustomerOriginCode() {
		return customerOriginCode;
	}
	
	/**
	 * @return the customerOriginName
	 */
	public String getCustomerOriginName() {
		return customerOriginName;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

}
