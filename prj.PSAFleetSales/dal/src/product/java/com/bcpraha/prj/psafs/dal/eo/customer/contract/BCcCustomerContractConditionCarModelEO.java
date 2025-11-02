package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.util.ArrayList;
import java.util.Collection;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionCarModelEO}
 * </p>
 * <p>
 * Description: Customer contract condition car model EO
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
@Table(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractConditionCarModelEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CONTRACT_CONDITION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CONTRACT_CONDITION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CONTRACT_CONDITION_CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId customerContractConditionCarModelId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CONTRACT_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CONTRACT_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CONTRACT_CONDITION_ID_NULLABLE)
	private BCcCustomerContractConditionEO customerContractCondition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CONTRACT_PERIOD_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CONTRACT_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CONTRACT_PERIOD_ID_NULLABLE)
	private BCcCustomerContractPeriodEO customerContractPeriod;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.ACTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.ACTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.ACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.ACTION_CODE_NULLABLE, length = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.ACTION_CODE_LENGTH)
	private String actionCode;

	@Nullable(BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_BONUS_EO.DEPENDENT_VALUE_FROM)
	private final Collection<BCcCustomerContractConditionCarModelBonusEO> customerContractConditionCarModelBonusCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerContractConditionCarModelEO}
	 */
	public BCcCustomerContractConditionCarModelEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerContractConditionCarModelId();
	}

	/**
	 * @return the customerContractConditionCarModelId
	 */
	public BCcDataId getCustomerContractConditionCarModelId() {
		return customerContractConditionCarModelId;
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
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel to set
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return the customerContractPeriod
	 */
	public BCcCustomerContractPeriodEO getCustomerContractPeriod() {
		return customerContractPeriod;
	}

	/**
	 * @param aCustomerContractPeriod the customerContractPeriod to set
	 */
	public void setCustomerContractPeriod(BCcCustomerContractPeriodEO aCustomerContractPeriod) {
		customerContractPeriod = aCustomerContractPeriod;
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
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the customerContractConditionCarModelBonusCollection
	 */
	public Collection<BCcCustomerContractConditionCarModelBonusEO> getCustomerContractConditionCarModelBonusCollection() {
		return customerContractConditionCarModelBonusCollection;
	}

}
