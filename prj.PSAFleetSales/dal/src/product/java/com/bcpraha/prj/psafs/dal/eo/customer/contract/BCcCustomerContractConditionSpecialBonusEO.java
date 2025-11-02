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
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionSpecialBonusEO}
 * </p>
 * <p>
 * Description: Customer contract condition special bonus EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 231 $
 * @date 21.12.2015 13:43:58
 */

@Entity
@Table(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractConditionSpecialBonusEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_SPECIAL_BONUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_SPECIAL_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_SPECIAL_BONUS_ID_NULLABLE, unique = true)
	private BCcDataId customerContractConditionSpecialBonusId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.CONTRACT_CONDITION_ID_NULLABLE)
	private BCcCustomerContractConditionEO customerContractCondition;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ACTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ACTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ACTION_CODE_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ACTION_CODE_LENGTH)
	private String actionCode;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ACTION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ACTION_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ACTION_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ACTION_NAME_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.ACTION_NAME_LENGTH)
	private String actionName;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_AVAILABLE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_AVAILABLE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_AVAILABLE_NULLABLE)
	private boolean isAvailable;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_APPLICABLE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_APPLICABLE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_APPLICABLE_NULLABLE)
	private boolean isApplicable;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.SPECIAL_BONUS_APPLICATION_COMMENT_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.SPECIAL_BONUS_APPLICATION_COMMENT_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.SPECIAL_BONUS_APPLICATION_COMMENT_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.SPECIAL_BONUS_APPLICATION_COMMENT_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.SPECIAL_BONUS_APPLICATION_COMMENT_LENGTH)
	private String specialBonusApplicationComment;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_READONLY_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_READONLY_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_READONLY_NULLABLE)
	private boolean isReadonly;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_BANK_PRODUCT_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_BANK_PRODUCT_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_SPECIAL_BONUS_ENTITY.IS_BANK_PRODUCT_NULLABLE)
	private boolean isBankProduct;

	/**
	 * Constructs {@link BCcCustomerContractConditionSpecialBonusEO}
	 */
	public BCcCustomerContractConditionSpecialBonusEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerContractConditionSpecialBonusId();
	}

	/**
	 * @return the customerContractConditionSpecialBonusId
	 */
	public BCcDataId getCustomerContractConditionSpecialBonusId() {
		return customerContractConditionSpecialBonusId;
	}

	/**
	 * @return the customerContractCondition
	 */
	public BCcCustomerContractConditionEO getCustomerContractCondition() {
		return customerContractCondition;
	}

	/**
	 * @param aCustomerContractCondition the customerContractCondition to set
	 */
	public void setCustomerContractCondition(BCcCustomerContractConditionEO aCustomerContractCondition) {
		customerContractCondition = aCustomerContractCondition;
	}

	/**
	 * @return the actionCode
	 */
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * @param aActionCode the actionCode to set
	 */
	public void setActionCode(String aActionCode) {
		actionCode = aActionCode;
	}

	/**
	 * @return the actionName
	 */
	public String getActionName() {
		return actionName;
	}

	/**
	 * @param aActionName the actionName to set
	 */
	public void setActionName(String aActionName) {
		actionName = aActionName;
	}

	/**
	 * @return the isAvailable
	 */
	public boolean isAvailable() {
		return isAvailable;
	}

	/**
	 * @param aIsAvailable the isAvailable to set
	 */
	public void setAvailable(boolean aIsAvailable) {
		isAvailable = aIsAvailable;
	}

	/**
	 * @return the isApplicable
	 */
	public boolean isApplicable() {
		return isApplicable;
	}

	/**
	 * @param aIsApplicable the isApplicable to set
	 */
	public void setApplicable(boolean aIsApplicable) {
		isApplicable = aIsApplicable;
	}

	/**
	 * @return the specialBonusApplicationComment
	 */
	public String getSpecialBonusApplicationComment() {
		return specialBonusApplicationComment;
	}

	/**
	 * @param aSpecialBonusApplicationComment the specialBonusApplicationComment to set
	 */
	public void setSpecialBonusApplicationComment(String aSpecialBonusApplicationComment) {
		specialBonusApplicationComment = aSpecialBonusApplicationComment;
	}

	/**
	 * @return the isReadonly
	 */
	public boolean isReadonly() {
		return isReadonly;
	}

	/**
	 * @param aIsReadonly the isReadonly to set
	 */
	public void setReadonly(boolean aIsReadonly) {
		isReadonly = aIsReadonly;
	}

	/**
	 * @return the bankProduct
	 */
	public boolean isBankProduct() {
		return isBankProduct;
	}

	/**
	 * @param aBankProduct the bankProduct
	 */
	public void setBankProduct(boolean aBankProduct) {
		isBankProduct = aBankProduct;
	}
}
