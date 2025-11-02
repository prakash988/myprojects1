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
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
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
 * @version $Rev: 133 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerBranchGroupEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.CUSTOMER_BRANCH_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId customerBranchGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CUSTOMER_BRANCH_GROUP_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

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
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market to set
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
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
