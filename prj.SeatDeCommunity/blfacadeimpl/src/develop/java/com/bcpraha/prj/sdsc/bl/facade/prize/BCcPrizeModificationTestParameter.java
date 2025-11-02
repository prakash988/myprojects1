package com.bcpraha.prj.sdsc.bl.facade.prize;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcPrizeModificationTestParameter}
 * </p>
 * <p>
 * Description: Prize ITO test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojta
 * @date 23.05.2019 15:34
 */
public class BCcPrizeModificationTestParameter implements BCiPrizeModificationTestParameter {
	private final boolean active;
	private final String description;
	private final BCcDataId documentId;
	private final Date prizeAvailableAt;
	private final Date wonAt;
	private final int prizeCount;
	private final boolean refused;
	private final BCcDataId salesmanId;

	/**
	 * @param aActive active
	 * @param aDescription the description
	 * @param aDocumentId the document id
	 * @param aPrizeAvailableAt the prize available at
	 * @param aWonAt won at
	 * @param aPrizeCount the prize count
	 * @param aPrizeId the prize id
	 * @param aRefused the refused
	 * @param aSalesmanId the salesman id
	 */
	public BCcPrizeModificationTestParameter(
			boolean aActive,
			String aDescription,
			BCcDataId aDocumentId,
			Date aPrizeAvailableAt,
			Date aWonAt,
			int aPrizeCount,
			BCcDataId aPrizeId,
			boolean aRefused,
			BCcDataId aSalesmanId) {
		active = aActive;
		description = aDescription;
		documentId = aDocumentId;
		prizeAvailableAt = aPrizeAvailableAt;
		wonAt = aWonAt;
		prizeCount = aPrizeCount;
		refused = aRefused;
		salesmanId = aSalesmanId;
	}

	@Override
	public boolean isActive() {
		return active;
	}

	@Override
	public String getDescription() {
		return description;
	}

	@Override
	public BCcDataId getDocumentId() {
		return documentId;
	}

	@Override
	public Date getPrizeAvailableAt() {
		return prizeAvailableAt;
	}

	/**
	 * Gets wonAt
	 *
	 * @return wonAt
	 */
	public Date getWonAt() {
		return wonAt;
	}

	@Override
	public int getPrizeCount() {
		return prizeCount;
	}

	@Override
	public boolean isRefused() {
		return refused;
	}

	@Override
	public BCcDataId getSalesmanId() {
		return salesmanId;
	}

}
