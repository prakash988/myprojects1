package com.bcpraha.prj.hdsm.bl.facade.penetrationsRate;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnPenetrationsRateFahrzeugeGridViewType;
import com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRatePortletFilteringEntity;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRatePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRatePortletDataOTO;

/**
 * <p>
 * Title: {@link BCiPenetrationsRateFacade}
 * </p>
 * <p>
 * Description: PenetrationsRate facade inf
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023
 */
@Validated
public interface BCiPenetrationsRateFacade {

	/**
	 * Get browse view for the haendlers
	 *
	 * @param aDataFilter Data filter
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @return browse view for the haendlers
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPenetrationsRateFahrzeugeBrowseViewOTO getFahrzeugeBrowseView(
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter,
			@Valid @ValidTO BCiPenetrationsRateFahrzeugeFilterITO aFilterObj);

	/**
	 * @param aFilter data filter
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @return process identifier.
	 */
	@NotNull
	String getFahrzeugeBrowseExportAsyncProcess(
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter,
			@Valid @ValidTO BCiPenetrationsRateFahrzeugeFilterITO aFilterObj);

	/**
	 * Get data for the main browse grid
	 *
	 * @param aDate status datum
	 * @return data for the main browse grid
	 */
	@Valid
	@ValidTO
	@Transactional
	List<BCiPenetrationsRateItemOTO> getData(@NotNull Date aDate);

	/**
	 * @return defaults for the combobox status datum and show only delivered
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiPenetrationsRateBasicInfoOTO getBasicInfo();

	/**
	 * @param aDate status datum
	 * @return PenetrationsRate Report doc Id
	 */
	@Transactional
	String createReportAsync(@NotNull Date aDate);

	/**
	 * Get portlet basic info for input components
	 *
	 * @return portlet basic info
	 */
	@Valid
	@ValidTO
	@NotNull
	BCiPenetrationsRatePortletBasicInfoOTO getPortletBasicInfo();

	/**
	 * Gets portlet data, based on filtering criteria
	 *
	 * @param aFilteringEntity filtering condition
	 * @param aStatusDatum status datum
	 * @param aSecondComponentValue value in second component
	 * @return portlet data (without basic info)
	 */
	@Valid
	@ValidTO
	@NotNull
	BCiPenetrationsRatePortletDataOTO getPortletData(
			@NotNull BCnPenetrationsRatePortletFilteringEntity aFilteringEntity,
			@NotNull Date aStatusDatum,
			String aSecondComponentValue);

	/**
	 * Get list of regions sorted alphabetically
	 *
	 * @return List of regions which user can use for filtering
	 */
	@Valid
	@ValidTO
	@Nullable(value = true)
	List<BCiRegionOTO> getRegionList();

	/**
	 * Get list of districts sorted alphabetically
	 *
	 * @return List of districts which user can use for filtering
	 */
	@Valid
	@ValidTO
	@Nullable(value = true)
	List<BCiDistriktOTO> getDistriktList();

	/**
	 * @param aSearchedHaendler string of heandler (user input)
	 * @param aFilteringEntity cOption
	 * @return haendler list
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiHaendlerShortInfoOTO> getHaendlerListByCriteria(
			String aSearchedHaendler,
			BCnPenetrationsRatePortletFilteringEntity aFilteringEntity);

	/**
	 * @param aViewType actual view type
	 * @return if the user is haendler, then change the view type to dealer
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCnPenetrationsRateFahrzeugeGridViewType modifyViewType(BCnPenetrationsRateFahrzeugeGridViewType aViewType);
}
