package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerReportValidationResultOTO}
 * </p>
 * <p>
 * Description: Customer report validation result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.08.2023 10:55
 */
@PlTO
public interface BCiCustomerReportValidationResultOTO extends BCiOutputDataObject {

	/**
	 * @return language
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getLanguage();

	/**
	 * @return available language list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableLanguageList();
}
