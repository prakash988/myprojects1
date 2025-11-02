package com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcComparisonOperatorNullableEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.common.BCcConditionAssignmentTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.volume.potential.BCcPotentialVolumePlanningSectionTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSectionEO}
 * </p>
 * <p>
 * Description: Potential volume planning section EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.10.2021 12:22
 */
@Entity
@Table(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SEQUENCE_NAME)
})
public class BCcPotentialVolumePlanningSectionEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PBV_PLANNING_SECTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PBV_PLANNING_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE, unique = true)
	private BCcDataId potentialVolumePlanningSectionId;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	private BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheet;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_NAME_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_NAME_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_NAME_NULLABLE, length = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_NAME_LENGTH)
	private String planningSectionName;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_TYPE_NULLABLE)
	@Type(type = BCcPotentialVolumePlanningSectionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_TYPE_NULLABLE, length = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_TYPE_LENGTH)
	private BCnPotentialVolumePlanningSectionType planningSectionType;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.CC_ASSIGNMENT_TYPE_NULLABLE)
	@Type(type = BCcConditionAssignmentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.CC_ASSIGNMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.CC_ASSIGNMENT_TYPE_NULLABLE, length = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.CC_ASSIGNMENT_TYPE_LENGTH)
	private BCnConditionAssignmentType customerCategoryAssignmentType;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.NADIN_ACTION_ASSIGNMENT_TYPE_NULLABLE)
	@Type(type = BCcConditionAssignmentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.NADIN_ACTION_ASSIGNMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.NADIN_ACTION_ASSIGNMENT_TYPE_NULLABLE, length = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.NADIN_ACTION_ASSIGNMENT_TYPE_LENGTH)
	private BCnConditionAssignmentType nadinActionAssignmentType;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SELLING_DEALER_ASSIGNMENT_TYPE_NULLABLE)
	@Type(type = BCcConditionAssignmentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SELLING_DEALER_ASSIGNMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SELLING_DEALER_ASSIGNMENT_TYPE_NULLABLE, length = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SELLING_DEALER_ASSIGNMENT_TYPE_LENGTH)
	private BCnConditionAssignmentType sellingDealerAssignmentType;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SUPPLIER_DEALER_ASSIG_TYPE_NULLABLE)
	@Type(type = BCcConditionAssignmentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SUPPLIER_DEALER_ASSIG_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SUPPLIER_DEALER_ASSIG_TYPE_NULLABLE, length = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SUPPLIER_DEALER_ASSIG_TYPE_LENGTH)
	private BCnConditionAssignmentType supplierDealerAssignmentType;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IMPORTER_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IMPORTER_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IMPORTER_ARRIVAL_DATE_NULLABLE)
	private Date importerArrivalDate;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IMPORTER_ARRIVAL_DATE_OPERATOR_NULLABLE)
	@Type(type = BCcComparisonOperatorNullableEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IMPORTER_ARRIVAL_DATE_OPERATOR_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IMPORTER_ARRIVAL_DATE_OPERATOR_NULLABLE, length = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IMPORTER_ARRIVAL_DATE_OPERATOR_LENGTH)
	private BCnComparisonOperator importerArrivalDateOperator;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.STOCK_ARRIVAL_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.STOCK_ARRIVAL_DATE_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.STOCK_ARRIVAL_DATE_NULLABLE)
	private Date stockArrivalDate;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.STOCK_ARRIVAL_DATE_OPERATOR_NULLABLE)
	@Type(type = BCcComparisonOperatorNullableEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.STOCK_ARRIVAL_DATE_OPERATOR_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.STOCK_ARRIVAL_DATE_OPERATOR_NULLABLE, length = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.STOCK_ARRIVAL_DATE_OPERATOR_LENGTH)
	private BCnComparisonOperator stockArrivalDateOperator;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.CALCULATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.CALCULATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.CALCULATED_AT_NULLABLE)
	private Date calculatedAt;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.IS_SELECTED_NULLABLE)
	private boolean isSelected;

	@Nullable(BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.POTENTIAL_VOLUME_PLANNING_SECTION_ITEM_EO.POTENTIAL_VOLUME_PLANNING_SECTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPotentialVolumePlanningSectionItemEO> potentialVolumePlanningSectionItemCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.POTENTIAL_VOLUME_PLANNING_SECTION_CUSTOMER_CATEGORY_EO.POTENTIAL_VOLUME_PLANNING_SECTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPotentialVolumePlanningSectionCustomerCategoryEO> potentialVolumePlanningSectionCustomerCategoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.POTENTIAL_VOLUME_PLANNING_SECTION_NADIN_ACTION_EO.POTENTIAL_VOLUME_PLANNING_SECTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPotentialVolumePlanningSectionNadinActionEO> potentialVolumePlanningSectionNadinActionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.POTENTIAL_VOLUME_PLANNING_SECTION_DEALER_EO.POTENTIAL_VOLUME_PLANNING_SECTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPotentialVolumePlanningSectionDealerEO> potentialVolumePlanningSectionDealerCollection = new ArrayList<>();

	/**
	 * {@link BCcPotentialVolumePlanningSectionEO}
	 */
	public BCcPotentialVolumePlanningSectionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPotentialVolumePlanningSectionId();
	}

	/**
	 * Gets potential volume planning section id.
	 *
	 * @return the potential volume planning section id
	 */
	public BCcDataId getPotentialVolumePlanningSectionId() {
		return potentialVolumePlanningSectionId;
	}

	/**
	 * Gets potential volume planning sheet.
	 *
	 * @return the potential volume planning sheet
	 */
	public BCcPotentialVolumePlanningSheetEO getPotentialVolumePlanningSheet() {
		return potentialVolumePlanningSheet;
	}

	/**
	 * Sets potential volume planning sheet.
	 *
	 * @param aPotentialVolumePlanningSheet the potential volume planning sheet
	 */
	public void setPotentialVolumePlanningSheet(BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheet) {
		potentialVolumePlanningSheet = aPotentialVolumePlanningSheet;
	}

	/**
	 * Gets planning section name.
	 *
	 * @return the planning section name
	 */
	public String getPlanningSectionName() {
		return planningSectionName;
	}

	/**
	 * Sets planning section name.
	 *
	 * @param aPlanningSectionName the planning section name
	 */
	public void setPlanningSectionName(String aPlanningSectionName) {
		planningSectionName = aPlanningSectionName;
	}

	/**
	 * Gets planning section type.
	 *
	 * @return the planning section type
	 */
	public BCnPotentialVolumePlanningSectionType getPlanningSectionType() {
		return planningSectionType;
	}

	/**
	 * Sets planning section type.
	 *
	 * @param aPlanningSectionType the planning section type
	 */
	public void setPlanningSectionType(BCnPotentialVolumePlanningSectionType aPlanningSectionType) {
		planningSectionType = aPlanningSectionType;
	}

	/**
	 * Gets customer category assignment type.
	 *
	 * @return the customer category assignment type
	 */
	public BCnConditionAssignmentType getCustomerCategoryAssignmentType() {
		return customerCategoryAssignmentType;
	}

	/**
	 * Sets customer category assignment type.
	 *
	 * @param aCustomerCategoryAssignmentType the customer category assignment type
	 */
	public void setCustomerCategoryAssignmentType(BCnConditionAssignmentType aCustomerCategoryAssignmentType) {
		customerCategoryAssignmentType = aCustomerCategoryAssignmentType;
	}

	/**
	 * Gets nadin action assignment type.
	 *
	 * @return the nadin action assignment type
	 */
	public BCnConditionAssignmentType getNadinActionAssignmentType() {
		return nadinActionAssignmentType;
	}

	/**
	 * Sets nadin action assignment type.
	 *
	 * @param aNadinActionAssignmentType the nadin action assignment type
	 */
	public void setNadinActionAssignmentType(BCnConditionAssignmentType aNadinActionAssignmentType) {
		nadinActionAssignmentType = aNadinActionAssignmentType;
	}

	/**
	 * @return the sellingDealerAssignmentType
	 */
	public BCnConditionAssignmentType getSellingDealerAssignmentType() {
		return sellingDealerAssignmentType;
	}

	/**
	 * @param aSellingDealerAssignmentType the sellingDealerAssignmentType
	 */
	public void setSellingDealerAssignmentType(BCnConditionAssignmentType aSellingDealerAssignmentType) {
		sellingDealerAssignmentType = aSellingDealerAssignmentType;
	}

	/**
	 * @return the supplierDealerAssignmentType
	 */
	public BCnConditionAssignmentType getSupplierDealerAssignmentType() {
		return supplierDealerAssignmentType;
	}

	/**
	 * @param aSupplierDealerAssignmentType the supplierDealerAssignmentType
	 */
	public void setSupplierDealerAssignmentType(BCnConditionAssignmentType aSupplierDealerAssignmentType) {
		supplierDealerAssignmentType = aSupplierDealerAssignmentType;
	}

	/**
	 * Gets importer arrival date.
	 *
	 * @return the importer arrival date
	 */
	public Date getImporterArrivalDate() {
		return importerArrivalDate;
	}

	/**
	 * Sets importer arrival date.
	 *
	 * @param aImporterArrivalDate the importer arrival date
	 */
	public void setImporterArrivalDate(Date aImporterArrivalDate) {
		importerArrivalDate = aImporterArrivalDate;
	}

	/**
	 * Gets importer arrival date operator.
	 *
	 * @return the importer arrival date operator
	 */
	public BCnComparisonOperator getImporterArrivalDateOperator() {
		return importerArrivalDateOperator;
	}

	/**
	 * Sets importer arrival date operator.
	 *
	 * @param aImporterArrivalDateOperator the importer arrival date operator
	 */
	public void setImporterArrivalDateOperator(BCnComparisonOperator aImporterArrivalDateOperator) {
		importerArrivalDateOperator = aImporterArrivalDateOperator;
	}

	/**
	 * Gets stock arrival date.
	 *
	 * @return the stock arrival date
	 */
	public Date getStockArrivalDate() {
		return stockArrivalDate;
	}

	/**
	 * Sets stock arrival date.
	 *
	 * @param aStockArrivalDate the stock arrival date
	 */
	public void setStockArrivalDate(Date aStockArrivalDate) {
		stockArrivalDate = aStockArrivalDate;
	}

	/**
	 * Gets stock arrival date operator.
	 *
	 * @return the stock arrival date operator
	 */
	public BCnComparisonOperator getStockArrivalDateOperator() {
		return stockArrivalDateOperator;
	}

	/**
	 * Sets stock arrival date operator.
	 *
	 * @param aStockArrivalDateOperator the stock arrival date operator
	 */
	public void setStockArrivalDateOperator(BCnComparisonOperator aStockArrivalDateOperator) {
		stockArrivalDateOperator = aStockArrivalDateOperator;
	}

	/**
	 * Gets calculated at.
	 *
	 * @return the calculated at
	 */
	public Date getCalculatedAt() {
		return calculatedAt;
	}

	/**
	 * Sets calculated at.
	 *
	 * @param aCalculatedAt the calculated at
	 */
	public void setCalculatedAt(Date aCalculatedAt) {
		calculatedAt = aCalculatedAt;
	}

	/**
	 * Is selected boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSelected() {
		return isSelected;
	}

	/**
	 * Sets selected.
	 *
	 * @param aSelected the selected
	 */
	public void setSelected(boolean aSelected) {
		isSelected = aSelected;
	}

	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order.
	 *
	 * @param aSortOrder the sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return section item collection
	 */
	public Collection<BCcPotentialVolumePlanningSectionItemEO> getPotentialVolumePlanningSectionItemCollection() {
		return potentialVolumePlanningSectionItemCollection;
	}

	/**
	 * @return customer category collection
	 */
	public Collection<BCcPotentialVolumePlanningSectionCustomerCategoryEO> getPotentialVolumePlanningSectionCustomerCategoryCollection() {
		return potentialVolumePlanningSectionCustomerCategoryCollection;
	}

	/**
	 * @return nadin action collection
	 */
	public Collection<BCcPotentialVolumePlanningSectionNadinActionEO> getPotentialVolumePlanningSectionNadinActionCollection() {
		return potentialVolumePlanningSectionNadinActionCollection;
	}

	/**
	 * @return the potentialVolumePlanningSectionDealerCollection
	 */
	public Collection<BCcPotentialVolumePlanningSectionDealerEO> getPotentialVolumePlanningSectionDealerCollection() {
		return potentialVolumePlanningSectionDealerCollection;
	}
}
