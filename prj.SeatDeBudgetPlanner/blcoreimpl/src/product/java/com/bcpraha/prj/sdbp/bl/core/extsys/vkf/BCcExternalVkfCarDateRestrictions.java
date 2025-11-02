package com.bcpraha.prj.sdbp.bl.core.extsys.vkf;

import java.util.Date;

import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;

/**
 * <p>
 * Title: {@link BCcExternalVkfCarDateRestrictions}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 18.05.2023 10:27
 */
public final class BCcExternalVkfCarDateRestrictions {

	private final Date akStartDate;
	private final Date akEndDate;
	private final Date aeStartDate;
	private final Date aeEndDate;
	private final Date invoiceStartDate;
	private final Date invoiceEndDate;

	/**
	 * Creates the instance of the {@link BCcExternalVkfCarDateRestrictions}
	 *
	 * @param aDataSourceType the data source type
	 * @param aReferenceDate the reference date (date range)
	 * @return the instance
	 */
	public static BCcExternalVkfCarDateRestrictions of(BCnDataSourceType aDataSourceType, BCcDateRange aReferenceDate) {

		return of(
				aDataSourceType,
				aReferenceDate == null ? null : aReferenceDate.getStartDate(),
				aReferenceDate == null ? null : aReferenceDate.getEndDate());
	}

	/**
	 * Creates the instance of the {@link BCcExternalVkfCarDateRestrictions}
	 *
	 * @param aDataSourceType the data source type
	 * @param aReferenceStartDate the reference start date
	 * @param aReferenceEndDate the reference end date
	 * @return the instance
	 */
	public static BCcExternalVkfCarDateRestrictions of(BCnDataSourceType aDataSourceType, Date aReferenceStartDate, Date aReferenceEndDate) {

		if (BCnDataSourceType.DELIVERY_TO_CUSTOMER.equals(aDataSourceType)) {
			return of(aReferenceStartDate, aReferenceEndDate, null, null, null, null);
		}
		else if (BCnDataSourceType.DESY_ORDERS.equals(aDataSourceType)) {
			return of(null, null, aReferenceStartDate, aReferenceEndDate, null, null);
		}
		else if (BCnDataSourceType.WHOLESALE.equals(aDataSourceType)) {
			return of(null, null, null, null, aReferenceStartDate, aReferenceEndDate);
		}
		else {
			throw new IllegalArgumentException("Not supported data source type [" + aDataSourceType + "!");
		}
	}

	/**
	 * Creates the instance of the {@link BCcExternalVkfCarDateRestrictions}
	 *
	 * @param aAkStartDate the AK date - start filter
	 * @param aAkEndDate the AK date - end filter
	 * @param aAeStartDate the AE date - start filter
	 * @param aAeEndDate the AE date - end filter
	 * @param aInvoiceStartDate the WS date - start filter
	 * @param aInvoiceEndDate the WS date - end filter
	 * @return the instance
	 */
	public static BCcExternalVkfCarDateRestrictions of(
			Date aAkStartDate,
			Date aAkEndDate,
			Date aAeStartDate,
			Date aAeEndDate,
			Date aInvoiceStartDate,
			Date aInvoiceEndDate) {

		return new BCcExternalVkfCarDateRestrictions(aAkStartDate, aAkEndDate, aAeStartDate, aAeEndDate, aInvoiceStartDate, aInvoiceEndDate);
	}

	private BCcExternalVkfCarDateRestrictions(
			Date aAkStartDate,
			Date aAkEndDate,
			Date aAeStartDate,
			Date aAeEndDate,
			Date aInvoiceStartDate,
			Date aInvoiceEndDate) {
		akStartDate = aAkStartDate;
		akEndDate = aAkEndDate;
		aeStartDate = aAeStartDate;
		aeEndDate = aAeEndDate;
		invoiceStartDate = aInvoiceStartDate;
		invoiceEndDate = aInvoiceEndDate;
	}

	/**
	 * @return the akStartDate
	 */
	public Date getAkStartDate() {
		return akStartDate;
	}

	/**
	 * @return the akEndDate
	 */
	public Date getAkEndDate() {
		return akEndDate;
	}

	/**
	 * @return the aeStartDate
	 */
	public Date getAeStartDate() {
		return aeStartDate;
	}

	/**
	 * @return the aeEndDate
	 */
	public Date getAeEndDate() {
		return aeEndDate;
	}

	/**
	 * @return the invoiceStartDate
	 */
	public Date getInvoiceStartDate() {
		return invoiceStartDate;
	}

	/**
	 * @return the invoiceEndDate
	 */
	public Date getInvoiceEndDate() {
		return invoiceEndDate;
	}
}
