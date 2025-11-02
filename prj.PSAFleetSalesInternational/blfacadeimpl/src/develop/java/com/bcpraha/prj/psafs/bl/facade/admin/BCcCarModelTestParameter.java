package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;

/**
 * <p>
 * Title: {@link BCcCarModelTestParameter}
 * </p>
 * <p>
 * Description: Car model test parameter implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 31.5.2018 31:58
 */
public class BCcCarModelTestParameter implements BCiCarModelTestParameter {

	private final BCiValidateCarModelSetTestParameter validateCarModelSetTestParameter;
	private final BCiAbstractFilterNode carModelFilterCondition;
	private final Integer expectedCarModelCount;
	private final BCcDataId carModelId;
	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final BCcDataId carLineId;
	private final List<BCiCarModelAttributeTestParameter> carModelAttributeTestParameterList;
	private final boolean affectedCarModelVersionCodesReportTestEnabled;
	private final String expectedCarModelCodeForCreation;
	private final String expectedCarModelCodeForModification;

	private final BCiCarModelExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarModelTestParameter}
	 *
	 * @param aValidateCarModelSetTestParameter validate car model set test parameter
	 * @param aCarModelFilterCondition the car model filter condition
	 * @param aExpectedCarModelCount expected car model count
	 * @param aCarModelId car model id
	 * @param aMarketId the market id
	 * @param aMandantId the mandant id
	 * @param aCarLineId car line id
	 * @param aCarModelAttributeTestParameterList test parameter
	 * @param aIsAffectedCarModelVersionCodesReportTestEnabled Indicates whether the test is enabled
	 * @param aExpectedCarModelCodeForCreation car model code for creation
	 * @param aExpectedCarModelCodeForModification car model code for modification
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarModelTestParameter(
			BCiValidateCarModelSetTestParameter aValidateCarModelSetTestParameter,
			BCiAbstractFilterNode aCarModelFilterCondition,
			Integer aExpectedCarModelCount,
			BCcDataId aCarModelId,
			BCcDataId aMarketId,
			BCcDataId aMandantId, BCcDataId aCarLineId,
			List<BCiCarModelAttributeTestParameter> aCarModelAttributeTestParameterList,
			boolean aIsAffectedCarModelVersionCodesReportTestEnabled,
			String aExpectedCarModelCodeForCreation,
			String aExpectedCarModelCodeForModification,
			BCiCarModelExpectedExceptions aExpectedExceptions) {
		super();
		validateCarModelSetTestParameter = aValidateCarModelSetTestParameter;
		carModelFilterCondition = aCarModelFilterCondition;
		expectedCarModelCount = aExpectedCarModelCount;
		carModelId = aCarModelId;
		marketId = aMarketId;
		mandantId = aMandantId;
		carLineId = aCarLineId;
		carModelAttributeTestParameterList = aCarModelAttributeTestParameterList;
		affectedCarModelVersionCodesReportTestEnabled = aIsAffectedCarModelVersionCodesReportTestEnabled;
		expectedCarModelCodeForCreation = aExpectedCarModelCodeForCreation;
		expectedCarModelCodeForModification = aExpectedCarModelCodeForModification;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCarModelExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCiValidateCarModelSetTestParameter getValidateCarModelSetTestParameter() {
		return validateCarModelSetTestParameter;
	}

	@Override
	public BCiAbstractFilterNode getCarModelFilterCondition() {
		return carModelFilterCondition;
	}

	@Override
	public Integer getExpectedCarModelCount() {
		return expectedCarModelCount;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return the marketId
	 */
	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public BCcDataId getCarLineId() {
		return carLineId;
	}

	@Override
	public List<BCiCarModelAttributeTestParameter> getCarModelAttributeTestParameterList() {
		return carModelAttributeTestParameterList;
	}

	@Override
	public boolean isAffectedCarModelVersionCodesReportTestEnabled() {
		return affectedCarModelVersionCodesReportTestEnabled;
	}

	@Override
	public String getExpectedCarModelCodeForCreation() {
		return expectedCarModelCodeForCreation;
	}

	@Override
	public String getExpectedCarModelCodeForModification() {
		return expectedCarModelCodeForModification;
	}

}
