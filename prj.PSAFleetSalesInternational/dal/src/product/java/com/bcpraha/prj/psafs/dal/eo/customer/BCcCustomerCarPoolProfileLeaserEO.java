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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCarPoolProfileLeaserEO}
 * </p>
 * <p>
 * Description: Customer car pool profile leaser EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 159 $
 * @date 13.12.2020 22:52:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerCarPoolProfileLeaserEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_CAR_POOL_PROFILE_LEASER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_CAR_POOL_PROFILE_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_CAR_POOL_PROFILE_LEASER_ID_NULLABLE, unique = true)
	private BCcDataId customerCarPoolProfileLeaserId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_CAR_POOL_PROFILE_ID_NULLABLE)
	private BCcCustomerCarPoolProfileEO customerCarPoolProfile;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	private BCcCustomerPersonEO customerPerson;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_CAR_POOL_PROFILE_LEASER_ENTITY.CAR_COUNT_NULLABLE)
	private Integer carCount;

	/**
	 * Constructs {@link BCcCustomerCarPoolProfileLeaserEO}
	 */
	public BCcCustomerCarPoolProfileLeaserEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerCarPoolProfileLeaserId();
	}

	/**
	 * @return the customerCarPoolProfileLeaserId
	 */
	public BCcDataId getCustomerCarPoolProfileLeaserId() {
		return customerCarPoolProfileLeaserId;
	}

	/**
	 * @return the customerCarPoolProfile
	 */
	public BCcCustomerCarPoolProfileEO getCustomerCarPoolProfile() {
		return customerCarPoolProfile;
	}

	/**
	 * @param aCustomerCarPoolProfile the customerCarPoolProfile
	 */
	public void setCustomerCarPoolProfile(BCcCustomerCarPoolProfileEO aCustomerCarPoolProfile) {
		customerCarPoolProfile = aCustomerCarPoolProfile;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the customerPerson
	 */
	public BCcCustomerPersonEO getCustomerPerson() {
		return customerPerson;
	}

	/**
	 * @param aCustomerPerson the customerPerson
	 */
	public void setCustomerPerson(BCcCustomerPersonEO aCustomerPerson) {
		customerPerson = aCustomerPerson;
	}

	/**
	 * @return the carCount
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @param aCarCount the carCount
	 */
	public void setCarCount(Integer aCarCount) {
		carCount = aCarCount;
	}

}
