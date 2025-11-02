package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.to.protocol.report.BCiProtocolBaseConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionTOResolver}
 * </p>
 * <p>
 * Description: protocol TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/6/2020 8:22 AM
 */
public interface BCiProtocolBaseConditionTOResolver {

	/**
	 * Resolves data for the protocol base condition template report data
	 *
	 * @param aCarModelSetId Identifier of the car model set
	 * @param aMandantEO mandant EO
	 * @param aTemplateType template type
	 * @param aProtocolTypeIdList protocol type id list
	 * @return report data
	 */
	BCiProtocolBaseConditionTemplateReportDataOTO resolveProtocolBaseConditionTemplateReportData(
			BCcDataId aCarModelSetId,
			BCcMandantEO aMandantEO,
			BCnProtocolBaseConditionTemplateType aTemplateType,
			List<BCcDataId> aProtocolTypeIdList);

	/**
	 * Resolves data for the protocol base condition template report data
	 *
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return report data
	 */
	BCiProtocolBaseConditionTemplateReportDataOTO resolveProtocolBaseConditionTemplateReportData(BCcDataId aProtocolBaseConditionId);
}
