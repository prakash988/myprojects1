package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterNadinActionITO;

/**
 * <p>
 * Title: {@link BCcCorrectionPlanningParameterTestParameter}
 * </p>
 * <p>
 * Description: Correction planning parameter test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 14:37
 */
public class BCcCorrectionPlanningParameterTestParameter implements BCiCorrectionPlanningParameterTestParameter {

	private final BCcDataId correctionPlanningParameterId;
	private final BCnPlanningParameterDiscriminator parameterDiscriminator;
	private final List<BCiCorrectionPlanningParameterNadinActionITO> nadinActionList;
	private final List<String> prCodeList;
	private final List<BCcDataId> customerCategoryIdList;
	private final Date validSince;
	private final Date validUntil;
	private final BCnPlanningParameterType parameterType;
	private final Integer expectedCorrectionPlanningParameterCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aCorrectionPlanningParameterId correction planning parameter id
	 * @param aParameterDiscriminator parameter discriminator
	 * @param aNadinActionList nadin action list
	 * @param aPrCodeList pr code list
	 * @param aCustomerCategoryIdList customer category id list
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aParameterType parameter type
	 * @param aExpectedCorrectionPlanningParameterCount expected count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCorrectionPlanningParameterTestParameter(
			BCcDataId aCorrectionPlanningParameterId,
			BCnPlanningParameterDiscriminator aParameterDiscriminator,
			List<BCiCorrectionPlanningParameterNadinActionITO> aNadinActionList,
			List<String> aPrCodeList,
			List<BCcDataId> aCustomerCategoryIdList,
			Date aValidSince,
			Date aValidUntil,
			BCnPlanningParameterType aParameterType,
			Integer aExpectedCorrectionPlanningParameterCount,
			BCiExpectedExceptions aExpectedExceptions) {
		correctionPlanningParameterId = aCorrectionPlanningParameterId;
		parameterDiscriminator = aParameterDiscriminator;
		nadinActionList = aNadinActionList;
		prCodeList = aPrCodeList;
		customerCategoryIdList = aCustomerCategoryIdList;
		validSince = aValidSince;
		validUntil = aValidUntil;
		parameterType = aParameterType;
		expectedCorrectionPlanningParameterCount = aExpectedCorrectionPlanningParameterCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public Integer getExpectedCorrectionPlanningParameterCount() {
		return expectedCorrectionPlanningParameterCount;
	}

	@Override
	public BCcDataId getCorrectionPlanningParameterId() {
		return correctionPlanningParameterId;
	}

	@Override
	public BCnPlanningParameterDiscriminator getParameterDiscriminator() {
		return parameterDiscriminator;
	}

	@Override
	public List<BCiCorrectionPlanningParameterNadinActionITO> getNadinActionList() {
		return nadinActionList;
	}

	@Override
	public List<String> getPrCodeList() {
		return prCodeList;
	}

	@Override
	public List<BCcDataId> getCustomerCategoryIdList() {
		return customerCategoryIdList;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	@Override
	public BCnPlanningParameterType getParameterType() {
		return parameterType;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
