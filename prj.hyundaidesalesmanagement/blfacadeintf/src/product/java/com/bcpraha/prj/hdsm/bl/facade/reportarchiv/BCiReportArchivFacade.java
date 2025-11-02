package com.bcpraha.prj.hdsm.bl.facade.reportarchiv;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnReportArchivGridViewType;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivPortletOTO;

/**
 * <p>
 * Title: {@link BCiReportArchivFacade}
 * </p>
 * <p>
 * Description: Report Archiv facadeInterface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 8:23 AM
 */
@Validated
public interface BCiReportArchivFacade {

	/**
	 * Get Report Archiv browse OTO
	 *
	 * @param aDataFilter a data filter
	 * @return BCiReportArchivOTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiReportArchivOTO getReportArchiveBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify report archiv grid configuration
	 *
	 * @param aViewType {@link BCnReportArchivGridViewType}
	 * @param aGridConfiguration {@link BCiGridConfigurationOTO}
	 * @return {@link BCiGridConfigurationOTO}
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyReportArchivGridConfiguration(
			@NotNull BCnReportArchivGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Get report typ list
	 *
	 * @return report typ List
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getReportTyp();

	/**
	 * Get Rollen List
	 *
	 * @return rollen list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getRollenList();

	/**
	 * Get Report archiv Browse export
	 *
	 * @param aFilter filter
	 * @return process identifier
	 */
	@NotNull
	String getReportArchivBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets Archiv Report document
	 *
	 * @param aIdReportArchiv id dokument
	 * @return BCiDocumentOTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiDocumentOTO getReportDocument(@NotNull final Long aIdReportArchiv);

	/**
	 * Get Report Archiv portlet data
	 *
	 * @return BCiReportArchivPortletOTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiReportArchivPortletOTO getReportArchivPortletData();

	/**
	 * Methods update all reports archives - creator to default value
	 */
	void updateCreatorGeneratedReport();
}
