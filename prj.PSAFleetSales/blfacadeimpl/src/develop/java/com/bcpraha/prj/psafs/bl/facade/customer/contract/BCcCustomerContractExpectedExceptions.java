package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerContractExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer contract expected exceptions provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 20. 1. 2014 14:19:26
 */
public class BCcCustomerContractExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerContractExpectedExceptions {

	private final Class<?> expectedCustomerContractOverviewViewingExceptionClass;
	private final Class<?> expectedCustomerContractDataViewingExceptionClass;
	private final Class<?> expectedCustomerContractBonusViewingExceptionClass;
	private final Class<?> expectedCurrentCustomerContractViewingExceptionClass;
	private final Class<?> expectedCustomerContractPeriodCarModelAddingException;
	private final Class<?> expectedCustomerContractReportGenerationException;
	private final Class<?> expectedCustomerContractBonusReportGenerationException;
	private final Class<?> expectedCustomerContractAppendix1ReportGenerationException;
	private final Class<?> expectedCustomerContractAppendixBReportGenerationException;

	/**
	 * Constructs {@link BCcCustomerContractExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcCustomerContractExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		this.expectedCustomerContractReportGenerationException = aExceptionClass;
		this.expectedCustomerContractBonusReportGenerationException = aExceptionClass;
		this.expectedCustomerContractOverviewViewingExceptionClass = aExceptionClass;
		this.expectedCustomerContractDataViewingExceptionClass = aExceptionClass;
		this.expectedCustomerContractBonusViewingExceptionClass = aExceptionClass;
		this.expectedCurrentCustomerContractViewingExceptionClass = aExceptionClass;
		this.expectedCustomerContractPeriodCarModelAddingException = aExceptionClass;
		this.expectedCustomerContractAppendix1ReportGenerationException = aExceptionClass;
		this.expectedCustomerContractAppendixBReportGenerationException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCustomerContractExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aCustomerContractOverviewViewingExceptionClass customer contract overview viewing
	 * 		exception
	 * @param aCustomerContractDataViewingExceptionClass customer contract data viewing exception
	 * @param aCustomerContractBonusViewingExceptionClass customer contract bonus viewing exception
	 * @param aCurrentCustomerContractViewingExceptionClass current customer contract viewing
	 * 		exception
	 * @param aCustomerContractPeriodCarModelAddingException expected customer contract period car model adding exception
	 * @param aCustomerContractReportGenerationExceptionClass expected customer contract report
	 * 		generation exception
	 * @param aCustomerContractBonusReportGenerationExceptionClass expected customer contract bonus report generation exception
	 * @param aCustomerContractAppendix1ReportGenerationExceptionClass expected customer contract
	 * 		appendix 1 report generation exception
	 * @param aCustomerContractAppendixBReportGenerationExceptionClass expected customer contract
	 * 		appendix B report generation exception
	 */
	public BCcCustomerContractExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aCustomerContractOverviewViewingExceptionClass,
			Class<?> aCustomerContractDataViewingExceptionClass,
			Class<?> aCustomerContractBonusViewingExceptionClass,
			Class<?> aCurrentCustomerContractViewingExceptionClass,
			Class<?> aCustomerContractPeriodCarModelAddingException,
			Class<?> aCustomerContractReportGenerationExceptionClass,
			Class<?> aCustomerContractBonusReportGenerationExceptionClass,
			Class<?> aCustomerContractAppendix1ReportGenerationExceptionClass,
			Class<?> aCustomerContractAppendixBReportGenerationExceptionClass) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);

		this.expectedCustomerContractOverviewViewingExceptionClass = aCustomerContractOverviewViewingExceptionClass;
		this.expectedCustomerContractDataViewingExceptionClass = aCustomerContractDataViewingExceptionClass;
		this.expectedCustomerContractBonusViewingExceptionClass = aCustomerContractBonusViewingExceptionClass;
		this.expectedCurrentCustomerContractViewingExceptionClass = aCurrentCustomerContractViewingExceptionClass;
		this.expectedCustomerContractPeriodCarModelAddingException = aCustomerContractPeriodCarModelAddingException;
		this.expectedCustomerContractReportGenerationException = aCustomerContractReportGenerationExceptionClass;
		this.expectedCustomerContractBonusReportGenerationException = aCustomerContractBonusReportGenerationExceptionClass;
		this.expectedCustomerContractAppendix1ReportGenerationException = aCustomerContractAppendix1ReportGenerationExceptionClass;
		this.expectedCustomerContractAppendixBReportGenerationException = aCustomerContractAppendixBReportGenerationExceptionClass;
	}

	@Override
	public Class<?> getExpectedCustomerContractOverviewViewingException() {
		return this.expectedCustomerContractOverviewViewingExceptionClass;
	}

	@Override
	public Class<?> getExpectedCustomerContractDataViewingException() {
		return this.expectedCustomerContractDataViewingExceptionClass;
	}

	@Override
	public Class<?> getExpectedCustomerContractBonusVievingException() {
		return this.expectedCustomerContractBonusViewingExceptionClass;
	}

	@Override
	public Class<?> getExpectedCurrentCustomerContractViewingException() {
		return this.expectedCurrentCustomerContractViewingExceptionClass;
	}

	@Override
	public Class<?> getExpectedCustomerContractPeriodCarModelAddingException() {
		return this.expectedCustomerContractPeriodCarModelAddingException;
	}

	@Override
	public Class<?> getExpectedCustomerContractReportGenerationException() {
		return this.expectedCustomerContractReportGenerationException;
	}

	@Override
	public Class<?> getExpectedCustomerContractBonusReportGenerationException() {
		return this.expectedCustomerContractBonusReportGenerationException;
	}

	@Override
	public Class<?> getExpectedCustomerContractAppendix1ReportGenerationException() {
		return this.expectedCustomerContractAppendix1ReportGenerationException;
	}

	@Override
	public Class<?> getExpectedCustomerContractAppendixBReportGenerationException() {
		return this.expectedCustomerContractAppendixBReportGenerationException;
	}

}
