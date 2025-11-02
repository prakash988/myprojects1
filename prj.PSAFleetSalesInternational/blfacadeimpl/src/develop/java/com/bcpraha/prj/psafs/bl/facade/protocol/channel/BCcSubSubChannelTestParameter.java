package com.bcpraha.prj.psafs.bl.facade.protocol.channel;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcSubSubChannelTestParameter}
 * </p>
 * <p>
 * Description: sub sub channel test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 23:17
 */
public class BCcSubSubChannelTestParameter implements BCiSubSubChannelTestParameter {

	private final BCcDataId marketId;
	private final BCcDataId subSubChannelId;
	private final Date newValidSince;
	private final Date newValidUntil;
	private final Date modifiedValidSince;
	private final Date modifiedValidUntil;
	private final String subSubChannelName;
	private final BCcFilterBinaryCondition<?> subSubChannelFilterCondition;
	private final Integer expectedSubSubChannelCount;
	private final BCiSubSubChannelExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcSubSubChannelTestParameter}
	 *
	 * @param aMarketId market id
	 * @param aSubSubChannelId sub sub channel id
	 * @param aNewValidSince new valid since
	 * @param aNewValidUntil new valid until
	 * @param aModifiedValidSince new valid since
	 * @param aModifiedValidUntil new valid until
	 * @param aSubSubChannelName sub sub channel name
	 * @param aSubSubChannelFilterCondition sub sub channel filter condition
	 * @param aExpectedSubSubChannelCount expected sub sub channel count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcSubSubChannelTestParameter(
			BCcDataId aMarketId,
			BCcDataId aSubSubChannelId,
			Date aNewValidSince,
			Date aNewValidUntil,
			Date aModifiedValidSince,
			Date aModifiedValidUntil,
			String aSubSubChannelName,
			BCcFilterBinaryCondition<?> aSubSubChannelFilterCondition,
			Integer aExpectedSubSubChannelCount,
			BCiSubSubChannelExpectedExceptions aExpectedExceptions) {
		marketId = aMarketId;
		subSubChannelId = aSubSubChannelId;
		newValidSince = aNewValidSince;
		newValidUntil = aNewValidUntil;
		modifiedValidSince = aModifiedValidSince;
		modifiedValidUntil = aModifiedValidUntil;
		subSubChannelName = aSubSubChannelName;
		subSubChannelFilterCondition = aSubSubChannelFilterCondition;
		expectedSubSubChannelCount = aExpectedSubSubChannelCount;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return the marketId
	 */
	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the subSubChannelId
	 */
	@Override
	public BCcDataId getSubSubChannelId() {
		return subSubChannelId;
	}

	/**
	 * @return the newValidSince
	 */
	@Override
	public Date getNewValidSince() {
		return newValidSince;
	}

	/**
	 * @return the newValidUntil
	 */
	@Override
	public Date getNewValidUntil() {
		return newValidUntil;
	}

	/**
	 * @return the modifiedValidSince
	 */
	@Override
	public Date getModifiedValidSince() {
		return modifiedValidSince;
	}

	/**
	 * @return the modifiedValidUntil
	 */
	@Override
	public Date getModifiedValidUntil() {
		return modifiedValidUntil;
	}

	/**
	 * @return the subSubChannelName
	 */
	@Override
	public String getSubSubChannelName() {
		return subSubChannelName;
	}

	/**
	 * @return the subSubChannelFilterCondition
	 */
	@Override
	public BCcFilterBinaryCondition<?> getSubSubChannelFilterCondition() {
		return subSubChannelFilterCondition;
	}

	/**
	 * @return the expectedSubSubChannelCount
	 */
	@Override
	public Integer getExpectedSubSubChannelCount() {
		return expectedSubSubChannelCount;
	}

	/**
	 * @return the expectedExceptions
	 */
	@Override
	public BCiSubSubChannelExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
