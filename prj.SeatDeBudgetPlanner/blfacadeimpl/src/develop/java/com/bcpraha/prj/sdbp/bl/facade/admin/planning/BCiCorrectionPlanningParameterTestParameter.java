package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterNadinActionITO;

/**
 * <p>
 * Title: {@link BCiCorrectionPlanningParameterTestParameter}
 * </p>
 * <p>
 * Description: Correction planning test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 14:31
 */
public interface BCiCorrectionPlanningParameterTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return expected correction planning parameters
	 */
	Integer getExpectedCorrectionPlanningParameterCount();

	/**
	 * @return correction planning parameter id
	 */
	BCcDataId getCorrectionPlanningParameterId();

	/**
	 * @return parameter discriminator
	 */
	BCnPlanningParameterDiscriminator getParameterDiscriminator();

	/**
	 * @return nadin action list
	 */
	List<BCiCorrectionPlanningParameterNadinActionITO> getNadinActionList();

	/**
	 * @return pr code list
	 */
	List<String> getPrCodeList();

	/**
	 * @return customer category id list
	 */
	List<BCcDataId> getCustomerCategoryIdList();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return parameter type
	 */
	BCnPlanningParameterType getParameterType();
}
