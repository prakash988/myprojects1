package com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningTestParameter}
 * </p>
 * <p>
 * Description: Potential volume planning test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.10.2021 16:01
 */
public class BCcPotentialVolumePlanningTestParameter extends BCcCommonTestParameter implements BCiPotentialVolumePlanningTestParameter {

	private final BCcDataId potentialVolumePlanId;
	private final BCcDataId potentialVolumePlanningSectionId;
	private final BCcDataId planningInstrumentInputId;
	private final BCcDataId carModelId;
	private final BCnPotentialVolumePlanningSectionType potentialVolumePlanningSectionType;
	private final BCnDataSourceType dataSourceType;
	private final Date stockArrivalDate;
	private final Date importerArrivalDate;
	private final List<BCcDataId> customerCategoryIdList;
	private final List<String> nadinActionCodeList;
	private final List<BCcDataId> sellingDealerIdList;
	private final List<BCcDataId> supplierDealerIdList;
	private final BCiPotentialVolumePlanningExpectedExceptions expectedExceptions;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aPotentialVolumePlanId potential volume plan id
	 * @param aPotentialVolumePlanningSectionId potential volume planning section id
	 * @param aPlanningInstrumentInputId planning instrument input id
	 * @param aCarModelId car model id
	 * @param aPotentialVolumePlanningSectionType potential volume planning section type
	 * @param aDataSourceType data source type
	 * @param aStockArrivalDate stock arrival date
	 * @param aImporterArrivalDate importer arrival date
	 * @param aCustomerCategoryIdList customer category id list
	 * @param aNadinActionCodeList nadin action code list
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcPotentialVolumePlanningTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aPotentialVolumePlanId,
			BCcDataId aPotentialVolumePlanningSectionId,
			BCcDataId aPlanningInstrumentInputId,
			BCcDataId aCarModelId,
			BCnPotentialVolumePlanningSectionType aPotentialVolumePlanningSectionType,
			BCnDataSourceType aDataSourceType,
			Date aStockArrivalDate,
			Date aImporterArrivalDate,
			List<BCcDataId> aCustomerCategoryIdList,
			List<String> aNadinActionCodeList,
			List<BCcDataId> aSellingDealerIdList,
			List<BCcDataId> aSupplierDealerIdList,
			BCiPotentialVolumePlanningExpectedExceptions aExpectedExceptions) {

		super(aUserTestParameter);
		potentialVolumePlanId = aPotentialVolumePlanId;
		potentialVolumePlanningSectionId = aPotentialVolumePlanningSectionId;
		planningInstrumentInputId = aPlanningInstrumentInputId;
		carModelId = aCarModelId;
		potentialVolumePlanningSectionType = aPotentialVolumePlanningSectionType;
		dataSourceType = aDataSourceType;
		stockArrivalDate = aStockArrivalDate;
		importerArrivalDate = aImporterArrivalDate;
		customerCategoryIdList = aCustomerCategoryIdList;
		nadinActionCodeList = aNadinActionCodeList;
		sellingDealerIdList = aSellingDealerIdList;
		supplierDealerIdList = aSupplierDealerIdList;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getPotentialVolumePlanId() {
		return potentialVolumePlanId;
	}

	@Override
	public BCcDataId getPotentialVolumePlanningSectionId() {
		return potentialVolumePlanningSectionId;
	}

	@Override
	public BCcDataId getPlanningInstrumentInputId() {
		return planningInstrumentInputId;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public BCnPotentialVolumePlanningSectionType getPotentialVolumePlanningSectionType() {
		return potentialVolumePlanningSectionType;
	}

	@Override
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	@Override
	public Date getStockArrivalDate() {
		return stockArrivalDate;
	}

	@Override
	public Date getImporterArrivalDate() {
		return importerArrivalDate;
	}

	@Override
	public List<BCcDataId> getCustomerCategoryIdList() {
		return customerCategoryIdList;
	}

	@Override
	public List<String> getNadinActionCodeList() {
		return nadinActionCodeList;
	}

	@Override
	public List<BCcDataId> getSellingDealerIdList() {
		return sellingDealerIdList;
	}

	@Override
	public List<BCcDataId> getSupplierDealerIdList() {
		return supplierDealerIdList;
	}

	@Override
	public BCiPotentialVolumePlanningExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
