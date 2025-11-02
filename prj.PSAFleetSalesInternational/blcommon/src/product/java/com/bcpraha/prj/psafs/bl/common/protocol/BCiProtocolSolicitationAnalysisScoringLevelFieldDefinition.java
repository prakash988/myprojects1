package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis scoring level field definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 08.11.2023 12:45
 */
public interface BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition {

	/**
	 * @return scoring group protocol type id
	 */
	BCcDataId getScoringGroupProtocolTypeId();

	/**
	 * @return scoring group protocol base condition id
	 */
	BCcDataId getScoringGroupProtocolBaseConditionId();

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return protocol solicitation analysis kpi id
	 */
	BCcDataId getProtocolSolicitationAnalysisKpiId();

	/**
	 * @return the field identification
	 */
	String getFieldIdent();

	/**
	 * @return the scoring level
	 */
	Integer getScoringLevel();

	/**
	 * @return the analysis period in days
	 */
	Integer getAnalysisPeriodInDays();

	/**
	 * @return the analysis field type
	 */
	BCnProtocolSolicitationAnalysisFieldType getAnalysisFieldType();
}
