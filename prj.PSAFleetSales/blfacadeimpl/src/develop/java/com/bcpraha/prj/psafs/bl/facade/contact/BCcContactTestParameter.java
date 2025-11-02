package com.bcpraha.prj.psafs.bl.facade.contact;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcContactTestParameter}
 * </p>
 * <p>
 * Description: Contact test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 6.2.2013 23:34:22
 * @version $Rev$
 */
public class BCcContactTestParameter implements BCiContactTestParameter {

	private final Integer expectedContactOverviewCount;
	private final Integer expectedContactCount;
	private final BCcDataId contactId;
	private final BCcDataId dealerId;
	private final BCcDataId customerId;
	private final String contactReportUsersSearchPattern;
	private final Integer expectedContactReportUsersCount;
	private final BCiContactExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcContactTestParameter}
	 * 
	 * @param aExpectedContactOverviewCount Expected number of contact in the overview portlet
	 * @param aExpectedContactCount Expected number of contact
	 * @param aContactId Identifier of the "contact"
	 * @param aDealerId Identifier of the "dealer"
	 * @param aCustomerId Identifier of the "customer"
	 * @param aContactReportUsersSearchPattern contact report users search pattern
	 * @param aExpectedContactReportUsersCount expected contact report users count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcContactTestParameter(
			Integer aExpectedContactOverviewCount,
			Integer aExpectedContactCount,
			BCcDataId aContactId,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			String aContactReportUsersSearchPattern,
			Integer aExpectedContactReportUsersCount,
			BCiContactExpectedExceptions aExpectedExceptions) {

		super();
		this.expectedContactOverviewCount = aExpectedContactOverviewCount;
		this.expectedContactCount = aExpectedContactCount;
		this.contactId = aContactId;
		this.dealerId = aDealerId;
		this.customerId = aCustomerId;
		this.contactReportUsersSearchPattern = aContactReportUsersSearchPattern;
		this.expectedContactReportUsersCount = aExpectedContactReportUsersCount;
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public Integer getExpectedContactOverviewCount() {
		return this.expectedContactOverviewCount;
	}

	@Override
	public Integer getExpectedContactCount() {
		return this.expectedContactCount;
	}

	@Override
	public BCcDataId getContactId() {
		return this.contactId;
	}

	@Override
	public BCcDataId getDealerId() {
		return this.dealerId;
	}

	@Override
	public BCcDataId getCustomerId() {
		return this.customerId;
	}

	@Override
	public String getContactReportUsersSearchPattern() {
		return this.contactReportUsersSearchPattern;
	}

	@Override
	public Integer getExpectedContactReportUsersCount() {
		return this.expectedContactReportUsersCount;
	}

	@Override
	public BCiContactExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}
}
