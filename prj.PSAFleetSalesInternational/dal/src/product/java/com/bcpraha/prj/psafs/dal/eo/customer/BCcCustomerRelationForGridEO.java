package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcDataLifecycleStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerCareTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationKindEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerRelationForGridEO}
 * </p>
 * <p>
 * Description: Customer relation for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2022 17:40:58
 */

@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerRelationForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.CUSTOMER_RELATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.CUSTOMER_RELATION_ID_FIELD_NAME, unique = true)
	private BCcDataId customerRelationId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.MASTER_CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId masterCustomerId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.SLAVE_CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId slaveCustomerId;

	@Type(type = BCcCustomerRelationKindEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.CUSTOMER_RELATION_KIND_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerRelationKind customerRelationKind;

	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerLegalName;

	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.CUSTOMER_RRDI_NUMBERS_FIELD_NAME, insertable = false, updatable = false)
	private String customerRrdiNumbers;

	@Type(type = BCcCustomerCareTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.CUSTOMER_CARE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerCareType customerCareType;

	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.IS_LEASER_FIELD_NAME, insertable = false, updatable = false)
	private boolean isLeaser;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcDataLifecycleStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_RELATION_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDataLifecycleState state;

	/**
	 * Constructs {@link BCcCustomerRelationForGridEO}
	 */
	public BCcCustomerRelationForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerRelationId();
	}

	/**
	 * @return the customerRelationId
	 */
	public BCcDataId getCustomerRelationId() {
		return customerRelationId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the masterCustomerId
	 */
	public BCcDataId getMasterCustomerId() {
		return masterCustomerId;
	}

	/**
	 * @return the slaveCustomerId
	 */
	public BCcDataId getSlaveCustomerId() {
		return slaveCustomerId;
	}

	/**
	 * @return the customerRelationKind
	 */
	public BCnCustomerRelationKind getCustomerRelationKind() {
		return customerRelationKind;
	}

	/**
	 * @return the customerCode
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @return the customerNationalIdent
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @return the customerLegalName
	 */
	public String getCustomerLegalName() {
		return customerLegalName;
	}

	/**
	 * @return the customerRrdiNumbers
	 */
	public String getCustomerRrdiNumbers() {
		return customerRrdiNumbers;
	}

	/**
	 * @return the customerCareType
	 */
	public BCnCustomerCareType getCustomerCareType() {
		return customerCareType;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * @return the leaser
	 */
	public boolean isLeaser() {
		return isLeaser;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the state
	 */
	public BCnDataLifecycleState getState() {
		return state;
	}
}
