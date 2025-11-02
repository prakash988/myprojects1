package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationKindEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerRelationEO}
 * </p>
 * <p>
 * Description: Customer relation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 269 $
 * @date 3.3.2021 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerRelationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.CUSTOMER_RELATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.CUSTOMER_RELATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.CUSTOMER_RELATION_ID_NULLABLE, unique = true)
	private BCcDataId customerRelationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.MASTER_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.MASTER_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.MASTER_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO masterCustomer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.SLAVE_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.SLAVE_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.SLAVE_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO slaveCustomer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.CUSTOMER_RELATION_KIND_NULLABLE)
	@Type(type = BCcCustomerRelationKindEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.CUSTOMER_RELATION_KIND_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.CUSTOMER_RELATION_KIND_NULLABLE)
	private BCnCustomerRelationKind customerRelationKind;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RELATION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	/**
	 * Constructs {@link BCcCustomerRelationEO}
	 */
	public BCcCustomerRelationEO() {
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
	 * @return the masterCustomer
	 */
	public BCcCustomerEO getMasterCustomer() {
		return masterCustomer;
	}

	/**
	 * @param aMasterCustomer the masterCustomer
	 */
	public void setMasterCustomer(BCcCustomerEO aMasterCustomer) {
		masterCustomer = aMasterCustomer;
	}

	/**
	 * @return the slaveCustomer
	 */
	public BCcCustomerEO getSlaveCustomer() {
		return slaveCustomer;
	}

	/**
	 * @param aSlaveCustomer the slaveCustomer
	 */
	public void setSlaveCustomer(BCcCustomerEO aSlaveCustomer) {
		slaveCustomer = aSlaveCustomer;
	}

	/**
	 * @return the customerRelationKind
	 */
	public BCnCustomerRelationKind getCustomerRelationKind() {
		return customerRelationKind;
	}

	/**
	 * @param aCustomerRelationKind the customerRelationKind
	 */
	public void setCustomerRelationKind(BCnCustomerRelationKind aCustomerRelationKind) {
		customerRelationKind = aCustomerRelationKind;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}
}
