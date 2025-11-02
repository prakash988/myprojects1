package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerInterestTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCustomerInterestForGridEO}</p>
 * <p>Description: Customer interest for grid EO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 13.8.2014 15:54:58
 * @version $Rev: 1521 $
 *
 */

@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_INTEREST_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerInterestForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_INTEREST_FOR_GRID_ENTITY.CUSTOMER_INTEREST_ID_FIELD_NAME, unique = true)
	private BCcDataId customerInterestId;

	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_INTEREST_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_INTEREST_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.V_CUSTOMER_INTEREST_FOR_GRID_ENTITY.CUSTOMER_INTEREST_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerInterestGroupName;

	@Column(name = BCcgMetadata.V_CUSTOMER_INTEREST_FOR_GRID_ENTITY.CUSTOMER_INTEREST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerInterestName;
	
	@Type(type = BCcCustomerInterestTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_INTEREST_FOR_GRID_ENTITY.CUSTOMER_INTEREST_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerInterestType customerInterestType;
	
	@Column(name = BCcgMetadata.V_CUSTOMER_INTEREST_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME,  insertable = false, updatable = false)
	private boolean isActive;

	@Column(name = BCcgMetadata.V_CUSTOMER_INTEREST_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME,  insertable = false, updatable = false)
	private String createdByUserName;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_INTEREST_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME,  insertable = false, updatable = false)
	private Date createdAt;
	
	/**
	 * Constructs {@link BCcCustomerInterestForGridEO}
	 */
	public BCcCustomerInterestForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerInterestId();
	}

	/**
	 * @return the customerInterestId
	 */
	public BCcDataId getCustomerInterestId() {
		return customerInterestId;
	}
	
	/**
	 * @return the mandant
	 */
	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the customerInterestGroupName
	 */
	public String getCustomerInterestGroupName() {
		return customerInterestGroupName;
	}

	/**
	 * @return the customerInterestName
	 */
	public String getCustomerInterestName() {
		return customerInterestName;
	}

	/**
	 * @return the customerType
	 */
	public BCnCustomerInterestType getCustomerInterestType() {
		return customerInterestType;
	}

	/**
	 * @return the isActive
	 */
	public boolean isActive() {
		return isActive;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}


}
