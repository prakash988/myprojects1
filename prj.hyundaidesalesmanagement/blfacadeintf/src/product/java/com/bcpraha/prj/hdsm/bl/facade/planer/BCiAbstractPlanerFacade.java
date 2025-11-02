package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.List;

import javax.security.auth.login.LoginException;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerManagementPermissionOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerModifyJvzITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerResultOTO;

/**
 * <p>
 * Title: {@link BCiAbstractPlanerFacade}
 * </p>
 * <p>
 * Description: Planer interface for facades
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/8/2019 6:06 AM
 */
public interface BCiAbstractPlanerFacade {

	/**
	 * Gets planer basic info for header
	 *
	 * @param aRequest haendler Id
	 * @return Planer Basic info
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	BCiPlanerBasicInfoOTO getPlanerBasicInfo(@ValidTO @Valid @NotNull BCiPlanerRequestITO aRequest);

	/**
	 * Gets all Haendler types
	 *
	 * @return list of Haendler type
	 */
	@Valid
	@NotNull
	@ValidTO
	List<BCiKeyValueOTO<Long, String>> getHaendlerArtList();

	/**
	 * Gets supported jahre
	 *
	 * @return list of supported Jahre
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<Integer> getSupportedJahre();

	@Valid
	@ValidTO
	Integer getDefaultJahr();

	/* NPTASK ladislav.nagy 04.06.2020 1:11  What was idea of the method? It seems it is used only from tests. */
	/**
	 * Gets planer view permission level
	 *
	 * @return admin management permission OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanerManagementPermissionOTO getPlanerViewsPermissionLevel();

	/**
	 *  Gets data for planer. Two types of object which can be return is possible {@link BCiPlanerDataOTO} or {@link BCiMessageOTO}
	 *
	 * @param aRequest a request data
	 * @return {@link BCiPlanerDataOTO} if data is available, otherwise{@link BCiMessageOTO} with message information
	 */
	@Valid
	@ValidTO
	BCiPlanerResultOTO getPlanerData(@Valid @ValidTO BCiPlanerRequestITO aRequest);

	/**
	 * Modify JVZ einstufung(classification) for benutzer
	 *
	 * @param aPlanerModifyJvzITO new JVZ einstufung data
	 */
	void modifyPlanerJvzEinstufung(@Valid @ValidTO @NotNull BCiPlanerModifyJvzITO aPlanerModifyJvzITO);

	/**
	 * Get list of JVZ-Einstufung history records for concrete haendler in concrete year
	 *
	 * @param aIdHaendler ID of the haendler
	 * @param aJahr year of the JVZ-Einstufung modification
	 * @return list of JVZ-Einstufung history records
	 */
	@Valid
	@ValidTO
	List<BCiPlanerJvzEinstufungHistorieOTO> getPlanerJvzEinstufungHistorie(@NotNull Long aIdHaendler, @NotNull Integer aJahr);

	/**
	 * Create Ausnahmegenehmigung
	 *
	 * @param aPlanerAusnahmegenehmigungITO new Ausnahmegenehmigung object
	 * @return id of Ausnahmegenehmigung
	 */
	List<Long> createPlanerAusnahmegenehmigung(@Valid @ValidTO @NotNull BCiPlanerAusnahmegenehmigungITO aPlanerAusnahmegenehmigungITO);

	/**
	 * View Ausnahmegenehmigung for haendler resp. haendler group and a period within a calendar year
	 *
	 * @param aIdAusnahmegenehmigung id Ausnahmegenehmigung
	 * @return BCiPlanerAusnahmegenehmigungOTO object with data
	 */
	@Valid
	@ValidTO
	BCiPlanerAusnahmegenehmigungOTO viewPlanerAusnahmegenehmigung(@NotNull Long aIdAusnahmegenehmigung);

	/**
	 * Modify Ausnahmegenehmigung for benutzer
	 *
	 * @param aPlanerModifyAusnahmegenehmigungITO new Ausnahmegenehmigung data
	 * @return List of ausnahmegenehmigung id
	 */
	List<Long> modifyPlanerAusnahmegenehmigung(@Valid @ValidTO @NotNull BCiPlanerAusnahmegenehmigungITO aPlanerModifyAusnahmegenehmigungITO);

	/**
	 * Get stichtagmessung for Planer Ausnahmegenehmigung
	 *
	 * @param aIdHaendler ID of the haendler
	 * @param aJahr year of the JVZ-Einstufung modification
	 * @return BCiPlanerAusnahmegenehmigungStichtagmessungOTO
	 */
	@Valid
	@ValidTO
	BCiPlanerAusnahmegenehmigungStichtagmessungOTO getAllowedStichtagmessungForAusnahmegenehmigung(@NotNull Long aIdHaendler, @NotNull Integer aJahr);

	/**
	 * Get stichtagmessung for Planer Ausnahmegenehmigung
	 *
	 * @param aIdHaendler ID of the haendler
	 * @param aJahr year of the JVZ-Einstufung modification
	 * @param aIdStichtagmessungToInclude ID of Stichtagmessung which has to be included in result
	 * @return BCiPlanerAusnahmegenehmigungStichtagmessungOTO
	 */
	@Valid
	@ValidTO
	BCiPlanerAusnahmegenehmigungStichtagmessungOTO getAllowedStichtagmessungForAusnahmegenehmigung(@NotNull Long aIdHaendler, @NotNull Integer aJahr, Long aIdStichtagmessungToInclude);

}
