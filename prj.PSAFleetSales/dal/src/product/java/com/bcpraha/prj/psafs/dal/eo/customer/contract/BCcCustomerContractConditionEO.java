package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionEO}
 * </p>
 * <p>
 * Description: Customer contract condition EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 231 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractConditionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CONTRACT_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CONTRACT_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CONTRACT_CONDITION_ID_NULLABLE, unique = true)
	private BCcDataId customerContractConditionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CONTRACT_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CONTRACT_TYPE_ID_NULLABLE)
	private BCcCustomerContractTypeEO customerContractType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	private BCcCarModelSetEO carModelSet;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_NOT_USED_CAR_MODELS_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_NOT_USED_CAR_MODELS_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_NOT_USED_CAR_MODELS_ALLOWED_NULLABLE)
	private boolean isNotUsedCarModelsAllowed;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_CAR_COUNT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_CAR_COUNT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_CAR_COUNT_REQUIRED_NULLABLE)
	private boolean isCarCountRequired;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_DEFAULT_BONUS_SHOWN_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_DEFAULT_BONUS_SHOWN_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_DEFAULT_BONUS_SHOWN_NULLABLE)
	private boolean isDefaultBonusShown;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_DEFAULT_DISCOUNT_RECOMMENDED_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_DEFAULT_DISCOUNT_RECOMMENDED_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.IS_DEFAULT_DISCOUNT_RECOMMENDED_NULLABLE)
	private boolean isDefaultDiscountRecommended;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.RECOMMENDED_MAXIMAL_CAR_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.RECOMMENDED_MAXIMAL_CAR_COUNT_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.RECOMMENDED_MAXIMAL_CAR_COUNT_NULLABLE)
	private Integer recommendedMaximalCarCount;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CUSTOMER_CONTRACT_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.SORT_ORDER)
	private final List<BCcCustomerContractConditionCarModelEO> customerContractConditionCarModelCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_VOLUME_BONUS_EO.CUSTOMER_CONTRACT_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_VOLUME_BONUS_EO.VOLUME_FROM)
	private final List<BCcCustomerContractConditionVolumeBonusEO> customerContractConditionVolumeBonusCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_SPECIAL_BONUS_EO.CUSTOMER_CONTRACT_CONDITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_SPECIAL_BONUS_EO.CUSTOMER_CONTRACT_CONDITION_SPECIAL_BONUS_ID)
	private final List<BCcCustomerContractConditionSpecialBonusEO> customerContractConditionSpecialBonusCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerContractConditionEO}
	 */
	public BCcCustomerContractConditionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerContractConditionId();
	}

	/**
	 * @return the customerContractConditionId
	 */
	public BCcDataId getCustomerContractConditionId() {
		return customerContractConditionId;
	}

	/**
	 * @return the customerContractType
	 */
	public BCcCustomerContractTypeEO getCustomerContractType() {
		return customerContractType;
	}

	/**
	 * @param aCustomerContractType the customerContractType to set
	 */
	public void setCustomerContractType(BCcCustomerContractTypeEO aCustomerContractType) {
		customerContractType = aCustomerContractType;
	}

	/**
	 * @return the car model set
	 */
	public BCcCarModelSetEO getCarModelSet() {
		return carModelSet;
	}

	/**
	 * @param aCarModelSet the car model set
	 */
	public void setCarModelSet(BCcCarModelSetEO aCarModelSet) {
		carModelSet = aCarModelSet;
	}

	/**
	 * @return the document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}

	/**
	 * @param aDocument the document
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince to set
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
	 * @param aValidUntil the validUntil to set
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the flag for "not used car models allowed"
	 */
	public boolean isNotUsedCarModelsAllowed() {
		return isNotUsedCarModelsAllowed;
	}

	/**
	 * @param aNotUsedCarModelsAllowed the flag for "not used car models allowed"
	 */
	public void setNotUsedCarModelsAllowed(boolean aNotUsedCarModelsAllowed) {
		isNotUsedCarModelsAllowed = aNotUsedCarModelsAllowed;
	}

	/**
	 * @return the isCarCountRequired
	 */
	public boolean isCarCountRequired() {
		return isCarCountRequired;
	}

	/**
	 * @param aIsCarCountRequired the isCarCountRequired to set
	 */
	public void setCarCountRequired(boolean aIsCarCountRequired) {
		isCarCountRequired = aIsCarCountRequired;
	}

	/**
	 * @return the isDefaultBonusShown
	 */
	public boolean isDefaultBonusShown() {
		return isDefaultBonusShown;
	}

	/**
	 * @param aIsDefaultBonusShown the isDefaultBonusShown to set
	 */
	public void setDefaultBonusShown(boolean aIsDefaultBonusShown) {
		isDefaultBonusShown = aIsDefaultBonusShown;
	}

	/**
	 * @return the default discount recommended flag
	 */
	public boolean isDefaultDiscountRecommended() {
		return isDefaultDiscountRecommended;
	}

	/**
	 * @param aDefaultDiscountRecommended the default discount recommended flag
	 */
	public void setDefaultDiscountRecommended(boolean aDefaultDiscountRecommended) {
		isDefaultDiscountRecommended = aDefaultDiscountRecommended;
	}

	/**
	 * @return the recommendedMaximalCarCount
	 */
	public Integer getRecommendedMaximalCarCount() {
		return recommendedMaximalCarCount;
	}

	/**
	 * @param aRecommendedMaximalCarCount the recommendedMaximalCarCount to set
	 */
	public void setRecommendedMaximalCarCount(Integer aRecommendedMaximalCarCount) {
		recommendedMaximalCarCount = aRecommendedMaximalCarCount;
	}

	/**
	 * @return the customerContractConditionCarModelCollection
	 */
	public List<BCcCustomerContractConditionCarModelEO> getCustomerContractConditionCarModelCollection() {
		return customerContractConditionCarModelCollection;
	}

	/**
	 * @return the customerContractConditionVolumeBonusCollection
	 */
	public List<BCcCustomerContractConditionVolumeBonusEO> getCustomerContractConditionVolumeBonusCollection() {
		return customerContractConditionVolumeBonusCollection;
	}

	/**
	 * @return the customerContractConditionSpecialBonusCollection
	 */
	public List<BCcCustomerContractConditionSpecialBonusEO> getCustomerContractConditionSpecialBonusCollection() {
		return customerContractConditionSpecialBonusCollection;
	}

}
