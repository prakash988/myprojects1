package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCarModelSetTestParameter}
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
 * @date 1.6.2018 13:29
 */
public class BCcCarModelSetTestParameter implements BCiCarModelSetTestParameter {

	private final Integer expectedCarModelSetCount;
	private final BCcDataId carModelSetId;
	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final String expectedCarModelSetCodeForCreation;
	private final String expectedCarModelSetCodeForModification;
	private final boolean expectedCarModelSetIsValid;
	private final List<BCcDataId> expectedInvalidCarModelIdList;
	private final List<BCcDataId> expectedCarModelIdList;

	private final BCiCarModelSetExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarModelSetTestParameter}
	 *
	 * @param aExpectedCarModelSetCount expected car model set count
	 * @param aCarModelSetId car model set id
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aExpectedCarModelSetCodeForCreation expected car model set code for creation
	 * @param aExpectedCarModelSetCodeForModification expected car model set code for modification
	 * @param aExpectedCarModelIdList car model id List
	 * @param aExpectedInvalidCarModelIdList overlap car model id List
	 * @param aExpectedCarModelSetIsValid car model set is valid
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarModelSetTestParameter(
			Integer aExpectedCarModelSetCount,
			BCcDataId aCarModelSetId,
			BCcDataId aMarketId, BCcDataId aMandantId, String aExpectedCarModelSetCodeForCreation,
			String aExpectedCarModelSetCodeForModification,
			List<BCcDataId> aExpectedCarModelIdList,
			List<BCcDataId> aExpectedInvalidCarModelIdList,
			boolean aExpectedCarModelSetIsValid,
			BCiCarModelSetExpectedExceptions aExpectedExceptions) {
		super();
		expectedCarModelSetCount = aExpectedCarModelSetCount;
		carModelSetId = aCarModelSetId;
		marketId = aMarketId;
		mandantId = aMandantId;
		expectedCarModelSetCodeForCreation = aExpectedCarModelSetCodeForCreation;
		expectedCarModelSetCodeForModification = aExpectedCarModelSetCodeForModification;
		expectedCarModelIdList = aExpectedCarModelIdList;
		expectedInvalidCarModelIdList = aExpectedInvalidCarModelIdList;
		expectedCarModelSetIsValid = aExpectedCarModelSetIsValid;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCarModelSetExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public Integer getExpectedCarModelSetCount() {
		return expectedCarModelSetCount;
	}

	@Override
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	/**
	 * @return the marketId
	 */
	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public String getExpectedCarModelSetCodeForCreation() {
		return expectedCarModelSetCodeForCreation;
	}

	@Override
	public String getExpectedCarModelSetCodeForModification() {
		return expectedCarModelSetCodeForModification;
	}

	@Override
	public List<BCcDataId> getCarModelIdList() {
		return expectedCarModelIdList;
	}

	@Override
	public boolean getExpectedCarModelSetIsValid() {
		return expectedCarModelSetIsValid;
	}

	@Override
	public List<BCcDataId> getExpectedInvalidCarModelIdList() {
		return expectedInvalidCarModelIdList;
	}

}
