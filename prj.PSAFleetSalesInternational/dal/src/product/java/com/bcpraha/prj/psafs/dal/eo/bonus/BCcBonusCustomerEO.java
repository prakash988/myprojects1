package com.bcpraha.prj.psafs.dal.eo.bonus;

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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusCustomerEO}
 * </p>
 * <p>
 * Description: bonus customer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/27/2021 12:52 AM
 */
@Entity
@Table(name = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusCustomerEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.BONUS_CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.BONUS_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.BONUS_CUSTOMER_ID_NULLABLE, unique = true)
	private BCcDataId bonusCustomerId;

	@Nullable(BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.BONUS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.BONUS_ID_NULLABLE)
	private BCcBonusEO bonus;

	@Nullable(BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.IS_BONUS_RECIPIENT_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.IS_BONUS_RECIPIENT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_CUSTOMER_ENTITY.IS_BONUS_RECIPIENT_NULLABLE)
	private boolean isBonusRecipient;

	/**
	 * Constructs {@link BCcBonusCustomerEO}
	 */
	public BCcBonusCustomerEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBonusCustomerId();
	}

	/**
	 * @return bonus customer id
	 */
	public BCcDataId getBonusCustomerId() {
		return bonusCustomerId;
	}

	/**
	 * @return bonus
	 */
	public BCcBonusEO getBonus() {
		return bonus;
	}

	/**
	 * @param aBonus bonus
	 */
	public void setBonus(BCcBonusEO aBonus) {
		bonus = aBonus;
	}

	/**
	 * @return customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomerEO customer
	 */
	public void setCustomer(BCcCustomerEO aCustomerEO) {
		customer = aCustomerEO;
	}

	/**
	 * @return the bonusRecipient
	 */
	public boolean isBonusRecipient() {
		return isBonusRecipient;
	}

	/**
	 * @param aBonusRecipient the bonusRecipient
	 */
	public void setBonusRecipient(boolean aBonusRecipient) {
		isBonusRecipient = aBonusRecipient;
	}
}
