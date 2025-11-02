package com.bcpraha.prj.sdbp.dal.eo.budget.baseline;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetEO}
 * </p>
 * <p>
 * Description: Baseline budget EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.1.2021 17:42
 */

@Entity
@Table(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.SEQUENCE_NAME)
})
public class BCcBaselineBudgetEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_ID_NULLABLE, unique = true)
	private BCcDataId baselineBudgetId;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.PLANNING_YEAR_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	private BCcPlanningYearEO planningYear;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CC_STRUCTURE_ID_NULLABLE)
	private BCcCustomerCategoryStructureEO customerCategoryStructure;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	private BCcCarModelSetEO carModelSet;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CAR_BRAND_NULLABLE)
	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CAR_BRAND_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CAR_BRAND_NULLABLE)
	private BCnCarBrand carBrand;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_LENGTH)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_NULLABLE, length = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_NAME_LENGTH)
	private String baselineBudgetName;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.VERSION_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.VERSION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.VERSION_NUMBER_NULLABLE)
	private Integer versionNumber;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.DESCRIPTION_NULLABLE, length = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.DESCRIPTION_LENGTH)
	private String description;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.DOCUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.BASELINE_BUDGET_ITEM_EO.BASELINE_BUDGET, fetch = FetchType.LAZY)
	private final Collection<BCcBaselineBudgetItemEO> baselineBudgetItemCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcBaselineBudgetEO}
	 */
	public BCcBaselineBudgetEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getBaselineBudgetId();
	}

	/**
	 * Gets baselineBudgetId
	 *
	 * @return baselineBudgetId
	 */
	public BCcDataId getBaselineBudgetId() {
		return baselineBudgetId;
	}

	/**
	 * @return the planningYear
	 */
	public BCcPlanningYearEO getPlanningYear() {
		return planningYear;
	}

	/**
	 * @param aPlanningYear the planningYear
	 */
	public void setPlanningYear(BCcPlanningYearEO aPlanningYear) {
		planningYear = aPlanningYear;
	}

	/**
	 * @return the customerCategoryStructure
	 */
	public BCcCustomerCategoryStructureEO getCustomerCategoryStructure() {
		return customerCategoryStructure;
	}

	/**
	 * @param aCustomerCategoryStructure the customerCategoryStructure
	 */
	public void setCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructure) {
		customerCategoryStructure = aCustomerCategoryStructure;
	}

	/**
	 * @return the carModelSet
	 */
	public BCcCarModelSetEO getCarModelSet() {
		return carModelSet;
	}

	/**
	 * @param aCarModelSet the carModelSet
	 */
	public void setCarModelSet(BCcCarModelSetEO aCarModelSet) {
		carModelSet = aCarModelSet;
	}

	/**
	 * @return the carBrand
	 */
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	/**
	 * @param aCarBrand the carBrand
	 */
	public void setCarBrand(BCnCarBrand aCarBrand) {
		carBrand = aCarBrand;
	}

	/**
	 * @return the baseline budget name
	 */
	public String getBaselineBudgetName() {
		return baselineBudgetName;
	}

	/**
	 * @param aBaselineBudgetName the baseline budget name
	 */
	public void setBaselineBudgetName(String aBaselineBudgetName) {
		baselineBudgetName = aBaselineBudgetName;
	}

	/**
	 * @return the versionNumber
	 */
	public Integer getVersionNumber() {
		return versionNumber;
	}

	/**
	 * @param aVersionNumber the versionNumber
	 */
	public void setVersionNumber(Integer aVersionNumber) {
		versionNumber = aVersionNumber;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription the description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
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
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return baseline budget item collection
	 */
	public Collection<BCcBaselineBudgetItemEO> getBaselineBudgetItemCollection() {
		return baselineBudgetItemCollection;
	}

}
