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
 * Title: {@link BCcCustomerBranchEO}
 * </p>
 * <p>
 * Description: Customer branch EO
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
@Table(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerBranchEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_ID_NULLABLE, unique = true)
	private BCcDataId customerBranchId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_GROUP_ID_NULLABLE)
	private BCcCustomerBranchGroupEO customerBranchGroup;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_CODE_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_CODE_LENGTH)
	private String customerBranchCode;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_NAME_NULLABLE, length = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.CUSTOMER_BRANCH_NAME_LENGTH)
	private String customerBranchName;

	@Nullable(BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	/**
	 * Constructs {@link BCcCustomerBranchEO}
	 */
	public BCcCustomerBranchEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerBranchId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerBranchId();
	}

	@Override
	public String getItemCode() {
		return getCustomerBranchCode();
	}

	@Override
	public String getItemName() {
		return getCustomerBranchName();
	}

	/**
	 * @return the customerBranchId
	 */
	public BCcDataId getCustomerBranchId() {
		return customerBranchId;
	}

	/**
	 * @return the customerBranchGroup
	 */
	public BCcCustomerBranchGroupEO getCustomerBranchGroup() {
		return customerBranchGroup;
	}

	/**
	 * @return the customerBranchCode
	 */
	public String getCustomerBranchCode() {
		return customerBranchCode;
	}

	/**
	 * @return the customerBranchName
	 */
	public String getCustomerBranchName() {
		return customerBranchName;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

}
