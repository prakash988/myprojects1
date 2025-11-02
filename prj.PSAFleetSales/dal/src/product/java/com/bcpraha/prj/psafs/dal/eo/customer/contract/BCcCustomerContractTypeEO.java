package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.util.ArrayList;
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
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractBonusTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractTypeEO}
 * </p>
 * <p>
 * Description: Customer contract type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 131 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractTypeEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId customerContractTypeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_GROUP_ID_NULLABLE)
	private BCcCustomerContractTypeGroupEO customerContractTypeGroup;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_CODE_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_CODE_LENGTH)
	private String customerContractTypeCode;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_NAME_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_TYPE_NAME_LENGTH)
	private String customerContractTypeName;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_USAGE_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_USAGE_TYPE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_USAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_USAGE_TYPE_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_USAGE_TYPE_LENGTH)
	private String customerContractUsageType;

	@Type(type = BCcCustomerContractBonusTypeEnumUserType.PATH)
	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_BONUS_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_BONUS_TYPE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_BONUS_TYPE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_BONUS_TYPE_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.CONTRACT_BONUS_TYPE_LENGTH)
	private BCnCustomerContractBonusType customerContractBonusType;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.FOR_MANDANT_CUSTOMER_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.FOR_MANDANT_CUSTOMER_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.FOR_MANDANT_CUSTOMER_NULLABLE)
	private boolean forMandantCustomer;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.FOR_NON_MANDANT_CUSTOMER_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.FOR_NON_MANDANT_CUSTOMER_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.FOR_NON_MANDANT_CUSTOMER_NULLABLE)
	private boolean forNonMandantCustomer;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.ACTION_CODE_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.ACTION_CODE_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.ACTION_CODE_SUPPORTED_NULLABLE)
	private boolean actionCodeSupported;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.ACTION_BONUS_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.ACTION_BONUS_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.ACTION_BONUS_SUPPORTED_NULLABLE)
	private boolean actionBonusSupported;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.NEW_CUSTOMER_CONTRACT_MINIMAL_CUSTOMER_TOTAL_VEHICLE_COUNT_NULLABLE)
	private Integer newCustomerContractMinimalCustomerTotalVehicleCount;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_NOT_USED_CAR_MODELS_ALLOWED_PER_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_NOT_USED_CAR_MODELS_ALLOWED_PER_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_NOT_USED_CAR_MODELS_ALLOWED_PER_DEFAULT_NULLABLE)
	private boolean isNotUsedCarModelsAllowedPerDefault;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_CAR_COUNT_REQUIRED_PER_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_CAR_COUNT_REQUIRED_PER_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_CAR_COUNT_REQUIRED_PER_DEFAULT_NULLABLE)
	private boolean isCarCountRequiredPerDefault;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_DEFAULT_DISCOUNT_RECOMMENDED_PER_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_DEFAULT_DISCOUNT_RECOMMENDED_PER_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_DEFAULT_DISCOUNT_RECOMMENDED_PER_DEFAULT_NULLABLE)
	private boolean isDefaultDiscountRecommendedPerDefault;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_SAME_DEALER_NUMBER_FOR_CUSTOMER_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_SAME_DEALER_NUMBER_FOR_CUSTOMER_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_SAME_DEALER_NUMBER_FOR_CUSTOMER_SUPPORTED_NULLABLE)
	private boolean isSameDealerNumberForCustomerSupported;

	@Nullable(BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_SAME_CONTRACT_CONDITIONS_FOR_CONTRACT_SUPPORTED_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_SAME_CONTRACT_CONDITIONS_FOR_CONTRACT_SUPPORTED_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_TYPE_ENTITY.IS_SAME_CONTRACT_CONDITIONS_FOR_CONTRACT_SUPPORTED_NULLABLE)
	private boolean isSameContractConditionsForContractSupported;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_USER_ROLE_EO.CUSTOMER_CONTRACT_TYPE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final List<BCcCustomerContractTypeUserRoleEO> customerContractTypeUserRoleCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_REPORT_EO.CUSTOMER_CONTRACT_TYPE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final List<BCcCustomerContractTypeReportEO> customerContractTypeReportCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_WORKFLOW_EO.CUSTOMER_CONTRACT_TYPE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final List<BCcCustomerContractTypeWorkflowEO> customerContractTypeWorkflowCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerContractTypeEO}
	 */
	public BCcCustomerContractTypeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerContractTypeId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCustomerContractTypeId();
	}

	@Override
	public String getItemCode() {
		return getCustomerContractTypeCode();
	}

	@Override
	public String getItemName() {
		return getCustomerContractTypeName();
	}

	/**
	 * @return the customerContractTypeId
	 */
	public BCcDataId getCustomerContractTypeId() {
		return customerContractTypeId;
	}

	/**
	 * @return the customerContractTypeGroup
	 */
	public BCcCustomerContractTypeGroupEO getCustomerContractTypeGroup() {
		return customerContractTypeGroup;
	}

	/**
	 * @param aCustomerContractTypeGroup the customerContractTypeGroup to set
	 */
	public void setCustomerContractTypeGroup(BCcCustomerContractTypeGroupEO aCustomerContractTypeGroup) {
		customerContractTypeGroup = aCustomerContractTypeGroup;
	}

	/**
	 * @return the customerContractTypeCode
	 */
	public String getCustomerContractTypeCode() {
		return customerContractTypeCode;
	}

	/**
	 * @param aCustomerContractTypeCode the customerContractTypeCode to set
	 */
	public void setCustomerContractTypeCode(String aCustomerContractTypeCode) {
		customerContractTypeCode = aCustomerContractTypeCode;
	}

	/**
	 * @return the customerContractTypeName
	 */
	public String getCustomerContractTypeName() {
		return customerContractTypeName;
	}

	/**
	 * @param aCustomerContractTypeName the customerContractTypeName to set
	 */
	public void setCustomerContractTypeName(String aCustomerContractTypeName) {
		customerContractTypeName = aCustomerContractTypeName;
	}

	/**
	 * @return the customerContractUsageType
	 */
	public String getCustomerContractUsageType() {
		return customerContractUsageType;
	}

	/**
	 * @param aCustomerContractUsageType the customerContractUsageType to set
	 */
	public void setCustomerContractUsageType(String aCustomerContractUsageType) {
		customerContractUsageType = aCustomerContractUsageType;
	}

	/**
	 * @return the customerContractBonusType
	 */
	public BCnCustomerContractBonusType getCustomerContractBonusType() {
		return customerContractBonusType;
	}

	/**
	 * @param aCustomerContractBonusType the customerContractBonusType to set
	 */
	public void setCustomerContractBonusType(BCnCustomerContractBonusType aCustomerContractBonusType) {
		customerContractBonusType = aCustomerContractBonusType;
	}

	/**
	 * @return the forMandantCustomer
	 */
	public boolean isForMandantCustomer() {
		return forMandantCustomer;
	}

	/**
	 * @param aForMandantCustomer the forMandantCustomer to set
	 */
	public void setForMandantCustomer(boolean aForMandantCustomer) {
		forMandantCustomer = aForMandantCustomer;
	}

	/**
	 * @return the forNonMandantCustomer
	 */
	public boolean isForNonMandantCustomer() {
		return forNonMandantCustomer;
	}

	/**
	 * @param aForNonMandantCustomer the forNonMandantCustomer to set
	 */
	public void setForNonMandantCustomer(boolean aForNonMandantCustomer) {
		forNonMandantCustomer = aForNonMandantCustomer;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the actionCodeSupported
	 */
	public boolean isActionCodeSupported() {
		return actionCodeSupported;
	}

	/**
	 * @param aActionCodeSupported the actionCodeSupported to set
	 */
	public void setActionCodeSupported(boolean aActionCodeSupported) {
		actionCodeSupported = aActionCodeSupported;
	}

	/**
	 * @return the actionBonusSupported
	 */
	public boolean isActionBonusSupported() {
		return actionBonusSupported;
	}

	/**
	 * @param aActionBonusSupported the actionBonusSupported to set
	 */
	public void setActionBonusSupported(boolean aActionBonusSupported) {
		actionBonusSupported = aActionBonusSupported;
	}

	/**
	 * @return the not used car models allowed per default flag
	 */
	public boolean isNotUsedCarModelsAllowedPerDefault() {
		return isNotUsedCarModelsAllowedPerDefault;
	}

	/**
	 * @param aNotUsedCarModelsAllowedPerDefault the not used car models allowed per default flag
	 */
	public void setNotUsedCarModelsAllowedPerDefault(boolean aNotUsedCarModelsAllowedPerDefault) {
		isNotUsedCarModelsAllowedPerDefault = aNotUsedCarModelsAllowedPerDefault;
	}

	/**
	 * @return the car count required per default flag
	 */
	public boolean isCarCountRequiredPerDefault() {
		return isCarCountRequiredPerDefault;
	}

	/**
	 * @param aCarCountRequiredPerDefault the car count required per default flag
	 */
	public void setCarCountRequiredPerDefault(boolean aCarCountRequiredPerDefault) {
		isCarCountRequiredPerDefault = aCarCountRequiredPerDefault;
	}

	/**
	 * @return the default discount recommended per default flag
	 */
	public boolean isDefaultDiscountRecommendedPerDefault() {
		return isDefaultDiscountRecommendedPerDefault;
	}

	/**
	 * @param aDefaultDiscountRecommendedPerDefault the default discount recommended per default flag
	 */
	public void setDefaultDiscountRecommendedPerDefault(boolean aDefaultDiscountRecommendedPerDefault) {
		isDefaultDiscountRecommendedPerDefault = aDefaultDiscountRecommendedPerDefault;
	}

	/**
	 * @return the same dealer number for customer supported flag
	 */
	public boolean isSameDealerNumberForCustomerSupported() {
		return isSameDealerNumberForCustomerSupported;
	}

	/**
	 * @param aSameDealerNumberForCustomerSupported the same dealer number for customer supported flag
	 */
	public void setSameDealerNumberForCustomerSupported(boolean aSameDealerNumberForCustomerSupported) {
		isSameDealerNumberForCustomerSupported = aSameDealerNumberForCustomerSupported;
	}

	/**
	 * @return the sameContractConditionsForContractSupported
	 */
	public boolean isSameContractConditionsForContractSupported() {
		return isSameContractConditionsForContractSupported;
	}

	/**
	 * @param aSameContractConditionsForContractSupported the sameContractConditionsForContractSupported
	 */
	public void setSameContractConditionsForContractSupported(boolean aSameContractConditionsForContractSupported) {
		isSameContractConditionsForContractSupported = aSameContractConditionsForContractSupported;
	}

	/**
	 * @return the new customer contract minimal customer total vehicle count
	 */
	public Integer getNewCustomerContractMinimalCustomerTotalVehicleCount() {
		return newCustomerContractMinimalCustomerTotalVehicleCount;
	}

	/**
	 * @param aNewCustomerContractMinimalCustomerTotalVehicleCount the new customer contract minimal customer total vehicle count
	 */
	public void setNewCustomerContractMinimalCustomerTotalVehicleCount(Integer aNewCustomerContractMinimalCustomerTotalVehicleCount) {
		newCustomerContractMinimalCustomerTotalVehicleCount = aNewCustomerContractMinimalCustomerTotalVehicleCount;
	}

	/**
	 * @return the customerContractTypeUserRoleCollection
	 */
	public List<BCcCustomerContractTypeUserRoleEO> getCustomerContractTypeUserRoleCollection() {
		return customerContractTypeUserRoleCollection;
	}

	/**
	 * @return the customerContractTypeReportCollection
	 */
	public List<BCcCustomerContractTypeReportEO> getCustomerContractTypeReportCollection() {
		return customerContractTypeReportCollection;
	}

	/**
	 * @return the customerContractTypeWorkflowCollection
	 */
	public List<BCcCustomerContractTypeWorkflowEO> getCustomerContractTypeWorkflowCollection() {
		return customerContractTypeWorkflowCollection;
	}
}
