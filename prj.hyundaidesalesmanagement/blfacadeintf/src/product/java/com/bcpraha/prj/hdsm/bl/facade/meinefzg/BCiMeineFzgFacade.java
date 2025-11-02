package com.bcpraha.prj.hdsm.bl.facade.meinefzg;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnMeineFzgGridViewType;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletDataOTO;

/**
 * <p>
 * Title: {@link BCiMeineFzgFacade}
 * </p>
 * <p>
 * Description: Facade for Meine Fahrzeuge module.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 30.10.2019 06:42:52
 */
@Validated
public interface BCiMeineFzgFacade {

	/**
	 * Get browse data for Meine fahrzeuge
	 *
	 * @param aDataFilter Data filter
	 * @return browse data for Meine fahrzeuge
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMeineFzgBrowseOTO getBrowseData(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify Meine fahrzeuge grid configuration according to given view type.
	 *
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @param aFilteringEntity type of filtering
	 * @param aFilterValue value interpretation depends on filtering entity
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyMeineFzgGridConfiguration(
			@NotNull BCnMeineFzgGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration,
			BCnMeineFzgPortletFilteringEntity aFilteringEntity,
			String aFilterValue);

	@NotNull
	@Valid
	@ValidTO
	String getMeineFzgBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForRegion();

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForDistrict();

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForModellGruppe();

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForModellName();

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForAuftragsart();

	@Valid
	@NotNull
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getPossibleValuesForBestellungPhase();

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForBestellungStatus();

	@Valid
	@NotNull
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getPossibleValuesForStandtageKlasseSeitFaktura();

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForVerkaufstypCode();

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForVerkaufstyp();

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForEndkundeVerkaufstypCode();

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForEndkundeVerkaufstyp();

	@Valid
	@NotNull
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getPossibleValuesForAlterKlasseSeitHaendlerZulassung();

	@Valid
	@NotNull
	@ValidTO
	List<BCiCommonString4ComboOTO> getPossibleTextValuesForKundenvertragsart();

	/**
	 * Gets portlet basic info for input components
	 *
	 * @return	portlet basic info
	 */
	@Valid
	@ValidTO
	@NotNull
	BCiMeineFzgPortletBasicInfoOTO getPortletBasicInfo();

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
	BCiMeineFzgPortletDataOTO getPortletData(BCnMeineFzgPortletFilteringEntity aFilteringEntity, String aSecondComponentValue);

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
	List<BCiHaendlerShortInfoOTO> getHaendlerListByCriteria(String aSearchedHaendler, BCnMeineFzgPortletFilteringEntity aFilteringEntity);

}
