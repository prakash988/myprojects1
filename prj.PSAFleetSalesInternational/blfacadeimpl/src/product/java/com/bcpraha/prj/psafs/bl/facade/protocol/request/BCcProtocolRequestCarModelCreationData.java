package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import java.math.BigDecimal;
import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelOptionData;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelVersionData;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelCreationData}
 * </p>
 * <p>
 * Description: Protocol request car model creation data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2021 9:43
 */
public class BCcProtocolRequestCarModelCreationData implements BCiProtocolCoreService.BCiProtocolRequestCarModelCreationData {

	private final BCcDataId carModelId;
	private final Integer requestedCarCount;
	private final BigDecimal requestedDiscount;
	private final BCnDiscountType requestedDiscountType;
	private final BigDecimal requestedDealerRestMargin;
	private final BigDecimal requestedDealerRestMarginAmount;
	private final Integer originalRequestedCarCount;
	private final BigDecimal originalRequestedDiscount;
	private final BCnDiscountType originalRequestedDiscountType;
	private final String comment;
	private final Collection<? extends BCiProtocolRequestCarModelOptionData> protocolRequestCarModelOptionCollection;
	private final Collection<? extends BCiProtocolRequestCarModelVersionData> protocolRequestCarModelVersionCollection;

	/**
	 * @param aCarModelId the car model id
	 * @param aRequestedCarCount the car count
	 * @param aRequestedDiscount the discount
	 * @param aRequestedDiscountType discount type
	 * @param aRequestedDealerRestMargin the dealer rest margin
	 * @param aRequestedDealerRestMarginAmount the dealer rest margin amount
	 * @param aOriginalRequestedCarCount original requested car count
	 * @param aOriginalRequestedDiscount original requested discount
	 * @param aOriginalRequestedDiscountType original requested discount type
	 * @param aComment the comment
	 * @param aProtocolRequestCarModelOptionCollection protocol request car model option collection
	 * @param aProtocolRequestCarModelVersionCollection protocol request car model version collection
	 */
	public BCcProtocolRequestCarModelCreationData(
			BCcDataId aCarModelId,
			Integer aRequestedCarCount,
			BigDecimal aRequestedDiscount,
			BCnDiscountType aRequestedDiscountType,
			BigDecimal aRequestedDealerRestMargin,
			BigDecimal aRequestedDealerRestMarginAmount,
			Integer aOriginalRequestedCarCount,
			BigDecimal aOriginalRequestedDiscount,
			BCnDiscountType aOriginalRequestedDiscountType,
			String aComment,
			Collection<? extends BCiProtocolRequestCarModelOptionData> aProtocolRequestCarModelOptionCollection,
			Collection<? extends BCiProtocolRequestCarModelVersionData> aProtocolRequestCarModelVersionCollection) {
		carModelId = aCarModelId;
		requestedCarCount = aRequestedCarCount;
		requestedDiscount = aRequestedDiscount;
		requestedDiscountType = aRequestedDiscountType;
		requestedDealerRestMargin = aRequestedDealerRestMargin;
		requestedDealerRestMarginAmount = aRequestedDealerRestMarginAmount;
		originalRequestedCarCount = aOriginalRequestedCarCount;
		originalRequestedDiscount = aOriginalRequestedDiscount;
		originalRequestedDiscountType = aOriginalRequestedDiscountType;
		comment = aComment;
		protocolRequestCarModelOptionCollection = aProtocolRequestCarModelOptionCollection;
		protocolRequestCarModelVersionCollection = aProtocolRequestCarModelVersionCollection;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public Integer getRequestedCarCount() {
		return requestedCarCount;
	}

	@Override
	public BigDecimal getRequestedDiscount() {
		return requestedDiscount;
	}

	@Override
	public BCnDiscountType getRequestedDiscountType() {
		return requestedDiscountType;
	}

	@Override
	public BigDecimal getRequestedDealerRestMargin() {
		return requestedDealerRestMargin;
	}

	@Override
	public BigDecimal getRequestedDealerRestMarginAmount() {
		return requestedDealerRestMarginAmount;
	}

	@Override
	public Integer getOriginalRequestedCarCount() {
		return originalRequestedCarCount;
	}

	@Override
	public BigDecimal getOriginalRequestedDiscount() {
		return originalRequestedDiscount;
	}

	@Override
	public BCnDiscountType getOriginalRequestedDiscountType() {
		return originalRequestedDiscountType;
	}

	@Override
	public String getComment() {
		return comment;
	}

	@Override
	public Collection<? extends BCiProtocolRequestCarModelOptionData> getProtocolRequestCarModelOptionCollection() {
		return protocolRequestCarModelOptionCollection;
	}

	@Override
	public Collection<? extends BCiProtocolRequestCarModelVersionData> getProtocolRequestCarModelVersionCollection() {
		return protocolRequestCarModelVersionCollection;
	}
}
