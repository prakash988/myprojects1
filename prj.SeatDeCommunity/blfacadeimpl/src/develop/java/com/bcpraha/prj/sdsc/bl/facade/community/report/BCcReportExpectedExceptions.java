package com.bcpraha.prj.sdsc.bl.facade.community.report;

/**
 * <p>
 * Title: {@link BCcReportExpectedExceptions}
 * </p>
 * <p>
 * Description: The report expected exceptions implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/4/2020 9:29 AM
 */
public class BCcReportExpectedExceptions implements BCiReportExpectedExceptions {

	private final Class<?> communityStatisticsReportGenerationExpectedException;

	/**
	 * Constructs {@link BCcReportExpectedExceptions}
	 *
	 * @param aCommunityStatisticsReportGenerationExpectedException ...
	 */
	public BCcReportExpectedExceptions(Class<?> aCommunityStatisticsReportGenerationExpectedException) {
		communityStatisticsReportGenerationExpectedException = aCommunityStatisticsReportGenerationExpectedException;
	}

	@Override
	public Class<?> getCommunityStatisticsReportGenerationExpectedException() {
		return communityStatisticsReportGenerationExpectedException;
	}

}
