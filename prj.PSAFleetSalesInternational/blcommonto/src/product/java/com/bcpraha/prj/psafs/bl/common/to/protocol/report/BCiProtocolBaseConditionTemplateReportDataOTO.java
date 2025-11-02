package com.bcpraha.prj.psafs.bl.common.to.protocol.report;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionTemplateReportDataOTO}
 * </p>
 * <p>
 * Description: Car model set condition template report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2018 11:44
 */
public interface BCiProtocolBaseConditionTemplateReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return template type
	 */
	@NotNull
	BCnProtocolBaseConditionTemplateType getTemplateType();

	/**
	 * @return mandant
	 */
	@NotNull
	BCnMandant getMandant();

	/**
	 * @return the carModelSetCode
	 */
	@NotNull
	String getCarModelSetCode();

	/**
	 * @return report item list
	 */
	@NotNull
	@Valid
	List<BCiProtocolBaseConditionTemplateReportItemOTO> getReportItemList();

	/**
	 * @return protocol type name list
	 */
	@NotNull
	List<String> getProtocolTypeNameList();

	/**
	 * @return true, if the template contains the protocol data; false in case of simple template
	 */
	boolean isDataIncluded();

	/**
	 * @return the currency symbol
	 */
	@NotNull
	String getCurrencySymbol();
}
