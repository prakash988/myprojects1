package com.bcpraha.prj.psafs.bl.facade.customer;

/**
 * <p>
 * Title: {@link BCcCustomerReportExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer report excpected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2021 10:42
 */
public class BCcCustomerReportExpectedExceptions implements BCiCustomerReportExpectedExceptions {

	private final Class<?> expectedCustomerReportDetailViewingException;
	private final Class<?> expectedCustomerReportGenerationException;
	private final Class<?> expectedCustomerLeaserProtocolCarModelVersionReportGenerationException;

	/**
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCustomerReportExpectedExceptions(
			Class<?> aExpectedExceptions) {
		expectedCustomerReportDetailViewingException = aExpectedExceptions;
		expectedCustomerReportGenerationException = aExpectedExceptions;
		expectedCustomerLeaserProtocolCarModelVersionReportGenerationException = aExpectedExceptions;
	}

	/**
	 * @param aExpectedCustomerReportDetailViewingException expected exceptions
	 * @param aExpectedCustomerReportGenerationException expected exceptions
	 * @param aExpectedCustomerLeaserProtocolCarModelVersionReportGenerationException expected exceptions
	 */
	public BCcCustomerReportExpectedExceptions(
			Class<?> aExpectedCustomerReportDetailViewingException,
			Class<?> aExpectedCustomerReportGenerationException,
			Class<?> aExpectedCustomerLeaserProtocolCarModelVersionReportGenerationException) {
		expectedCustomerReportDetailViewingException = aExpectedCustomerReportDetailViewingException;
		expectedCustomerReportGenerationException = aExpectedCustomerReportGenerationException;
		expectedCustomerLeaserProtocolCarModelVersionReportGenerationException = aExpectedCustomerLeaserProtocolCarModelVersionReportGenerationException;
	}

	@Override
	public Class<?> getExpectedCustomerReportDetailViewingException() {
		return expectedCustomerReportDetailViewingException;
	}

	@Override
	public Class<?> getExpectedCustomerReportGenerationException() {
		return expectedCustomerReportGenerationException;
	}

	@Override
	public Class<?> getExpectedCustomerLeaserProtocolCarModelVersionReportGenerationException() {
		return expectedCustomerLeaserProtocolCarModelVersionReportGenerationException;
	}
}
