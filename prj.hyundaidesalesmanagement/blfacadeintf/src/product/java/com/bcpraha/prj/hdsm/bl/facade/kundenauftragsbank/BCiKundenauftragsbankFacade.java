package com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnKundenauftragsbankFahrzeugeGridViewType;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankPortletFilteringEntity;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 02.11.2022 15:36
 */
@Validated
public interface BCiKundenauftragsbankFacade {

	/**
	 * Gets browse view for the haendlers
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the haendlers
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiKundenauftragsbankFahrzeugeBrowseViewOTO getKundenauftragsbankFahrzeugeBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter, @Valid @ValidTO BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getKundenauftragsbankFahrzeugeBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter, @Valid @ValidTO BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj);

	@Valid
	@ValidTO
	@Transactional
	BCiKundenauftragsbankOTO getData(Date aDate);

	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiKundenauftragsbankBasicInfoOTO getBasicInfo();

	@Valid
	@ValidTO
	@Transactional
	BCiKundenauftragsbankOTO getDataForExport(Date aDate);

	/**
	 * @param aDate ,date
	 * @return Kundenauftragsbank Report doc Id
	 */
	@Transactional
	String createKundenauftragsbankReportAsync(@NotNull Date aDate, Boolean aIsWithModellSetWerk);


	/**
	 * @return
	 */
	@Transactional
	int createKundenauftragsbankFahrzeugeExportAsync();

	//------------

	/**
	 * Gets portlet basic info for input components
	 *
	 * @return	portlet basic info
	 */
	@Valid
	@ValidTO
	@NotNull
	BCiKundenauftragsbankPortletBasicInfoOTO getPortletBasicInfo();

	/**
	 * Gets portlet data, based on filtering criteria
	 *
	 * @param aFilteringEntity filtering condition
	 * @param aSecondComponentValue value in second component
	 * @return portlet data (without basic info)
	 */
	@Valid
	@ValidTO
	@NotNull
	BCiKundenauftragsbankPortletDataOTO getPortletData(BCnKundenauftragsbankPortletFilteringEntity aFilteringEntity, String aSecondComponentValue);

	/**
	 * Gets list of regions sorted alphabetically
	 *
	 * @return List of regions which user can use for filtering
	 */
	@Valid
	@ValidTO
	@Nullable(value = true)
	List<BCiRegionOTO> getRegionList();

	/**
	 * Gets list of districts sorted alphabetically
	 *
	 * @return List of districts which user can use for filtering
	 */
	@Valid
	@ValidTO
	@Nullable(value = true)
	List<BCiDistriktOTO> getDistriktList();

	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiHaendlerShortInfoOTO> getHaendlerListByCriteria(String aSearchedHaendler, BCnKundenauftragsbankPortletFilteringEntity aFilteringEntity);

	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCnKundenauftragsbankFahrzeugeGridViewType modifyViewType(BCnKundenauftragsbankFahrzeugeGridViewType aViewType);

}
