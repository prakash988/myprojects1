package com.bcpraha.prj.hdsm.bl.facade.bluelinkaktivierungsrate;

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
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsratePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnBluelinkAktivierungsrateFahrzeugeGridViewType;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsratePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsratePortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateFacade}
 * </p>
 * <p>
 * Description: BluelinkAktivierungsrate facade inf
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
public interface BCiBluelinkAktivierungsrateFacade {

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
	BCiBluelinkAktivierungsrateFahrzeugeBrowseViewOTO getFahrzeugeBrowseView(
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter,
			@Valid @ValidTO BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj);

	/**
	 * @param aFilter data filter
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @return process identifier.
	 */
	@NotNull
	String getFahrzeugeBrowseExportAsyncProcess(
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter,
			@Valid @ValidTO BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj);

	/**
	 * Get data for the main browse grid
	 *
	 * @param aDate status datum
	 * @param aShowDelivered show only delivered cars
	 * @return data for the main browse grid
	 */
	@Valid
	@ValidTO
	@Transactional
	List<BCiBluelinkAktivierungsrateItemOTO> getData(@NotNull Date aDate, @NotNull BCnShowDelivered aShowDelivered);

	/**
	 * @return defaults for the combobox status datum and show only delivered
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiBluelinkAktivierungsrateBasicInfoOTO getBasicInfo();

	/**
	 * @param aDate status datum
	 * @param aShowDelivered show only delivered cars
	 * @return BluelinkAktivierungsrate Report doc Id
	 */
	@Transactional
	String createReportAsync(@NotNull Date aDate, @NotNull BCnShowDelivered aShowDelivered);

	/**
	 * Get portlet basic info for input components
	 *
	 * @return portlet basic info
	 */
	@Valid
	@ValidTO
	@NotNull
	BCiBluelinkAktivierungsratePortletBasicInfoOTO getPortletBasicInfo();

	/**
	 * Gets portlet data, based on filtering criteria
	 *
	 * @param aFilteringEntity filtering condition
	 * @param aStatusDatum status datum
	 * @param aShowDelivered show only delivered cars
	 * @param aSecondComponentValue value in second component
	 * @return portlet data (without basic info)
	 */
	@Valid
	@ValidTO
	@NotNull
	BCiBluelinkAktivierungsratePortletDataOTO getPortletData(
			@NotNull BCnBluelinkAktivierungsratePortletFilteringEntity aFilteringEntity,
			@NotNull Date aStatusDatum,
			@NotNull BCnShowDelivered aShowDelivered,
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
			BCnBluelinkAktivierungsratePortletFilteringEntity aFilteringEntity);

	/**
	 * @param aViewType actual view type
	 * @return if the user is haendler, then change the view type to dealer
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCnBluelinkAktivierungsrateFahrzeugeGridViewType modifyViewType(BCnBluelinkAktivierungsrateFahrzeugeGridViewType aViewType);

	/**
	 * @return soll stufe 1 constant (what desired percentage should the quote 1 be)
	 */
	float getSollStufe1Quote();

	/**
	 * @return soll stufe 2 constant (what desired percentage should the quote 2 be)
	 */
	float getSollStufe2Quote();
}
