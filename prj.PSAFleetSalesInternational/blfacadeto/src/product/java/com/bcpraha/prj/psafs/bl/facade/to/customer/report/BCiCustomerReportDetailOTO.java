package com.bcpraha.prj.psafs.bl.facade.to.customer.report;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportInfoItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerReportDetailOTO}
 * </p>
 * <p>
 * Description: Customer report detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.05.2021 15:39
 */
@PlTO
public interface BCiCustomerReportDetailOTO extends BCiOutputDataObject {

	/**
	 * Gets customer id.
	 *
	 * @return the customer id
	 */
	BCcDataId getCustomerId();

	/**
	 * @return customer report type
	 */
	BCnCustomerReportType getCustomerReportType();

	/**
	 * @return customer leaser
	 */
	BCiCustomerKeyValueOTO getCustomerLeaser();

	/**
	 * @return language
	 */
	BCiKeyValueOTO<BCcDataId, String> getLanguage();

	/**
	 * @return available language list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableLanguageList();

	/**
	 * Gets customer report part list.
	 *
	 * @return the customer report part list
	 */
	List<BCnCustomerReportPart> getCustomerReportPartList();

	/**
	 * Gets available customer report part list.
	 *
	 * @return the available customer report part list
	 */
	List<BCnCustomerReportPart> getAvailableCustomerReportPartList();

	// Customer section

	/**
	 * @return is customer base subsidiary list included
	 */
	boolean isCustomerSubsidiaryListIncluded();

	// Protocol section

	/**
	 * Gets protocol valid since.
	 *
	 * @return the protocol valid since
	 */
	Date getProtocolValidSince();

	/**
	 * Gets protocol valid until.
	 *
	 * @return the protocol valid until
	 */
	Date getProtocolValidUntil();

	/**
	 * @return only protocol car models in given validity period
	 */
	boolean isProtocolValidityPeriodFilterUsedForCarModels();

	/**
	 * @return protocol type
	 */
	BCiKeyValueOTO<BCcDataId, String> getProtocolType();

	/**
	 * Gets protocol list.
	 *
	 * @return the protocol list
	 */
	@Valid
	@NotNull
	List<BCiProtocolReportInfoItemOTO> getProtocolList();

	// Bonus section

	/**
	 * Gets bonus valid since.
	 *
	 * @return the bonus valid since
	 */
	Date getBonusValidSince();

	/**
	 * Gets bonus valid until.
	 *
	 * @return the bonus valid until
	 */
	Date getBonusValidUntil();

	/**
	 * Gets bonus list.
	 *
	 * @return the bonus list
	 */
	@Valid
	@NotNull
	List<BCiBonusReportInfoItemOTO> getBonusList();

	/**
	 * Gets comment.
	 *
	 * @return the comment
	 */
	String getComment();

	/**
	 * Gets customer report document list.
	 *
	 * @return the customer report document list
	 */
	@Valid
	@NotNull
	List<BCiCustomerReportDocumentItemOTO> getCustomerReportDocumentList();

	/**
	 * @return customer leaser field permission level
	 */
	BCnPermissionLevel getCustomerLeaserFieldPermissionLevel();

	/**
	 * @return permission level for generation of the customer report
	 */
	BCnPermissionLevel getCustomerReportGenerationPermissionLevel();

	/**
	 * @return permission level for generation of the customer leaser protocol car model version report
	 */
	BCnPermissionLevel getCustomerLeaserProtocolCarModelVersionReportGenerationPermissionLevel();

}
