package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcPromoteActionVersionModificationTestParameter}
 * </p>
 * <p>
 * Description: promote action version parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/24/2020 9:48 AM
 */
public class BCcPromoteActionVersionModificationTestParameter implements BCiPromoteActionVersionModificationTestParameter {

	private final List<BCcDataId> carModelIdList;
	private final List<BCcDataId> customerCategoryIdList;
	private final List<BCcDataId> externalActionDefinitionIdList;
	private final List<String> externalActionCodeList;
	private final BCcDataId planningInstrumentVersionId;
	private final Date validSince;
	private final Date validUntil;

	/**
	 * @param aCarModelIdList car model id list
	 * @param aCustomerCategoryIdList customer category id list
	 * @param aExternalActionDefinitionIdList external action definition id list
	 * @param aExternalActionCodeList external action code list
	 * @param aPlanningInstrumentVersionId planning instrument version id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 */
	public BCcPromoteActionVersionModificationTestParameter(
			List<BCcDataId> aCarModelIdList,
			List<BCcDataId> aCustomerCategoryIdList,
			List<BCcDataId> aExternalActionDefinitionIdList,
			List<String> aExternalActionCodeList,
			BCcDataId aPlanningInstrumentVersionId,
			Date aValidSince,
			Date aValidUntil) {
		carModelIdList = aCarModelIdList;
		customerCategoryIdList = aCustomerCategoryIdList;
		externalActionDefinitionIdList = aExternalActionDefinitionIdList;
		externalActionCodeList = aExternalActionCodeList;
		planningInstrumentVersionId = aPlanningInstrumentVersionId;
		validSince = aValidSince;
		validUntil = aValidUntil;
	}

	@Override
	public List<BCcDataId> getCarModelIdList() {
		return carModelIdList;
	}

	@Override
	public List<BCcDataId> getCustomerCategoryIdList() {
		return customerCategoryIdList;
	}

	@Override
	public List<BCcDataId> getExternalActionDefinitionIdList() {
		return externalActionDefinitionIdList;
	}

	@Override
	public List<String> getExternalActionCodeList() {
		return externalActionCodeList;
	}

	@Override
	public BCcDataId getPlanningInstrumentVersionId() {
		return planningInstrumentVersionId;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	@Override
	public Date getValidUntil() {
		return validUntil;
	}
}
